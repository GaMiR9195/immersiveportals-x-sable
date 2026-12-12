# Экспериментальный рендерер порталов для Iris

> 20 nodes · cohesion 0.21

## Key Concepts

- **ExperimentalIrisPortalRenderer** (26 connections) — `src/main/java/qouteall/imm_ptl/core/compat/iris_compatibility/ExperimentalIrisPortalRenderer.java`
- **.doRenderPortal()** (12 connections) — `src/main/java/qouteall/imm_ptl/core/compat/iris_compatibility/ExperimentalIrisPortalRenderer.java`
- **Override** (9 connections)
- **.renderPortals()** (7 connections) — `src/main/java/qouteall/imm_ptl/core/compat/iris_compatibility/ExperimentalIrisPortalRenderer.java`
- **.renderPortalViewAreaToStencil()** (6 connections) — `src/main/java/qouteall/imm_ptl/core/compat/iris_compatibility/ExperimentalIrisPortalRenderer.java`
- **.restoreDepthOfPortalViewArea()** (6 connections) — `src/main/java/qouteall/imm_ptl/core/compat/iris_compatibility/ExperimentalIrisPortalRenderer.java`
- **.setStencilStateForWorldRendering()** (6 connections) — `src/main/java/qouteall/imm_ptl/core/compat/iris_compatibility/ExperimentalIrisPortalRenderer.java`
- **.clearDepthOfThePortalViewArea()** (5 connections) — `src/main/java/qouteall/imm_ptl/core/compat/iris_compatibility/ExperimentalIrisPortalRenderer.java`
- **.onBeginIrisTranslucentRendering()** (5 connections) — `src/main/java/qouteall/imm_ptl/core/compat/iris_compatibility/ExperimentalIrisPortalRenderer.java`
- **.clampStencilValue()** (4 connections) — `src/main/java/qouteall/imm_ptl/core/compat/iris_compatibility/ExperimentalIrisPortalRenderer.java`
- **.doPortalRendering()** (4 connections) — `src/main/java/qouteall/imm_ptl/core/compat/iris_compatibility/ExperimentalIrisPortalRenderer.java`
- **.finishRendering()** (3 connections) — `src/main/java/qouteall/imm_ptl/core/compat/iris_compatibility/ExperimentalIrisPortalRenderer.java`
- **.myFinishRendering()** (3 connections) — `src/main/java/qouteall/imm_ptl/core/compat/iris_compatibility/ExperimentalIrisPortalRenderer.java`
- **.onAfterIrisDeferredCompositeRendering()** (3 connections) — `src/main/java/qouteall/imm_ptl/core/compat/iris_compatibility/ExperimentalIrisPortalRenderer.java`
- **.onAfterTranslucentRendering()** (3 connections) — `src/main/java/qouteall/imm_ptl/core/compat/iris_compatibility/ExperimentalIrisPortalRenderer.java`
- **.onBeforeTranslucentRendering()** (3 connections) — `src/main/java/qouteall/imm_ptl/core/compat/iris_compatibility/ExperimentalIrisPortalRenderer.java`
- **.renderPortalInEntityRenderer()** (3 connections) — `src/main/java/qouteall/imm_ptl/core/compat/iris_compatibility/ExperimentalIrisPortalRenderer.java`
- **.init()** (2 connections) — `src/main/java/qouteall/imm_ptl/core/compat/iris_compatibility/ExperimentalIrisPortalRenderer.java`
- **.onHandRenderingEnded()** (2 connections) — `src/main/java/qouteall/imm_ptl/core/compat/iris_compatibility/ExperimentalIrisPortalRenderer.java`
- **.replaceFrameBufferClearing()** (2 connections) — `src/main/java/qouteall/imm_ptl/core/compat/iris_compatibility/ExperimentalIrisPortalRenderer.java`

## Relationships

- [Матрицы камеры и обёртки рендера (GameRenderer, Staff)](Матрицы_камеры_и_обёртки_рендера_GameRenderer,_Staff.md) (8 shared connections)
- [Рендер порталов через отдельный фреймбуфер (RendererUsingFrameBuffer)](Рендер_порталов_через_отдельный_фреймбуфер_RendererUsingFrameBuffer.md) (5 shared connections)
- [Сущность портала, зеркала и флип корабля (Portal, IplShipFlip)](Сущность_портала,_зеркала_и_флип_корабля_Portal,_IplShipFlip.md) (5 shared connections)
- [Клиентский рендер порталов и телепортация IP](Клиентский_рендер_порталов_и_телепортация_IP.md) (3 shared connections)
- [Интеграция с конвейером рендера Iris (IEIrisNewWorldRenderingPipeline)](Интеграция_с_конвейером_рендера_Iris_IEIrisNewWorldRenderingPipeline.md) (3 shared connections)
- [Утилиты отрисовки фреймбуферов на экран (MyRenderHelper)](Утилиты_отрисовки_фреймбуферов_на_экран_MyRenderHelper.md) (2 shared connections)
- [Миксины контейнеров, инвентарей и отправки чанков](Миксины_контейнеров,_инвентарей_и_отправки_чанков.md) (1 shared connections)
- [Инъекции миксинов рендера, сборки и совместимости](Инъекции_миксинов_рендера,_сборки_и_совместимости.md) (1 shared connections)
- [Базовые утилиты и ядро Immersive Portals (Helper, McHelper)](Базовые_утилиты_и_ядро_Immersive_Portals_Helper,_McHelper.md) (1 shared connections)
- [Рендер порталов через трафарет буфера (RendererUsingStencil)](Рендер_порталов_через_трафарет_буфера_RendererUsingStencil.md) (1 shared connections)
- [Видимость порталов и аппаратные GL-запросы (PortalRenderInfo)](Видимость_порталов_и_аппаратные_GL-запросы_PortalRenderInfo.md) (1 shared connections)
- [Рендер вида сквозь портал во фреймбуфер (WorldRenderInfo)](Рендер_вида_сквозь_портал_во_фреймбуфер_WorldRenderInfo.md) (1 shared connections)

## Source Files

- `src/main/java/qouteall/imm_ptl/core/compat/iris_compatibility/ExperimentalIrisPortalRenderer.java`

## Audit Trail

- EXTRACTED: 71 (96%)
- INFERRED: 3 (4%)
- AMBIGUOUS: 0 (0%)

---

*Part of the graphify knowledge wiki. See [index](index.md) to navigate.*