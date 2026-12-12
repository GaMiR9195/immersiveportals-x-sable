# Управление измерениями и глобальные порталы IP

> 181 nodes · cohesion 0.03

## Key Concepts

- **net.minecraft.world.level.Level** (583 connections)
- **net.minecraft.resources.ResourceKey** (301 connections)
- **PortalAPI** (34 connections) — `src/main/java/qouteall/imm_ptl/core/api/PortalAPI.java`
- **DimIntIdMap** (26 connections) — `src/main/java/qouteall/q_misc_util/dimension/DimIntIdMap.java`
- **.getWorld()** (25 connections) — `src/main/java/qouteall/imm_ptl/core/ClientWorldLoader.java`
- **.getGlobalPortals()** (25 connections) — `src/main/java/qouteall/imm_ptl/core/portal/global_portals/GlobalPortalStorage.java`
- **MixinServerGamePacketListenerImpl** (19 connections) — `src/main/java/qouteall/imm_ptl/core/mixin/common/position_sync/MixinServerGamePacketListenerImpl.java`
- **VerticalConnectingPortal** (19 connections) — `src/main/java/qouteall/imm_ptl/core/portal/global_portals/VerticalConnectingPortal.java`
- **DimensionIntId** (17 connections) — `src/main/java/qouteall/q_misc_util/dimension/DimensionIntId.java`
- **StaticFieldsSwappingManager** (16 connections) — `src/main/java/qouteall/imm_ptl/core/render/context_management/StaticFieldsSwappingManager.java`
- **.getWorldRenderer()** (13 connections) — `src/main/java/qouteall/imm_ptl/core/ClientWorldLoader.java`
- **.rayTrace()** (13 connections) — `src/main/java/qouteall/imm_ptl/core/IPMcHelper.java`
- **.connect()** (13 connections) — `src/main/java/qouteall/imm_ptl/core/portal/global_portals/VerticalConnectingPortal.java`
- **.createSecondaryClientWorld()** (12 connections) — `src/main/java/qouteall/imm_ptl/core/ClientWorldLoader.java`
- **.getOptionalWorld()** (12 connections) — `src/main/java/qouteall/imm_ptl/core/ClientWorldLoader.java`
- **.dimIdToKey()** (12 connections) — `src/main/java/qouteall/q_misc_util/Helper.java`
- **.getSodiumPortalContext()** (11 connections) — `src/main/java/qouteall/imm_ptl/core/render/MyGameRenderer.java`
- **.getNearbyPortalList()** (10 connections) — `src/main/java/qouteall/imm_ptl/core/IPMcHelper.java`
- **.receiveGlobalPortalSync()** (10 connections) — `src/main/java/qouteall/imm_ptl/core/portal/global_portals/GlobalPortalStorageClient.java`
- **ConnectorType** (10 connections) — `src/main/java/qouteall/imm_ptl/core/portal/global_portals/VerticalConnectingPortal.java`
- **.pushSwapping()** (10 connections) — `src/main/java/qouteall/imm_ptl/core/render/context_management/StaticFieldsSwappingManager.java`
- **DimensionStackCandidateCollectionEvent** (10 connections) — `src/main/java/qouteall/imm_ptl/peripheral/dim_stack/DimensionStackAPI.java`
- **.getServerMap()** (10 connections) — `src/main/java/qouteall/q_misc_util/dimension/DimensionIntId.java`
- **BodyPoint** (9 connections) — `src/main/java/ipl/sable/client/IplStaffBeamRoutes.java`
- **.serverDimKeyToInt()** (9 connections) — `src/main/java/qouteall/imm_ptl/core/api/PortalAPI.java`
- *... and 156 more nodes in this community*

## Relationships

- [Базовые утилиты и ядро Immersive Portals (Helper, McHelper)](Базовые_утилиты_и_ядро_Immersive_Portals_Helper,_McHelper.md) (86 shared connections)
- [Вспомогательные структуры и диагностика IPSable](Вспомогательные_структуры_и_диагностика_IPSable.md) (72 shared connections)
- [Серверная телепортация игроков и сущностей](Серверная_телепортация_игроков_и_сущностей.md) (70 shared connections)
- [Перенаправление сетевых пакетов по измерениям (PacketRedirection)](Перенаправление_сетевых_пакетов_по_измерениям_PacketRedirection.md) (49 shared connections)
- [Клиентский рендер порталов и телепортация IP](Клиентский_рендер_порталов_и_телепортация_IP.md) (48 shared connections)
- [Серверный трекинг чанков через порталы и жезл порталов](Серверный_трекинг_чанков_через_порталы_и_жезл_порталов.md) (45 shared connections)
- [Стек измерений и загрузчики чанков (Dimension Stack)](Стек_измерений_и_загрузчики_чанков_Dimension_Stack.md) (42 shared connections)
- [Сущность портала, зеркала и флип корабля (Portal, IplShipFlip)](Сущность_портала,_зеркала_и_флип_корабля_Portal,_IplShipFlip.md) (38 shared connections)
- [Загрузчик клиентских миров и звук через порталы (ClientWorldLoader)](Загрузчик_клиентских_миров_и_звук_через_порталы_ClientWorldLoader.md) (33 shared connections)
- [Клиентские хуки Minecraft, сети и частиц](Клиентские_хуки_Minecraft,_сети_и_частиц.md) (33 shared connections)
- [Мост Sable и правка блоков на проекции (SableBridge, BlockManipulation)](Мост_Sable_и_правка_блоков_на_проекции_SableBridge,_BlockManipulation.md) (31 shared connections)
- [Состояние портала и динамическая телепортация](Состояние_портала_и_динамическая_телепортация.md) (29 shared connections)

## Source Files

- `src/main/java/de/nick1st/imm_ptl/events/DimensionEvents.java`
- `src/main/java/ipl/sable/SableBridge.java`
- `src/main/java/ipl/sable/SableImpl.java`
- `src/main/java/ipl/sable/client/IplClientProjections.java`
- `src/main/java/ipl/sable/client/IplParentDimSync.java`
- `src/main/java/ipl/sable/client/IplStaffBeamRoutes.java`
- `src/main/java/ipl/sable/mixin/ServerCommonPacketListenerMixin.java`
- `src/main/java/ipl/sable/render/route/IplOpenings.java`
- `src/main/java/qouteall/imm_ptl/core/CHelper.java`
- `src/main/java/qouteall/imm_ptl/core/ClientWorldLoader.java`
- `src/main/java/qouteall/imm_ptl/core/IPMcHelper.java`
- `src/main/java/qouteall/imm_ptl/core/McHelper.java`
- `src/main/java/qouteall/imm_ptl/core/api/PortalAPI.java`
- `src/main/java/qouteall/imm_ptl/core/api/example/ExampleGuiPortalRendering.java`
- `src/main/java/qouteall/imm_ptl/core/block_manipulation/BlockManipulationServer.java`
- `src/main/java/qouteall/imm_ptl/core/chunk_loading/ImmPtlChunkTracking.java`
- `src/main/java/qouteall/imm_ptl/core/collision/CollisionHelper.java`
- `src/main/java/qouteall/imm_ptl/core/commands/ClientDebugCommand.java`
- `src/main/java/qouteall/imm_ptl/core/compat/iris_compatibility/IrisViewContexts.java`
- `src/main/java/qouteall/imm_ptl/core/ducks/IEPlayerMoveC2SPacket.java`

## Audit Trail

- EXTRACTED: 1498 (96%)
- INFERRED: 58 (4%)
- AMBIGUOUS: 0 (0%)

---

*Part of the graphify knowledge wiki. See [index](index.md) to navigate.*