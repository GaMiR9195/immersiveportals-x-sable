# Отрисовка каркасных линий и рамок жезла (WireRenderingHelper)

> 35 nodes · cohesion 0.12

## Key Concepts

- **WireRenderingHelper** (25 connections) — `src/main/java/qouteall/imm_ptl/core/mc_utils/WireRenderingHelper.java`
- **.render()** (25 connections) — `src/main/java/qouteall/imm_ptl/peripheral/wand/ClientPortalWandPortalDrag.java`
- **.getCurrent()** (14 connections) — `src/main/java/qouteall/q_misc_util/my_util/animation/Animated.java`
- **.toMcQuaternion()** (14 connections) — `src/main/java/qouteall/q_misc_util/my_util/DQuaternion.java`
- **.renderPlane()** (13 connections) — `src/main/java/qouteall/imm_ptl/core/mc_utils/WireRenderingHelper.java`
- **.render()** (13 connections) — `src/main/java/qouteall/imm_ptl/peripheral/wand/ClientPortalWandPortalCreation.java`
- **org.joml.Matrix3f** (11 connections)
- **.renderWidthHeightLock()** (11 connections) — `src/main/java/qouteall/imm_ptl/peripheral/wand/ClientPortalWandPortalDrag.java`
- **.getSmoothCycles()** (10 connections) — `src/main/java/qouteall/imm_ptl/core/CHelper.java`
- **.putLine()** (10 connections) — `src/main/java/qouteall/imm_ptl/core/mc_utils/WireRenderingHelper.java`
- **.renderWidthHeightLineSegment()** (10 connections) — `src/main/java/qouteall/imm_ptl/peripheral/wand/ClientPortalWandPortalDrag.java`
- **.getRandomSmoothRotation()** (9 connections) — `src/main/java/qouteall/imm_ptl/core/mc_utils/WireRenderingHelper.java`
- **.renderFlowLines()** (9 connections) — `src/main/java/qouteall/imm_ptl/core/mc_utils/WireRenderingHelper.java`
- **.renderLines()** (9 connections) — `src/main/java/qouteall/imm_ptl/core/mc_utils/WireRenderingHelper.java`
- **.renderLockShape()** (9 connections) — `src/main/java/qouteall/imm_ptl/core/mc_utils/WireRenderingHelper.java`
- **.renderSmallCubeFrame()** (9 connections) — `src/main/java/qouteall/imm_ptl/core/mc_utils/WireRenderingHelper.java`
- **.putLine()** (8 connections) — `src/main/java/qouteall/imm_ptl/core/mc_utils/WireRenderingHelper.java`
- **.getPos()** (8 connections) — `src/main/java/qouteall/imm_ptl/core/portal/util/PortalLocalXYNormalized.java`
- **.putLinePart()** (7 connections) — `src/main/java/qouteall/imm_ptl/core/mc_utils/WireRenderingHelper.java`
- **.renderCircle()** (7 connections) — `src/main/java/qouteall/imm_ptl/core/mc_utils/WireRenderingHelper.java`
- **.renderPortalShapeMeshDebug()** (7 connections) — `src/main/java/qouteall/imm_ptl/core/mc_utils/WireRenderingHelper.java`
- **.renderSphere()** (7 connections) — `src/main/java/qouteall/imm_ptl/core/mc_utils/WireRenderingHelper.java`
- **.renderSubLineInLineLoop()** (7 connections) — `src/main/java/qouteall/imm_ptl/core/mc_utils/WireRenderingHelper.java`
- **.renderPortalAreaGrid()** (7 connections) — `src/main/java/qouteall/imm_ptl/peripheral/wand/WandUtil.java`
- **.renderPortalAreaGridNew()** (7 connections) — `src/main/java/qouteall/imm_ptl/peripheral/wand/WandUtil.java`
- *... and 10 more nodes in this community*

## Relationships

- [Состояние портала и динамическая телепортация](Состояние_портала_и_динамическая_телепортация.md) (35 shared connections)
- [Клиентское перетаскивание порталов жезлом (PortalWandDrag)](Клиентское_перетаскивание_порталов_жезлом_PortalWandDrag.md) (20 shared connections)
- [Запись и обрезка квадов моделей (IplModelRecorder, ClippedQuadConsumer)](Запись_и_обрезка_квадов_моделей_IplModelRecorder,_ClippedQuadConsumer.md) (17 shared connections)
- [Переключение миров при рендере и буферы (MixinLevelRenderer)](Переключение_миров_при_рендере_и_буферы_MixinLevelRenderer.md) (16 shared connections)
- [Кватернионы и привязка порталов к кораблям (IplShipPortalAnchor)](Кватернионы_и_привязка_порталов_к_кораблям_IplShipPortalAnchor.md) (10 shared connections)
- [Вспомогательные структуры и диагностика IPSable](Вспомогательные_структуры_и_диагностика_IPSable.md) (9 shared connections)
- [Матрицы камеры и обёртки рендера (GameRenderer, Staff)](Матрицы_камеры_и_обёртки_рендера_GameRenderer,_Staff.md) (6 shared connections)
- [Клиентский рендер порталов и телепортация IP](Клиентский_рендер_порталов_и_телепортация_IP.md) (5 shared connections)
- [Черновое построение портала жезлом (ProtoPortal)](Черновое_построение_портала_жезлом_ProtoPortal.md) (5 shared connections)
- [Модуль ClientPortalAnimationManagement (.manageTeleportation())](Модуль_ClientPortalAnimationManagement_.manageTeleportation.md) (4 shared connections)
- [Геометрические формы порталов (PortalShape, Box, Rectangular)](Геометрические_формы_порталов_PortalShape,_Box,_Rectangular.md) (4 shared connections)
- [Копирование порталов жезлом на клиенте](Копирование_порталов_жезлом_на_клиенте.md) (4 shared connections)

## Source Files

- `src/main/java/qouteall/imm_ptl/core/CHelper.java`
- `src/main/java/qouteall/imm_ptl/core/mc_utils/WireRenderingHelper.java`
- `src/main/java/qouteall/imm_ptl/core/portal/util/PortalLocalXYNormalized.java`
- `src/main/java/qouteall/imm_ptl/peripheral/wand/ClientPortalWandPortalCreation.java`
- `src/main/java/qouteall/imm_ptl/peripheral/wand/ClientPortalWandPortalDrag.java`
- `src/main/java/qouteall/imm_ptl/peripheral/wand/WandUtil.java`
- `src/main/java/qouteall/q_misc_util/my_util/DQuaternion.java`
- `src/main/java/qouteall/q_misc_util/my_util/animation/Animated.java`

## Audit Trail

- EXTRACTED: 192 (85%)
- INFERRED: 33 (15%)
- AMBIGUOUS: 0 (0%)

---

*Part of the graphify knowledge wiki. See [index](index.md) to navigate.*