package ipl.sable;

import dev.ryanhcode.sable.api.sublevel.ServerSubLevelContainer;
import dev.ryanhcode.sable.sublevel.ServerSubLevel;
import org.joml.Vector3d;
import org.joml.Vector3dc;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.time.LocalTime;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;

/**
 * TEMPORARY motion trace (remove this class and every {@code IplMotionTrace} call).
 *
 * <p>Keeps the last ticks of every body that carries contraptions and, once such a body moves to
 * another level, writes that history and the following ticks to {@code logs/ipl-motion.log}.
 */
public final class IplMotionTrace {
    private static final Path FILE = Path.of(System.getProperty("user.dir"), "logs", "ipl-motion.log");
    private static final int BEFORE = 12;
    private static final int AFTER = 16;

    private record Track(ArrayDeque<String> history, Vector3d lastPosition, String[] lastDim, int[] after, int[] seen) {}

    private static final Map<UUID, Track> TRACKS = new HashMap<>();

    private IplMotionTrace() {}

    /** Container TAIL, before transit: this tick's solved pose and velocity. */
    public static void sample(ServerSubLevelContainer container) {
        int tick = container.getLevel().getServer().getTickCount();
        String dim = container.getLevel().dimension().location().getPath();
        for (ServerSubLevel body : container.getAllSubLevels()) {
            if (body.isRemoved() || body.getPlot().getContraptions().isEmpty()) continue;
            Track track = TRACKS.computeIfAbsent(body.getUniqueId(),
                id -> new Track(new ArrayDeque<>(), new Vector3d(Double.NaN), new String[] {dim}, new int[1], new int[1]));
            track.seen()[0] = tick;
            String line = describe("tick " + tick, body, container, track, dim);
            if (track.after()[0] > 0) {
                track.after()[0]--;
                write(line + overlaps(body));
            } else {
                track.history().addLast(line);
                while (track.history().size() > BEFORE) track.history().removeFirst();
            }
        }
        for (Iterator<Track> it = TRACKS.values().iterator(); it.hasNext(); ) {
            if (tick - it.next().seen()[0] > 200) it.remove();
        }
    }

    /** Right after the successor took over: flushes the history and follows the next ticks. */
    public static void onMoved(ServerSubLevel successor, ServerSubLevelContainer destination, Vector3dc sourceLinear,
                               Vector3dc sourceAngular) {
        Track track = TRACKS.get(successor.getUniqueId());
        StringBuilder out = new StringBuilder(String.format(Locale.ROOT,
            "%s ==== move %s -> %s | source lin=%s |%.3f| ang=%s |%.3f|%n", LocalTime.now(), successor.getUniqueId(),
            destination.getLevel().dimension().location().getPath(), vec(sourceLinear), sourceLinear.length(),
            vec(sourceAngular), sourceAngular.length()));
        if (track != null) {
            for (String line : track.history()) out.append(line).append(System.lineSeparator());
            track.history().clear();
            track.after()[0] = AFTER;
        }
        String dim = destination.getLevel().dimension().location().getPath();
        Track probe = track != null ? track : new Track(new ArrayDeque<>(), new Vector3d(Double.NaN), new String[] {dim}, new int[1], new int[1]);
        out.append(describe("after-move", successor, destination, probe, dim)).append(overlaps(successor));
        write(out.toString());
    }

    private static String describe(String label, ServerSubLevel body, ServerSubLevelContainer container, Track track, String dim) {
        var pipeline = container.physicsSystem().getPipeline();
        Vector3d lin = pipeline.getLinearVelocity(body, new Vector3d());
        Vector3d ang = pipeline.getAngularVelocity(body, new Vector3d());
        Vector3dc pos = body.logicalPose().position();
        String step;
        if (Double.isNaN(track.lastPosition().x) || !dim.equals(track.lastDim()[0])) {
            step = "dim";
        } else {
            step = String.format(Locale.ROOT, "%.3f", pos.distance(track.lastPosition()));
        }
        track.lastPosition().set(pos);
        track.lastDim()[0] = dim;
        Vector3dc com = body.getMassTracker().getCenterOfMass();
        return String.format(Locale.ROOT,
            "  %s %s pos=%s step=%s lin=|%.3f| ang=|%.3f| latest=|%.3f| mass=%.1f com=%s rp=%s inertiaXX=%.1f",
            label, dim, vec(pos), step, lin.length(), ang.length(), body.latestLinearVelocity.length(),
            body.getMassTracker().getMass(), com == null ? "-" : vec(com), vec(body.logicalPose().rotationPoint()),
            body.getMassTracker().getInertiaTensor().m00());
    }

    /** Hull and contraption block centres that sit inside solid terrain of the body's level. */
    private static String overlaps(ServerSubLevel body) {
        var level = body.getLevel();
        var pose = body.logicalPose();
        int hull = 0;
        int contraption = 0;
        StringBuilder where = new StringBuilder();
        for (var holder : body.getPlot().getLoadedChunks()) {
            var chunk = holder.getChunk();
            if (chunk == null) continue;
            var sections = chunk.getSections();
            for (int i = 0; i < sections.length; i++) {
                if (sections[i].hasOnlyAir()) continue;
                int baseY = chunk.getSectionYFromSectionIndex(i) << 4;
                for (int x = 0; x < 16; x++) for (int y = 0; y < 16; y++) for (int z = 0; z < 16; z++) {
                    if (sections[i].getBlockState(x, y, z).isAir()) continue;
                    var local = new net.minecraft.world.phys.Vec3(chunk.getPos().getMinBlockX() + x + 0.5,
                        baseY + y + 0.5, chunk.getPos().getMinBlockZ() + z + 0.5);
                    if (blockInTerrain(level, local, p -> pose.transformPosition(p), where)) hull++;
                }
            }
        }
        for (var kinematic : body.getPlot().getContraptions()) {
            if (!(kinematic instanceof com.simibubi.create.content.contraptions.AbstractContraptionEntity entity)
                || entity.getContraption() == null) continue;
            for (var pos : entity.getContraption().getBlocks().keySet()) {
                if (blockInTerrain(level, net.minecraft.world.phys.Vec3.atCenterOf(pos),
                    p -> pose.transformPosition(entity.toGlobalVector(p, 1.0f)), where)) contraption++;
            }
        }
        return String.format(Locale.ROOT, " | inTerrain hull=%d contraption=%d%s", hull, contraption, where);
    }

    /** The centre or any corner (inset 0.05) of a block lies in solid terrain. */
    private static boolean blockInTerrain(net.minecraft.server.level.ServerLevel level, net.minecraft.world.phys.Vec3 centre,
                                          java.util.function.UnaryOperator<net.minecraft.world.phys.Vec3> toWorld,
                                          StringBuilder where) {
        if (solidAt(level, toWorld.apply(centre), where)) return true;
        for (int corner = 0; corner < 8; corner++) {
            var point = centre.add((corner & 1) == 0 ? -0.45 : 0.45, (corner & 2) == 0 ? -0.45 : 0.45,
                (corner & 4) == 0 ? -0.45 : 0.45);
            if (solidAt(level, toWorld.apply(point), where)) return true;
        }
        return false;
    }

    private static boolean solidAt(net.minecraft.server.level.ServerLevel level, net.minecraft.world.phys.Vec3 world,
                                   StringBuilder where) {
        var pos = net.minecraft.core.BlockPos.containing(world);
        if (!level.isLoaded(pos)) return false;
        var state = level.getBlockState(pos);
        if (state.getCollisionShape(level, pos).isEmpty()) return false;
        if (where.length() < 160) where.append(' ').append(pos.toShortString()).append('=')
            .append(net.minecraft.core.registries.BuiltInRegistries.BLOCK.getKey(state.getBlock()).getPath());
        return true;
    }

    private static String vec(Vector3dc v) {
        return String.format(Locale.ROOT, "(%.2f %.2f %.2f)", v.x(), v.y(), v.z());
    }

    public static synchronized void write(String text) {
        try {
            Files.createDirectories(FILE.getParent());
            Files.writeString(FILE, text + System.lineSeparator(), StandardCharsets.UTF_8,
                StandardOpenOption.CREATE, StandardOpenOption.APPEND);
        } catch (IOException ignored) {
            // Diagnostic only.
        }
    }
}
