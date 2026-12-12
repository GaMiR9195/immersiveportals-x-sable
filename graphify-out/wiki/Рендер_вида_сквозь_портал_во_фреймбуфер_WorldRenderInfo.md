# Рендер вида сквозь портал во фреймбуфер (WorldRenderInfo)

> 22 nodes · cohesion 0.22

## Key Concepts

- **.renderPortalContent()** (22 connections) — `src/main/java/qouteall/imm_ptl/core/render/renderer/PortalRenderer.java`
- **.render()** (21 connections) — `src/main/java/qouteall/imm_ptl/core/api/example/ExampleGuiPortalRendering.java`
- **.renderCrossPortalView()** (20 connections) — `src/main/java/qouteall/imm_ptl/core/render/CrossPortalViewRendering.java`
- **Builder** (18 connections) — `src/main/java/qouteall/imm_ptl/core/render/context_management/WorldRenderInfo.java`
- **.invokeWorldRendering()** (7 connections) — `src/main/java/qouteall/imm_ptl/core/render/renderer/PortalRenderer.java`
- **.build()** (6 connections) — `src/main/java/qouteall/imm_ptl/core/render/context_management/WorldRenderInfo.java`
- **.WorldRenderInfo()** (6 connections) — `src/main/java/qouteall/imm_ptl/core/render/context_management/WorldRenderInfo.java`
- **.setCameraPos()** (5 connections) — `src/main/java/qouteall/imm_ptl/core/render/context_management/WorldRenderInfo.java`
- **.setCameraTransformation()** (5 connections) — `src/main/java/qouteall/imm_ptl/core/render/context_management/WorldRenderInfo.java`
- **.setWorld()** (5 connections) — `src/main/java/qouteall/imm_ptl/core/render/context_management/WorldRenderInfo.java`
- **.setDescription()** (4 connections) — `src/main/java/qouteall/imm_ptl/core/render/context_management/WorldRenderInfo.java`
- **.setDoRenderHand()** (4 connections) — `src/main/java/qouteall/imm_ptl/core/render/context_management/WorldRenderInfo.java`
- **.setEnableViewBobbing()** (4 connections) — `src/main/java/qouteall/imm_ptl/core/render/context_management/WorldRenderInfo.java`
- **.setOverwriteCameraTransformation()** (4 connections) — `src/main/java/qouteall/imm_ptl/core/render/context_management/WorldRenderInfo.java`
- **.setRenderDistance()** (4 connections) — `src/main/java/qouteall/imm_ptl/core/render/context_management/WorldRenderInfo.java`
- **IsometricParameters** (4 connections) — `src/main/java/qouteall/imm_ptl/core/render/context_management/WorldRenderInfo.java`
- **.toMatrix()** (4 connections) — `src/main/java/qouteall/q_misc_util/my_util/DQuaternion.java`
- **.setDoRenderSky()** (3 connections) — `src/main/java/qouteall/imm_ptl/core/render/context_management/WorldRenderInfo.java`
- **.getPortalRenderDistance()** (3 connections) — `src/main/java/qouteall/imm_ptl/core/render/renderer/PortalRenderer.java`
- **.setHasFog()** (2 connections) — `src/main/java/qouteall/imm_ptl/core/render/context_management/WorldRenderInfo.java`
- **.setIsometricParameters()** (2 connections) — `src/main/java/qouteall/imm_ptl/core/render/context_management/WorldRenderInfo.java`
- **.Builder()** (1 connections) — `src/main/java/qouteall/imm_ptl/core/render/context_management/WorldRenderInfo.java`

## Relationships

- [Клиентский рендер порталов и телепортация IP](Клиентский_рендер_порталов_и_телепортация_IP.md) (11 shared connections)
- [Состояние портала и динамическая телепортация](Состояние_портала_и_динамическая_телепортация.md) (7 shared connections)
- [Матрицы камеры и обёртки рендера (GameRenderer, Staff)](Матрицы_камеры_и_обёртки_рендера_GameRenderer,_Staff.md) (5 shared connections)
- [Поворот и смещение камеры в портале (MixinCamera)](Поворот_и_смещение_камеры_в_портале_MixinCamera.md) (4 shared connections)
- [Управление измерениями и глобальные порталы IP](Управление_измерениями_и_глобальные_порталы_IP.md) (3 shared connections)
- [Загрузчик клиентских миров и звук через порталы (ClientWorldLoader)](Загрузчик_клиентских_миров_и_звук_через_порталы_ClientWorldLoader.md) (3 shared connections)
- [Модуль ExampleGuiPortalRendering (GuiPortalScreen)](Модуль_ExampleGuiPortalRendering_GuiPortalScreen.md) (2 shared connections)
- [Отрисовка каркасных линий и рамок жезла (WireRenderingHelper)](Отрисовка_каркасных_линий_и_рамок_жезла_WireRenderingHelper.md) (2 shared connections)
- [Кватернионы и привязка порталов к кораблям (IplShipPortalAnchor)](Кватернионы_и_привязка_порталов_к_кораблям_IplShipPortalAnchor.md) (2 shared connections)
- [Сущность портала, зеркала и флип корабля (Portal, IplShipFlip)](Сущность_портала,_зеркала_и_флип_корабля_Portal,_IplShipFlip.md) (2 shared connections)
- [Режим совместимости рендера порталов с Iris](Режим_совместимости_рендера_порталов_с_Iris.md) (2 shared connections)
- [Рендер порталов через отдельный фреймбуфер (RendererUsingFrameBuffer)](Рендер_порталов_через_отдельный_фреймбуфер_RendererUsingFrameBuffer.md) (2 shared connections)

## Source Files

- `src/main/java/qouteall/imm_ptl/core/api/example/ExampleGuiPortalRendering.java`
- `src/main/java/qouteall/imm_ptl/core/render/CrossPortalViewRendering.java`
- `src/main/java/qouteall/imm_ptl/core/render/context_management/WorldRenderInfo.java`
- `src/main/java/qouteall/imm_ptl/core/render/renderer/PortalRenderer.java`
- `src/main/java/qouteall/q_misc_util/my_util/DQuaternion.java`

## Audit Trail

- EXTRACTED: 63 (61%)
- INFERRED: 40 (39%)
- AMBIGUOUS: 0 (0%)

---

*Part of the graphify knowledge wiki. See [index](index.md) to navigate.*