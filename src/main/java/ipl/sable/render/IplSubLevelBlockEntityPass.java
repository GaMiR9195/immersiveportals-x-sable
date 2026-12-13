package ipl.sable.render;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.PoseStack;
import dev.ryanhcode.sable.Sable;
import dev.ryanhcode.sable.mixinterface.BlockEntityRenderDispatcherExtension;
import dev.ryanhcode.sable.sublevel.ClientSubLevel;
import dev.ryanhcode.sable.sublevel.render.dispatcher.SubLevelRenderDispatcher;
import dev.ryanhcode.sable.sublevel.render.vanilla.VanillaChunkedSubLevelRenderData;
import ipl.sable.client.IplParentDimSync;
import ipl.sable.client.IplStraddleRenderState;
import ipl.sable.mixin.client.RenderSectionAccessor;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.chunk.SectionRenderDispatcher;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.phys.Vec3;
import net.neoforged.fml.ModList;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.world.phys.AABB;
import org.joml.Matrix4d;
import org.joml.Matrix4f;
import org.joml.Vector3d;
import org.joml.Vector3dc;
import org.joml.Vector3f;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Set;

/**
 * Единая точка входа для блок-сущностей саб-уровней
 * ({@code VanillaSubLevelRenderDispatcher.renderBlockEntities}, HEAD-перехват в
 * {@code RenderDispatcherBlockEntityClipMixin}).
 *
 * <p><b>Почему так, а не скобками вокруг каждой BE.</b> BER ничего не рисует сам — он лишь
 * складывает вершины в {@code BufferSource}, а шейдер выполняется при {@code endBatch()}.
 * Поэтому каждый пересекающий портал саб-уровень рисует свои BE внутри
 * {@link IplBlockEntityRenderScope#renderAndFlush}: проход по куску (фильтр
 * {@link IplPieceRender#rejectsBlockEntity}; модели, проходящие проём, забирает
 * {@code IplPortalModels}), и только ПОСЛЕ него буфер сбрасывается — вне любого BER (сброс
 * внутри BER ломает общий буфер catnip — краш «Not building!»).
 *
 * <p><b>Что рисуется сверх оригинала Sable</b> (одной и той же матрицей саб-уровня — для
 * проекции уже отображённой — и «локальной» камерой, как у Sable):
 * <ul>
 *   <li>{@code RenderSection.globalBlockEntities} — верёвки, лебёдки и прочие BE с бесконечной
 *       рамкой. Ванильный общий цикл рисует их настоящей позой и без фильтра кусков (в
 *       проекции верёвки остались бы «на старом месте», а под Sodium в тот же цикл попадают
 *       верёвки саб-уровней ЧУЖИХ измерений), поэтому такие BE он пропускает
 *       ({@link #shouldSkipGlobalLoopCall}).</li>
 *   <li>BE, изъятые из Flywheel ({@link IplFlywheelFallback}): не в родном куске. BER
 *       вызывается с «выключенным» Flywheel ({@link #isForcingVanillaRender()}), иначе Create
 *       пропустил бы отрисовку, считая, что её сделает Flywheel.</li>
 * </ul>
 * Если наш перехват по какой-то причине не применился, всё остаётся ванильным.
 */
public final class IplSubLevelBlockEntityPass {

    private IplSubLevelBlockEntityPass() {}

    /** Flywheel — необязательная зависимость; класс фолбэка трогаем только при её наличии. */
    private static final class Flywheel {
        static final boolean LOADED = ModList.get().isLoaded("flywheel");
    }

    /** &gt; 0, пока выполняется диспетчер Sable (наш маршрут или его оригинал). Только render thread. */
    private static int dispatcherDepth;
    /** true на время нашего повторного вызова оригинального метода — перехват не должен сработать снова. */
    private static boolean redispatching;
    /** Маршрут хотя бы раз отработал — значит, глобальные BE рисуем мы, а не ванильный цикл. */
    private static boolean routeSeen;
    /** &gt; 0 — BER должны рисовать всё сами (см. {@code FlywheelVisualizationManagerMixin}). */
    private static int forceVanilla;
    /** BE, уже нарисованные в текущем «теле» саб-уровня (чтобы не рисовать дважды). */
    private static Set<BlockEntity> currentRecord;
    /**
     * Глобальные BE, нарисованные нами в текущем проходе {@code LevelRenderer.renderLevel}.
     * Стек — потому что проходы порталов IP вложены во внешний проход.
     */
    private static final ArrayDeque<Set<BlockEntity>> DRAWN_GLOBALS = new ArrayDeque<>();

    private static Set<BlockEntity> newIdentitySet() {
        return Collections.newSetFromMap(new IdentityHashMap<>());
    }

    /** HEAD {@code LevelRenderer.renderLevel}. */
    public static void beginLevelPass() {
        // Защита от разбалансировки (исключение посреди прохода): стек не должен расти вечно.
        if (DRAWN_GLOBALS.size() > 32) DRAWN_GLOBALS.clear();
        DRAWN_GLOBALS.addLast(newIdentitySet());
    }

    /** RETURN {@code LevelRenderer.renderLevel}. */
    public static void endLevelPass() {
        DRAWN_GLOBALS.pollLast();
    }

    /**
     * Только для render thread: секции компилируются и в рабочих потоках, и там
     * {@code VisualizationHelper.tryAddBlockEntity} тоже спрашивает
     * {@code supportsVisualization} — «выключенный» на миг Flywheel оставил бы BE в списке
     * секции, и сундук рисовался бы дважды (BER + визуал), пока секция не перекомпилируется.
     */
    public static boolean isForcingVanillaRender() {
        return forceVanilla > 0 && RenderSystem.isOnRenderThread();
    }

    /**
     * Запускает {@code draw} с «выключенным» Flywheel: BER рисуют и то, что обычно инстансит
     * Flywheel (запись моделей, проходящих портал, — {@code IplModelCapture}).
     */
    public static void runForcingVanilla(Runnable draw) {
        forceVanilla++;
        try {
            draw.run();
        } finally {
            forceVanilla--;
        }
    }

    /** HEAD {@code renderSingleBE} (после проверки пропуска): BE нарисована в текущем теле. */
    public static void noteRendered(BlockEntity be) {
        Set<BlockEntity> record = currentRecord;
        if (record != null && be != null) record.add(be);
    }

    /**
     * HEAD {@code renderBlockEntities}. Возвращает true, если проход выполнен здесь и оригинал
     * нужно отменить; false — если это наш собственный повторный вызов оригинала.
     */
    public static boolean route(
        SubLevelRenderDispatcher dispatcher, Iterable<ClientSubLevel> subLevels,
        SubLevelRenderDispatcher.BlockEntityRenderer renderer,
        double camX, double camY, double camZ, float partialTick
    ) {
        if (redispatching) return false;
        routeSeen = true;
        dispatcherDepth++;
        try {
            for (ClientSubLevel sub : subLevels) {
                if (sub == null) continue;
                renderOne(dispatcher, sub, renderer, camX, camY, camZ, partialTick);
            }
        } finally {
            dispatcherDepth--;
        }
        return true;
    }

    private static void renderOne(
        SubLevelRenderDispatcher dispatcher, ClientSubLevel sub,
        SubLevelRenderDispatcher.BlockEntityRenderer renderer,
        double camX, double camY, double camZ, float partialTick
    ) {
        // «Преемник» перехода скрыт, пока призрак не передаст ему отрисовку: его секции не
        // рисуются (IplSubLevelRenderVisibility), и BE тоже не должны — иначе рядом с призраком
        // появится вторая копия сундуков/шестерён.
        if (IplParentDimSync.isSuppressedSuccessor(sub)) return;

        // Проекцию (IplStraddleRenderState) и уже открытую область держит вызывающий код —
        // он сам ставит плоскости куска и сам сбрасывает буфер после прохода.
        if (IplStraddleRenderState.isActiveFor(sub) || IplBlockEntityRenderScope.isActiveFor(sub)) {
            renderBody(dispatcher, sub, renderer, camX, camY, camZ, partialTick);
            return;
        }
        if (IplPieceRender.frameFor(sub) == null) {
            renderBody(dispatcher, sub, renderer, camX, camY, camZ, partialTick);
            return;
        }
        // Пересекающий портал саб-уровень в своём (нативном) проходе: проходы куска, сброс —
        // после каждого. Буфер берём текущий: во время прохода портала IP подменяет
        // RenderBuffers у Minecraft и у LevelRenderer на вторичные.
        IplBlockEntityRenderScope.renderAndFlush(
            sub, Minecraft.getInstance().renderBuffers().bufferSource(),
            () -> renderBody(dispatcher, sub, renderer, camX, camY, camZ, partialTick));
    }

    /** Оригинальный проход Sable для одного саб-уровня + глобальные BE + BE, изъятые из Flywheel. */
    private static void renderBody(
        SubLevelRenderDispatcher dispatcher, ClientSubLevel sub,
        SubLevelRenderDispatcher.BlockEntityRenderer renderer,
        double camX, double camY, double camZ, float partialTick
    ) {
        List<BlockEntity> taken = Flywheel.LOADED ? IplFlywheelFallback.visualizedBlockEntities(sub) : List.of();
        boolean flywheelFallback = !taken.isEmpty();
        Set<BlockEntity> previousRecord = currentRecord;
        Set<BlockEntity> record = newIdentitySet();
        currentRecord = record;
        if (flywheelFallback) forceVanilla++;
        try {
            callOriginal(dispatcher, sub, renderer, camX, camY, camZ, partialTick);
            List<BlockEntity> extras = collectExtras(sub, taken, record);
            if (!extras.isEmpty()) renderExtras(sub, renderer, extras, camX, camY, camZ, partialTick);
        } finally {
            if (flywheelFallback) forceVanilla--;
            currentRecord = previousRecord;
        }
    }

    private static void callOriginal(
        SubLevelRenderDispatcher dispatcher, ClientSubLevel sub,
        SubLevelRenderDispatcher.BlockEntityRenderer renderer,
        double camX, double camY, double camZ, float partialTick
    ) {
        boolean previous = redispatching;
        redispatching = true;
        try {
            dispatcher.renderBlockEntities(List.of(sub), renderer, camX, camY, camZ, partialTick);
        } finally {
            redispatching = previous;
        }
    }

    /** Глобальные BE саб-уровня и изъятые из Flywheel BE, ещё не нарисованные в этом теле. */
    private static List<BlockEntity> collectExtras(
        ClientSubLevel sub, List<BlockEntity> taken, Set<BlockEntity> alreadyDrawn
    ) {
        List<BlockEntity> out = null;
        Set<BlockEntity> drawnGlobals = DRAWN_GLOBALS.peekLast();
        if (sub.getRenderData() instanceof VanillaChunkedSubLevelRenderData chunks) {
            for (SectionRenderDispatcher.RenderSection section : chunks.allRenderSections()) {
                Set<BlockEntity> set = ((RenderSectionAccessor) section).ipl$getGlobalBlockEntities();
                synchronized (set) {
                    if (set.isEmpty()) continue;
                    for (BlockEntity be : set) {
                        if (drawnGlobals != null) drawnGlobals.add(be);
                        if (alreadyDrawn.contains(be)) continue;
                        if (out == null) out = new ArrayList<>();
                        out.add(be);
                    }
                }
            }
        }
        if (!taken.isEmpty()) {
            Set<BlockEntity> seen = newIdentitySet();
            if (out != null) seen.addAll(out);
            for (BlockEntity be : taken) {
                if (be == null || alreadyDrawn.contains(be) || !seen.add(be)) continue;
                if (out == null) out = new ArrayList<>();
                out.add(be);
            }
        }
        return out == null ? List.of() : out;
    }

    /** Есть ли у саб-уровня BE, которых нет в посекционных списках (ранний выход «нечего рисовать»). */
    public static boolean hasExtraBlockEntities(ClientSubLevel sub) {
        if (hasGlobalBlockEntities(sub)) return true;
        return Flywheel.LOADED && IplFlywheelFallback.hasVisualized(sub);
    }

    /** Есть ли у саб-уровня глобальные BE. */
    public static boolean hasGlobalBlockEntities(ClientSubLevel sub) {
        if (!(sub.getRenderData() instanceof VanillaChunkedSubLevelRenderData chunks)) return false;
        for (SectionRenderDispatcher.RenderSection section : chunks.allRenderSections()) {
            Set<BlockEntity> globals = ((RenderSectionAccessor) section).ipl$getGlobalBlockEntities();
            synchronized (globals) {
                if (!globals.isEmpty()) return true;
            }
        }
        return false;
    }

    /**
     * Та же математика, что у Sable в {@code VanillaSubLevelRenderDispatcher.renderBlockEntities}
     * и в {@code LevelRendererMixin.sable$renderBlockEntities}: матрица саб-уровня (для проекции —
     * уже отображённая), «локальная» камера для {@code shouldRender}/LOD, смещение от точки
     * вращения. Отсечение по фрустуму не делаем: таких BE единицы, а рамки верёвок бесконечные
     * (преобразование бесконечной рамки позой даёт мусор).
     */
    private static void renderExtras(
        ClientSubLevel sub, SubLevelRenderDispatcher.BlockEntityRenderer renderer, List<BlockEntity> extras,
        double camX, double camY, double camZ, float partialTick
    ) {
        Vector3dc rotationPoint = sub.renderPose().rotationPoint();
        Matrix4f transformation = sub.getRenderData().getTransformation(camX, camY, camZ, new Matrix4f());
        Vector3f localCamera = transformation.invert(new Matrix4f()).transformPosition(new Vector3f());
        BlockEntityRenderDispatcherExtension extension =
            (BlockEntityRenderDispatcherExtension) renderer.getBlockEntityRenderDispatcher();
        extension.sable$setCameraPosition(new Vec3(
            localCamera.x + rotationPoint.x(), localCamera.y + rotationPoint.y(), localCamera.z + rotationPoint.z()));
        PoseStack poseStack = new PoseStack();
        poseStack.mulPose(transformation);
        Matrix4d plotToWorld = sub.renderPose().bakeIntoMatrix(new Matrix4d());
        try {
            for (BlockEntity be : extras) {
                if (be.isRemoved() || !mayBeVisible(be, plotToWorld)) continue;
                renderer.renderSingleBE(be, poseStack, partialTick,
                    rotationPoint.x(), rotationPoint.y(), rotationPoint.z());
            }
        } finally {
            extension.sable$setCameraPosition(null);
        }
    }

    /**
     * Отсечение BE, рисуемых сверх Sable (их могут быть сотни у корабля в портале): по рамке
     * рендерера в текущей позе отрисовки и фрустуму текущего прохода. Глобальные BE (верёвки,
     * рамки которых бывают и мировыми, и бесконечными) не отсекаются.
     */
    private static boolean mayBeVisible(BlockEntity be, Matrix4d plotToWorld) {
        BlockEntityRenderer<BlockEntity> renderer = Minecraft.getInstance().getBlockEntityRenderDispatcher().getRenderer(be);
        if (renderer == null || renderer.shouldRenderOffScreen(be)) return true;
        AABB box = renderer.getRenderBoundingBox(be);
        if (!Double.isFinite(box.minX + box.minY + box.minZ + box.maxX + box.maxY + box.maxZ)) return true;
        double minX = Double.POSITIVE_INFINITY, minY = minX, minZ = minX;
        double maxX = Double.NEGATIVE_INFINITY, maxY = maxX, maxZ = maxX;
        Vector3d c = new Vector3d();
        for (int i = 0; i < 8; i++) {
            plotToWorld.transformPosition((i & 1) == 0 ? box.minX : box.maxX, (i & 2) == 0 ? box.minY : box.maxY,
                (i & 4) == 0 ? box.minZ : box.maxZ, c);
            minX = Math.min(minX, c.x); minY = Math.min(minY, c.y); minZ = Math.min(minZ, c.z);
            maxX = Math.max(maxX, c.x); maxY = Math.max(maxY, c.y); maxZ = Math.max(maxZ, c.z);
        }
        return IplSubLevelRenderVisibility.inPassFrustum(new AABB(minX, minY, minZ, maxX, maxY, maxZ))
            || IplSubLevelRenderVisibility.inPassFrustum(box);
    }

    /**
     * HEAD {@code VanillaSubLevelBlockEntityRenderer.renderSingleBE}: вызов из ванильного общего
     * цикла (вне диспетчера) пропускаем, если эту BE мы уже нарисовали в этом проходе, если она
     * принадлежит другому измерению (под Sodium общий набор содержит BE всех измерений) или
     * скрытому «преемнику» перехода.
     */
    public static boolean shouldSkipGlobalLoopCall(BlockEntity be) {
        if (!routeSeen || dispatcherDepth > 0 || be == null) return false;
        Set<BlockEntity> drawn = DRAWN_GLOBALS.peekLast();
        if (drawn != null && drawn.contains(be)) return true;
        Level beLevel = be.getLevel();
        if (beLevel != null && beLevel != Minecraft.getInstance().level) return true;
        if (IplParentDimSync.hasGhosts()) {
            ClientSubLevel sub = Sable.HELPER.getContainingClient(be);
            return sub != null && IplParentDimSync.isSuppressedSuccessor(sub);
        }
        return false;
    }
}
