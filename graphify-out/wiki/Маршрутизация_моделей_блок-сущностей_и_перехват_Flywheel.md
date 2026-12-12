# Маршрутизация моделей блок-сущностей и перехват Flywheel

> 88 nodes · cohesion 0.06

## Key Concepts

- **net.minecraft.world.level.block.entity.BlockEntity** (81 connections)
- **IplPortalModels** (31 connections) — `src/main/java/ipl/sable/render/route/IplPortalModels.java`
- **IplFlywheelFallback** (28 connections) — `src/main/java/ipl/sable/render/IplFlywheelFallback.java`
- **IplPortalModelDiagnostics** (18 connections) — `src/main/java/ipl/sable/render/route/IplPortalModelDiagnostics.java`
- **IplModelCandidates** (14 connections) — `src/main/java/ipl/sable/render/route/IplModelCandidates.java`
- **.build()** (14 connections) — `src/main/java/ipl/sable/render/route/IplPortalModels.java`
- **.write()** (14 connections) — `src/main/java/ipl/sable/render/route/IplPortalModels.java`
- **.isSuppressedSuccessor()** (10 connections) — `src/main/java/ipl/sable/client/IplParentDimSync.java`
- **.beginEnvironmentFlush()** (10 connections) — `src/main/java/ipl/sable/render/IplFlywheelFallback.java`
- **IplPortalModel** (10 connections) — `src/main/java/ipl/sable/render/route/IplPortalModel.java`
- **.claim()** (10 connections) — `src/main/java/ipl/sable/render/route/IplPortalModels.java`
- **.collectBodies()** (9 connections) — `src/main/java/ipl/sable/render/IplFlywheelFallback.java`
- **.beginPass()** (9 connections) — `src/main/java/ipl/sable/render/route/IplPortalModels.java`
- **.drawPass()** (9 connections) — `src/main/java/ipl/sable/render/route/IplPortalModels.java`
- **Reach** (9 connections) — `src/main/java/ipl/sable/render/route/IplPortalModels.java`
- **.ipl$useCurrentBuffers()** (8 connections) — `src/main/java/ipl/sable/mixin/client/SubLevelBlockEntityRendererMixin.java`
- **.reconcile()** (8 connections) — `src/main/java/ipl/sable/render/IplFlywheelFallback.java`
- **.reconcileEntities()** (8 connections) — `src/main/java/ipl/sable/render/IplFlywheelFallback.java`
- **.anchor()** (8 connections) — `src/main/java/ipl/sable/render/route/IplPortalModels.java`
- **.computeReach()** (8 connections) — `src/main/java/ipl/sable/render/route/IplPortalModels.java`
- **.reachOf()** (8 connections) — `src/main/java/ipl/sable/render/route/IplPortalModels.java`
- **.offer()** (7 connections) — `src/main/java/ipl/sable/render/route/IplModelCandidates.java`
- **.refresh()** (7 connections) — `src/main/java/ipl/sable/render/route/IplModelCandidates.java`
- **.scanBodies()** (7 connections) — `src/main/java/ipl/sable/render/route/IplModelCandidates.java`
- **.scanWorld()** (7 connections) — `src/main/java/ipl/sable/render/route/IplModelCandidates.java`
- *... and 63 more nodes in this community*

## Relationships

- [Вспомогательные структуры и диагностика IPSable](Вспомогательные_структуры_и_диагностика_IPSable.md) (24 shared connections)
- [Якоря и меж-кадровая память маршрутов моделей (IplRouteMemory)](Якоря_и_меж-кадровая_память_маршрутов_моделей_IplRouteMemory.md) (19 shared connections)
- [Разрезание и маршрутизация 3D-моделей через проёмы (IplRouteSolver)](Разрезание_и_маршрутизация_3D-моделей_через_проёмы_IplRouteSolver.md) (14 shared connections)
- [Переключение миров при рендере и буферы (MixinLevelRenderer)](Переключение_миров_при_рендере_и_буферы_MixinLevelRenderer.md) (13 shared connections)
- [Реестр и рендер контрапций Create на кораблях (IplContraptions)](Реестр_и_рендер_контрапций_Create_на_кораблях_IplContraptions.md) (11 shared connections)
- [Отрисовка блок-сущностей корабля по кускам (IplSubLevelBlockEntityPass)](Отрисовка_блок-сущностей_корабля_по_кускам_IplSubLevelBlockEntityPass.md) (10 shared connections)
- [Загрузчик клиентских миров и звук через порталы (ClientWorldLoader)](Загрузчик_клиентских_миров_и_звук_через_порталы_ClientWorldLoader.md) (8 shared connections)
- [Управление измерениями и глобальные порталы IP](Управление_измерениями_и_глобальные_порталы_IP.md) (8 shared connections)
- [Отрисовка секций корабля по кускам (IplPieceRender)](Отрисовка_секций_корабля_по_кускам_IplPieceRender.md) (7 shared connections)
- [Кэш проходов проекций и проверка фрустума (IplStraddleRenderCache)](Кэш_проходов_проекций_и_проверка_фрустума_IplStraddleRenderCache.md) (6 shared connections)
- [Переезд корабля между измерениями и призрак (IplParentDimSync)](Переезд_корабля_между_измерениями_и_призрак_IplParentDimSync.md) (6 shared connections)
- [Клиентские хуки Minecraft, сети и частиц](Клиентские_хуки_Minecraft,_сети_и_частиц.md) (6 shared connections)

## Source Files

- `src/main/java/ipl/sable/client/IplParentDimSync.java`
- `src/main/java/ipl/sable/mixin/client/SubLevelBlockEntityRendererMixin.java`
- `src/main/java/ipl/sable/render/IplFlywheelFallback.java`
- `src/main/java/ipl/sable/render/IplPieceRender.java`
- `src/main/java/ipl/sable/render/IplSubLevelBlockEntityPass.java`
- `src/main/java/ipl/sable/render/route/IplModelAnchor.java`
- `src/main/java/ipl/sable/render/route/IplModelCandidates.java`
- `src/main/java/ipl/sable/render/route/IplPortalModel.java`
- `src/main/java/ipl/sable/render/route/IplPortalModelDiagnostics.java`
- `src/main/java/ipl/sable/render/route/IplPortalModels.java`

## Audit Trail

- EXTRACTED: 357 (95%)
- INFERRED: 20 (5%)
- AMBIGUOUS: 0 (0%)

---

*Part of the graphify knowledge wiki. See [index](index.md) to navigate.*