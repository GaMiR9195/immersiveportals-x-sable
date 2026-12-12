# Рендер порталов через отдельный фреймбуфер (RendererUsingFrameBuffer)

> 26 nodes · cohesion 0.15

## Key Concepts

- **.renderPortalArea()** (22 connections) — `src/main/java/qouteall/imm_ptl/core/render/ViewAreaRenderer.java`
- **RendererUsingFrameBuffer** (19 connections) — `src/main/java/qouteall/imm_ptl/core/render/renderer/RendererUsingFrameBuffer.java`
- **.glDisable()** (14 connections) — `tests/gl/fixtures/org/lwjgl/opengl/GL11.java`
- **.draw()** (13 connections) — `src/main/java/qouteall/imm_ptl/core/render/PortalFogOverlay.java`
- **.doRenderPortal()** (13 connections) — `src/main/java/qouteall/imm_ptl/core/render/renderer/RendererUsingFrameBuffer.java`
- **.setIsStencilEnabled()** (10 connections) — `src/main/java/qouteall/imm_ptl/core/compat/IPPortingLibCompat.java`
- **.doRenderPortal()** (10 connections) — `src/main/java/qouteall/imm_ptl/core/compat/iris_compatibility/IrisPortalRenderer.java`
- **.tryRenderViewAreaInDeferredBufferAndIncreaseStencil()** (9 connections) — `src/main/java/qouteall/imm_ptl/core/compat/iris_compatibility/IrisPortalRenderer.java`
- **.glEnable()** (8 connections) — `tests/gl/fixtures/org/lwjgl/opengl/GL11.java`
- **.disableDepthClamp()** (7 connections) — `src/main/java/qouteall/imm_ptl/core/CHelper.java`
- **.enableDepthClamp()** (7 connections) — `src/main/java/qouteall/imm_ptl/core/CHelper.java`
- **.getIsStencilEnabled()** (7 connections) — `src/main/java/qouteall/imm_ptl/core/compat/IPPortingLibCompat.java`
- **Override** (7 connections)
- **.renderPortals()** (6 connections) — `src/main/java/qouteall/imm_ptl/core/render/renderer/RendererUsingFrameBuffer.java`
- **.testShouldRenderPortal()** (6 connections) — `src/main/java/qouteall/imm_ptl/core/render/renderer/RendererUsingFrameBuffer.java`
- **.prepareRendering()** (5 connections) — `src/main/java/qouteall/imm_ptl/core/compat/iris_compatibility/ExperimentalIrisPortalRenderer.java`
- **.prepareRendering()** (5 connections) — `src/main/java/qouteall/imm_ptl/core/render/renderer/RendererUsingFrameBuffer.java`
- **.prepareRendering()** (5 connections) — `src/main/java/qouteall/imm_ptl/core/render/renderer/RendererUsingStencil.java`
- **.setEnabled()** (4 connections) — `src/main/java/ipl/sable/render/IplProgramBindHook.java`
- **.onBeforeTranslucentRendering()** (4 connections) — `src/main/java/qouteall/imm_ptl/core/render/renderer/RendererUsingFrameBuffer.java`
- **.limitToStencil()** (3 connections) — `src/main/java/qouteall/imm_ptl/core/compat/iris_compatibility/IrisPortalRenderer.java`
- **.onAfterTranslucentRendering()** (3 connections) — `src/main/java/qouteall/imm_ptl/core/render/renderer/RendererUsingFrameBuffer.java`
- **.renderPortalInEntityRenderer()** (3 connections) — `src/main/java/qouteall/imm_ptl/core/render/renderer/RendererUsingFrameBuffer.java`
- **.finishRendering()** (2 connections) — `src/main/java/qouteall/imm_ptl/core/render/renderer/RendererUsingFrameBuffer.java`
- **.onHandRenderingEnded()** (2 connections) — `src/main/java/qouteall/imm_ptl/core/render/renderer/RendererUsingFrameBuffer.java`
- *... and 1 more nodes in this community*

## Relationships

- [Клиентский рендер порталов и телепортация IP](Клиентский_рендер_порталов_и_телепортация_IP.md) (16 shared connections)
- [Матрицы камеры и обёртки рендера (GameRenderer, Staff)](Матрицы_камеры_и_обёртки_рендера_GameRenderer,_Staff.md) (13 shared connections)
- [Сущность портала, зеркала и флип корабля (Portal, IplShipFlip)](Сущность_портала,_зеркала_и_флип_корабля_Portal,_IplShipFlip.md) (11 shared connections)
- [Рендер порталов через трафарет буфера (RendererUsingStencil)](Рендер_порталов_через_трафарет_буфера_RendererUsingStencil.md) (11 shared connections)
- [Режим совместимости рендера порталов с Iris](Режим_совместимости_рендера_порталов_с_Iris.md) (10 shared connections)
- [Основной рендерер порталов под шейдеры Iris (IrisPortalRenderer)](Основной_рендерер_порталов_под_шейдеры_Iris_IrisPortalRenderer.md) (8 shared connections)
- [Управление уравнениями плоскостей среза (IplClipPlanes)](Управление_уравнениями_плоскостей_среза_IplClipPlanes.md) (6 shared connections)
- [Экспериментальный рендерер порталов для Iris](Экспериментальный_рендерер_порталов_для_Iris.md) (5 shared connections)
- [Мост вызовов при активном моде Iris (IrisInterface)](Мост_вызовов_при_активном_моде_Iris_IrisInterface.md) (2 shared connections)
- [Управление буферами трафарета в RenderTarget](Управление_буферами_трафарета_в_RenderTarget.md) (2 shared connections)
- [Рендер вида сквозь портал во фреймбуфер (WorldRenderInfo)](Рендер_вида_сквозь_портал_во_фреймбуфер_WorldRenderInfo.md) (2 shared connections)
- [Разрушаемые и Незер-порталы (BreakablePortalEntity)](Разрушаемые_и_Незер-порталы_BreakablePortalEntity.md) (2 shared connections)

## Source Files

- `src/main/java/ipl/sable/render/IplProgramBindHook.java`
- `src/main/java/qouteall/imm_ptl/core/CHelper.java`
- `src/main/java/qouteall/imm_ptl/core/compat/IPPortingLibCompat.java`
- `src/main/java/qouteall/imm_ptl/core/compat/iris_compatibility/ExperimentalIrisPortalRenderer.java`
- `src/main/java/qouteall/imm_ptl/core/compat/iris_compatibility/IrisPortalRenderer.java`
- `src/main/java/qouteall/imm_ptl/core/render/PortalFogOverlay.java`
- `src/main/java/qouteall/imm_ptl/core/render/ViewAreaRenderer.java`
- `src/main/java/qouteall/imm_ptl/core/render/renderer/RendererUsingFrameBuffer.java`
- `src/main/java/qouteall/imm_ptl/core/render/renderer/RendererUsingStencil.java`
- `tests/gl/fixtures/org/lwjgl/opengl/GL11.java`

## Audit Trail

- EXTRACTED: 136 (93%)
- INFERRED: 10 (7%)
- AMBIGUOUS: 0 (0%)

---

*Part of the graphify knowledge wiki. See [index](index.md) to navigate.*