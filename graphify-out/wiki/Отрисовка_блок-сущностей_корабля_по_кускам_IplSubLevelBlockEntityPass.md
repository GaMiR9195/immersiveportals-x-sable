# Отрисовка блок-сущностей корабля по кускам (IplSubLevelBlockEntityPass)

> 19 nodes · cohesion 0.20

## Key Concepts

- **IplSubLevelBlockEntityPass** (25 connections) — `src/main/java/ipl/sable/render/IplSubLevelBlockEntityPass.java`
- **.renderOne()** (11 connections) — `src/main/java/ipl/sable/render/IplSubLevelBlockEntityPass.java`
- **.renderBody()** (10 connections) — `src/main/java/ipl/sable/render/IplSubLevelBlockEntityPass.java`
- **dev.ryanhcode.sable.sublevel.render.dispatcher.SubLevelRenderDispatcher** (7 connections)
- **.renderExtras()** (7 connections) — `src/main/java/ipl/sable/render/IplSubLevelBlockEntityPass.java`
- **net.minecraft.client.renderer.blockentity.BlockEntityRenderer** (6 connections)
- **.collectExtras()** (6 connections) — `src/main/java/ipl/sable/render/IplSubLevelBlockEntityPass.java`
- **.route()** (6 connections) — `src/main/java/ipl/sable/render/IplSubLevelBlockEntityPass.java`
- **.ipl$getGlobalBlockEntities()** (5 connections) — `src/main/java/ipl/sable/mixin/client/RenderSectionAccessor.java`
- **.callOriginal()** (5 connections) — `src/main/java/ipl/sable/render/IplSubLevelBlockEntityPass.java`
- **.hasExtraBlockEntities()** (5 connections) — `src/main/java/ipl/sable/render/IplSubLevelBlockEntityPass.java`
- **.newIdentitySet()** (5 connections) — `src/main/java/ipl/sable/render/IplSubLevelBlockEntityPass.java`
- **.hasGlobalBlockEntities()** (4 connections) — `src/main/java/ipl/sable/render/IplSubLevelBlockEntityPass.java`
- **.hasBlockEntities()** (4 connections) — `src/main/java/ipl/sable/render/IplSubLevelRenderVisibility.java`
- **.beginLevelPass()** (3 connections) — `src/main/java/ipl/sable/render/IplSubLevelBlockEntityPass.java`
- **.endLevelPass()** (2 connections) — `src/main/java/ipl/sable/render/IplSubLevelBlockEntityPass.java`
- **.isForcingVanillaRender()** (2 connections) — `src/main/java/ipl/sable/render/IplSubLevelBlockEntityPass.java`
- **Flywheel** (1 connections) — `src/main/java/ipl/sable/render/IplSubLevelBlockEntityPass.java`
- **.IplSubLevelBlockEntityPass()** (1 connections) — `src/main/java/ipl/sable/render/IplSubLevelBlockEntityPass.java`

## Relationships

- [Маршрутизация моделей блок-сущностей и перехват Flywheel](Маршрутизация_моделей_блок-сущностей_и_перехват_Flywheel.md) (10 shared connections)
- [Переезд корабля между измерениями и призрак (IplParentDimSync)](Переезд_корабля_между_измерениями_и_призрак_IplParentDimSync.md) (10 shared connections)
- [Матрицы камеры и обёртки рендера (GameRenderer, Staff)](Матрицы_камеры_и_обёртки_рендера_GameRenderer,_Staff.md) (4 shared connections)
- [Вспомогательные структуры и диагностика IPSable](Вспомогательные_структуры_и_диагностика_IPSable.md) (4 shared connections)
- [Отрисовка секций корабля по кускам (IplPieceRender)](Отрисовка_секций_корабля_по_кускам_IplPieceRender.md) (4 shared connections)
- [Инъекции миксинов рендера, сборки и совместимости](Инъекции_миксинов_рендера,_сборки_и_совместимости.md) (2 shared connections)
- [Модуль FlywheelVisualizationManagerMixin.java](Модуль_FlywheelVisualizationManagerMixin.java.md) (2 shared connections)
- [Разрезание и маршрутизация 3D-моделей через проёмы (IplRouteSolver)](Разрезание_и_маршрутизация_3D-моделей_через_проёмы_IplRouteSolver.md) (2 shared connections)
- [Аксессоры часов интерполяции, луча посоха и масс](Аксессоры_часов_интерполяции,_луча_посоха_и_масс.md) (1 shared connections)
- [Проходы отрисовки проекций и трекинг кораблей (LevelRendererProjection)](Проходы_отрисовки_проекций_и_трекинг_кораблей_LevelRendererProjection.md) (1 shared connections)
- [Переключение миров при рендере и буферы (MixinLevelRenderer)](Переключение_миров_при_рендере_и_буферы_MixinLevelRenderer.md) (1 shared connections)
- [Якоря и меж-кадровая память маршрутов моделей (IplRouteMemory)](Якоря_и_меж-кадровая_память_маршрутов_моделей_IplRouteMemory.md) (1 shared connections)

## Source Files

- `src/main/java/ipl/sable/mixin/client/RenderSectionAccessor.java`
- `src/main/java/ipl/sable/render/IplSubLevelBlockEntityPass.java`
- `src/main/java/ipl/sable/render/IplSubLevelRenderVisibility.java`

## Audit Trail

- EXTRACTED: 78 (98%)
- INFERRED: 2 (2%)
- AMBIGUOUS: 0 (0%)

---

*Part of the graphify knowledge wiki. See [index](index.md) to navigate.*