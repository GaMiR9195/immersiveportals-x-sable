# Сессии проекций в Атласе и выбор флипа (IplAtlasStraddleSession)

> 54 nodes · cohesion 0.08

## Key Concepts

- **IplAtlasStraddleSession** (35 connections) — `src/main/java/ipl/sable/transit/IplAtlasStraddleSession.java`
- **StraddleKey** (30 connections) — `src/main/java/ipl/sable/transit/StraddleKey.java`
- **FlipChoice** (22 connections) — `src/main/java/ipl/sable/transit/IplPieceTracker.java`
- **.open()** (17 connections) — `src/main/java/ipl/sable/transit/IplAtlasStraddleSession.java`
- **.flipBody()** (14 connections) — `src/main/java/ipl/sable/transit/IplTransitController.java`
- **.clear()** (13 connections) — `src/main/java/ipl/sable/transit/IplAtlasStraddleSession.java`
- **.openSession()** (13 connections) — `src/main/java/ipl/sable/transit/IplPieceTracker.java`
- **.onSessionStart()** (13 connections) — `src/main/java/ipl/sable/transit/IplStraddleSessionSync.java`
- **.refreshShip()** (12 connections) — `src/main/java/ipl/sable/transit/IplAtlasStraddleSession.java`
- **.apply()** (12 connections) — `src/main/java/ipl/sable/transit/IplRopeRouting.java`
- **.sessionPortal()** (11 connections) — `src/main/java/ipl/sable/transit/IplAtlasStraddleSession.java`
- **.reconcile()** (10 connections) — `src/main/java/ipl/sable/transit/IplPieceTracker.java`
- **.beginServerTick()** (10 connections) — `src/main/java/ipl/sable/transit/IplTransitController.java`
- **.endSubtree()** (9 connections) — `src/main/java/ipl/sable/transit/IplPieceTracker.java`
- **.onSessionEnd()** (9 connections) — `src/main/java/ipl/sable/transit/IplStraddleSessionSync.java`
- **.path()** (9 connections) — `src/main/java/ipl/sable/transit/StraddleKey.java`
- **Session** (8 connections) — `src/main/java/ipl/sable/transit/IplAtlasStraddleSession.java`
- **.sessionDest()** (8 connections) — `src/main/java/ipl/sable/transit/IplAtlasStraddleSession.java`
- **.supports()** (7 connections) — `src/main/java/ipl/sable/transit/IplAtlasStraddleSession.java`
- **.inSubtree()** (7 connections) — `src/main/java/ipl/sable/transit/IplPieceTracker.java`
- **.promotionsThrough()** (6 connections) — `src/main/java/ipl/sable/transit/IplAtlasStraddleSession.java`
- **.Session()** (6 connections) — `src/main/java/ipl/sable/transit/IplAtlasStraddleSession.java`
- **.sessionKeysFor()** (6 connections) — `src/main/java/ipl/sable/transit/IplAtlasStraddleSession.java`
- **.sessionNode()** (6 connections) — `src/main/java/ipl/sable/transit/IplAtlasStraddleSession.java`
- **.sameAs()** (6 connections) — `src/main/java/ipl/sable/transit/IplStraddlePoseMap.java`
- *... and 29 more nodes in this community*

## Relationships

- [Трекер истории кусков и протяжка проёмов (IplPieceTracker)](Трекер_истории_кусков_и_протяжка_проёмов_IplPieceTracker.md) (47 shared connections)
- [Контроллер перехода, сцены Атласа и JNI-мост (IplTransitController)](Контроллер_перехода,_сцены_Атласа_и_JNI-мост_IplTransitController.md) (19 shared connections)
- [Жизненный цикл сессий и пути порталов (IplSessionLifecycle)](Жизненный_цикл_сессий_и_пути_порталов_IplSessionLifecycle.md) (14 shared connections)
- [Сущность портала, зеркала и флип корабля (Portal, IplShipFlip)](Сущность_портала,_зеркала_и_флип_корабля_Portal,_IplShipFlip.md) (13 shared connections)
- [Отображение поз проекций корабля (IplStraddlePoseMap)](Отображение_поз_проекций_корабля_IplStraddlePoseMap.md) (9 shared connections)
- [Порталы мирового зацикливания (WorldWrappingPortal)](Порталы_мирового_зацикливания_WorldWrappingPortal.md) (7 shared connections)
- [Вспомогательные структуры и диагностика IPSable](Вспомогательные_структуры_и_диагностика_IPSable.md) (6 shared connections)
- [Стек измерений и загрузчики чанков (Dimension Stack)](Стек_измерений_и_загрузчики_чанков_Dimension_Stack.md) (6 shared connections)
- [Сетевая рассылка сессий и дельт меток кусков (IplStraddleSessionSync)](Сетевая_рассылка_сессий_и_дельт_меток_кусков_IplStraddleSessionSync.md) (6 shared connections)
- [Проходы отрисовки проекций и трекинг кораблей (LevelRendererProjection)](Проходы_отрисовки_проекций_и_трекинг_кораблей_LevelRendererProjection.md) (5 shared connections)
- [Маршрутизация коллизий точек верёвок через проёмы (IplRopeRouting)](Маршрутизация_коллизий_точек_верёвок_через_проёмы_IplRopeRouting.md) (4 shared connections)
- [Синхронный шаг физики Атласа и сплайс пересечений (IplFusedStep)](Синхронный_шаг_физики_Атласа_и_сплайс_пересечений_IplFusedStep.md) (3 shared connections)

## Source Files

- `src/main/java/ipl/sable/natives/IplRapierNatives.java`
- `src/main/java/ipl/sable/transit/IplAtlasStraddleSession.java`
- `src/main/java/ipl/sable/transit/IplPieceTracker.java`
- `src/main/java/ipl/sable/transit/IplRopeRouting.java`
- `src/main/java/ipl/sable/transit/IplShipPortalAnchor.java`
- `src/main/java/ipl/sable/transit/IplStraddlePoseMap.java`
- `src/main/java/ipl/sable/transit/IplStraddleSessionSync.java`
- `src/main/java/ipl/sable/transit/IplTransitController.java`
- `src/main/java/ipl/sable/transit/StraddleKey.java`

## Audit Trail

- EXTRACTED: 245 (89%)
- INFERRED: 29 (11%)
- AMBIGUOUS: 0 (0%)

---

*Part of the graphify knowledge wiki. See [index](index.md) to navigate.*