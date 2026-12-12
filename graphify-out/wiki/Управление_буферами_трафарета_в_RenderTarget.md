# Управление буферами трафарета в RenderTarget

> 26 nodes · cohesion 0.15

## Key Concepts

- **MixinRenderTarget.java** (24 connections) — `src/main/java/qouteall/imm_ptl/core/mixin/client/render/framebuffer/MixinRenderTarget.java`
- **MixinMainTarget.java** (17 connections) — `src/main/java/qouteall/imm_ptl/core/mixin/client/render/framebuffer/MixinMainTarget.java`
- **MixinRenderTarget** (11 connections) — `src/main/java/qouteall/imm_ptl/core/mixin/client/render/framebuffer/MixinRenderTarget.java`
- **IEFrameBuffer** (7 connections) — `src/main/java/qouteall/imm_ptl/core/ducks/IEFrameBuffer.java`
- **MixinMainTarget** (7 connections) — `src/main/java/qouteall/imm_ptl/core/mixin/client/render/framebuffer/MixinMainTarget.java`
- **org.spongepowered.asm.mixin.injection.invoke.arg.Args** (6 connections)
- **org.spongepowered.asm.mixin.injection.ModifyArgs** (6 connections)
- **.ip_getIsStencilBufferEnabled()** (5 connections) — `src/main/java/qouteall/imm_ptl/core/ducks/IEFrameBuffer.java`
- **.modifyFrameBufferTexture2d()** (4 connections) — `src/main/java/qouteall/imm_ptl/core/mixin/client/render/framebuffer/MixinMainTarget.java`
- **.modifyTexImage2D()** (4 connections) — `src/main/java/qouteall/imm_ptl/core/mixin/client/render/framebuffer/MixinMainTarget.java`
- **.ip_setIsStencilBufferEnabledAndReload()** (4 connections) — `src/main/java/qouteall/imm_ptl/core/mixin/client/render/framebuffer/MixinRenderTarget.java`
- **gl30c** (3 connections)
- **.ip_setIsStencilBufferEnabledAndReload()** (3 connections) — `src/main/java/qouteall/imm_ptl/core/ducks/IEFrameBuffer.java`
- **.ip_getIsStencilBufferEnabled()** (3 connections) — `src/main/java/qouteall/imm_ptl/core/mixin/client/render/framebuffer/MixinRenderTarget.java`
- **.modifyFrameBufferTexture2D()** (3 connections) — `src/main/java/qouteall/imm_ptl/core/mixin/client/render/framebuffer/MixinRenderTarget.java`
- **.modifyTexImage2D()** (3 connections) — `src/main/java/qouteall/imm_ptl/core/mixin/client/render/framebuffer/MixinRenderTarget.java`
- **.resize()** (3 connections) — `src/main/java/qouteall/imm_ptl/core/mixin/client/render/framebuffer/MixinRenderTarget.java`
- **arbframebufferobject** (2 connections)
- **com.mojang.blaze3d.pipeline.MainTarget** (2 connections)
- **gl_depth24_stencil8** (2 connections)
- **gl_depth32f_stencil8** (2 connections)
- **gl_depth_component** (2 connections)
- **gl_float_32_unsigned_int_24_8_rev** (2 connections)
- **Override** (2 connections)
- **IEFrameBuffer.java** (1 connections) — `src/main/java/qouteall/imm_ptl/core/ducks/IEFrameBuffer.java`
- *... and 1 more nodes in this community*

## Relationships

- [Клиентский рендер порталов и телепортация IP](Клиентский_рендер_порталов_и_телепортация_IP.md) (13 shared connections)
- [Инъекции миксинов рендера, сборки и совместимости](Инъекции_миксинов_рендера,_сборки_и_совместимости.md) (6 shared connections)
- [Хуки привязки GL-шейдеров и диагностика клипа (IplProgramBindHook)](Хуки_привязки_GL-шейдеров_и_диагностика_клипа_IplProgramBindHook.md) (5 shared connections)
- [Клиентские хуки Minecraft, сети и частиц](Клиентские_хуки_Minecraft,_сети_и_частиц.md) (4 shared connections)
- [Рендер порталов через отдельный фреймбуфер (RendererUsingFrameBuffer)](Рендер_порталов_через_отдельный_фреймбуфер_RendererUsingFrameBuffer.md) (2 shared connections)
- [Маршрутизация плотов между измерениями и масштаб Pocket Sized](Маршрутизация_плотов_между_измерениями_и_масштаб_Pocket_Sized.md) (2 shared connections)
- [Базовые утилиты и ядро Immersive Portals (Helper, McHelper)](Базовые_утилиты_и_ядро_Immersive_Portals_Helper,_McHelper.md) (1 shared connections)

## Source Files

- `src/main/java/qouteall/imm_ptl/core/ducks/IEFrameBuffer.java`
- `src/main/java/qouteall/imm_ptl/core/mixin/client/render/framebuffer/MixinMainTarget.java`
- `src/main/java/qouteall/imm_ptl/core/mixin/client/render/framebuffer/MixinRenderTarget.java`

## Audit Trail

- EXTRACTED: 75 (93%)
- INFERRED: 6 (7%)
- AMBIGUOUS: 0 (0%)

---

*Part of the graphify knowledge wiki. See [index](index.md) to navigate.*