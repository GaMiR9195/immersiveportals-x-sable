# Клиентское перетаскивание порталов жезлом (PortalWandDrag)

> 52 nodes · cohesion 0.10

## Key Concepts

- **ClientPortalWandPortalDrag** (36 connections) — `src/main/java/qouteall/imm_ptl/peripheral/wand/ClientPortalWandPortalDrag.java`
- **WithDim** (33 connections) — `src/main/java/qouteall/q_misc_util/my_util/WithDim.java`
- **.updateDisplay()** (27 connections) — `src/main/java/qouteall/imm_ptl/peripheral/wand/ClientPortalWandPortalDrag.java`
- **.getPartialTick()** (24 connections) — `src/main/java/qouteall/imm_ptl/core/render/context_management/RenderStates.java`
- **Animated** (23 connections) — `src/main/java/qouteall/q_misc_util/my_util/animation/Animated.java`
- **.handleDragging()** (21 connections) — `src/main/java/qouteall/imm_ptl/peripheral/wand/ClientPortalWandPortalDrag.java`
- **.updateDisplay()** (18 connections) — `src/main/java/qouteall/imm_ptl/peripheral/wand/ClientPortalWandPortalCopy.java`
- **.updateDisplay()** (17 connections) — `src/main/java/qouteall/imm_ptl/peripheral/wand/ClientPortalWandPortalCreation.java`
- **.secondToNano()** (16 connections) — `src/main/java/qouteall/q_misc_util/Helper.java`
- **.clearTarget()** (15 connections) — `src/main/java/qouteall/q_misc_util/my_util/animation/Animated.java`
- **ClientPortalWandPortalCreation** (14 connections) — `src/main/java/qouteall/imm_ptl/peripheral/wand/ClientPortalWandPortalCreation.java`
- **.startDragging()** (13 connections) — `src/main/java/qouteall/imm_ptl/peripheral/wand/ClientPortalWandPortalDrag.java`
- **.setTarget()** (12 connections) — `src/main/java/qouteall/q_misc_util/my_util/animation/Animated.java`
- **RenderedPoint** (12 connections) — `src/main/java/qouteall/q_misc_util/my_util/animation/RenderedPoint.java`
- **DraggingContext** (11 connections) — `src/main/java/qouteall/imm_ptl/peripheral/wand/ClientPortalWandPortalDrag.java`
- **RenderedPlane** (11 connections) — `src/main/java/qouteall/q_misc_util/my_util/animation/RenderedPlane.java`
- **.getPlayerFacingPlaneAligned()** (9 connections) — `src/main/java/qouteall/imm_ptl/peripheral/wand/ClientPortalWandPortalDrag.java`
- **.getSelectedPortal()** (8 connections) — `src/main/java/qouteall/imm_ptl/peripheral/wand/ClientPortalWandPortalDrag.java`
- **.initClient()** (8 connections) — `src/main/java/qouteall/imm_ptl/peripheral/wand/PortalWandItem.java`
- **.getAnimationEndingState()** (7 connections) — `src/main/java/qouteall/imm_ptl/peripheral/wand/ClientPortalWandPortalDrag.java`
- **.putText()** (7 connections) — `src/main/java/qouteall/q_misc_util/CustomTextOverlay.java`
- **.getTarget()** (7 connections) — `src/main/java/qouteall/q_misc_util/my_util/animation/Animated.java`
- **.onLeftClick()** (6 connections) — `src/main/java/qouteall/imm_ptl/peripheral/wand/ClientPortalWandPortalDrag.java`
- **.reset()** (6 connections) — `src/main/java/qouteall/imm_ptl/peripheral/wand/ClientPortalWandPortalDrag.java`
- **.updateDisplay()** (6 connections) — `src/main/java/qouteall/imm_ptl/peripheral/wand/PortalWandItem.java`
- *... and 27 more nodes in this community*

## Relationships

- [Вспомогательные структуры и диагностика IPSable](Вспомогательные_структуры_и_диагностика_IPSable.md) (33 shared connections)
- [Состояние портала и динамическая телепортация](Состояние_портала_и_динамическая_телепортация.md) (22 shared connections)
- [Отрисовка каркасных линий и рамок жезла (WireRenderingHelper)](Отрисовка_каркасных_линий_и_рамок_жезла_WireRenderingHelper.md) (20 shared connections)
- [Черновое построение портала жезлом (ProtoPortal)](Черновое_построение_портала_жезлом_ProtoPortal.md) (16 shared connections)
- [Экранные подсказки при работе с жезлом порталов](Экранные_подсказки_при_работе_с_жезлом_порталов.md) (13 shared connections)
- [Копирование порталов жезлом на клиенте](Копирование_порталов_жезлом_на_клиенте.md) (12 shared connections)
- [Кватернионы и привязка порталов к кораблям (IplShipPortalAnchor)](Кватернионы_и_привязка_порталов_к_кораблям_IplShipPortalAnchor.md) (7 shared connections)
- [Предметы-инструменты IP и периферия (PortalWandItem)](Предметы-инструменты_IP_и_периферия_PortalWandItem.md) (7 shared connections)
- [Базовые утилиты и ядро Immersive Portals (Helper, McHelper)](Базовые_утилиты_и_ядро_Immersive_Portals_Helper,_McHelper.md) (6 shared connections)
- [Геометрическая плоскость и проекции точек (Plane)](Геометрическая_плоскость_и_проекции_точек_Plane.md) (6 shared connections)
- [Управление измерениями и глобальные порталы IP](Управление_измерениями_и_глобальные_порталы_IP.md) (5 shared connections)
- [Серверная телепортация игроков и сущностей](Серверная_телепортация_игроков_и_сущностей.md) (4 shared connections)

## Source Files

- `src/main/java/qouteall/imm_ptl/core/portal/util/PortalLocalXYNormalized.java`
- `src/main/java/qouteall/imm_ptl/core/render/MyGameRenderer.java`
- `src/main/java/qouteall/imm_ptl/core/render/context_management/RenderStates.java`
- `src/main/java/qouteall/imm_ptl/peripheral/wand/ClientPortalWandPortalCopy.java`
- `src/main/java/qouteall/imm_ptl/peripheral/wand/ClientPortalWandPortalCreation.java`
- `src/main/java/qouteall/imm_ptl/peripheral/wand/ClientPortalWandPortalDrag.java`
- `src/main/java/qouteall/imm_ptl/peripheral/wand/PortalWandItem.java`
- `src/main/java/qouteall/imm_ptl/peripheral/wand/ProtoPortal.java`
- `src/main/java/qouteall/q_misc_util/CustomTextOverlay.java`
- `src/main/java/qouteall/q_misc_util/Helper.java`
- `src/main/java/qouteall/q_misc_util/my_util/WithDim.java`
- `src/main/java/qouteall/q_misc_util/my_util/animation/Animated.java`
- `src/main/java/qouteall/q_misc_util/my_util/animation/RenderedLineSegment.java`
- `src/main/java/qouteall/q_misc_util/my_util/animation/RenderedPlane.java`
- `src/main/java/qouteall/q_misc_util/my_util/animation/RenderedPoint.java`
- `src/main/java/qouteall/q_misc_util/my_util/animation/RenderedSphere.java`

## Audit Trail

- EXTRACTED: 280 (85%)
- INFERRED: 50 (15%)
- AMBIGUOUS: 0 (0%)

---

*Part of the graphify knowledge wiki. See [index](index.md) to navigate.*