# Контроллер перехода, сцены Атласа и JNI-мост (IplTransitController)

> 57 nodes · cohesion 0.06

## Key Concepts

- **IplRapierNatives** (32 connections) — `src/main/java/ipl/sable/natives/IplRapierNatives.java`
- **IplTransitController** (25 connections) — `src/main/java/ipl/sable/transit/IplTransitController.java`
- **IplScenes** (18 connections) — `src/main/java/ipl/sable/atlas/IplScenes.java`
- **.sceneHandle()** (16 connections) — `src/main/java/ipl/sable/atlas/IplScenes.java`
- **.plan()** (16 connections) — `src/main/java/ipl/sable/transit/IplTransitController.java`
- **.cross()** (15 connections) — `src/main/java/ipl/sable/transit/IplTransitController.java`
- **.onContainerTick()** (14 connections) — `src/main/java/ipl/sable/transit/IplTransitController.java`
- **.onPhysicsSample()** (10 connections) — `src/main/java/ipl/sable/transit/IplTransitController.java`
- **.abiLevel()** (9 connections) — `src/main/java/ipl/sable/natives/IplRapierNatives.java`
- **.follow()** (9 connections) — `src/main/java/ipl/sable/transit/IplTransitController.java`
- **.plotOwner()** (8 connections) — `src/main/java/ipl/sable/atlas/IplScenes.java`
- **.ropesOf()** (8 connections) — `src/main/java/ipl/sable/transit/IplTransitController.java`
- **.piecesSupported()** (7 connections) — `src/main/java/ipl/sable/natives/IplRapierNatives.java`
- **.flipReady()** (7 connections) — `src/main/java/ipl/sable/transit/IplTransitController.java`
- **Step** (7 connections) — `src/main/java/ipl/sable/transit/IplTransitController.java`
- **IplTransitOps** (7 connections) — `src/main/java/ipl/sable/transit/IplTransitOps.java`
- **Candidate** (6 connections) — `src/main/java/ipl/sable/transit/IplTransitController.java`
- **Crossing** (6 connections) — `src/main/java/ipl/sable/transit/IplTransitController.java`
- **.moveRopes()** (6 connections) — `src/main/java/ipl/sable/transit/IplTransitController.java`
- **.findSubLevel()** (5 connections) — `src/main/java/ipl/sable/atlas/IplScenes.java`
- **.pipelineOf()** (5 connections) — `src/main/java/ipl/sable/atlas/IplScenes.java`
- **.plotSub()** (5 connections) — `src/main/java/ipl/sable/atlas/IplScenes.java`
- **.pendingFlip()** (5 connections) — `src/main/java/ipl/sable/transit/IplPieceTracker.java`
- **.bodyIds()** (5 connections) — `src/main/java/ipl/sable/transit/IplTransitController.java`
- **.liveBodies()** (5 connections) — `src/main/java/ipl/sable/transit/IplTransitController.java`
- *... and 32 more nodes in this community*

## Relationships

- [Трекер истории кусков и протяжка проёмов (IplPieceTracker)](Трекер_истории_кусков_и_протяжка_проёмов_IplPieceTracker.md) (29 shared connections)
- [Вспомогательные структуры и диагностика IPSable](Вспомогательные_структуры_и_диагностика_IPSable.md) (22 shared connections)
- [Сессии проекций в Атласе и выбор флипа (IplAtlasStraddleSession)](Сессии_проекций_в_Атласе_и_выбор_флипа_IplAtlasStraddleSession.md) (19 shared connections)
- [Сущность портала, зеркала и флип корабля (Portal, IplShipFlip)](Сущность_портала,_зеркала_и_флип_корабля_Portal,_IplShipFlip.md) (10 shared connections)
- [Синхронный шаг физики Атласа и сплайс пересечений (IplFusedStep)](Синхронный_шаг_физики_Атласа_и_сплайс_пересечений_IplFusedStep.md) (8 shared connections)
- [Порталы мирового зацикливания (WorldWrappingPortal)](Порталы_мирового_зацикливания_WorldWrappingPortal.md) (7 shared connections)
- [Маршрутизация коллизий точек верёвок через проёмы (IplRopeRouting)](Маршрутизация_коллизий_точек_верёвок_через_проёмы_IplRopeRouting.md) (6 shared connections)
- [Стек измерений и загрузчики чанков (Dimension Stack)](Стек_измерений_и_загрузчики_чанков_Dimension_Stack.md) (5 shared connections)
- [Миксины пайплайна Rapier3D и перехват констрейнтов](Миксины_пайплайна_Rapier3D_и_перехват_констрейнтов.md) (4 shared connections)
- [Отображение поз проекций корабля (IplStraddlePoseMap)](Отображение_поз_проекций_корабля_IplStraddlePoseMap.md) (3 shared connections)
- [Цепочка захвата посоха при флипе корабля (IplGrabChain)](Цепочка_захвата_посоха_при_флипе_корабля_IplGrabChain.md) (3 shared connections)
- [Граф связанных кораблей и якорей к миру (IplLinks)](Граф_связанных_кораблей_и_якорей_к_миру_IplLinks.md) (3 shared connections)

## Source Files

- `src/main/java/ipl/sable/atlas/IplScenes.java`
- `src/main/java/ipl/sable/natives/IplRapierNatives.java`
- `src/main/java/ipl/sable/transit/IplLinks.java`
- `src/main/java/ipl/sable/transit/IplPieceTracker.java`
- `src/main/java/ipl/sable/transit/IplRopeRouting.java`
- `src/main/java/ipl/sable/transit/IplShipFlip.java`
- `src/main/java/ipl/sable/transit/IplTransitController.java`
- `src/main/java/ipl/sable/transit/IplTransitOps.java`

## Audit Trail

- EXTRACTED: 230 (99%)
- INFERRED: 2 (1%)
- AMBIGUOUS: 0 (0%)

---

*Part of the graphify knowledge wiki. See [index](index.md) to navigate.*