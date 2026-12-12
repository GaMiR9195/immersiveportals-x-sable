# Разрезание и маршрутизация 3D-моделей через проёмы (IplRouteSolver)

> 80 nodes · cohesion 0.07

## Key Concepts

- **IplRouteFrame** (36 connections) — `src/main/java/ipl/sable/render/route/IplRouteFrame.java`
- **org.joml.Matrix4d** (32 connections)
- **IplRouteRect** (32 connections) — `src/main/java/ipl/sable/render/route/IplRouteRect.java`
- **IplOpening** (29 connections) — `src/main/java/ipl/sable/render/route/IplOpening.java`
- **IplRouteSolver** (29 connections) — `src/main/java/ipl/sable/render/route/IplRouteSolver.java`
- **IplOpenings** (15 connections) — `src/main/java/ipl/sable/render/route/IplOpenings.java`
- **.placePiece()** (15 connections) — `src/main/java/ipl/sable/render/route/IplRouteSolver.java`
- **.of()** (12 connections) — `src/main/java/ipl/sable/render/route/IplOpenings.java`
- **.boundaries()** (12 connections) — `src/main/java/ipl/sable/render/route/IplRouteSolver.java`
- **.through()** (11 connections) — `src/main/java/ipl/sable/render/route/IplRouteFrame.java`
- **.frameOf()** (10 connections) — `src/main/java/ipl/sable/render/route/IplModelAnchor.java`
- **.anyNear()** (10 connections) — `src/main/java/ipl/sable/render/route/IplOpenings.java`
- **.resolve()** (10 connections) — `src/main/java/ipl/sable/render/route/IplRouteFrame.java`
- **.place()** (10 connections) — `src/main/java/ipl/sable/render/route/IplRouteSolver.java`
- **.run()** (10 connections) — `src/main/java/ipl/sable/render/route/IplRouteSolver.java`
- **.rectOf()** (9 connections) — `src/main/java/ipl/sable/render/route/IplRouteFrame.java`
- **.openingsNear()** (9 connections) — `src/main/java/ipl/sable/render/route/IplRouteSolver.java`
- **IplRouteOpening** (8 connections) — `src/main/java/ipl/sable/render/route/IplRouteOpening.java`
- **Boundary** (8 connections) — `src/main/java/ipl/sable/render/route/IplRouteSolver.java`
- **.follow()** (7 connections) — `src/main/java/ipl/sable/render/route/IplModelAnchor.java`
- **.zones()** (7 connections) — `src/main/java/ipl/sable/render/route/IplModelCandidates.java`
- **.of()** (7 connections) — `src/main/java/ipl/sable/render/route/IplOpening.java`
- **.byId()** (7 connections) — `src/main/java/ipl/sable/render/route/IplOpenings.java`
- **.root()** (7 connections) — `src/main/java/ipl/sable/render/route/IplOpenings.java`
- **.near()** (7 connections) — `src/main/java/ipl/sable/render/route/IplRouteRect.java`
- *... and 55 more nodes in this community*

## Relationships

- [Вспомогательные структуры и диагностика IPSable](Вспомогательные_структуры_и_диагностика_IPSable.md) (20 shared connections)
- [Якоря и меж-кадровая память маршрутов моделей (IplRouteMemory)](Якоря_и_меж-кадровая_память_маршрутов_моделей_IplRouteMemory.md) (17 shared connections)
- [Управление измерениями и глобальные порталы IP](Управление_измерениями_и_глобальные_порталы_IP.md) (15 shared connections)
- [Маршрутизация моделей блок-сущностей и перехват Flywheel](Маршрутизация_моделей_блок-сущностей_и_перехват_Flywheel.md) (14 shared connections)
- [Синхронизация карт верёвок и совместимость с Sodium](Синхронизация_карт_верёвок_и_совместимость_с_Sodium.md) (8 shared connections)
- [Запись и обрезка квадов моделей (IplModelRecorder, ClippedQuadConsumer)](Запись_и_обрезка_квадов_моделей_IplModelRecorder,_ClippedQuadConsumer.md) (7 shared connections)
- [Сущность портала, зеркала и флип корабля (Portal, IplShipFlip)](Сущность_портала,_зеркала_и_флип_корабля_Portal,_IplShipFlip.md) (7 shared connections)
- [Коллизии сущностей на границе портала (PortalCollisionHandler)](Коллизии_сущностей_на_границе_портала_PortalCollisionHandler.md) (5 shared connections)
- [Модуль IplFrameKey](Модуль_IplFrameKey.md) (4 shared connections)
- [Управление уравнениями плоскостей среза (IplClipPlanes)](Управление_уравнениями_плоскостей_среза_IplClipPlanes.md) (3 shared connections)
- [Кэш проходов проекций и проверка фрустума (IplStraddleRenderCache)](Кэш_проходов_проекций_и_проверка_фрустума_IplStraddleRenderCache.md) (3 shared connections)
- [Состояние портала и динамическая телепортация](Состояние_портала_и_динамическая_телепортация.md) (3 shared connections)

## Source Files

- `src/main/java/ipl/sable/render/IplSubLevelBlockEntityPass.java`
- `src/main/java/ipl/sable/render/route/IplFrameKey.java`
- `src/main/java/ipl/sable/render/route/IplModelAnchor.java`
- `src/main/java/ipl/sable/render/route/IplModelCandidates.java`
- `src/main/java/ipl/sable/render/route/IplOpening.java`
- `src/main/java/ipl/sable/render/route/IplOpenings.java`
- `src/main/java/ipl/sable/render/route/IplRouteCut.java`
- `src/main/java/ipl/sable/render/route/IplRouteFrame.java`
- `src/main/java/ipl/sable/render/route/IplRouteOpening.java`
- `src/main/java/ipl/sable/render/route/IplRouteRect.java`
- `src/main/java/ipl/sable/render/route/IplRouteSolver.java`

## Audit Trail

- EXTRACTED: 304 (90%)
- INFERRED: 32 (10%)
- AMBIGUOUS: 0 (0%)

---

*Part of the graphify knowledge wiki. See [index](index.md) to navigate.*