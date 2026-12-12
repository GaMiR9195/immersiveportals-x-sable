# Отрисовка секций корабля по кускам (IplPieceRender)

> 43 nodes · cohesion 0.09

## Key Concepts

- **IplPieceRender** (30 connections) — `src/main/java/ipl/sable/render/IplPieceRender.java`
- **IplStraddleRenderState** (25 connections) — `src/main/java/ipl/sable/client/IplStraddleRenderState.java`
- **.drawPiece()** (24 connections) — `src/main/java/ipl/sable/render/IplPieceRender.java`
- **Frame** (22 connections) — `src/main/java/ipl/sable/render/IplPieceRender.java`
- **.frameFor()** (18 connections) — `src/main/java/ipl/sable/render/IplPieceRender.java`
- **.ipl$beginPieceDraw()** (14 connections) — `src/main/java/ipl/sable/mixin/client/ChunkedRenderDataMixin.java`
- **.renderAndFlush()** (11 connections) — `src/main/java/ipl/sable/render/IplBlockEntityRenderScope.java`
- **.onSubLevelDraw()** (11 connections) — `src/main/java/ipl/sable/render/IplClipDiagnostics.java`
- **.compute()** (11 connections) — `src/main/java/ipl/sable/render/IplPieceRender.java`
- **.isActiveFor()** (7 connections) — `src/main/java/ipl/sable/client/IplStraddleRenderState.java`
- **.begin()** (7 connections) — `src/main/java/ipl/sable/render/IplPieceRender.java`
- **.blockEntityPiece()** (7 connections) — `src/main/java/ipl/sable/render/IplPieceRender.java`
- **Draw** (7 connections) — `src/main/java/ipl/sable/render/IplPieceRender.java`
- **.drawNode()** (7 connections) — `src/main/java/ipl/sable/render/IplPieceRender.java`
- **.drawSection()** (7 connections) — `src/main/java/ipl/sable/render/IplPieceRender.java`
- **.Frame()** (7 connections) — `src/main/java/ipl/sable/render/IplPieceRender.java`
- **.keepPlane()** (7 connections) — `src/main/java/ipl/sable/render/IplPieceRender.java`
- **Edge** (6 connections)
- **.toPlot()** (6 connections) — `src/main/java/ipl/sable/transit/IplPieceMap.java`
- **.getPoseFor()** (5 connections) — `src/main/java/ipl/sable/client/IplStraddleRenderState.java`
- **.set()** (5 connections) — `src/main/java/ipl/sable/client/IplStraddleRenderState.java`
- **.isNativeBlockEntity()** (5 connections) — `src/main/java/ipl/sable/render/IplPieceRender.java`
- **State** (4 connections) — `src/main/java/ipl/sable/client/IplStraddleRenderState.java`
- **.getSubLevel()** (4 connections) — `src/main/java/ipl/sable/mixin/client/ChunkedRenderDataMixin.java`
- **.beginBlockEntityFilter()** (4 connections) — `src/main/java/ipl/sable/render/IplPieceRender.java`
- *... and 18 more nodes in this community*

## Relationships

- [Вспомогательные структуры и диагностика IPSable](Вспомогательные_структуры_и_диагностика_IPSable.md) (16 shared connections)
- [Переезд корабля между измерениями и призрак (IplParentDimSync)](Переезд_корабля_между_измерениями_и_призрак_IplParentDimSync.md) (14 shared connections)
- [Дерево проекций корабля и запросы по кускам (IplProjectionTree)](Дерево_проекций_корабля_и_запросы_по_кускам_IplProjectionTree.md) (13 shared connections)
- [Проходы отрисовки проекций и трекинг кораблей (LevelRendererProjection)](Проходы_отрисовки_проекций_и_трекинг_кораблей_LevelRendererProjection.md) (8 shared connections)
- [Маршрутизация моделей блок-сущностей и перехват Flywheel](Маршрутизация_моделей_блок-сущностей_и_перехват_Flywheel.md) (7 shared connections)
- [Переключение миров при рендере и буферы (MixinLevelRenderer)](Переключение_миров_при_рендере_и_буферы_MixinLevelRenderer.md) (6 shared connections)
- [Управление уравнениями плоскостей среза (IplClipPlanes)](Управление_уравнениями_плоскостей_среза_IplClipPlanes.md) (6 shared connections)
- [Повоксельная карта кусков и материал контрапций (IplPieceMap)](Повоксельная_карта_кусков_и_материал_контрапций_IplPieceMap.md) (6 shared connections)
- [Якоря и меж-кадровая память маршрутов моделей (IplRouteMemory)](Якоря_и_меж-кадровая_память_маршрутов_моделей_IplRouteMemory.md) (5 shared connections)
- [Юниформы плоскостей среза в ванильном ShaderInstance](Юниформы_плоскостей_среза_в_ванильном_ShaderInstance.md) (5 shared connections)
- [Кэш проходов проекций и проверка фрустума (IplStraddleRenderCache)](Кэш_проходов_проекций_и_проверка_фрустума_IplStraddleRenderCache.md) (5 shared connections)
- [Модуль IplSectionRanges (BufferAccess)](Модуль_IplSectionRanges_BufferAccess.md) (5 shared connections)

## Source Files

- `src/main/java/ipl/sable/client/IplStraddleRenderState.java`
- `src/main/java/ipl/sable/mixin/client/ChunkedRenderDataMixin.java`
- `src/main/java/ipl/sable/render/IplBlockEntityRenderScope.java`
- `src/main/java/ipl/sable/render/IplClipDiagnostics.java`
- `src/main/java/ipl/sable/render/IplPieceRender.java`
- `src/main/java/ipl/sable/render/IplSectionRanges.java`
- `src/main/java/ipl/sable/transit/IplPieceMap.java`
- `src/main/java/ipl/sable/transit/IplProjectionTree.java`
- `tests/pieces/fixtures/dev/ryanhcode/sable/companion/math/Pose3dc.java`

## Audit Trail

- EXTRACTED: 208 (92%)
- INFERRED: 18 (8%)
- AMBIGUOUS: 0 (0%)

---

*Part of the graphify knowledge wiki. See [index](index.md) to navigate.*