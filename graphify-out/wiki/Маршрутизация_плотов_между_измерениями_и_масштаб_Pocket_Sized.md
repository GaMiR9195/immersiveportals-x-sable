# Маршрутизация плотов между измерениями и масштаб Pocket Sized

> 57 nodes · cohesion 0.06

## Key Concepts

- **org.spongepowered.asm.mixin.Shadow** (97 connections)
- **SubLevelContainerMixin.java** (31 connections) — `src/main/java/ipl/sable/mixin/SubLevelContainerMixin.java`
- **MixinServerLevel.java** (20 connections) — `src/main/java/qouteall/imm_ptl/core/mixin/common/MixinServerLevel.java`
- **StartTrackingPacketMixin.java** (18 connections) — `src/main/java/ipl/sable/mixin/StartTrackingPacketMixin.java`
- **MixinMinecraft_B** (13 connections) — `src/main/java/qouteall/imm_ptl/core/mixin/client/interaction/MixinMinecraft_B.java`
- **MixinServerLevel** (13 connections) — `src/main/java/qouteall/imm_ptl/core/mixin/common/MixinServerLevel.java`
- **MixinMinecraft_B.java** (12 connections) — `src/main/java/qouteall/imm_ptl/core/mixin/client/interaction/MixinMinecraft_B.java`
- **SubLevelContainerMixin** (11 connections) — `src/main/java/ipl/sable/mixin/SubLevelContainerMixin.java`
- **.ipl$projectedPlot()** (9 connections) — `src/main/java/ipl/sable/mixin/SubLevelContainerMixin.java`
- **PocketScaleStateMixin** (8 connections) — `src/main/java/ipl/sable/mixin/client/PocketScaleStateMixin.java`
- **StartTrackingPacketMixin** (8 connections) — `src/main/java/ipl/sable/mixin/StartTrackingPacketMixin.java`
- **foundry.veil.api.network.handler.PacketContext** (7 connections)
- **net.minecraft.world.level.entity.PersistentEntitySectionManager** (7 connections)
- **.ipl$dedupeStartTracking()** (7 connections) — `src/main/java/ipl/sable/mixin/StartTrackingPacketMixin.java`
- **SubLevelContainerAccessor** (7 connections) — `src/main/java/ipl/sable/mixin/SubLevelContainerAccessor.java`
- **.ipl$firstSlotFreeInAllGrids()** (7 connections) — `src/main/java/ipl/sable/mixin/SubLevelContainerMixin.java`
- **.ipl$snapOnlyOnScaleChange()** (6 connections) — `src/main/java/ipl/sable/mixin/client/PocketScaleStateMixin.java`
- **.ipl$deferGhostRemoval()** (6 connections) — `src/main/java/ipl/sable/mixin/client/StopTrackingPacketMixin.java`
- **.ipl$continueFromGhost()** (6 connections) — `src/main/java/ipl/sable/mixin/StartTrackingPacketMixin.java`
- **.getLevel()** (6 connections) — `src/main/java/ipl/sable/mixin/SubLevelContainerMixin.java`
- **.ipl$routeRemoveToOwningContainer()** (6 connections) — `src/main/java/ipl/sable/mixin/SubLevelContainerMixin.java`
- **dev.ryanhcode.sable.sublevel.storage.SubLevelRemovalReason** (5 connections)
- **StopTrackingPacketMixin** (5 connections) — `src/main/java/ipl/sable/mixin/client/StopTrackingPacketMixin.java`
- **.ipl$bridgePlotByChunkPos()** (5 connections) — `src/main/java/ipl/sable/mixin/SubLevelContainerMixin.java`
- **IEServerWorld** (5 connections) — `src/main/java/qouteall/imm_ptl/core/ducks/IEServerWorld.java`
- *... and 32 more nodes in this community*

## Relationships

- [Инъекции миксинов рендера, сборки и совместимости](Инъекции_миксинов_рендера,_сборки_и_совместимости.md) (42 shared connections)
- [Клиентские хуки Minecraft, сети и частиц](Клиентские_хуки_Minecraft,_сети_и_частиц.md) (22 shared connections)
- [Вспомогательные структуры и диагностика IPSable](Вспомогательные_структуры_и_диагностика_IPSable.md) (17 shared connections)
- [Проходы отрисовки проекций и трекинг кораблей (LevelRendererProjection)](Проходы_отрисовки_проекций_и_трекинг_кораблей_LevelRendererProjection.md) (10 shared connections)
- [Отображение поз проекций корабля (IplStraddlePoseMap)](Отображение_поз_проекций_корабля_IplStraddlePoseMap.md) (9 shared connections)
- [Матрицы камеры и обёртки рендера (GameRenderer, Staff)](Матрицы_камеры_и_обёртки_рендера_GameRenderer,_Staff.md) (8 shared connections)
- [Коллизии сущностей на границе портала (PortalCollisionHandler)](Коллизии_сущностей_на_границе_портала_PortalCollisionHandler.md) (8 shared connections)
- [Клиентский рендер порталов и телепортация IP](Клиентский_рендер_порталов_и_телепортация_IP.md) (8 shared connections)
- [Синхронизация клиентских миров и пакетов верёвок](Синхронизация_клиентских_миров_и_пакетов_верёвок.md) (7 shared connections)
- [Управление измерениями и глобальные порталы IP](Управление_измерениями_и_глобальные_порталы_IP.md) (6 shared connections)
- [Базовые утилиты и ядро Immersive Portals (Helper, McHelper)](Базовые_утилиты_и_ядро_Immersive_Portals_Helper,_McHelper.md) (5 shared connections)
- [Реестр и рендер контрапций Create на кораблях (IplContraptions)](Реестр_и_рендер_контрапций_Create_на_кораблях_IplContraptions.md) (5 shared connections)

## Source Files

- `src/main/java/ipl/sable/mixin/PlayerMixin.java`
- `src/main/java/ipl/sable/mixin/StartTrackingPacketMixin.java`
- `src/main/java/ipl/sable/mixin/SubLevelContainerAccessor.java`
- `src/main/java/ipl/sable/mixin/SubLevelContainerMixin.java`
- `src/main/java/ipl/sable/mixin/client/PocketScaleStateMixin.java`
- `src/main/java/ipl/sable/mixin/client/StopTrackingPacketMixin.java`
- `src/main/java/qouteall/imm_ptl/core/ducks/IEServerEntityManager.java`
- `src/main/java/qouteall/imm_ptl/core/ducks/IEServerWorld.java`
- `src/main/java/qouteall/imm_ptl/core/mixin/client/interaction/MixinMinecraft_B.java`
- `src/main/java/qouteall/imm_ptl/core/mixin/client/render/MixinGameRenderer.java`
- `src/main/java/qouteall/imm_ptl/core/mixin/common/MixinServerLevel.java`
- `src/main/java/qouteall/imm_ptl/core/mixin/common/entity_sync/MixinPersistentEntitySectionManager.java`

## Audit Trail

- EXTRACTED: 315 (99%)
- INFERRED: 4 (1%)
- AMBIGUOUS: 0 (0%)

---

*Part of the graphify knowledge wiki. See [index](index.md) to navigate.*