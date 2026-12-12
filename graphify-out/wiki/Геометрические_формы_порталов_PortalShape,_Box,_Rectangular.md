# Геометрические формы порталов (PortalShape, Box, Rectangular)

> 132 nodes · cohesion 0.04

## Key Concepts

- **UnilateralPortalState** (137 connections) — `src/main/java/qouteall/imm_ptl/core/portal/animation/UnilateralPortalState.java`
- **PortalShape** (50 connections) — `src/main/java/qouteall/imm_ptl/core/portal/shape/PortalShape.java`
- **SpecialFlatPortalShape** (41 connections) — `src/main/java/qouteall/imm_ptl/core/portal/shape/SpecialFlatPortalShape.java`
- **BoxPortalShape** (30 connections) — `src/main/java/qouteall/imm_ptl/core/portal/shape/BoxPortalShape.java`
- **RectangularPortalShape** (27 connections) — `src/main/java/qouteall/imm_ptl/core/portal/shape/RectangularPortalShape.java`
- **RayTraceResult** (21 connections) — `src/main/java/qouteall/q_misc_util/my_util/RayTraceResult.java`
- **PortalShape.java** (19 connections) — `src/main/java/qouteall/imm_ptl/core/portal/shape/PortalShape.java`
- **Override** (19 connections)
- **Override** (19 connections)
- **Override** (18 connections)
- **.getPortalShape()** (16 connections) — `src/main/java/qouteall/imm_ptl/core/portal/Portal.java`
- **TriangleConsumer** (16 connections) — `src/main/java/qouteall/q_misc_util/my_util/TriangleConsumer.java`
- **.getThisSideState()** (14 connections) — `src/main/java/qouteall/imm_ptl/core/portal/Portal.java`
- **.renderViewAreaMesh()** (14 connections) — `src/main/java/qouteall/imm_ptl/core/portal/shape/SpecialFlatPortalShape.java`
- **.getMovementForPushingEntityOutOfPortal()** (12 connections) — `src/main/java/qouteall/imm_ptl/core/portal/shape/BoxPortalShape.java`
- **.transformEntityActiveCollisionBox()** (12 connections) — `src/main/java/qouteall/imm_ptl/core/portal/shape/BoxPortalShape.java`
- **.transformGlobalToLocal()** (11 connections) — `src/main/java/qouteall/imm_ptl/core/portal/animation/UnilateralPortalState.java`
- **.getModifiedVisibleSectionIterationOrigin()** (11 connections) — `src/main/java/qouteall/imm_ptl/core/portal/shape/BoxPortalShape.java`
- **.raytracePortalShape()** (11 connections) — `src/main/java/qouteall/imm_ptl/core/portal/shape/PortalShape.java`
- **.raytracePortalShapeByLocalPos()** (11 connections) — `src/main/java/qouteall/imm_ptl/core/portal/shape/PortalShape.java`
- **.renderViewAreaMesh()** (10 connections) — `src/main/java/qouteall/imm_ptl/core/portal/shape/BoxPortalShape.java`
- **.getMovementForPushingEntityOutOfPortal()** (10 connections) — `src/main/java/qouteall/imm_ptl/core/portal/shape/RectangularPortalShape.java`
- **.getInnerClipping()** (9 connections) — `src/main/java/qouteall/imm_ptl/core/portal/Portal.java`
- **.renderViewAreaMesh()** (9 connections) — `src/main/java/qouteall/imm_ptl/core/portal/Portal.java`
- **.getBoundingBox()** (9 connections) — `src/main/java/qouteall/imm_ptl/core/portal/shape/PortalShape.java`
- *... and 107 more nodes in this community*

## Relationships

- [Состояние портала и динамическая телепортация](Состояние_портала_и_динамическая_телепортация.md) (96 shared connections)
- [Сущность портала, зеркала и флип корабля (Portal, IplShipFlip)](Сущность_портала,_зеркала_и_флип_корабля_Portal,_IplShipFlip.md) (59 shared connections)
- [Базовые утилиты и ядро Immersive Portals (Helper, McHelper)](Базовые_утилиты_и_ядро_Immersive_Portals_Helper,_McHelper.md) (42 shared connections)
- [Вспомогательные структуры и диагностика IPSable](Вспомогательные_структуры_и_диагностика_IPSable.md) (42 shared connections)
- [Коллизии сущностей на границе портала (PortalCollisionHandler)](Коллизии_сущностей_на_границе_портала_PortalCollisionHandler.md) (28 shared connections)
- [Триангуляция 2D-сеток формы портала (Mesh2D)](Триангуляция_2D-сеток_формы_портала_Mesh2D.md) (20 shared connections)
- [Драйверы анимации углов портала (PortalAnimation)](Драйверы_анимации_углов_портала_PortalAnimation.md) (19 shared connections)
- [Отсечение невидимых зон за порталом (FrustumCuller)](Отсечение_невидимых_зон_за_порталом_FrustumCuller.md) (15 shared connections)
- [Клиентский рендер порталов и телепортация IP](Клиентский_рендер_порталов_и_телепортация_IP.md) (12 shared connections)
- [Геометрическая плоскость и проекции точек (Plane)](Геометрическая_плоскость_и_проекции_точек_Plane.md) (12 shared connections)
- [Реестр и рендер контрапций Create на кораблях (IplContraptions)](Реестр_и_рендер_контрапций_Create_на_кораблях_IplContraptions.md) (9 shared connections)
- [Портал Энда и разрушаемые зеркала (EndPortalEntity)](Портал_Энда_и_разрушаемые_зеркала_EndPortalEntity.md) (7 shared connections)

## Source Files

- `src/main/java/qouteall/imm_ptl/core/collision/PortalCollisionHandler.java`
- `src/main/java/qouteall/imm_ptl/core/portal/Portal.java`
- `src/main/java/qouteall/imm_ptl/core/portal/PortalLike.java`
- `src/main/java/qouteall/imm_ptl/core/portal/animation/UnilateralPortalState.java`
- `src/main/java/qouteall/imm_ptl/core/portal/shape/BoxPortalShape.java`
- `src/main/java/qouteall/imm_ptl/core/portal/shape/PortalShape.java`
- `src/main/java/qouteall/imm_ptl/core/portal/shape/RectangularPortalShape.java`
- `src/main/java/qouteall/imm_ptl/core/portal/shape/SpecialFlatPortalShape.java`
- `src/main/java/qouteall/imm_ptl/core/render/ViewAreaRenderer.java`
- `src/main/java/qouteall/imm_ptl/core/teleportation/TeleportationUtil.java`
- `src/main/java/qouteall/imm_ptl/peripheral/wand/PortalCorner.java`
- `src/main/java/qouteall/q_misc_util/Helper.java`
- `src/main/java/qouteall/q_misc_util/my_util/Range.java`
- `src/main/java/qouteall/q_misc_util/my_util/RayTraceResult.java`
- `src/main/java/qouteall/q_misc_util/my_util/TriangleConsumer.java`

## Audit Trail

- EXTRACTED: 653 (82%)
- INFERRED: 144 (18%)
- AMBIGUOUS: 0 (0%)

---

*Part of the graphify knowledge wiki. See [index](index.md) to navigate.*