# Синхронизация карт верёвок и совместимость с Sodium

> 38 nodes · cohesion 0.08

## Key Concepts

- **org.joml.Vector3d** (52 connections)
- **MixinSodiumRenderSectionManager.java** (22 connections) — `src/main/java/qouteall/imm_ptl/core/compat/mixin/sodium/MixinSodiumRenderSectionManager.java`
- **MixinSodiumWorldRenderer.java** (19 connections) — `src/main/java/qouteall/imm_ptl/core/compat/mixin/sodium/MixinSodiumWorldRenderer.java`
- **net.caffeinemc.mods.sodium.client.render.viewport.Viewport** (16 connections)
- **SodiumRenderingContext** (10 connections) — `src/main/java/qouteall/imm_ptl/core/compat/sodium_compatibility/SodiumRenderingContext.java`
- **MergedMassTrackerAccessor** (9 connections) — `src/main/java/ipl/sable/mixin/MergedMassTrackerAccessor.java`
- **MixinOptions_SeenFromOutside.java** (9 connections) — `src/main/java/qouteall/imm_ptl/core/mixin/client/render/MixinOptions_SeenFromOutside.java`
- **MergedMassTrackerAccessor.java** (8 connections) — `src/main/java/ipl/sable/mixin/MergedMassTrackerAccessor.java`
- **MixinSodiumRenderSectionManager** (8 connections) — `src/main/java/qouteall/imm_ptl/core/compat/mixin/sodium/MixinSodiumRenderSectionManager.java`
- **IESodiumWorldRenderer.java** (7 connections) — `src/main/java/qouteall/imm_ptl/core/compat/mixin/sodium/IESodiumWorldRenderer.java`
- **.onUpdateChunks()** (7 connections) — `src/main/java/qouteall/imm_ptl/core/compat/mixin/sodium/MixinSodiumWorldRenderer.java`
- **IplRopeChartSync** (6 connections) — `src/main/java/ipl/sable/client/IplRopeChartSync.java`
- **.ipl$keepHolderChart()** (6 connections) — `src/main/java/ipl/sable/mixin/client/RopeStrandChartMixin.java`
- **.onReceive()** (5 connections) — `src/main/java/ipl/sable/client/IplRopeChartSync.java`
- **.rebase()** (5 connections) — `src/main/java/ipl/sable/client/IplRopeChartSync.java`
- **.onIsOutsideFrustum()** (5 connections) — `src/main/java/qouteall/imm_ptl/core/compat/mixin/sodium/MixinSodiumOcclusionCuller.java`
- **MixinSodiumWorldRenderer** (5 connections) — `src/main/java/qouteall/imm_ptl/core/compat/mixin/sodium/MixinSodiumWorldRenderer.java`
- **.ip_thirdPersonFromOutside()** (5 connections) — `src/main/java/qouteall/imm_ptl/core/mixin/client/render/MixinOptions_SeenFromOutside.java`
- **net.caffeinemc.mods.sodium.client.render.chunk.lists.SortedRenderLists** (4 connections)
- **net.caffeinemc.mods.sodium.client.render.chunk.RenderSectionManager** (4 connections)
- **net.caffeinemc.mods.sodium.client.render.SodiumWorldRenderer** (4 connections)
- **net.minecraft.client.Options** (4 connections)
- **.mapPendingDestinationPointsBack()** (4 connections) — `src/main/java/ipl/sable/client/IplParentDimSync.java`
- **.ipl$setLastCenterOfMass()** (4 connections) — `src/main/java/ipl/sable/mixin/MergedMassTrackerAccessor.java`
- **.ip_swapContext()** (4 connections) — `src/main/java/qouteall/imm_ptl/core/compat/mixin/sodium/MixinSodiumRenderSectionManager.java`
- *... and 13 more nodes in this community*

## Relationships

- [Инъекции миксинов рендера, сборки и совместимости](Инъекции_миксинов_рендера,_сборки_и_совместимости.md) (30 shared connections)
- [Клиентский рендер порталов и телепортация IP](Клиентский_рендер_порталов_и_телепортация_IP.md) (16 shared connections)
- [Вспомогательные структуры и диагностика IPSable](Вспомогательные_структуры_и_диагностика_IPSable.md) (13 shared connections)
- [Клиентские хуки Minecraft, сети и частиц](Клиентские_хуки_Minecraft,_сети_и_частиц.md) (12 shared connections)
- [Переезд корабля между измерениями и призрак (IplParentDimSync)](Переезд_корабля_между_измерениями_и_призрак_IplParentDimSync.md) (9 shared connections)
- [Мост вызовов при активном моде Sodium (SodiumInterface)](Мост_вызовов_при_активном_моде_Sodium_SodiumInterface.md) (8 shared connections)
- [Матрицы камеры и обёртки рендера (GameRenderer, Staff)](Матрицы_камеры_и_обёртки_рендера_GameRenderer,_Staff.md) (8 shared connections)
- [Разрезание и маршрутизация 3D-моделей через проёмы (IplRouteSolver)](Разрезание_и_маршрутизация_3D-моделей_через_проёмы_IplRouteSolver.md) (8 shared connections)
- [Адаптация окклюзии чанков Sodium к порталам](Адаптация_окклюзии_чанков_Sodium_к_порталам.md) (7 shared connections)
- [Аксессоры часов интерполяции, луча посоха и масс](Аксессоры_часов_интерполяции,_луча_посоха_и_масс.md) (7 shared connections)
- [Перетаскивание корабля посохом через портал (StaffDragSession)](Перетаскивание_корабля_посохом_через_портал_StaffDragSession.md) (4 shared connections)
- [Проходы отрисовки проекций и трекинг кораблей (LevelRendererProjection)](Проходы_отрисовки_проекций_и_трекинг_кораблей_LevelRendererProjection.md) (3 shared connections)

## Source Files

- `src/main/java/ipl/sable/client/IplParentDimSync.java`
- `src/main/java/ipl/sable/client/IplRopeChartSync.java`
- `src/main/java/ipl/sable/mixin/MergedMassTrackerAccessor.java`
- `src/main/java/ipl/sable/mixin/client/RopeStrandChartMixin.java`
- `src/main/java/qouteall/imm_ptl/core/compat/mixin/sodium/IESodiumWorldRenderer.java`
- `src/main/java/qouteall/imm_ptl/core/compat/mixin/sodium/MixinSodiumOcclusionCuller.java`
- `src/main/java/qouteall/imm_ptl/core/compat/mixin/sodium/MixinSodiumRenderSectionManager.java`
- `src/main/java/qouteall/imm_ptl/core/compat/mixin/sodium/MixinSodiumWorldRenderer.java`
- `src/main/java/qouteall/imm_ptl/core/compat/sodium_compatibility/IESodiumRenderSectionManager.java`
- `src/main/java/qouteall/imm_ptl/core/compat/sodium_compatibility/SodiumRenderingContext.java`
- `src/main/java/qouteall/imm_ptl/core/mixin/client/render/MixinOptions_SeenFromOutside.java`
- `src/main/java/qouteall/imm_ptl/core/render/context_management/WorldRenderInfo.java`

## Audit Trail

- EXTRACTED: 203 (98%)
- INFERRED: 4 (2%)
- AMBIGUOUS: 0 (0%)

---

*Part of the graphify knowledge wiki. See [index](index.md) to navigate.*