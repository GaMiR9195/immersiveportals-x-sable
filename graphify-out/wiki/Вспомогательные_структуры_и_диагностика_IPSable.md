# Вспомогательные структуры и диагностика IPSable

> 272 nodes · cohesion 0.03

## Key Concepts

- **Nullable** (578 connections) — `tests/gl/fixtures/org/jetbrains/annotations/Nullable.java`
- **Nullable** (218 connections) — `tests/pieces/fixtures/org/jetbrains/annotations/Nullable.java`
- **Nullable** (218 connections) — `tests/render/fixtures/org/jetbrains/annotations/Nullable.java`
- **list** (156 connections)
- **Portal** (145 connections) — `tests/pieces/fixtures/qouteall/imm_ptl/core/portal/Portal.java`
- **arraylist** (85 connections)
- **nullable** (75 connections)
- **map** (70 connections)
- **ClientPortalWandPortalDrag.java** (70 connections) — `src/main/java/qouteall/imm_ptl/peripheral/wand/ClientPortalWandPortalDrag.java`
- **IplParentDimSync.java** (63 connections) — `src/main/java/ipl/sable/client/IplParentDimSync.java`
- **IplPieceRender.java** (63 connections) — `src/main/java/ipl/sable/render/IplPieceRender.java`
- **uuid** (63 connections)
- **ClientPortalWandPortalCopy.java** (58 connections) — `src/main/java/qouteall/imm_ptl/peripheral/wand/ClientPortalWandPortalCopy.java`
- **IplContraptionRender.java** (57 connections) — `src/main/java/ipl/sable/render/IplContraptionRender.java`
- **IplPieceTracker.java** (54 connections) — `src/main/java/ipl/sable/transit/IplPieceTracker.java`
- **IplStraddleStaffPick.java** (53 connections) — `src/main/java/ipl/sable/client/IplStraddleStaffPick.java`
- **hashmap** (51 connections)
- **IplShipFlip.java** (49 connections) — `src/main/java/ipl/sable/transit/IplShipFlip.java`
- **java/ipl/sable/client/IplStraddleSessionStore.java** (48 connections) — `src/main/java/ipl/sable/client/IplStraddleSessionStore.java`
- **set** (46 connections)
- **IplGrabChain.java** (44 connections) — `src/main/java/ipl/sable/transit/IplGrabChain.java`
- **IplFlywheelFallback.java** (43 connections) — `src/main/java/ipl/sable/render/IplFlywheelFallback.java`
- **ClientPortalWandPortalCreation.java** (42 connections) — `src/main/java/qouteall/imm_ptl/peripheral/wand/ClientPortalWandPortalCreation.java`
- **IplShipPortalAnchor.java** (41 connections) — `src/main/java/ipl/sable/transit/IplShipPortalAnchor.java`
- **IplPortalModels.java** (40 connections) — `src/main/java/ipl/sable/render/route/IplPortalModels.java`
- *... and 247 more nodes in this community*

## Relationships

- [Базовые утилиты и ядро Immersive Portals (Helper, McHelper)](Базовые_утилиты_и_ядро_Immersive_Portals_Helper,_McHelper.md) (471 shared connections)
- [Клиентский рендер порталов и телепортация IP](Клиентский_рендер_порталов_и_телепортация_IP.md) (341 shared connections)
- [Инъекции миксинов рендера, сборки и совместимости](Инъекции_миксинов_рендера,_сборки_и_совместимости.md) (113 shared connections)
- [Состояние портала и динамическая телепортация](Состояние_портала_и_динамическая_телепортация.md) (80 shared connections)
- [Загрузчик клиентских миров и звук через порталы (ClientWorldLoader)](Загрузчик_клиентских_миров_и_звук_через_порталы_ClientWorldLoader.md) (73 shared connections)
- [Отображение поз проекций корабля (IplStraddlePoseMap)](Отображение_поз_проекций_корабля_IplStraddlePoseMap.md) (73 shared connections)
- [Управление измерениями и глобальные порталы IP](Управление_измерениями_и_глобальные_порталы_IP.md) (72 shared connections)
- [Предметы-инструменты IP и периферия (PortalWandItem)](Предметы-инструменты_IP_и_периферия_PortalWandItem.md) (70 shared connections)
- [Удалённые вызовы RPC и события жизненного цикла порталов](Удалённые_вызовы_RPC_и_события_жизненного_цикла_порталов.md) (60 shared connections)
- [Сущность портала, зеркала и флип корабля (Portal, IplShipFlip)](Сущность_портала,_зеркала_и_флип_корабля_Portal,_IplShipFlip.md) (56 shared connections)
- [Перенаправление сетевых пакетов по измерениям (PacketRedirection)](Перенаправление_сетевых_пакетов_по_измерениям_PacketRedirection.md) (48 shared connections)
- [Дерево проекций корабля и запросы по кускам (IplProjectionTree)](Дерево_проекций_корабля_и_запросы_по_кускам_IplProjectionTree.md) (44 shared connections)

## Source Files

- `src/main/java/de/nick1st/imm_ptl/events/ClientPortalTickEvent.java`
- `src/main/java/de/nick1st/imm_ptl/events/ServerPortalTickEvent.java`
- `src/main/java/ipl/sable/IplPerfDiagnostics.java`
- `src/main/java/ipl/sable/SableBridge.java`
- `src/main/java/ipl/sable/atlas/IplScenes.java`
- `src/main/java/ipl/sable/client/IplClientProjections.java`
- `src/main/java/ipl/sable/client/IplClientShipPortalAnchor.java`
- `src/main/java/ipl/sable/client/IplGrabChainClient.java`
- `src/main/java/ipl/sable/client/IplParentDimSync.java`
- `src/main/java/ipl/sable/client/IplPlotChunkRouting.java`
- `src/main/java/ipl/sable/client/IplProjectionLevelScope.java`
- `src/main/java/ipl/sable/client/IplRopeChartSync.java`
- `src/main/java/ipl/sable/client/IplRopePacketRouting.java`
- `src/main/java/ipl/sable/client/IplStaffBeamRoutes.java`
- `src/main/java/ipl/sable/client/IplStaffPortalBeamRenderer.java`
- `src/main/java/ipl/sable/client/IplStraddleRenderCache.java`
- `src/main/java/ipl/sable/client/IplStraddleRenderState.java`
- `src/main/java/ipl/sable/client/IplStraddleSessionStore.java`
- `src/main/java/ipl/sable/client/IplStraddleStaffPick.java`
- `src/main/java/ipl/sable/duck/IplClusterOutlineAnchor.java`

## Audit Trail

- EXTRACTED: 3915 (100%)
- INFERRED: 9 (0%)
- AMBIGUOUS: 0 (0%)

---

*Part of the graphify knowledge wiki. See [index](index.md) to navigate.*