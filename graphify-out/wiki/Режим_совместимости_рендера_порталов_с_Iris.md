# Режим совместимости рендера порталов с Iris

> 29 nodes · cohesion 0.10

## Key Concepts

- **IrisCompatibilityPortalRenderer** (18 connections) — `src/main/java/qouteall/imm_ptl/core/compat/iris_compatibility/IrisCompatibilityPortalRenderer.java`
- **.getPortalsToRender()** (14 connections) — `src/main/java/qouteall/imm_ptl/core/render/renderer/PortalRenderer.java`
- **.doRenderPortal()** (10 connections) — `src/main/java/qouteall/imm_ptl/core/compat/iris_compatibility/IrisCompatibilityPortalRenderer.java`
- **Override** (9 connections)
- **.onBeforeHandRendering()** (8 connections) — `src/main/java/qouteall/imm_ptl/core/compat/iris_compatibility/IrisCompatibilityPortalRenderer.java`
- **.renderWorldNew()** (8 connections) — `src/main/java/qouteall/imm_ptl/core/render/MyGameRenderer.java`
- **.drawScreenFrameBuffer()** (7 connections) — `src/main/java/qouteall/imm_ptl/core/render/MyRenderHelper.java`
- **.testShouldRenderPortal()** (6 connections) — `src/main/java/qouteall/imm_ptl/core/compat/iris_compatibility/IrisCompatibilityPortalRenderer.java`
- **IPIrisHelper** (5 connections) — `src/main/java/qouteall/imm_ptl/core/compat/iris_compatibility/IPIrisHelper.java`
- **.renderPortals()** (5 connections) — `src/main/java/qouteall/imm_ptl/core/compat/iris_compatibility/IrisCompatibilityPortalRenderer.java`
- **.renderPortals()** (5 connections) — `src/main/java/qouteall/imm_ptl/core/compat/iris_compatibility/IrisPortalRenderer.java`
- **.invokeWorldRendering()** (4 connections) — `src/main/java/qouteall/imm_ptl/core/compat/iris_compatibility/IrisCompatibilityPortalRenderer.java`
- **.onBeforeTranslucentRendering()** (4 connections) — `src/main/java/qouteall/imm_ptl/core/compat/iris_compatibility/IrisCompatibilityPortalRenderer.java`
- **.prepareRendering()** (4 connections) — `src/main/java/qouteall/imm_ptl/core/compat/iris_compatibility/IrisCompatibilityPortalRenderer.java`
- **.begin()** (4 connections) — `src/main/java/qouteall/imm_ptl/core/render/PortalScreenCulling.java`
- **.prepare()** (4 connections) — `src/main/java/qouteall/imm_ptl/core/render/SecondaryFrameBuffer.java`
- **.copyColor()** (3 connections) — `src/main/java/qouteall/imm_ptl/core/compat/iris_compatibility/IPIrisHelper.java`
- **.newCopyDepthStencil()** (3 connections) — `src/main/java/qouteall/imm_ptl/core/compat/iris_compatibility/IPIrisHelper.java`
- **.finishRendering()** (3 connections) — `src/main/java/qouteall/imm_ptl/core/compat/iris_compatibility/IrisCompatibilityPortalRenderer.java`
- **.onAfterTranslucentRendering()** (3 connections) — `src/main/java/qouteall/imm_ptl/core/compat/iris_compatibility/IrisCompatibilityPortalRenderer.java`
- **.renderPortalInEntityRenderer()** (3 connections) — `src/main/java/qouteall/imm_ptl/core/compat/iris_compatibility/IrisCompatibilityPortalRenderer.java`
- **.prepare()** (3 connections) — `src/main/java/qouteall/imm_ptl/core/render/SecondaryFrameBuffer.java`
- **.copyDepthStencil()** (2 connections) — `src/main/java/qouteall/imm_ptl/core/compat/iris_compatibility/IPIrisHelper.java`
- **.onHandRenderingEnded()** (2 connections) — `src/main/java/qouteall/imm_ptl/core/compat/iris_compatibility/IrisCompatibilityPortalRenderer.java`
- **.replaceFrameBufferClearing()** (2 connections) — `src/main/java/qouteall/imm_ptl/core/compat/iris_compatibility/IrisCompatibilityPortalRenderer.java`
- *... and 4 more nodes in this community*

## Relationships

- [Клиентский рендер порталов и телепортация IP](Клиентский_рендер_порталов_и_телепортация_IP.md) (16 shared connections)
- [Матрицы камеры и обёртки рендера (GameRenderer, Staff)](Матрицы_камеры_и_обёртки_рендера_GameRenderer,_Staff.md) (10 shared connections)
- [Рендер порталов через отдельный фреймбуфер (RendererUsingFrameBuffer)](Рендер_порталов_через_отдельный_фреймбуфер_RendererUsingFrameBuffer.md) (10 shared connections)
- [Сущность портала, зеркала и флип корабля (Portal, IplShipFlip)](Сущность_портала,_зеркала_и_флип_корабля_Portal,_IplShipFlip.md) (5 shared connections)
- [Основной рендерер порталов под шейдеры Iris (IrisPortalRenderer)](Основной_рендерер_порталов_под_шейдеры_Iris_IrisPortalRenderer.md) (5 shared connections)
- [Рендер вида сквозь портал во фреймбуфер (WorldRenderInfo)](Рендер_вида_сквозь_портал_во_фреймбуфер_WorldRenderInfo.md) (2 shared connections)
- [Утилиты отрисовки фреймбуферов на экран (MyRenderHelper)](Утилиты_отрисовки_фреймбуферов_на_экран_MyRenderHelper.md) (2 shared connections)
- [Экранное отсечение и секции апертуры портала (PortalScreenCulling)](Экранное_отсечение_и_секции_апертуры_портала_PortalScreenCulling.md) (2 shared connections)
- [Хуки привязки GL-шейдеров и диагностика клипа (IplProgramBindHook)](Хуки_привязки_GL-шейдеров_и_диагностика_клипа_IplProgramBindHook.md) (1 shared connections)
- [Видимость порталов и аппаратные GL-запросы (PortalRenderInfo)](Видимость_порталов_и_аппаратные_GL-запросы_PortalRenderInfo.md) (1 shared connections)
- [Переключение миров при рендере и буферы (MixinLevelRenderer)](Переключение_миров_при_рендере_и_буферы_MixinLevelRenderer.md) (1 shared connections)
- [Контексты рендера шейдеров Iris в порталах (IrisViewContexts)](Контексты_рендера_шейдеров_Iris_в_порталах_IrisViewContexts.md) (1 shared connections)

## Source Files

- `src/main/java/qouteall/imm_ptl/core/compat/iris_compatibility/IPIrisHelper.java`
- `src/main/java/qouteall/imm_ptl/core/compat/iris_compatibility/IrisCompatibilityPortalRenderer.java`
- `src/main/java/qouteall/imm_ptl/core/compat/iris_compatibility/IrisPortalRenderer.java`
- `src/main/java/qouteall/imm_ptl/core/render/MyGameRenderer.java`
- `src/main/java/qouteall/imm_ptl/core/render/MyRenderHelper.java`
- `src/main/java/qouteall/imm_ptl/core/render/PortalScreenCulling.java`
- `src/main/java/qouteall/imm_ptl/core/render/SecondaryFrameBuffer.java`
- `src/main/java/qouteall/imm_ptl/core/render/context_management/WorldRenderInfo.java`
- `src/main/java/qouteall/imm_ptl/core/render/renderer/PortalRenderer.java`

## Audit Trail

- EXTRACTED: 95 (91%)
- INFERRED: 9 (9%)
- AMBIGUOUS: 0 (0%)

---

*Part of the graphify knowledge wiki. See [index](index.md) to navigate.*