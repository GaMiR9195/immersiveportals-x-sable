# Интеграция с конвейером рендера Iris (IEIrisNewWorldRenderingPipeline)

> 29 nodes · cohesion 0.10

## Key Concepts

- **net.irisshaders.iris.gl.image.GlImage** (9 connections)
- **net.irisshaders.iris.targets.RenderTargets** (9 connections)
- **IEIrisNewWorldRenderingPipeline** (9 connections) — `src/main/java/qouteall/imm_ptl/core/compat/iris_compatibility/IEIrisNewWorldRenderingPipeline.java`
- **net.irisshaders.iris.gl.buffer.ShaderStorageBufferHolder** (7 connections)
- **net.irisshaders.iris.pathways.CenterDepthSampler** (7 connections)
- **AccessorIrisRenderTargets.java** (7 connections) — `src/main/java/qouteall/imm_ptl/core/compat/mixin/iris/AccessorIrisRenderTargets.java`
- **AccessorIrisShaderStorageBufferHolder.java** (6 connections) — `src/main/java/qouteall/imm_ptl/core/compat/mixin/iris/AccessorIrisShaderStorageBufferHolder.java`
- **.invokeWorldRendering()** (5 connections) — `src/main/java/qouteall/imm_ptl/core/compat/iris_compatibility/ExperimentalIrisPortalRenderer.java`
- **.ip_getStorageBuffers()** (5 connections) — `src/main/java/qouteall/imm_ptl/core/compat/iris_compatibility/IEIrisNewWorldRenderingPipeline.java`
- **AccessorIrisCenterDepthSampler.java** (5 connections) — `src/main/java/qouteall/imm_ptl/core/compat/mixin/iris/AccessorIrisCenterDepthSampler.java`
- **AccessorIrisCenterDepthSampler** (5 connections) — `src/main/java/qouteall/imm_ptl/core/compat/mixin/iris/AccessorIrisCenterDepthSampler.java`
- **AccessorIrisRenderTargets** (5 connections) — `src/main/java/qouteall/imm_ptl/core/compat/mixin/iris/AccessorIrisRenderTargets.java`
- **AccessorIrisShaderStorageBufferHolder** (5 connections) — `src/main/java/qouteall/imm_ptl/core/compat/mixin/iris/AccessorIrisShaderStorageBufferHolder.java`
- **Override** (5 connections)
- **net.irisshaders.iris.gl.buffer.ShaderStorageBuffer** (4 connections)
- **.ip_getCenterDepthSampler()** (4 connections) — `src/main/java/qouteall/imm_ptl/core/compat/iris_compatibility/IEIrisNewWorldRenderingPipeline.java`
- **.ip_setIsRenderingWorld()** (4 connections) — `src/main/java/qouteall/imm_ptl/core/compat/iris_compatibility/IEIrisNewWorldRenderingPipeline.java`
- **.ip_getTargetSettings()** (4 connections) — `src/main/java/qouteall/imm_ptl/core/compat/mixin/iris/AccessorIrisRenderTargets.java`
- **.ip_getBuffers()** (4 connections) — `src/main/java/qouteall/imm_ptl/core/compat/mixin/iris/AccessorIrisShaderStorageBufferHolder.java`
- **.ip_getCenterDepthSampler()** (4 connections) — `src/main/java/qouteall/imm_ptl/core/compat/mixin/iris/MixinIrisRenderingPipeline.java`
- **.ip_getCustomImages()** (4 connections) — `src/main/java/qouteall/imm_ptl/core/compat/mixin/iris/MixinIrisRenderingPipeline.java`
- **.ip_getRenderTargets()** (4 connections) — `src/main/java/qouteall/imm_ptl/core/compat/mixin/iris/MixinIrisRenderingPipeline.java`
- **.ip_getStorageBuffers()** (4 connections) — `src/main/java/qouteall/imm_ptl/core/compat/mixin/iris/MixinIrisRenderingPipeline.java`
- **.ip_getCustomImages()** (3 connections) — `src/main/java/qouteall/imm_ptl/core/compat/iris_compatibility/IEIrisNewWorldRenderingPipeline.java`
- **.ip_getRenderTargets()** (3 connections) — `src/main/java/qouteall/imm_ptl/core/compat/iris_compatibility/IEIrisNewWorldRenderingPipeline.java`
- *... and 4 more nodes in this community*

## Relationships

- [Инъекции миксинов рендера, сборки и совместимости](Инъекции_миксинов_рендера,_сборки_и_совместимости.md) (11 shared connections)
- [Сохранение буферов истории кадра Iris (IrisHistoryTargets)](Сохранение_буферов_истории_кадра_Iris_IrisHistoryTargets.md) (10 shared connections)
- [Клиентские хуки Minecraft, сети и частиц](Клиентские_хуки_Minecraft,_сети_и_частиц.md) (10 shared connections)
- [Хуки привязки GL-шейдеров и диагностика клипа (IplProgramBindHook)](Хуки_привязки_GL-шейдеров_и_диагностика_клипа_IplProgramBindHook.md) (9 shared connections)
- [Вспомогательные структуры и диагностика IPSable](Вспомогательные_структуры_и_диагностика_IPSable.md) (7 shared connections)
- [Аксессоры часов интерполяции, луча посоха и масс](Аксессоры_часов_интерполяции,_луча_посоха_и_масс.md) (6 shared connections)
- [Экспериментальный рендерер порталов для Iris](Экспериментальный_рендерер_порталов_для_Iris.md) (3 shared connections)
- [Клиентский рендер порталов и телепортация IP](Клиентский_рендер_порталов_и_телепортация_IP.md) (2 shared connections)
- [Контексты рендера шейдеров Iris в порталах (IrisViewContexts)](Контексты_рендера_шейдеров_Iris_в_порталах_IrisViewContexts.md) (1 shared connections)
- [Рендер вида сквозь портал во фреймбуфер (WorldRenderInfo)](Рендер_вида_сквозь_портал_во_фреймбуфер_WorldRenderInfo.md) (1 shared connections)

## Source Files

- `src/main/java/qouteall/imm_ptl/core/compat/iris_compatibility/ExperimentalIrisPortalRenderer.java`
- `src/main/java/qouteall/imm_ptl/core/compat/iris_compatibility/IEIrisNewWorldRenderingPipeline.java`
- `src/main/java/qouteall/imm_ptl/core/compat/mixin/iris/AccessorIrisCenterDepthSampler.java`
- `src/main/java/qouteall/imm_ptl/core/compat/mixin/iris/AccessorIrisRenderTargets.java`
- `src/main/java/qouteall/imm_ptl/core/compat/mixin/iris/AccessorIrisShaderStorageBufferHolder.java`
- `src/main/java/qouteall/imm_ptl/core/compat/mixin/iris/MixinIrisRenderingPipeline.java`

## Audit Trail

- EXTRACTED: 88 (88%)
- INFERRED: 12 (12%)
- AMBIGUOUS: 0 (0%)

---

*Part of the graphify knowledge wiki. See [index](index.md) to navigate.*