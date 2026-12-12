# Отладочный режим отрисовки порталов (RendererDebug)

> 14 nodes · cohesion 0.24

## Key Concepts

- **RendererDebug** (14 connections) — `src/main/java/qouteall/imm_ptl/core/render/renderer/RendererDebug.java`
- **.doRenderPortal()** (8 connections) — `src/main/java/qouteall/imm_ptl/core/render/renderer/RendererDebug.java`
- **Override** (7 connections)
- **.testShouldRenderPortal()** (6 connections) — `src/main/java/qouteall/imm_ptl/core/render/renderer/RendererDebug.java`
- **.renderPortals()** (5 connections) — `src/main/java/qouteall/imm_ptl/core/render/renderer/RendererDebug.java`
- **.renderAndGetSampleCountPassed()** (4 connections) — `src/main/java/qouteall/imm_ptl/core/render/QueryManager.java`
- **.onBeforeTranslucentRendering()** (4 connections) — `src/main/java/qouteall/imm_ptl/core/render/renderer/RendererDebug.java`
- **.renderAndGetDoesAnySamplePass()** (3 connections) — `src/main/java/qouteall/imm_ptl/core/render/QueryManager.java`
- **.onAfterTranslucentRendering()** (3 connections) — `src/main/java/qouteall/imm_ptl/core/render/renderer/RendererDebug.java`
- **.renderPortalInEntityRenderer()** (3 connections) — `src/main/java/qouteall/imm_ptl/core/render/renderer/RendererDebug.java`
- **.finishRendering()** (2 connections) — `src/main/java/qouteall/imm_ptl/core/render/renderer/RendererDebug.java`
- **.onHandRenderingEnded()** (2 connections) — `src/main/java/qouteall/imm_ptl/core/render/renderer/RendererDebug.java`
- **.prepareRendering()** (2 connections) — `src/main/java/qouteall/imm_ptl/core/render/renderer/RendererDebug.java`
- **.replaceFrameBufferClearing()** (2 connections) — `src/main/java/qouteall/imm_ptl/core/render/renderer/RendererDebug.java`

## Relationships

- [Клиентский рендер порталов и телепортация IP](Клиентский_рендер_порталов_и_телепортация_IP.md) (6 shared connections)
- [Матрицы камеры и обёртки рендера (GameRenderer, Staff)](Матрицы_камеры_и_обёртки_рендера_GameRenderer,_Staff.md) (5 shared connections)
- [Сущность портала, зеркала и флип корабля (Portal, IplShipFlip)](Сущность_портала,_зеркала_и_флип_корабля_Portal,_IplShipFlip.md) (4 shared connections)
- [Основной рендерер порталов под шейдеры Iris (IrisPortalRenderer)](Основной_рендерер_порталов_под_шейдеры_Iris_IrisPortalRenderer.md) (2 shared connections)
- [Рендер порталов через отдельный фреймбуфер (RendererUsingFrameBuffer)](Рендер_порталов_через_отдельный_фреймбуфер_RendererUsingFrameBuffer.md) (2 shared connections)
- [Рендер вида сквозь портал во фреймбуфер (WorldRenderInfo)](Рендер_вида_сквозь_портал_во_фреймбуфер_WorldRenderInfo.md) (1 shared connections)
- [Режим совместимости рендера порталов с Iris](Режим_совместимости_рендера_порталов_с_Iris.md) (1 shared connections)

## Source Files

- `src/main/java/qouteall/imm_ptl/core/render/QueryManager.java`
- `src/main/java/qouteall/imm_ptl/core/render/renderer/RendererDebug.java`

## Audit Trail

- EXTRACTED: 41 (95%)
- INFERRED: 2 (5%)
- AMBIGUOUS: 0 (0%)

---

*Part of the graphify knowledge wiki. See [index](index.md) to navigate.*