# Переключение миров при рендере и буферы (MixinLevelRenderer)

> 117 nodes · cohesion 0.04

## Key Concepts

- **com.mojang.blaze3d.vertex.PoseStack** (92 connections)
- **net.minecraft.client.renderer.MultiBufferSource** (63 connections)
- **net.minecraft.client.renderer.LevelRenderer** (57 connections)
- **MixinLevelRenderer** (56 connections) — `src/main/java/qouteall/imm_ptl/core/mixin/client/render/MixinLevelRenderer.java`
- **.switchAndRenderTheWorld()** (39 connections) — `src/main/java/qouteall/imm_ptl/core/render/MyGameRenderer.java`
- **LevelRendererOutlineMixin.java** (33 connections) — `src/main/java/ipl/sable/mixin/client/LevelRendererOutlineMixin.java`
- **net.minecraft.client.renderer.culling.Frustum** (28 connections)
- **SubLevelBlockEntityRendererMixin.java** (27 connections) — `src/main/java/ipl/sable/mixin/client/SubLevelBlockEntityRendererMixin.java`
- **IEWorldRenderer** (23 connections) — `src/main/java/qouteall/imm_ptl/core/ducks/IEWorldRenderer.java`
- **net.minecraft.client.renderer.RenderBuffers** (22 connections)
- **StaffBeamMixin.java** (18 connections) — `src/main/java/ipl/sable/mixin/client/StaffBeamMixin.java`
- **.ipl$outlineOnPiece()** (16 connections) — `src/main/java/ipl/sable/mixin/client/LevelRendererOutlineMixin.java`
- **EntityCullingCompat** (15 connections) — `src/main/java/qouteall/imm_ptl/core/compat/EntityCullingCompat.java`
- **MixinEntityRenderDispatcher.java** (14 connections) — `src/main/java/qouteall/imm_ptl/core/mixin/client/render/MixinEntityRenderDispatcher.java`
- **LevelRendererContraptionMixin.java** (13 connections) — `src/main/java/ipl/sable/mixin/client/LevelRendererContraptionMixin.java`
- **MixinDebugRenderer.java** (13 connections) — `src/main/java/qouteall/imm_ptl/peripheral/mixin/client/portal_wand/MixinDebugRenderer.java`
- **Override** (12 connections)
- **MixinLevelRenderer_Clouds** (12 connections) — `src/main/java/qouteall/imm_ptl/core/mixin/client/render/optimization/MixinLevelRenderer_Clouds.java`
- **.ipl$renderWithRealPose()** (11 connections) — `src/main/java/ipl/sable/mixin/client/SubLevelBlockEntityRendererMixin.java`
- **MixinEntityCullingLevelRenderer.java** (11 connections) — `src/main/java/qouteall/imm_ptl/core/compat/mixin/entityculling/MixinEntityCullingLevelRenderer.java`
- **.isSodiumPresent()** (11 connections) — `src/main/java/qouteall/imm_ptl/core/compat/sodium_compatibility/SodiumInterface.java`
- **IEWorldRenderer.java** (11 connections) — `src/main/java/qouteall/imm_ptl/core/ducks/IEWorldRenderer.java`
- **net.minecraft.client.renderer.ViewArea** (10 connections)
- **BlockEntityRenderDispatcherRoutingMixin.java** (10 connections) — `src/main/java/ipl/sable/mixin/client/BlockEntityRenderDispatcherRoutingMixin.java`
- **net.minecraft.client.renderer.entity.EntityRenderDispatcher** (9 connections)
- *... and 92 more nodes in this community*

## Relationships

- [Матрицы камеры и обёртки рендера (GameRenderer, Staff)](Матрицы_камеры_и_обёртки_рендера_GameRenderer,_Staff.md) (61 shared connections)
- [Клиентский рендер порталов и телепортация IP](Клиентский_рендер_порталов_и_телепортация_IP.md) (56 shared connections)
- [Инъекции миксинов рендера, сборки и совместимости](Инъекции_миксинов_рендера,_сборки_и_совместимости.md) (55 shared connections)
- [Вспомогательные структуры и диагностика IPSable](Вспомогательные_структуры_и_диагностика_IPSable.md) (42 shared connections)
- [Клиентские хуки Minecraft, сети и частиц](Клиентские_хуки_Minecraft,_сети_и_частиц.md) (35 shared connections)
- [Проходы отрисовки проекций и трекинг кораблей (LevelRendererProjection)](Проходы_отрисовки_проекций_и_трекинг_кораблей_LevelRendererProjection.md) (24 shared connections)
- [Реестр и рендер контрапций Create на кораблях (IplContraptions)](Реестр_и_рендер_контрапций_Create_на_кораблях_IplContraptions.md) (21 shared connections)
- [Состояние портала и динамическая телепортация](Состояние_портала_и_динамическая_телепортация.md) (18 shared connections)
- [Загрузчик клиентских миров и звук через порталы (ClientWorldLoader)](Загрузчик_клиентских_миров_и_звук_через_порталы_ClientWorldLoader.md) (17 shared connections)
- [Хуки взаимодействия игрока с блоками и освещения Flywheel](Хуки_взаимодействия_игрока_с_блоками_и_освещения_Flywheel.md) (16 shared connections)
- [Отрисовка каркасных линий и рамок жезла (WireRenderingHelper)](Отрисовка_каркасных_линий_и_рамок_жезла_WireRenderingHelper.md) (16 shared connections)
- [Поиск видимых секций чанков через проём портала](Поиск_видимых_секций_чанков_через_проём_портала.md) (14 shared connections)

## Source Files

- `src/main/java/ipl/sable/client/IplOutlineBuffer.java`
- `src/main/java/ipl/sable/client/IplStaffPortalBeamRenderer.java`
- `src/main/java/ipl/sable/mixin/client/BlockEntityRenderDispatcherRoutingMixin.java`
- `src/main/java/ipl/sable/mixin/client/LevelRendererAccessor.java`
- `src/main/java/ipl/sable/mixin/client/LevelRendererContraptionMixin.java`
- `src/main/java/ipl/sable/mixin/client/LevelRendererOutlineMixin.java`
- `src/main/java/ipl/sable/mixin/client/StaffBeamAccessor.java`
- `src/main/java/ipl/sable/mixin/client/StaffBeamMixin.java`
- `src/main/java/ipl/sable/mixin/client/SubLevelBlockEntityRendererMixin.java`
- `src/main/java/ipl/sable/transit/IplProjectionTree.java`
- `src/main/java/qouteall/imm_ptl/core/compat/EntityCullingCompat.java`
- `src/main/java/qouteall/imm_ptl/core/compat/iris_compatibility/IrisInterface.java`
- `src/main/java/qouteall/imm_ptl/core/compat/mixin/entityculling/MixinEntityCullingLevelRenderer.java`
- `src/main/java/qouteall/imm_ptl/core/compat/sodium_compatibility/SodiumInterface.java`
- `src/main/java/qouteall/imm_ptl/core/ducks/IEMinecraftClient.java`
- `src/main/java/qouteall/imm_ptl/core/ducks/IEWorldRenderer.java`
- `src/main/java/qouteall/imm_ptl/core/mixin/client/MixinMinecraft.java`
- `src/main/java/qouteall/imm_ptl/core/mixin/client/render/MixinBlockEntityRenderDispatcher.java`
- `src/main/java/qouteall/imm_ptl/core/mixin/client/render/MixinEntityRenderDispatcher.java`
- `src/main/java/qouteall/imm_ptl/core/mixin/client/render/MixinLevelRenderer.java`

## Audit Trail

- EXTRACTED: 753 (92%)
- INFERRED: 64 (8%)
- AMBIGUOUS: 0 (0%)

---

*Part of the graphify knowledge wiki. See [index](index.md) to navigate.*