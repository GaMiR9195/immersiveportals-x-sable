# Основной рендерер порталов под шейдеры Iris (IrisPortalRenderer)

> 36 nodes · cohesion 0.10

## Key Concepts

- **IrisPortalRenderer** (25 connections) — `src/main/java/qouteall/imm_ptl/core/compat/iris_compatibility/IrisPortalRenderer.java`
- **.doMainRenderings()** (17 connections) — `src/main/java/qouteall/imm_ptl/core/compat/iris_compatibility/IrisPortalRenderer.java`
- **.checkGlError()** (14 connections) — `src/main/java/qouteall/imm_ptl/core/CHelper.java`
- **Override** (10 connections)
- **NameTagFootprints** (10 connections) — `src/main/java/qouteall/imm_ptl/core/render/NameTagFootprints.java`
- **IrisForegroundMask** (9 connections) — `src/main/java/qouteall/imm_ptl/core/compat/iris_compatibility/IrisForegroundMask.java`
- **.markNameTags()** (8 connections) — `src/main/java/qouteall/imm_ptl/core/compat/iris_compatibility/IrisForegroundMask.java`
- **.begin()** (6 connections) — `src/main/java/qouteall/imm_ptl/core/compat/iris_compatibility/IrisForegroundMask.java`
- **.markHand()** (6 connections) — `src/main/java/qouteall/imm_ptl/core/compat/iris_compatibility/IrisForegroundMask.java`
- **LayerView** (6 connections) — `src/main/java/qouteall/imm_ptl/core/compat/iris_compatibility/IrisPortalRenderer.java`
- **.prepareRendering()** (6 connections) — `src/main/java/qouteall/imm_ptl/core/compat/iris_compatibility/IrisPortalRenderer.java`
- **.getRenderedPortalNum()** (6 connections) — `src/main/java/qouteall/imm_ptl/core/render/context_management/RenderStates.java`
- **Footprint** (6 connections) — `src/main/java/qouteall/imm_ptl/core/render/NameTagFootprints.java`
- **.record()** (6 connections) — `src/main/java/qouteall/imm_ptl/core/render/NameTagFootprints.java`
- **.addVertex()** (5 connections) — `src/main/java/qouteall/imm_ptl/core/compat/iris_compatibility/IrisForegroundMask.java`
- **.end()** (5 connections) — `src/main/java/qouteall/imm_ptl/core/compat/iris_compatibility/IrisForegroundMask.java`
- **.initStencilForLayer()** (5 connections) — `src/main/java/qouteall/imm_ptl/core/compat/iris_compatibility/IrisPortalRenderer.java`
- **.renderPortalSurface()** (5 connections) — `src/main/java/qouteall/imm_ptl/core/compat/iris_compatibility/IrisPortalRenderer.java`
- **.doCheckGlError()** (4 connections) — `src/main/java/qouteall/imm_ptl/core/CHelper.java`
- **.finish()** (4 connections) — `src/main/java/qouteall/imm_ptl/core/compat/iris_compatibility/IrisPortalRenderer.java`
- **.invokeWorldRendering()** (4 connections) — `src/main/java/qouteall/imm_ptl/core/compat/iris_compatibility/IrisPortalRenderer.java`
- **.markNameTags()** (4 connections) — `src/main/java/qouteall/imm_ptl/core/compat/iris_compatibility/IrisPortalRenderer.java`
- **.onBeforeHandRendering()** (4 connections) — `src/main/java/qouteall/imm_ptl/core/compat/iris_compatibility/IrisPortalRenderer.java`
- **.onAfterTranslucentRendering()** (3 connections) — `src/main/java/qouteall/imm_ptl/core/compat/iris_compatibility/IrisPortalRenderer.java`
- **.onBeforeTranslucentRendering()** (3 connections) — `src/main/java/qouteall/imm_ptl/core/compat/iris_compatibility/IrisPortalRenderer.java`
- *... and 11 more nodes in this community*

## Relationships

- [Клиентский рендер порталов и телепортация IP](Клиентский_рендер_порталов_и_телепортация_IP.md) (19 shared connections)
- [Матрицы камеры и обёртки рендера (GameRenderer, Staff)](Матрицы_камеры_и_обёртки_рендера_GameRenderer,_Staff.md) (12 shared connections)
- [Рендер порталов через отдельный фреймбуфер (RendererUsingFrameBuffer)](Рендер_порталов_через_отдельный_фреймбуфер_RendererUsingFrameBuffer.md) (8 shared connections)
- [Режим совместимости рендера порталов с Iris](Режим_совместимости_рендера_порталов_с_Iris.md) (5 shared connections)
- [Переключение миров при рендере и буферы (MixinLevelRenderer)](Переключение_миров_при_рендере_и_буферы_MixinLevelRenderer.md) (3 shared connections)
- [Модуль IrisPortalBackdrop](Модуль_IrisPortalBackdrop.md) (3 shared connections)
- [Сущность портала, зеркала и флип корабля (Portal, IplShipFlip)](Сущность_портала,_зеркала_и_флип_корабля_Portal,_IplShipFlip.md) (3 shared connections)
- [Отладочный режим отрисовки порталов (RendererDebug)](Отладочный_режим_отрисовки_порталов_RendererDebug.md) (2 shared connections)
- [Контексты рендера шейдеров Iris в порталах (IrisViewContexts)](Контексты_рендера_шейдеров_Iris_в_порталах_IrisViewContexts.md) (2 shared connections)
- [Управление уравнениями плоскостей среза (IplClipPlanes)](Управление_уравнениями_плоскостей_среза_IplClipPlanes.md) (2 shared connections)
- [Рендер порталов через трафарет буфера (RendererUsingStencil)](Рендер_порталов_через_трафарет_буфера_RendererUsingStencil.md) (2 shared connections)
- [Клиентские хуки Minecraft, сети и частиц](Клиентские_хуки_Minecraft,_сети_и_частиц.md) (1 shared connections)

## Source Files

- `src/main/java/qouteall/imm_ptl/core/CHelper.java`
- `src/main/java/qouteall/imm_ptl/core/compat/iris_compatibility/IrisForegroundMask.java`
- `src/main/java/qouteall/imm_ptl/core/compat/iris_compatibility/IrisPortalRenderer.java`
- `src/main/java/qouteall/imm_ptl/core/render/NameTagFootprints.java`
- `src/main/java/qouteall/imm_ptl/core/render/context_management/PortalRendering.java`
- `src/main/java/qouteall/imm_ptl/core/render/context_management/RenderStates.java`

## Audit Trail

- EXTRACTED: 136 (99%)
- INFERRED: 2 (1%)
- AMBIGUOUS: 0 (0%)

---

*Part of the graphify knowledge wiki. See [index](index.md) to navigate.*