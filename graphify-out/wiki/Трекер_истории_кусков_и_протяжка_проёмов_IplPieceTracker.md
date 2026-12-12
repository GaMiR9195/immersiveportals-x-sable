# Трекер истории кусков и протяжка проёмов (IplPieceTracker)

> 52 nodes · cohesion 0.13

## Key Concepts

- **dev.ryanhcode.sable.sublevel.ServerSubLevel** (125 connections)
- **IplPieceTracker** (57 connections) — `src/main/java/ipl/sable/transit/IplPieceTracker.java`
- **Body** (57 connections) — `src/main/java/ipl/sable/transit/IplPieceTracker.java`
- **.pushEdges()** (18 connections) — `src/main/java/ipl/sable/transit/IplPieceTracker.java`
- **.sweepAll()** (18 connections) — `src/main/java/ipl/sable/transit/IplPieceTracker.java`
- **.sample()** (16 connections) — `src/main/java/ipl/sable/transit/IplPieceTracker.java`
- **dev.ryanhcode.sable.sublevel.plot.LevelPlot** (14 connections)
- **.applyCrossings()** (13 connections) — `src/main/java/ipl/sable/transit/IplPieceTracker.java`
- **.planAperture()** (13 connections) — `src/main/java/ipl/sable/transit/IplPieceTracker.java`
- **Sweep** (13 connections) — `src/main/java/ipl/sable/transit/IplPieceTracker.java`
- **.update()** (13 connections) — `src/main/java/ipl/sable/transit/IplPieceTracker.java`
- **.afterFlip()** (12 connections) — `src/main/java/ipl/sable/transit/IplPieceTracker.java`
- **.asLong()** (12 connections) — `tests/pieces/fixtures/net/minecraft/core/SectionPos.java`
- **.sessionMapping()** (11 connections) — `src/main/java/ipl/sable/transit/IplAtlasStraddleSession.java`
- **.settleCounts()** (10 connections) — `src/main/java/ipl/sable/transit/IplPieceTracker.java`
- **AperturePlan** (9 connections) — `src/main/java/ipl/sable/transit/IplPieceTracker.java`
- **.hasSessions()** (9 connections) — `src/main/java/ipl/sable/transit/IplPieceTracker.java`
- **Watch** (9 connections) — `src/main/java/ipl/sable/transit/IplPieceTracker.java`
- **.applyContraptionCrossing()** (8 connections) — `src/main/java/ipl/sable/transit/IplPieceTracker.java`
- **.onBlockChanged()** (8 connections) — `src/main/java/ipl/sable/transit/IplPieceTracker.java`
- **.portalsNear()** (8 connections) — `src/main/java/ipl/sable/transit/IplPieceTracker.java`
- **.publish()** (8 connections) — `src/main/java/ipl/sable/transit/IplPieceTracker.java`
- **.queryBox()** (8 connections) — `src/main/java/ipl/sable/transit/IplPieceTracker.java`
- **.recount()** (8 connections) — `src/main/java/ipl/sable/transit/IplPieceTracker.java`
- **.samplePhysics()** (8 connections) — `src/main/java/ipl/sable/transit/IplPieceTracker.java`
- *... and 27 more nodes in this community*

## Relationships

- [Сессии проекций в Атласе и выбор флипа (IplAtlasStraddleSession)](Сессии_проекций_в_Атласе_и_выбор_флипа_IplAtlasStraddleSession.md) (47 shared connections)
- [Контроллер перехода, сцены Атласа и JNI-мост (IplTransitController)](Контроллер_перехода,_сцены_Атласа_и_JNI-мост_IplTransitController.md) (29 shared connections)
- [Вспомогательные структуры и диагностика IPSable](Вспомогательные_структуры_и_диагностика_IPSable.md) (25 shared connections)
- [Повоксельная карта кусков и материал контрапций (IplPieceMap)](Повоксельная_карта_кусков_и_материал_контрапций_IplPieceMap.md) (23 shared connections)
- [Жизненный цикл сессий и пути порталов (IplSessionLifecycle)](Жизненный_цикл_сессий_и_пути_порталов_IplSessionLifecycle.md) (18 shared connections)
- [Сущность портала, зеркала и флип корабля (Portal, IplShipFlip)](Сущность_портала,_зеркала_и_флип_корабля_Portal,_IplShipFlip.md) (16 shared connections)
- [Геометрия апертур и разбиение формы контрапции (IplContraptionShape)](Геометрия_апертур_и_разбиение_формы_контрапции_IplContraptionShape.md) (10 shared connections)
- [Маршрутизация коллизий точек верёвок через проёмы (IplRopeRouting)](Маршрутизация_коллизий_точек_верёвок_через_проёмы_IplRopeRouting.md) (8 shared connections)
- [Адаптация окклюзии чанков Sodium к порталам](Адаптация_окклюзии_чанков_Sodium_к_порталам.md) (8 shared connections)
- [Перетаскивание корабля посохом через портал (StaffDragSession)](Перетаскивание_корабля_посохом_через_портал_StaffDragSession.md) (6 shared connections)
- [Кватернионы и привязка порталов к кораблям (IplShipPortalAnchor)](Кватернионы_и_привязка_порталов_к_кораблям_IplShipPortalAnchor.md) (6 shared connections)
- [Инъекции миксинов рендера, сборки и совместимости](Инъекции_миксинов_рендера,_сборки_и_совместимости.md) (5 shared connections)

## Source Files

- `src/main/java/ipl/sable/transit/IplAtlasStraddleSession.java`
- `src/main/java/ipl/sable/transit/IplPieceTracker.java`
- `tests/pieces/fixtures/net/minecraft/core/SectionPos.java`

## Audit Trail

- EXTRACTED: 419 (95%)
- INFERRED: 20 (5%)
- AMBIGUOUS: 0 (0%)

---

*Part of the graphify knowledge wiki. See [index](index.md) to navigate.*