# Контексты рендера шейдеров Iris в порталах (IrisViewContexts)

> 58 nodes · cohesion 0.06

## Key Concepts

- **IrisViewContexts** (27 connections) — `src/main/java/qouteall/imm_ptl/core/compat/iris_compatibility/IrisViewContexts.java`
- **Context** (15 connections) — `src/main/java/qouteall/imm_ptl/core/compat/iris_compatibility/IrisViewContexts.java`
- **MixinIrisSmoothing.java** (12 connections) — `src/main/java/qouteall/imm_ptl/core/compat/mixin/iris/MixinIrisSmoothing.java`
- **MixinIrisCameraPositionTracker** (11 connections) — `src/main/java/qouteall/imm_ptl/core/compat/mixin/iris/MixinIrisCameraPositionTracker.java`
- **MixinIrisSmoothing** (11 connections) — `src/main/java/qouteall/imm_ptl/core/compat/mixin/iris/MixinIrisSmoothing.java`
- **org.joml.Matrix4fc** (10 connections)
- **.bind()** (10 connections) — `src/main/java/qouteall/imm_ptl/core/compat/iris_compatibility/IrisViewContexts.java`
- **MixinIrisPipelineManager.java** (10 connections) — `src/main/java/qouteall/imm_ptl/core/compat/mixin/iris/MixinIrisPipelineManager.java`
- **MixinIrisProgramUniforms.java** (8 connections) — `src/main/java/qouteall/imm_ptl/core/compat/mixin/iris/MixinIrisProgramUniforms.java`
- **.active()** (7 connections) — `src/main/java/qouteall/imm_ptl/core/compat/iris_compatibility/IrisViewContexts.java`
- **.bindAndAdvance()** (7 connections) — `src/main/java/qouteall/imm_ptl/core/compat/iris_compatibility/IrisViewContexts.java`
- **.current()** (7 connections) — `src/main/java/qouteall/imm_ptl/core/compat/iris_compatibility/IrisViewContexts.java`
- **Temporal** (7 connections) — `src/main/java/qouteall/imm_ptl/core/compat/iris_compatibility/IrisViewContexts.java`
- **.ip_get()** (7 connections) — `src/main/java/qouteall/imm_ptl/core/compat/mixin/iris/MixinIrisMatrixPrevious.java`
- **Binding** (6 connections) — `src/main/java/qouteall/imm_ptl/core/compat/iris_compatibility/IrisViewContexts.java`
- **.onNoHandDepthCaptured()** (5 connections) — `src/main/java/qouteall/imm_ptl/core/compat/iris_compatibility/IrisForegroundMask.java`
- **.dispose()** (5 connections) — `src/main/java/qouteall/imm_ptl/core/compat/iris_compatibility/IrisViewContexts.java`
- **.ip_onReadPosition()** (5 connections) — `src/main/java/qouteall/imm_ptl/core/compat/mixin/iris/MixinIrisCameraPositionTracker.java`
- **.ip_onDestroyPipeline()** (5 connections) — `src/main/java/qouteall/imm_ptl/core/compat/mixin/iris/MixinIrisPipelineManager.java`
- **.slot()** (4 connections) — `src/main/java/qouteall/imm_ptl/core/compat/iris_compatibility/IrisViewContexts.java`
- **.keyOf()** (4 connections) — `src/main/java/qouteall/imm_ptl/core/compat/iris_compatibility/IrisViewContexts.java`
- **.reset()** (4 connections) — `src/main/java/qouteall/imm_ptl/core/compat/iris_compatibility/IrisViewContexts.java`
- **Slot** (4 connections) — `src/main/java/qouteall/imm_ptl/core/compat/iris_compatibility/IrisViewContexts.java`
- **.ip_captureTemporal()** (4 connections) — `src/main/java/qouteall/imm_ptl/core/compat/iris_compatibility/IrisViewContexts.java`
- **.ip_restoreTemporal()** (4 connections) — `src/main/java/qouteall/imm_ptl/core/compat/iris_compatibility/IrisViewContexts.java`
- *... and 33 more nodes in this community*

## Relationships

- [Инъекции миксинов рендера, сборки и совместимости](Инъекции_миксинов_рендера,_сборки_и_совместимости.md) (24 shared connections)
- [Клиентские хуки Minecraft, сети и частиц](Клиентские_хуки_Minecraft,_сети_и_частиц.md) (20 shared connections)
- [Клиентский рендер порталов и телепортация IP](Клиентский_рендер_порталов_и_телепортация_IP.md) (5 shared connections)
- [Сохранение буферов истории кадра Iris (IrisHistoryTargets)](Сохранение_буферов_истории_кадра_Iris_IrisHistoryTargets.md) (5 shared connections)
- [Предметы-инструменты IP и периферия (PortalWandItem)](Предметы-инструменты_IP_и_периферия_PortalWandItem.md) (4 shared connections)
- [Управление измерениями и глобальные порталы IP](Управление_измерениями_и_глобальные_порталы_IP.md) (4 shared connections)
- [Тени и поверхности порталов в Iris (IrisPortalSurface)](Тени_и_поверхности_порталов_в_Iris_IrisPortalSurface.md) (4 shared connections)
- [Хуки привязки GL-шейдеров и диагностика клипа (IplProgramBindHook)](Хуки_привязки_GL-шейдеров_и_диагностика_клипа_IplProgramBindHook.md) (3 shared connections)
- [Управление уравнениями плоскостей среза (IplClipPlanes)](Управление_уравнениями_плоскостей_среза_IplClipPlanes.md) (3 shared connections)
- [Модуль IrisPortalBackdrop](Модуль_IrisPortalBackdrop.md) (3 shared connections)
- [Основной рендерер порталов под шейдеры Iris (IrisPortalRenderer)](Основной_рендерер_порталов_под_шейдеры_Iris_IrisPortalRenderer.md) (2 shared connections)
- [Сущность портала, зеркала и флип корабля (Portal, IplShipFlip)](Сущность_портала,_зеркала_и_флип_корабля_Portal,_IplShipFlip.md) (2 shared connections)

## Source Files

- `src/main/java/qouteall/imm_ptl/core/compat/iris_compatibility/IrisForegroundMask.java`
- `src/main/java/qouteall/imm_ptl/core/compat/iris_compatibility/IrisViewContexts.java`
- `src/main/java/qouteall/imm_ptl/core/compat/mixin/iris/MixinIrisCameraPositionTracker.java`
- `src/main/java/qouteall/imm_ptl/core/compat/mixin/iris/MixinIrisMatrixPrevious.java`
- `src/main/java/qouteall/imm_ptl/core/compat/mixin/iris/MixinIrisPipelineManager.java`
- `src/main/java/qouteall/imm_ptl/core/compat/mixin/iris/MixinIrisProgramUniforms.java`
- `src/main/java/qouteall/imm_ptl/core/compat/mixin/iris/MixinIrisRenderingPipeline.java`
- `src/main/java/qouteall/imm_ptl/core/compat/mixin/iris/MixinIrisSmoothing.java`

## Audit Trail

- EXTRACTED: 171 (90%)
- INFERRED: 20 (10%)
- AMBIGUOUS: 0 (0%)

---

*Part of the graphify knowledge wiki. See [index](index.md) to navigate.*