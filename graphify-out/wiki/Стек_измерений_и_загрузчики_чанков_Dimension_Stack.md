# Стек измерений и загрузчики чанков (Dimension Stack)

> 90 nodes · cohesion 0.05

## Key Concepts

- **net.minecraft.server.MinecraftServer** (146 connections)
- **ChunkLoader** (35 connections) — `src/main/java/qouteall/imm_ptl/core/chunk_loading/ChunkLoader.java`
- **DimStackInfo** (28 connections) — `src/main/java/qouteall/imm_ptl/peripheral/dim_stack/DimStackInfo.java`
- **.startGeneratingPortal()** (26 connections) — `src/main/java/qouteall/imm_ptl/core/portal/nether_portal/NetherPortalGeneration.java`
- **DimStackManagement** (26 connections) — `src/main/java/qouteall/imm_ptl/peripheral/dim_stack/DimStackManagement.java`
- **.err()** (25 connections) — `src/main/java/qouteall/q_misc_util/Helper.java`
- **.of()** (21 connections) — `src/main/java/qouteall/imm_ptl/core/mc_utils/ServerTaskList.java`
- **IPPerServerInfo** (20 connections) — `src/main/java/qouteall/imm_ptl/core/IPPerServerInfo.java`
- **.addTask()** (18 connections) — `src/main/java/qouteall/q_misc_util/my_util/MyTaskList.java`
- **ChunkLoader.java** (14 connections) — `src/main/java/qouteall/imm_ptl/core/chunk_loading/ChunkLoader.java`
- **.apply()** (14 connections) — `src/main/java/qouteall/imm_ptl/peripheral/dim_stack/DimStackInfo.java`
- **.of()** (12 connections) — `src/main/java/qouteall/imm_ptl/core/IPPerServerInfo.java`
- **.createConnectionBetween()** (12 connections) — `src/main/java/qouteall/imm_ptl/peripheral/dim_stack/DimStackInfo.java`
- **.loadChunksAndDo()** (10 connections) — `src/main/java/qouteall/imm_ptl/core/chunk_loading/ChunkLoader.java`
- **.getServerWorld()** (10 connections) — `src/main/java/qouteall/imm_ptl/core/McHelper.java`
- **.onProcessMovePacket()** (10 connections) — `src/main/java/qouteall/imm_ptl/core/mixin/common/position_sync/MixinServerGamePacketListenerImpl.java`
- **.addGlobalAdditionalChunkLoader()** (9 connections) — `src/main/java/qouteall/imm_ptl/core/chunk_loading/ImmPtlChunkTracking.java`
- **.getLoadedChunkNum()** (8 connections) — `src/main/java/qouteall/imm_ptl/core/chunk_loading/ChunkLoader.java`
- **.performMultiThreadedFindingTaskOnServer()** (8 connections) — `src/main/java/qouteall/imm_ptl/core/McHelper.java`
- **.sendMessageToFirstLoggedPlayer()** (8 connections) — `src/main/java/qouteall/imm_ptl/core/McHelper.java`
- **.notifyChaser()** (8 connections) — `src/main/java/qouteall/imm_ptl/core/teleportation/ServerTeleportationManager.java`
- **.updateDimStack()** (8 connections) — `src/main/java/qouteall/imm_ptl/peripheral/dim_stack/DimStackManagement.java`
- **.createFastBlockAccess()** (7 connections) — `src/main/java/qouteall/imm_ptl/core/chunk_loading/ChunkLoader.java`
- **MixinMinecraftServer** (7 connections) — `src/main/java/qouteall/imm_ptl/core/mixin/common/MixinMinecraftServer.java`
- **.getDimension()** (7 connections) — `src/main/java/qouteall/imm_ptl/peripheral/dim_stack/DimStackEntry.java`
- *... and 65 more nodes in this community*

## Relationships

- [Управление измерениями и глобальные порталы IP](Управление_измерениями_и_глобальные_порталы_IP.md) (42 shared connections)
- [Серверный трекинг чанков через порталы и жезл порталов](Серверный_трекинг_чанков_через_порталы_и_жезл_порталов.md) (37 shared connections)
- [Базовые утилиты и ядро Immersive Portals (Helper, McHelper)](Базовые_утилиты_и_ядро_Immersive_Portals_Helper,_McHelper.md) (36 shared connections)
- [Серверная телепортация игроков и сущностей](Серверная_телепортация_игроков_и_сущностей.md) (22 shared connections)
- [Порталы мирового зацикливания (WorldWrappingPortal)](Порталы_мирового_зацикливания_WorldWrappingPortal.md) (20 shared connections)
- [Вспомогательные структуры и диагностика IPSable](Вспомогательные_структуры_и_диагностика_IPSable.md) (16 shared connections)
- [Инъекции миксинов рендера, сборки и совместимости](Инъекции_миксинов_рендера,_сборки_и_совместимости.md) (11 shared connections)
- [Перенаправление сетевых пакетов по измерениям (PacketRedirection)](Перенаправление_сетевых_пакетов_по_измерениям_PacketRedirection.md) (10 shared connections)
- [Планировщик отложенных задач (MyTaskList)](Планировщик_отложенных_задач_MyTaskList.md) (10 shared connections)
- [Клиентский рендер порталов и телепортация IP](Клиентский_рендер_порталов_и_телепортация_IP.md) (9 shared connections)
- [Цепочка захвата посоха при флипе корабля (IplGrabChain)](Цепочка_захвата_посоха_при_флипе_корабля_IplGrabChain.md) (9 shared connections)
- [Кватернионы и привязка порталов к кораблям (IplShipPortalAnchor)](Кватернионы_и_привязка_порталов_к_кораблям_IplShipPortalAnchor.md) (8 shared connections)

## Source Files

- `src/main/java/de/nick1st/imm_ptl/events/DimensionEvents.java`
- `src/main/java/de/nick1st/imm_ptl/events/ServerCleanupEvent.java`
- `src/main/java/qouteall/imm_ptl/core/IPModMain.java`
- `src/main/java/qouteall/imm_ptl/core/IPPerServerInfo.java`
- `src/main/java/qouteall/imm_ptl/core/McHelper.java`
- `src/main/java/qouteall/imm_ptl/core/api/PortalAPI.java`
- `src/main/java/qouteall/imm_ptl/core/chunk_loading/ChunkLoader.java`
- `src/main/java/qouteall/imm_ptl/core/chunk_loading/ImmPtlChunkTracking.java`
- `src/main/java/qouteall/imm_ptl/core/ducks/IEMinecraftServer.java`
- `src/main/java/qouteall/imm_ptl/core/mc_utils/ServerTaskList.java`
- `src/main/java/qouteall/imm_ptl/core/mixin/common/MixinMinecraftServer.java`
- `src/main/java/qouteall/imm_ptl/core/mixin/common/portal_generation/MixinItemEntity_P.java`
- `src/main/java/qouteall/imm_ptl/core/mixin/common/portal_generation/MixinMinecraftServer_P.java`
- `src/main/java/qouteall/imm_ptl/core/mixin/common/position_sync/MixinServerGamePacketListenerImpl.java`
- `src/main/java/qouteall/imm_ptl/core/platform_specific/O_O.java`
- `src/main/java/qouteall/imm_ptl/core/portal/custom_portal_gen/CustomPortalGenManager.java`
- `src/main/java/qouteall/imm_ptl/core/portal/nether_portal/NetherPortalGeneration.java`
- `src/main/java/qouteall/imm_ptl/core/teleportation/ServerTeleportationManager.java`
- `src/main/java/qouteall/imm_ptl/peripheral/dim_stack/DimStackEntry.java`
- `src/main/java/qouteall/imm_ptl/peripheral/dim_stack/DimStackGuiController.java`

## Audit Trail

- EXTRACTED: 532 (92%)
- INFERRED: 44 (8%)
- AMBIGUOUS: 0 (0%)

---

*Part of the graphify knowledge wiki. See [index](index.md) to navigate.*