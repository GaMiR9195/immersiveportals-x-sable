# Хуки взаимодействия игрока с блоками и освещения Flywheel

> 100 nodes · cohesion 0.03

## Key Concepts

- **org.spongepowered.asm.mixin.injection.Redirect** (90 connections)
- **net.minecraft.client.player.LocalPlayer** (35 connections)
- **MixinMultiPlayerGameMode.java** (34 connections) — `src/main/java/qouteall/imm_ptl/core/mixin/client/interaction/MixinMultiPlayerGameMode.java`
- **MixinServerPlayerGameMode.java** (25 connections) — `src/main/java/qouteall/imm_ptl/core/mixin/common/interaction/MixinServerPlayerGameMode.java`
- **MixinLevelRenderer_Optional.java** (23 connections) — `src/main/java/qouteall/imm_ptl/core/mixin/client/render/MixinLevelRenderer_Optional.java`
- **.isRendering()** (23 connections) — `src/main/java/qouteall/imm_ptl/core/render/context_management/WorldRenderInfo.java`
- **net.minecraft.world.item.context.UseOnContext** (17 connections)
- **MixinServerPlayerGameMode** (14 connections) — `src/main/java/qouteall/imm_ptl/core/mixin/common/interaction/MixinServerPlayerGameMode.java`
- **FlywheelLightStorageMixin.java** (13 connections) — `src/main/java/ipl/sable/mixin/client/FlywheelLightStorageMixin.java`
- **StaffClientHandlerMixin** (13 connections) — `src/main/java/ipl/sable/mixin/client/StaffClientHandlerMixin.java`
- **net.minecraft.world.InteractionHand** (12 connections)
- **MixinItemStack.java** (12 connections) — `src/main/java/qouteall/imm_ptl/core/mixin/common/portal_generation/MixinItemStack.java`
- **net.minecraft.world.InteractionResult** (11 connections)
- **MixinBiomeAmbientSoundPlayer.java** (11 connections) — `src/main/java/qouteall/imm_ptl/core/mixin/client/multiworld_awareness/MixinBiomeAmbientSoundPlayer.java`
- **MixinLevelRenderer_Optional** (10 connections) — `src/main/java/qouteall/imm_ptl/core/mixin/client/render/MixinLevelRenderer_Optional.java`
- **MixinFogRenderer_A_CVB.java** (10 connections) — `src/main/java/qouteall/imm_ptl/peripheral/mixin/client/alternate_dimension/MixinFogRenderer_A_CVB.java`
- **dev.ryanhcode.sable.ActiveSableCompanion** (8 connections)
- **.ipl$applyGrabDistance()** (8 connections) — `src/main/java/ipl/sable/mixin/client/StaffClientHandlerMixin.java`
- **.ipl$captureLockPath()** (8 connections) — `src/main/java/ipl/sable/mixin/client/StaffClientHandlerMixin.java`
- **.ipl$capturePortalPath()** (8 connections) — `src/main/java/ipl/sable/mixin/client/StaffClientHandlerMixin.java`
- **MixinFogRenderer.java** (8 connections) — `src/main/java/qouteall/imm_ptl/core/mixin/client/multiworld_awareness/MixinFogRenderer.java`
- **.ip_getActualWorld()** (8 connections) — `src/main/java/qouteall/imm_ptl/core/mixin/common/interaction/MixinServerPlayerGameMode.java`
- **.getTopRenderInfo()** (8 connections) — `src/main/java/qouteall/imm_ptl/core/render/context_management/WorldRenderInfo.java`
- **.onClientLeftClick()** (8 connections) — `src/main/java/qouteall/imm_ptl/peripheral/wand/PortalWandItemClient.java`
- **.onSetDelayedDestroyPos()** (7 connections) — `src/main/java/qouteall/imm_ptl/core/mixin/common/interaction/MixinServerPlayerGameMode.java`
- *... and 75 more nodes in this community*

## Relationships

- [Инъекции миксинов рендера, сборки и совместимости](Инъекции_миксинов_рендера,_сборки_и_совместимости.md) (65 shared connections)
- [Клиентские хуки Minecraft, сети и частиц](Клиентские_хуки_Minecraft,_сети_и_частиц.md) (33 shared connections)
- [Клиентский рендер порталов и телепортация IP](Клиентский_рендер_порталов_и_телепортация_IP.md) (29 shared connections)
- [Матрицы камеры и обёртки рендера (GameRenderer, Staff)](Матрицы_камеры_и_обёртки_рендера_GameRenderer,_Staff.md) (23 shared connections)
- [Предметы-инструменты IP и периферия (PortalWandItem)](Предметы-инструменты_IP_и_периферия_PortalWandItem.md) (17 shared connections)
- [Перенаправление сетевых пакетов по измерениям (PacketRedirection)](Перенаправление_сетевых_пакетов_по_измерениям_PacketRedirection.md) (16 shared connections)
- [Переключение миров при рендере и буферы (MixinLevelRenderer)](Переключение_миров_при_рендере_и_буферы_MixinLevelRenderer.md) (16 shared connections)
- [Базовые утилиты и ядро Immersive Portals (Helper, McHelper)](Базовые_утилиты_и_ядро_Immersive_Portals_Helper,_McHelper.md) (11 shared connections)
- [Миксины контейнеров, инвентарей и отправки чанков](Миксины_контейнеров,_инвентарей_и_отправки_чанков.md) (10 shared connections)
- [Состояние портала и динамическая телепортация](Состояние_портала_и_динамическая_телепортация.md) (9 shared connections)
- [Порталы мирового зацикливания (WorldWrappingPortal)](Порталы_мирового_зацикливания_WorldWrappingPortal.md) (9 shared connections)
- [Проходы отрисовки проекций и трекинг кораблей (LevelRendererProjection)](Проходы_отрисовки_проекций_и_трекинг_кораблей_LevelRendererProjection.md) (9 shared connections)

## Source Files

- `src/main/java/ipl/sable/mixin/client/FlywheelLightStorageMixin.java`
- `src/main/java/ipl/sable/mixin/client/StaffClientHandlerMixin.java`
- `src/main/java/qouteall/imm_ptl/core/compat/mixin/sodium/MixinSodiumWorldRenderer.java`
- `src/main/java/qouteall/imm_ptl/core/mixin/client/interaction/MixinMultiPlayerGameMode.java`
- `src/main/java/qouteall/imm_ptl/core/mixin/client/multiworld_awareness/MixinBiomeAmbientSoundPlayer.java`
- `src/main/java/qouteall/imm_ptl/core/mixin/client/multiworld_awareness/MixinFogRenderer.java`
- `src/main/java/qouteall/imm_ptl/core/mixin/client/render/MixinCamera.java`
- `src/main/java/qouteall/imm_ptl/core/mixin/client/render/MixinLevelRenderer.java`
- `src/main/java/qouteall/imm_ptl/core/mixin/client/render/MixinLevelRenderer_Optional.java`
- `src/main/java/qouteall/imm_ptl/core/mixin/common/collision/MixinProjectile.java`
- `src/main/java/qouteall/imm_ptl/core/mixin/common/debug/MixinHashMapPalette.java`
- `src/main/java/qouteall/imm_ptl/core/mixin/common/debug/MixinLinearPalette.java`
- `src/main/java/qouteall/imm_ptl/core/mixin/common/interaction/MixinServerPlayerGameMode.java`
- `src/main/java/qouteall/imm_ptl/core/mixin/common/portal_generation/MixinItemStack.java`
- `src/main/java/qouteall/imm_ptl/core/portal/custom_portal_gen/CustomPortalGenManager.java`
- `src/main/java/qouteall/imm_ptl/core/render/CrossPortalEntityRenderer.java`
- `src/main/java/qouteall/imm_ptl/core/render/context_management/WorldRenderInfo.java`
- `src/main/java/qouteall/imm_ptl/core/render/renderer/PortalRenderer.java`
- `src/main/java/qouteall/imm_ptl/core/render/renderer/RendererUsingStencil.java`
- `src/main/java/qouteall/imm_ptl/peripheral/PortalHelperItem.java`

## Audit Trail

- EXTRACTED: 537 (99%)
- INFERRED: 4 (1%)
- AMBIGUOUS: 0 (0%)

---

*Part of the graphify knowledge wiki. See [index](index.md) to navigate.*