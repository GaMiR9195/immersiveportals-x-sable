# Якоря и меж-кадровая память маршрутов моделей (IplRouteMemory)

> 35 nodes · cohesion 0.10

## Key Concepts

- **IplModelAnchor** (25 connections) — `src/main/java/ipl/sable/render/route/IplModelAnchor.java`
- **IplModelRecorder** (14 connections) — `src/main/java/ipl/sable/render/route/IplModelRecorder.java`
- **IplRouteMemory** (13 connections) — `src/main/java/ipl/sable/render/route/IplRouteMemory.java`
- **.render()** (12 connections) — `src/main/java/ipl/sable/render/route/IplModelCapture.java`
- **.route()** (11 connections) — `src/main/java/ipl/sable/render/route/IplRoutedModel.java`
- **.solve()** (11 connections) — `src/main/java/ipl/sable/render/route/IplRouteSolver.java`
- **IplDirectModel** (8 connections) — `src/main/java/ipl/sable/render/route/IplDirectModel.java`
- **.emit()** (8 connections) — `src/main/java/ipl/sable/render/route/IplDirectModel.java`
- **ModelBounds** (8 connections) — `src/main/java/ipl/sable/render/route/IplModelAnchor.java`
- **.record()** (8 connections) — `src/main/java/ipl/sable/render/route/IplModelCapture.java`
- **.IplRouteSolver()** (8 connections) — `src/main/java/ipl/sable/render/route/IplRouteSolver.java`
- **IplProjectionLevelScope** (7 connections) — `src/main/java/ipl/sable/client/IplProjectionLevelScope.java`
- **.boundsIn()** (7 connections) — `src/main/java/ipl/sable/render/route/IplDirectModel.java`
- **.realPose()** (7 connections) — `src/main/java/ipl/sable/render/route/IplModelAnchor.java`
- **IplModelCapture** (7 connections) — `src/main/java/ipl/sable/render/route/IplModelCapture.java`
- **.transform()** (6 connections) — `src/main/java/ipl/sable/render/route/IplPortalModel.java`
- **.IplRoutedModel()** (6 connections) — `src/main/java/ipl/sable/render/route/IplRoutedModel.java`
- **.runInOwnerLevel()** (5 connections) — `src/main/java/ipl/sable/client/IplProjectionLevelScope.java`
- **.resumePose()** (5 connections) — `src/main/java/ipl/sable/client/IplStraddleRenderState.java`
- **.suspendPose()** (5 connections) — `src/main/java/ipl/sable/client/IplStraddleRenderState.java`
- **.drawsIn()** (5 connections) — `src/main/java/ipl/sable/render/route/IplDirectModel.java`
- **.runInLevel()** (4 connections) — `src/main/java/ipl/sable/client/IplProjectionLevelScope.java`
- **.runForcingVanilla()** (4 connections) — `src/main/java/ipl/sable/render/IplSubLevelBlockEntityPass.java`
- **.bounds()** (4 connections) — `src/main/java/ipl/sable/render/route/IplModelRecorder.java`
- **.recordings()** (4 connections) — `src/main/java/ipl/sable/render/route/IplModelRecorder.java`
- *... and 10 more nodes in this community*

## Relationships

- [Маршрутизация моделей блок-сущностей и перехват Flywheel](Маршрутизация_моделей_блок-сущностей_и_перехват_Flywheel.md) (19 shared connections)
- [Разрезание и маршрутизация 3D-моделей через проёмы (IplRouteSolver)](Разрезание_и_маршрутизация_3D-моделей_через_проёмы_IplRouteSolver.md) (17 shared connections)
- [Вспомогательные структуры и диагностика IPSable](Вспомогательные_структуры_и_диагностика_IPSable.md) (13 shared connections)
- [Коллизии сущностей на границе портала (PortalCollisionHandler)](Коллизии_сущностей_на_границе_портала_PortalCollisionHandler.md) (9 shared connections)
- [Проходы отрисовки проекций и трекинг кораблей (LevelRendererProjection)](Проходы_отрисовки_проекций_и_трекинг_кораблей_LevelRendererProjection.md) (6 shared connections)
- [Переключение миров при рендере и буферы (MixinLevelRenderer)](Переключение_миров_при_рендере_и_буферы_MixinLevelRenderer.md) (5 shared connections)
- [Отрисовка секций корабля по кускам (IplPieceRender)](Отрисовка_секций_корабля_по_кускам_IplPieceRender.md) (5 shared connections)
- [Запись и обрезка квадов моделей (IplModelRecorder, ClippedQuadConsumer)](Запись_и_обрезка_квадов_моделей_IplModelRecorder,_ClippedQuadConsumer.md) (5 shared connections)
- [Управление измерениями и глобальные порталы IP](Управление_измерениями_и_глобальные_порталы_IP.md) (4 shared connections)
- [Переезд корабля между измерениями и призрак (IplParentDimSync)](Переезд_корабля_между_измерениями_и_призрак_IplParentDimSync.md) (3 shared connections)
- [Загрузчик клиентских миров и звук через порталы (ClientWorldLoader)](Загрузчик_клиентских_миров_и_звук_через_порталы_ClientWorldLoader.md) (2 shared connections)
- [Кэш проходов проекций и проверка фрустума (IplStraddleRenderCache)](Кэш_проходов_проекций_и_проверка_фрустума_IplStraddleRenderCache.md) (2 shared connections)

## Source Files

- `src/main/java/ipl/sable/client/IplProjectionLevelScope.java`
- `src/main/java/ipl/sable/client/IplStraddleRenderState.java`
- `src/main/java/ipl/sable/render/IplSubLevelBlockEntityPass.java`
- `src/main/java/ipl/sable/render/route/IplDirectModel.java`
- `src/main/java/ipl/sable/render/route/IplModelAnchor.java`
- `src/main/java/ipl/sable/render/route/IplModelCapture.java`
- `src/main/java/ipl/sable/render/route/IplModelRecorder.java`
- `src/main/java/ipl/sable/render/route/IplPortalModel.java`
- `src/main/java/ipl/sable/render/route/IplRouteMemory.java`
- `src/main/java/ipl/sable/render/route/IplRouteSolver.java`
- `src/main/java/ipl/sable/render/route/IplRoutedModel.java`

## Audit Trail

- EXTRACTED: 152 (93%)
- INFERRED: 12 (7%)
- AMBIGUOUS: 0 (0%)

---

*Part of the graphify knowledge wiki. See [index](index.md) to navigate.*