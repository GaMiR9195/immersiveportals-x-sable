# Рендер порталов через трафарет буфера (RendererUsingStencil)

> 28 nodes · cohesion 0.15

## Key Concepts

- **RendererUsingStencil** (28 connections) — `src/main/java/qouteall/imm_ptl/core/render/renderer/RendererUsingStencil.java`
- **.doRenderPortal()** (14 connections) — `src/main/java/qouteall/imm_ptl/core/render/renderer/RendererUsingStencil.java`
- **PortalFogOverlay** (12 connections) — `src/main/java/qouteall/imm_ptl/core/render/PortalFogOverlay.java`
- **Fog** (11 connections) — `src/main/java/qouteall/imm_ptl/core/render/PortalFogOverlay.java`
- **.doPortalRendering()** (8 connections) — `src/main/java/qouteall/imm_ptl/core/render/renderer/RendererUsingStencil.java`
- **Override** (7 connections)
- **.restoreDepthOfPortalViewArea()** (6 connections) — `src/main/java/qouteall/imm_ptl/core/render/renderer/RendererUsingStencil.java`
- **.current()** (5 connections) — `src/main/java/qouteall/imm_ptl/core/render/PortalFogOverlay.java`
- **.onLevelFogSetUp()** (5 connections) — `src/main/java/qouteall/imm_ptl/core/render/PortalFogOverlay.java`
- **.clearDepthOfThePortalViewArea()** (5 connections) — `src/main/java/qouteall/imm_ptl/core/render/renderer/RendererUsingStencil.java`
- **.renderPortals()** (5 connections) — `src/main/java/qouteall/imm_ptl/core/render/renderer/RendererUsingStencil.java`
- **.renderPortalViewAreaToStencil()** (5 connections) — `src/main/java/qouteall/imm_ptl/core/render/renderer/RendererUsingStencil.java`
- **.setStencilStateForWorldRendering()** (5 connections) — `src/main/java/qouteall/imm_ptl/core/render/renderer/RendererUsingStencil.java`
- **.shouldSkipRenderingInsideFuseViewPortal()** (5 connections) — `src/main/java/qouteall/imm_ptl/core/render/renderer/RendererUsingStencil.java`
- **.onBeforeTranslucentRendering()** (4 connections) — `src/main/java/qouteall/imm_ptl/core/render/renderer/RendererUsingStencil.java`
- **.shaderPackViewFog()** (3 connections) — `src/main/java/qouteall/imm_ptl/core/render/PortalFogOverlay.java`
- **.withAdaptedWaterFog()** (3 connections) — `src/main/java/qouteall/imm_ptl/core/render/PortalFogOverlay.java`
- **.clampStencilValue()** (3 connections) — `src/main/java/qouteall/imm_ptl/core/render/renderer/RendererUsingStencil.java`
- **.myFinishRendering()** (3 connections) — `src/main/java/qouteall/imm_ptl/core/render/renderer/RendererUsingStencil.java`
- **.onAfterTranslucentRendering()** (3 connections) — `src/main/java/qouteall/imm_ptl/core/render/renderer/RendererUsingStencil.java`
- **.renderPortalInEntityRenderer()** (3 connections) — `src/main/java/qouteall/imm_ptl/core/render/renderer/RendererUsingStencil.java`
- **.setStencilLimitation()** (3 connections) — `src/main/java/qouteall/imm_ptl/core/render/renderer/RendererUsingStencil.java`
- **.setViewFog()** (3 connections) — `src/main/java/qouteall/imm_ptl/core/render/renderer/RendererUsingStencil.java`
- **.viewFog()** (3 connections) — `src/main/java/qouteall/imm_ptl/core/render/renderer/RendererUsingStencil.java`
- **.isVisible()** (2 connections) — `src/main/java/qouteall/imm_ptl/core/render/PortalFogOverlay.java`
- *... and 3 more nodes in this community*

## Relationships

- [Клиентский рендер порталов и телепортация IP](Клиентский_рендер_порталов_и_телепортация_IP.md) (11 shared connections)
- [Рендер порталов через отдельный фреймбуфер (RendererUsingFrameBuffer)](Рендер_порталов_через_отдельный_фреймбуфер_RendererUsingFrameBuffer.md) (11 shared connections)
- [Матрицы камеры и обёртки рендера (GameRenderer, Staff)](Матрицы_камеры_и_обёртки_рендера_GameRenderer,_Staff.md) (8 shared connections)
- [Сущность портала, зеркала и флип корабля (Portal, IplShipFlip)](Сущность_портала,_зеркала_и_флип_корабля_Portal,_IplShipFlip.md) (6 shared connections)
- [Основной рендерер порталов под шейдеры Iris (IrisPortalRenderer)](Основной_рендерер_порталов_под_шейдеры_Iris_IrisPortalRenderer.md) (2 shared connections)
- [Хуки взаимодействия игрока с блоками и освещения Flywheel](Хуки_взаимодействия_игрока_с_блоками_и_освещения_Flywheel.md) (2 shared connections)
- [Утилиты отрисовки фреймбуферов на экран (MyRenderHelper)](Утилиты_отрисовки_фреймбуферов_на_экран_MyRenderHelper.md) (2 shared connections)
- [Мост вызовов при активном моде Iris (IrisInterface)](Мост_вызовов_при_активном_моде_Iris_IrisInterface.md) (1 shared connections)
- [Кэш OpenGL-ресурсов для вложенных проходов порталов](Кэш_OpenGL-ресурсов_для_вложенных_проходов_порталов.md) (1 shared connections)
- [Видимость порталов и аппаратные GL-запросы (PortalRenderInfo)](Видимость_порталов_и_аппаратные_GL-запросы_PortalRenderInfo.md) (1 shared connections)
- [Рендер вида сквозь портал во фреймбуфер (WorldRenderInfo)](Рендер_вида_сквозь_портал_во_фреймбуфер_WorldRenderInfo.md) (1 shared connections)
- [Режим совместимости рендера порталов с Iris](Режим_совместимости_рендера_порталов_с_Iris.md) (1 shared connections)

## Source Files

- `src/main/java/qouteall/imm_ptl/core/render/PortalFogOverlay.java`
- `src/main/java/qouteall/imm_ptl/core/render/renderer/RendererUsingStencil.java`

## Audit Trail

- EXTRACTED: 100 (96%)
- INFERRED: 4 (4%)
- AMBIGUOUS: 0 (0%)

---

*Part of the graphify knowledge wiki. See [index](index.md) to navigate.*