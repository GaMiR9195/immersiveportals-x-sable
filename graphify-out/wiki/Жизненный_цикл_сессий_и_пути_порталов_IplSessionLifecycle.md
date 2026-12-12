# Жизненный цикл сессий и пути порталов (IplSessionLifecycle)

> 51 nodes · cohesion 0.11

## Key Concepts

- **Settlement** (32 connections) — `src/main/java/ipl/sable/transit/IplSessionLifecycle.java`
- **IplTransitPath** (31 connections) — `src/main/java/ipl/sable/transit/IplTransitPath.java`
- **.node()** (15 connections) — `src/main/java/ipl/sable/transit/IplSessionLifecycle.java`
- **.liveNodes()** (14 connections) — `src/main/java/ipl/sable/transit/IplPieceTracker.java`
- **.aperture()** (13 connections) — `src/main/java/ipl/sable/transit/IplSessionLifecycle.java`
- **.chooseFrame()** (12 connections) — `src/main/java/ipl/sable/transit/IplSessionLifecycle.java`
- **.from()** (12 connections) — `src/main/java/ipl/sable/transit/IplTransitPath.java`
- **.run()** (11 connections) — `src/main/java/ipl/sable/transit/IplSessionLifecycle.java`
- **.of()** (10 connections) — `src/main/java/ipl/sable/transit/IplSessionLifecycle.java`
- **.collect()** (9 connections) — `src/main/java/ipl/sable/transit/IplSessionLifecycle.java`
- **.repairDirections()** (9 connections) — `src/main/java/ipl/sable/transit/IplSessionLifecycle.java`
- **.settle()** (8 connections) — `src/main/java/ipl/sable/transit/IplSessionLifecycle.java`
- **.captureOwned()** (8 connections) — `src/main/java/ipl/sable/transit/IplSessionLifecycle.java`
- **.occupied()** (8 connections) — `src/main/java/ipl/sable/transit/IplSessionLifecycle.java`
- **.StraddleMapping()** (8 connections) — `src/main/java/ipl/sable/transit/IplStraddlePoseMap.java`
- **.holds()** (7 connections) — `src/main/java/ipl/sable/transit/IplSessionLifecycle.java`
- **.intersects()** (7 connections) — `src/main/java/ipl/sable/transit/IplSessionLifecycle.java`
- **.retireUnused()** (7 connections) — `src/main/java/ipl/sable/transit/IplSessionLifecycle.java`
- **.Settlement()** (7 connections) — `src/main/java/ipl/sable/transit/IplSessionLifecycle.java`
- **.subtreeMaterial()** (7 connections) — `src/main/java/ipl/sable/transit/IplSessionLifecycle.java`
- **.throughRoot()** (7 connections) — `src/main/java/ipl/sable/transit/IplSessionLifecycle.java`
- **.identity()** (7 connections) — `src/main/java/ipl/sable/transit/IplStraddlePoseMap.java`
- **.over()** (7 connections) — `src/main/java/ipl/sable/transit/IplTransitSettlement.java`
- **.behind()** (6 connections) — `src/main/java/ipl/sable/transit/IplSessionLifecycle.java`
- **.contraptionHolds()** (6 connections) — `src/main/java/ipl/sable/transit/IplSessionLifecycle.java`
- *... and 26 more nodes in this community*

## Relationships

- [Трекер истории кусков и протяжка проёмов (IplPieceTracker)](Трекер_истории_кусков_и_протяжка_проёмов_IplPieceTracker.md) (18 shared connections)
- [Снимки материала и угловые шаги оседания сессий (IplTransitSettlement)](Снимки_материала_и_угловые_шаги_оседания_сессий_IplTransitSettlement.md) (16 shared connections)
- [Сессии проекций в Атласе и выбор флипа (IplAtlasStraddleSession)](Сессии_проекций_в_Атласе_и_выбор_флипа_IplAtlasStraddleSession.md) (14 shared connections)
- [Отображение поз проекций корабля (IplStraddlePoseMap)](Отображение_поз_проекций_корабля_IplStraddlePoseMap.md) (12 shared connections)
- [Вспомогательные структуры и диагностика IPSable](Вспомогательные_структуры_и_диагностика_IPSable.md) (6 shared connections)
- [Дерево проекций корабля и запросы по кускам (IplProjectionTree)](Дерево_проекций_корабля_и_запросы_по_кускам_IplProjectionTree.md) (6 shared connections)
- [Порталы мирового зацикливания (WorldWrappingPortal)](Порталы_мирового_зацикливания_WorldWrappingPortal.md) (4 shared connections)
- [Сущность портала, зеркала и флип корабля (Portal, IplShipFlip)](Сущность_портала,_зеркала_и_флип_корабля_Portal,_IplShipFlip.md) (4 shared connections)
- [Повоксельная карта кусков и материал контрапций (IplPieceMap)](Повоксельная_карта_кусков_и_материал_контрапций_IplPieceMap.md) (3 shared connections)
- [Геометрия апертур и разбиение формы контрапции (IplContraptionShape)](Геометрия_апертур_и_разбиение_формы_контрапции_IplContraptionShape.md) (3 shared connections)
- [Маршрутизация коллизий точек верёвок через проёмы (IplRopeRouting)](Маршрутизация_коллизий_точек_верёвок_через_проёмы_IplRopeRouting.md) (2 shared connections)
- [Сетевая рассылка сессий и дельт меток кусков (IplStraddleSessionSync)](Сетевая_рассылка_сессий_и_дельт_меток_кусков_IplStraddleSessionSync.md) (1 shared connections)

## Source Files

- `src/main/java/ipl/sable/transit/IplMaterialSnapshot.java`
- `src/main/java/ipl/sable/transit/IplPieceTracker.java`
- `src/main/java/ipl/sable/transit/IplSessionLifecycle.java`
- `src/main/java/ipl/sable/transit/IplStraddlePoseMap.java`
- `src/main/java/ipl/sable/transit/IplTransitPath.java`
- `src/main/java/ipl/sable/transit/IplTransitSettlement.java`

## Audit Trail

- EXTRACTED: 184 (78%)
- INFERRED: 53 (22%)
- AMBIGUOUS: 0 (0%)

---

*Part of the graphify knowledge wiki. See [index](index.md) to navigate.*