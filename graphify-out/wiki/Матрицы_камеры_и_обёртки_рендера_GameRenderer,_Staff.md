# Матрицы камеры и обёртки рендера (GameRenderer, Staff)

> 201 nodes · cohesion 0.02

## Key Concepts

- **org.joml.Matrix4f** (162 connections)
- **com.llamalad7.mixinextras.injector.wrapoperation.Operation** (154 connections)
- **com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation** (131 connections)
- **net.minecraft.client.Camera** (101 connections)
- **StaffItemRendererMixin.java** (41 connections) — `src/main/java/ipl/sable/mixin/client/StaffItemRendererMixin.java`
- **net.minecraft.client.renderer.GameRenderer** (35 connections)
- **StaffClientHandlerMixin.java** (35 connections) — `src/main/java/ipl/sable/mixin/client/StaffClientHandlerMixin.java`
- **MixinGameRenderer** (35 connections) — `src/main/java/qouteall/imm_ptl/core/mixin/client/render/MixinGameRenderer.java`
- **net.minecraft.client.DeltaTracker** (30 connections)
- **net.minecraft.client.renderer.LightTexture** (24 connections)
- **SubLevelEntityCollisionMixin.java** (22 connections) — `src/main/java/ipl/sable/mixin/SubLevelEntityCollisionMixin.java`
- **ContraptionColliderPiecesMixin.java** (20 connections) — `src/main/java/ipl/sable/mixin/ContraptionColliderPiecesMixin.java`
- **MixinParticle.java** (16 connections) — `src/main/java/qouteall/imm_ptl/core/mixin/client/particle/MixinParticle.java`
- **PocketScaleHandshakeMixin.java** (15 connections) — `src/main/java/ipl/sable/mixin/client/PocketScaleHandshakeMixin.java`
- **StaffRenderPoseMixin.java** (14 connections) — `src/main/java/ipl/sable/mixin/client/StaffRenderPoseMixin.java`
- **.wrapRenderLevel()** (14 connections) — `src/main/java/qouteall/imm_ptl/core/mixin/client/render/MixinGameRenderer.java`
- **StaffPacketsMixin.java** (13 connections) — `src/main/java/ipl/sable/mixin/StaffPacketsMixin.java`
- **MixinIrisViewSpaceUniforms.java** (13 connections) — `src/main/java/qouteall/imm_ptl/core/compat/mixin/iris/MixinIrisViewSpaceUniforms.java`
- **MixinLevelRenderer_BeforeIris.java** (13 connections) — `src/main/java/qouteall/imm_ptl/core/mixin/client/render/MixinLevelRenderer_BeforeIris.java`
- **.onMyBeforeTranslucentRendering()** (13 connections) — `src/main/java/qouteall/imm_ptl/core/mixin/client/render/MixinLevelRenderer.java`
- **MixinEntityRenderer_NameTag.java** (12 connections) — `src/main/java/qouteall/imm_ptl/core/mixin/client/render/MixinEntityRenderer_NameTag.java`
- **.ip_afterLevelStageInPass()** (12 connections) — `src/main/java/qouteall/imm_ptl/core/mixin/client/render/MixinGameRenderer.java`
- **.ip_clipPass()** (12 connections) — `src/main/java/qouteall/imm_ptl/core/mixin/client/render/MixinLevelRenderer.java`
- **.ipl$beginStraddleRenderCache()** (11 connections) — `src/main/java/ipl/sable/mixin/client/LevelRendererProjectionMixin.java`
- **.ipl$endStraddleRenderCache()** (11 connections) — `src/main/java/ipl/sable/mixin/client/LevelRendererProjectionMixin.java`
- *... and 176 more nodes in this community*

## Relationships

- [Клиентский рендер порталов и телепортация IP](Клиентский_рендер_порталов_и_телепортация_IP.md) (102 shared connections)
- [Инъекции миксинов рендера, сборки и совместимости](Инъекции_миксинов_рендера,_сборки_и_совместимости.md) (92 shared connections)
- [Клиентские хуки Minecraft, сети и частиц](Клиентские_хуки_Minecraft,_сети_и_частиц.md) (74 shared connections)
- [Переключение миров при рендере и буферы (MixinLevelRenderer)](Переключение_миров_при_рендере_и_буферы_MixinLevelRenderer.md) (61 shared connections)
- [Проходы отрисовки проекций и трекинг кораблей (LevelRendererProjection)](Проходы_отрисовки_проекций_и_трекинг_кораблей_LevelRendererProjection.md) (43 shared connections)
- [Вспомогательные структуры и диагностика IPSable](Вспомогательные_структуры_и_диагностика_IPSable.md) (30 shared connections)
- [Отображение поз проекций корабля (IplStraddlePoseMap)](Отображение_поз_проекций_корабля_IplStraddlePoseMap.md) (28 shared connections)
- [Реестр и рендер контрапций Create на кораблях (IplContraptions)](Реестр_и_рендер_контрапций_Create_на_кораблях_IplContraptions.md) (26 shared connections)
- [Хуки взаимодействия игрока с блоками и освещения Flywheel](Хуки_взаимодействия_игрока_с_блоками_и_освещения_Flywheel.md) (23 shared connections)
- [Состояние портала и динамическая телепортация](Состояние_портала_и_динамическая_телепортация.md) (16 shared connections)
- [Сохранение параметров камеры для проходов кадра](Сохранение_параметров_камеры_для_проходов_кадра.md) (15 shared connections)
- [Управление измерениями и глобальные порталы IP](Управление_измерениями_и_глобальные_порталы_IP.md) (15 shared connections)

## Source Files

- `src/main/java/ipl/sable/mixin/ContraptionColliderInvoker.java`
- `src/main/java/ipl/sable/mixin/ContraptionColliderPiecesMixin.java`
- `src/main/java/ipl/sable/mixin/EntityCollisionInfoMixin.java`
- `src/main/java/ipl/sable/mixin/PhysicsSystemMixin.java`
- `src/main/java/ipl/sable/mixin/ProjectileMixin.java`
- `src/main/java/ipl/sable/mixin/RapierPipelineMixin.java`
- `src/main/java/ipl/sable/mixin/ServerEntityMixin.java`
- `src/main/java/ipl/sable/mixin/StaffActionPacketAccessor.java`
- `src/main/java/ipl/sable/mixin/StaffPacketsMixin.java`
- `src/main/java/ipl/sable/mixin/StaffServerHandlerMixin.java`
- `src/main/java/ipl/sable/mixin/SubLevelEntityCollisionMixin.java`
- `src/main/java/ipl/sable/mixin/TrackingSystemMixin.java`
- `src/main/java/ipl/sable/mixin/client/FinalizeSubLevelPacketMixin.java`
- `src/main/java/ipl/sable/mixin/client/LevelRendererProjectionMixin.java`
- `src/main/java/ipl/sable/mixin/client/LocalPlayerMixin.java`
- `src/main/java/ipl/sable/mixin/client/PocketScaleHandshakeMixin.java`
- `src/main/java/ipl/sable/mixin/client/SectionCompilerMixin.java`
- `src/main/java/ipl/sable/mixin/client/SnapshotInfoPacketMixin.java`
- `src/main/java/ipl/sable/mixin/client/StaffClientHandlerMixin.java`
- `src/main/java/ipl/sable/mixin/client/StaffItemRendererMixin.java`

## Audit Trail

- EXTRACTED: 1384 (98%)
- INFERRED: 24 (2%)
- AMBIGUOUS: 0 (0%)

---

*Part of the graphify knowledge wiki. See [index](index.md) to navigate.*