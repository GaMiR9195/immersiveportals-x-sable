# Базовые утилиты и ядро Immersive Portals (Helper, McHelper)

> 307 nodes · cohesion 0.02

## Key Concepts

- **Helper** (208 connections) — `src/main/java/qouteall/q_misc_util/Helper.java`
- **McHelper.java** (151 connections) — `src/main/java/qouteall/imm_ptl/core/McHelper.java`
- **Helper.java** (131 connections) — `src/main/java/qouteall/q_misc_util/Helper.java`
- **PortalCommand.java** (126 connections) — `src/main/java/qouteall/imm_ptl/core/commands/PortalCommand.java`
- **net.minecraft.world.level.block.state.BlockState** (109 connections)
- **IPModMain.java** (94 connections) — `src/main/java/qouteall/imm_ptl/core/IPModMain.java`
- **ClientDebugCommand.java** (93 connections) — `src/main/java/qouteall/imm_ptl/core/commands/ClientDebugCommand.java`
- **java/qouteall/imm_ptl/core/portal/Portal.java** (92 connections) — `src/main/java/qouteall/imm_ptl/core/portal/Portal.java`
- **IPGlobal** (84 connections) — `src/main/java/qouteall/imm_ptl/core/IPGlobal.java`
- **org.jetbrains.annotations.NotNull** (83 connections)
- **GlobalPortalStorage.java** (81 connections) — `src/main/java/qouteall/imm_ptl/core/portal/global_portals/GlobalPortalStorage.java`
- **PortalDebugCommands.java** (79 connections) — `src/main/java/qouteall/imm_ptl/core/commands/PortalDebugCommands.java`
- **IPGlobal** (74 connections) — `tests/gl/fixtures/qouteall/imm_ptl/core/IPGlobal.java`
- **ipglobal** (73 connections)
- **validate** (69 connections)
- **ServerTeleportationManager.java** (64 connections) — `src/main/java/qouteall/imm_ptl/core/teleportation/ServerTeleportationManager.java`
- **O_O.java** (58 connections) — `src/main/java/qouteall/imm_ptl/core/platform_specific/O_O.java`
- **CollisionHelper.java** (56 connections) — `src/main/java/qouteall/imm_ptl/core/collision/CollisionHelper.java`
- **GlobalPortalStorage** (50 connections) — `src/main/java/qouteall/imm_ptl/core/portal/global_portals/GlobalPortalStorage.java`
- **IPModInfoChecking.java** (49 connections) — `src/main/java/qouteall/imm_ptl/core/compat/IPModInfoChecking.java`
- **IPModEntryClient.java** (49 connections) — `src/main/java/qouteall/imm_ptl/core/platform_specific/IPModEntryClient.java`
- **PortalManipulation.java** (49 connections) — `src/main/java/qouteall/imm_ptl/core/portal/PortalManipulation.java`
- **DimStackManagement.java** (49 connections) — `src/main/java/qouteall/imm_ptl/peripheral/dim_stack/DimStackManagement.java`
- **logutils** (48 connections)
- **MixinServerGamePacketListenerImpl.java** (48 connections) — `src/main/java/qouteall/imm_ptl/core/mixin/common/position_sync/MixinServerGamePacketListenerImpl.java`
- *... and 282 more nodes in this community*

## Relationships

- [Вспомогательные структуры и диагностика IPSable](Вспомогательные_структуры_и_диагностика_IPSable.md) (471 shared connections)
- [Клиентский рендер порталов и телепортация IP](Клиентский_рендер_порталов_и_телепортация_IP.md) (332 shared connections)
- [Предметы-инструменты IP и периферия (PortalWandItem)](Предметы-инструменты_IP_и_периферия_PortalWandItem.md) (135 shared connections)
- [Управление измерениями и глобальные порталы IP](Управление_измерениями_и_глобальные_порталы_IP.md) (86 shared connections)
- [Удалённые вызовы RPC и события жизненного цикла порталов](Удалённые_вызовы_RPC_и_события_жизненного_цикла_порталов.md) (85 shared connections)
- [Загрузчик клиентских миров и звук через порталы (ClientWorldLoader)](Загрузчик_клиентских_миров_и_звук_через_порталы_ClientWorldLoader.md) (73 shared connections)
- [Инъекции миксинов рендера, сборки и совместимости](Инъекции_миксинов_рендера,_сборки_и_совместимости.md) (66 shared connections)
- [Порталы мирового зацикливания (WorldWrappingPortal)](Порталы_мирового_зацикливания_WorldWrappingPortal.md) (66 shared connections)
- [Целочисленные коробки и поиск рамок Незер-портала (IntBox)](Целочисленные_коробки_и_поиск_рамок_Незер-портала_IntBox.md) (66 shared connections)
- [Состояние портала и динамическая телепортация](Состояние_портала_и_динамическая_телепортация.md) (64 shared connections)
- [Серверная телепортация игроков и сущностей](Серверная_телепортация_игроков_и_сущностей.md) (59 shared connections)
- [Перенаправление сетевых пакетов по измерениям (PacketRedirection)](Перенаправление_сетевых_пакетов_по_измерениям_PacketRedirection.md) (54 shared connections)

## Source Files

- `src/main/java/de/nick1st/imm_ptl/events/ServerCleanupEvent.java`
- `src/main/java/ipl/sable/client/IplClientCommand.java`
- `src/main/java/ipl/sable/transit/IplShipNetherPortal.java`
- `src/main/java/ipl/sable/transit/IplShipPortalCommand.java`
- `src/main/java/qouteall/imm_ptl/core/IPGlobal.java`
- `src/main/java/qouteall/imm_ptl/core/IPModMain.java`
- `src/main/java/qouteall/imm_ptl/core/McHelper.java`
- `src/main/java/qouteall/imm_ptl/core/block_manipulation/BlockManipulationClient.java`
- `src/main/java/qouteall/imm_ptl/core/chunk_loading/ChunkVisibility.java`
- `src/main/java/qouteall/imm_ptl/core/chunk_loading/ImmPtlChunkTickets.java`
- `src/main/java/qouteall/imm_ptl/core/chunk_loading/ServerPerformanceMonitor.java`
- `src/main/java/qouteall/imm_ptl/core/collision/CollisionHelper.java`
- `src/main/java/qouteall/imm_ptl/core/collision/PortalCollisionHandler.java`
- `src/main/java/qouteall/imm_ptl/core/commands/ClientDebugCommand.java`
- `src/main/java/qouteall/imm_ptl/core/commands/PortalAnimationCommand.java`
- `src/main/java/qouteall/imm_ptl/core/commands/PortalCommand.java`
- `src/main/java/qouteall/imm_ptl/core/commands/PortalDebugCommands.java`
- `src/main/java/qouteall/imm_ptl/core/compat/GravityChangerInterface.java`
- `src/main/java/qouteall/imm_ptl/core/compat/IPModInfoChecking.java`
- `src/main/java/qouteall/imm_ptl/core/debug/DebugUtil.java`

## Audit Trail

- EXTRACTED: 3871 (100%)
- INFERRED: 0 (0%)
- AMBIGUOUS: 0 (0%)

---

*Part of the graphify knowledge wiki. See [index](index.md) to navigate.*