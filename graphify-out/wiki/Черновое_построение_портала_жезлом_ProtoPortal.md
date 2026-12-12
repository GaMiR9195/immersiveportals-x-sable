# Черновое построение портала жезлом (ProtoPortal)

> 36 nodes · cohesion 0.10

## Key Concepts

- **ProtoPortalSide** (22 connections) — `src/main/java/qouteall/imm_ptl/peripheral/wand/ProtoPortalSide.java`
- **ProtoPortal** (19 connections) — `src/main/java/qouteall/imm_ptl/peripheral/wand/ProtoPortal.java`
- **Stage** (9 connections) — `src/main/java/qouteall/imm_ptl/peripheral/wand/ProtoPortal.java`
- **.tryPlaceCursor()** (9 connections) — `src/main/java/qouteall/imm_ptl/peripheral/wand/ProtoPortal.java`
- **.getCursorConstraintCircle()** (8 connections) — `src/main/java/qouteall/imm_ptl/peripheral/wand/ProtoPortal.java`
- **.getCursorConstraintCircle()** (8 connections) — `src/main/java/qouteall/imm_ptl/peripheral/wand/ProtoPortalSide.java`
- **.getCursorConstraintPlane()** (8 connections) — `src/main/java/qouteall/imm_ptl/peripheral/wand/ProtoPortalSide.java`
- **.getHorizontalAxis()** (8 connections) — `src/main/java/qouteall/imm_ptl/peripheral/wand/ProtoPortalSide.java`
- **.isComplete()** (8 connections) — `src/main/java/qouteall/imm_ptl/peripheral/wand/ProtoPortalSide.java`
- **.onRightClick()** (6 connections) — `src/main/java/qouteall/imm_ptl/peripheral/wand/ClientPortalWandPortalCreation.java`
- **.copy()** (6 connections) — `src/main/java/qouteall/imm_ptl/peripheral/wand/ProtoPortal.java`
- **.getCursorConstraintDim()** (6 connections) — `src/main/java/qouteall/imm_ptl/peripheral/wand/ProtoPortal.java`
- **.getVerticalAxis()** (6 connections) — `src/main/java/qouteall/imm_ptl/peripheral/wand/ProtoPortalSide.java`
- **.toUnilateralPortalState()** (6 connections) — `src/main/java/qouteall/imm_ptl/peripheral/wand/ProtoPortalSide.java`
- **.finish()** (5 connections) — `src/main/java/qouteall/imm_ptl/peripheral/wand/ClientPortalWandPortalCreation.java`
- **.isValidPlacement()** (5 connections) — `src/main/java/qouteall/imm_ptl/peripheral/wand/ProtoPortal.java`
- **.getHeightDivWidth()** (5 connections) — `src/main/java/qouteall/imm_ptl/peripheral/wand/ProtoPortalSide.java`
- **.getNormal()** (4 connections) — `src/main/java/qouteall/imm_ptl/peripheral/wand/ProtoPortalSide.java`
- **.isValidPlacement()** (4 connections) — `src/main/java/qouteall/imm_ptl/peripheral/wand/ProtoPortalSide.java`
- **.isComplete()** (3 connections) — `src/main/java/qouteall/imm_ptl/peripheral/wand/ProtoPortal.java`
- **.undo()** (3 connections) — `src/main/java/qouteall/imm_ptl/peripheral/wand/ProtoPortal.java`
- **.copy()** (3 connections) — `src/main/java/qouteall/imm_ptl/peripheral/wand/ProtoPortalSide.java`
- **.getHeight()** (3 connections) — `src/main/java/qouteall/imm_ptl/peripheral/wand/ProtoPortalSide.java`
- **.getWidth()** (3 connections) — `src/main/java/qouteall/imm_ptl/peripheral/wand/ProtoPortalSide.java`
- **.placeCursor()** (3 connections) — `src/main/java/qouteall/imm_ptl/peripheral/wand/ProtoPortalSide.java`
- *... and 11 more nodes in this community*

## Relationships

- [Клиентское перетаскивание порталов жезлом (PortalWandDrag)](Клиентское_перетаскивание_порталов_жезлом_PortalWandDrag.md) (16 shared connections)
- [Вспомогательные структуры и диагностика IPSable](Вспомогательные_структуры_и_диагностика_IPSable.md) (9 shared connections)
- [Управление измерениями и глобальные порталы IP](Управление_измерениями_и_глобальные_порталы_IP.md) (8 shared connections)
- [Состояние портала и динамическая телепортация](Состояние_портала_и_динамическая_телепортация.md) (7 shared connections)
- [Отрисовка каркасных линий и рамок жезла (WireRenderingHelper)](Отрисовка_каркасных_линий_и_рамок_жезла_WireRenderingHelper.md) (5 shared connections)
- [Предметы-инструменты IP и периферия (PortalWandItem)](Предметы-инструменты_IP_и_периферия_PortalWandItem.md) (2 shared connections)
- [Серверный трекинг чанков через порталы и жезл порталов](Серверный_трекинг_чанков_через_порталы_и_жезл_порталов.md) (2 shared connections)
- [Копирование порталов жезлом на клиенте](Копирование_порталов_жезлом_на_клиенте.md) (1 shared connections)
- [Логирование с лимитом частоты и проверка окружения](Логирование_с_лимитом_частоты_и_проверка_окружения.md) (1 shared connections)
- [Геометрическая плоскость и проекции точек (Plane)](Геометрическая_плоскость_и_проекции_точек_Plane.md) (1 shared connections)
- [Геометрические формы порталов (PortalShape, Box, Rectangular)](Геометрические_формы_порталов_PortalShape,_Box,_Rectangular.md) (1 shared connections)

## Source Files

- `src/main/java/qouteall/imm_ptl/peripheral/wand/ClientPortalWandPortalCreation.java`
- `src/main/java/qouteall/imm_ptl/peripheral/wand/ProtoPortal.java`
- `src/main/java/qouteall/imm_ptl/peripheral/wand/ProtoPortalSide.java`

## Audit Trail

- EXTRACTED: 94 (79%)
- INFERRED: 25 (21%)
- AMBIGUOUS: 0 (0%)

---

*Part of the graphify knowledge wiki. See [index](index.md) to navigate.*