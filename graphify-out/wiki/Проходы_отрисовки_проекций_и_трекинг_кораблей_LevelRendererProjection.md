# Проходы отрисовки проекций и трекинг кораблей (LevelRendererProjection)

> 75 nodes · cohesion 0.05

## Key Concepts

- **LevelRendererProjectionMixin.java** (62 connections) — `src/main/java/ipl/sable/mixin/client/LevelRendererProjectionMixin.java`
- **TrackingSystemMixin.java** (52 connections) — `src/main/java/ipl/sable/mixin/TrackingSystemMixin.java`
- **org.spongepowered.asm.mixin.Unique** (46 connections)
- **SodiumWorldRendererMixin.java** (41 connections) — `src/main/java/ipl/sable/mixin/client/SodiumWorldRendererMixin.java`
- **net.minecraft.client.renderer.RenderType** (31 connections)
- **TrackingSystemMixin** (24 connections) — `src/main/java/ipl/sable/mixin/TrackingSystemMixin.java`
- **LevelRendererProjectionMixin** (20 connections) — `src/main/java/ipl/sable/mixin/client/LevelRendererProjectionMixin.java`
- **dev.ryanhcode.sable.api.sublevel.SubLevelContainer** (16 connections)
- **.drawProjections()** (15 connections) — `src/main/java/ipl/sable/render/IplContraptionRender.java`
- **.ipl$renderProjectionBlockEntities()** (14 connections) — `src/main/java/ipl/sable/mixin/client/LevelRendererProjectionMixin.java`
- **MixinMultiBufferSourceBufferSource.java** (13 connections) — `src/main/java/qouteall/imm_ptl/core/mixin/client/render/MixinMultiBufferSourceBufferSource.java`
- **IplProjectionRenderSequence** (12 connections) — `src/main/java/ipl/sable/client/IplProjectionRenderSequence.java`
- **SodiumWorldRendererMixin** (12 connections) — `src/main/java/ipl/sable/mixin/client/SodiumWorldRendererMixin.java`
- **.set()** (11 connections) — `src/main/java/ipl/sable/client/IplStraddleRenderState.java`
- **.ipl$addImageViewers()** (11 connections) — `src/main/java/ipl/sable/mixin/TrackingSystemMixin.java`
- **.clear()** (10 connections) — `src/main/java/ipl/sable/client/IplStraddleRenderState.java`
- **.ipl$renderProjectionSectionLayer()** (10 connections) — `src/main/java/ipl/sable/mixin/client/LevelRendererProjectionMixin.java`
- **.ipl$projections()** (9 connections) — `src/main/java/ipl/sable/mixin/client/LevelRendererProjectionMixin.java`
- **.ipl$renderProjectionVeilLayers()** (9 connections) — `src/main/java/ipl/sable/mixin/client/LevelRendererProjectionMixin.java`
- **.ipl$cullProjections()** (9 connections) — `src/main/java/ipl/sable/mixin/client/SodiumWorldRendererMixin.java`
- **.ipl$drawLayer()** (9 connections) — `src/main/java/ipl/sable/mixin/client/SodiumWorldRendererMixin.java`
- **.ipl$cullProjections()** (8 connections) — `src/main/java/ipl/sable/mixin/client/LevelRendererProjectionMixin.java`
- **.ipl$projections()** (8 connections) — `src/main/java/ipl/sable/mixin/client/SodiumWorldRendererMixin.java`
- **.ipl$renderProjectionSingleBlocks()** (8 connections) — `src/main/java/ipl/sable/mixin/client/SodiumWorldRendererMixin.java`
- **.ipl$bootstrapRemoteViewers()** (8 connections) — `src/main/java/ipl/sable/mixin/TrackingSystemMixin.java`
- *... and 50 more nodes in this community*

## Relationships

- [Матрицы камеры и обёртки рендера (GameRenderer, Staff)](Матрицы_камеры_и_обёртки_рендера_GameRenderer,_Staff.md) (43 shared connections)
- [Клиентские хуки Minecraft, сети и частиц](Клиентские_хуки_Minecraft,_сети_и_частиц.md) (37 shared connections)
- [Вспомогательные структуры и диагностика IPSable](Вспомогательные_структуры_и_диагностика_IPSable.md) (31 shared connections)
- [Инъекции миксинов рендера, сборки и совместимости](Инъекции_миксинов_рендера,_сборки_и_совместимости.md) (27 shared connections)
- [Переключение миров при рендере и буферы (MixinLevelRenderer)](Переключение_миров_при_рендере_и_буферы_MixinLevelRenderer.md) (24 shared connections)
- [Клиентский рендер порталов и телепортация IP](Клиентский_рендер_порталов_и_телепортация_IP.md) (19 shared connections)
- [Переезд корабля между измерениями и призрак (IplParentDimSync)](Переезд_корабля_между_измерениями_и_призрак_IplParentDimSync.md) (15 shared connections)
- [Отображение поз проекций корабля (IplStraddlePoseMap)](Отображение_поз_проекций_корабля_IplStraddlePoseMap.md) (14 shared connections)
- [Серверный трекинг чанков через порталы и жезл порталов](Серверный_трекинг_чанков_через_порталы_и_жезл_порталов.md) (12 shared connections)
- [Маршрутизация плотов между измерениями и масштаб Pocket Sized](Маршрутизация_плотов_между_измерениями_и_масштаб_Pocket_Sized.md) (10 shared connections)
- [Хуки взаимодействия игрока с блоками и освещения Flywheel](Хуки_взаимодействия_игрока_с_блоками_и_освещения_Flywheel.md) (9 shared connections)
- [Отрисовка секций корабля по кускам (IplPieceRender)](Отрисовка_секций_корабля_по_кускам_IplPieceRender.md) (8 shared connections)

## Source Files

- `src/main/java/ipl/sable/IplTimeline.java`
- `src/main/java/ipl/sable/client/IplProjectionRenderSequence.java`
- `src/main/java/ipl/sable/client/IplStraddleRenderState.java`
- `src/main/java/ipl/sable/mixin/TrackingSystemMixin.java`
- `src/main/java/ipl/sable/mixin/client/LevelRendererProjectionMixin.java`
- `src/main/java/ipl/sable/mixin/client/SodiumWorldRendererMixin.java`
- `src/main/java/ipl/sable/render/IplBlockEntityRenderScope.java`
- `src/main/java/ipl/sable/render/IplContraptionRender.java`
- `src/main/java/qouteall/imm_ptl/core/mixin/client/render/MixinMultiBufferSourceBufferSource.java`
- `src/main/java/qouteall/imm_ptl/core/mixin/client/render/optimization/MixinSectionBufferBuilderPack.java`

## Audit Trail

- EXTRACTED: 485 (98%)
- INFERRED: 8 (2%)
- AMBIGUOUS: 0 (0%)

---

*Part of the graphify knowledge wiki. See [index](index.md) to navigate.*