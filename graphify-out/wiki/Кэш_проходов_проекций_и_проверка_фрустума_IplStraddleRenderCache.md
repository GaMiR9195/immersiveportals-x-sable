# Кэш проходов проекций и проверка фрустума (IplStraddleRenderCache)

> 33 nodes · cohesion 0.10

## Key Concepts

- **IplStraddleRenderCache** (19 connections) — `src/main/java/ipl/sable/client/IplStraddleRenderCache.java`
- **.isRenderingShadowMap()** (15 connections) — `src/main/java/qouteall/imm_ptl/core/compat/iris_compatibility/IrisInterface.java`
- **StraddleProjection** (14 connections) — `src/main/java/ipl/sable/client/IplClientProjections.java`
- **IplSubLevelRenderVisibility** (12 connections) — `src/main/java/ipl/sable/render/IplSubLevelRenderVisibility.java`
- **.main()** (12 connections) — `tests/render/RenderCacheTest.java`
- **.projectionsUncached()** (9 connections) — `src/main/java/ipl/sable/client/IplClientProjections.java`
- **.visible()** (9 connections) — `src/main/java/ipl/sable/render/IplSubLevelRenderVisibility.java`
- **.frameId()** (8 connections) — `src/main/java/ipl/sable/client/IplStraddleRenderCache.java`
- **.projection()** (7 connections) — `src/main/java/ipl/sable/client/IplClientProjections.java`
- **.current()** (7 connections) — `src/main/java/ipl/sable/client/IplStraddleRenderCache.java`
- **Pass** (7 connections) — `src/main/java/ipl/sable/client/IplStraddleRenderCache.java`
- **.inFrustum()** (7 connections) — `src/main/java/ipl/sable/render/IplSubLevelRenderVisibility.java`
- **Poses** (7 connections) — `src/main/java/ipl/sable/render/route/IplModelAnchor.java`
- **.projections()** (6 connections) — `src/main/java/ipl/sable/client/IplStraddleRenderCache.java`
- **.visibility()** (6 connections) — `src/main/java/ipl/sable/client/IplStraddleRenderCache.java`
- **.compute()** (6 connections) — `src/main/java/ipl/sable/render/IplSubLevelRenderVisibility.java`
- **.inPassFrustum()** (6 connections) — `src/main/java/ipl/sable/render/IplSubLevelRenderVisibility.java`
- **.worldBounds()** (6 connections) — `src/main/java/ipl/sable/render/IplSubLevelRenderVisibility.java`
- **.getStraddleProjectionsInto()** (5 connections) — `src/main/java/ipl/sable/client/IplClientProjections.java`
- **.begin()** (5 connections) — `src/main/java/ipl/sable/client/IplStraddleRenderCache.java`
- **.cacheVisibility()** (5 connections) — `src/main/java/ipl/sable/client/IplStraddleRenderCache.java`
- **.end()** (4 connections) — `src/main/java/ipl/sable/client/IplStraddleRenderCache.java`
- **.mappingOf()** (4 connections) — `src/main/java/ipl/sable/render/IplPieceRender.java`
- **.inFrustum()** (4 connections) — `src/main/java/ipl/sable/render/IplSubLevelRenderVisibility.java`
- **.Pass()** (3 connections) — `src/main/java/ipl/sable/client/IplStraddleRenderCache.java`
- *... and 8 more nodes in this community*

## Relationships

- [Переезд корабля между измерениями и призрак (IplParentDimSync)](Переезд_корабля_между_измерениями_и_призрак_IplParentDimSync.md) (13 shared connections)
- [Загрузчик клиентских миров и звук через порталы (ClientWorldLoader)](Загрузчик_клиентских_миров_и_звук_через_порталы_ClientWorldLoader.md) (10 shared connections)
- [Вспомогательные структуры и диагностика IPSable](Вспомогательные_структуры_и_диагностика_IPSable.md) (10 shared connections)
- [Отображение поз проекций корабля (IplStraddlePoseMap)](Отображение_поз_проекций_корабля_IplStraddlePoseMap.md) (9 shared connections)
- [Маршрутизация моделей блок-сущностей и перехват Flywheel](Маршрутизация_моделей_блок-сущностей_и_перехват_Flywheel.md) (6 shared connections)
- [Отрисовка секций корабля по кускам (IplPieceRender)](Отрисовка_секций_корабля_по_кускам_IplPieceRender.md) (5 shared connections)
- [Проходы отрисовки проекций и трекинг кораблей (LevelRendererProjection)](Проходы_отрисовки_проекций_и_трекинг_кораблей_LevelRendererProjection.md) (4 shared connections)
- [Дерево проекций корабля и запросы по кускам (IplProjectionTree)](Дерево_проекций_корабля_и_запросы_по_кускам_IplProjectionTree.md) (4 shared connections)
- [Разрезание и маршрутизация 3D-моделей через проёмы (IplRouteSolver)](Разрезание_и_маршрутизация_3D-моделей_через_проёмы_IplRouteSolver.md) (3 shared connections)
- [Инъекции миксинов рендера, сборки и совместимости](Инъекции_миксинов_рендера,_сборки_и_совместимости.md) (3 shared connections)
- [Переключение миров при рендере и буферы (MixinLevelRenderer)](Переключение_миров_при_рендере_и_буферы_MixinLevelRenderer.md) (3 shared connections)
- [Хуки привязки GL-шейдеров и диагностика клипа (IplProgramBindHook)](Хуки_привязки_GL-шейдеров_и_диагностика_клипа_IplProgramBindHook.md) (2 shared connections)

## Source Files

- `src/main/java/ipl/sable/client/IplClientProjections.java`
- `src/main/java/ipl/sable/client/IplProjectionRenderSequence.java`
- `src/main/java/ipl/sable/client/IplStraddleRenderCache.java`
- `src/main/java/ipl/sable/render/IplPieceRender.java`
- `src/main/java/ipl/sable/render/IplSubLevelRenderVisibility.java`
- `src/main/java/ipl/sable/render/route/IplModelAnchor.java`
- `src/main/java/qouteall/imm_ptl/core/compat/iris_compatibility/IrisInterface.java`
- `tests/render/RenderCacheTest.java`
- `tests/render/fixtures/ipl/sable/client/IplClientProjections.java`

## Audit Trail

- EXTRACTED: 130 (87%)
- INFERRED: 20 (13%)
- AMBIGUOUS: 0 (0%)

---

*Part of the graphify knowledge wiki. See [index](index.md) to navigate.*