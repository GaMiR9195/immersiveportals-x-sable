# Геометрическая плоскость и проекции точек (Plane)

> 25 nodes · cohesion 0.14

## Key Concepts

- **Plane** (96 connections) — `src/main/java/qouteall/q_misc_util/my_util/Plane.java`
- **.getDistanceTo()** (9 connections) — `src/main/java/qouteall/q_misc_util/my_util/Plane.java`
- **.getProjection()** (7 connections) — `src/main/java/qouteall/q_misc_util/my_util/Plane.java`
- **.getRenderingPortal()** (6 connections) — `src/main/java/qouteall/imm_ptl/core/render/context_management/PortalRendering.java`
- **.shouldEnableSodiumCaveCulling()** (6 connections) — `src/main/java/qouteall/imm_ptl/core/render/context_management/PortalRendering.java`
- **.Plane()** (6 connections) — `src/main/java/qouteall/q_misc_util/my_util/Plane.java`
- **.getIntersectionWithPlane()** (6 connections) — `src/main/java/qouteall/q_misc_util/my_util/Sphere.java`
- **.shouldRenderHitResult()** (5 connections) — `src/main/java/qouteall/imm_ptl/core/render/context_management/PortalRendering.java`
- **.reached()** (5 connections) — `src/main/java/qouteall/imm_ptl/core/teleportation/ParticleTeleportation.java`
- **.isPointOnPositiveSide()** (5 connections) — `src/main/java/qouteall/q_misc_util/my_util/Plane.java`
- **.rayTrace()** (5 connections) — `src/main/java/qouteall/q_misc_util/my_util/Plane.java`
- **.rayTraceGetT()** (5 connections) — `src/main/java/qouteall/q_misc_util/my_util/Plane.java`
- **.getActiveClippingPlane()** (4 connections) — `src/main/java/qouteall/imm_ptl/core/render/context_management/PortalRendering.java`
- **.getParallelPlane()** (4 connections) — `src/main/java/qouteall/q_misc_util/my_util/Plane.java`
- **.intersectionWithLineSegment()** (4 connections) — `src/main/java/qouteall/q_misc_util/my_util/Plane.java`
- **.isRendering()** (3 connections) — `src/main/java/qouteall/imm_ptl/core/render/context_management/PortalRendering.java`
- **.getReflection()** (3 connections) — `src/main/java/qouteall/q_misc_util/my_util/Plane.java`
- **.move()** (3 connections) — `src/main/java/qouteall/q_misc_util/my_util/Plane.java`
- **.rayTraceGetT()** (3 connections) — `src/main/java/qouteall/q_misc_util/my_util/Plane.java`
- **Override** (2 connections)
- **.equals()** (2 connections) — `src/main/java/qouteall/q_misc_util/my_util/Plane.java`
- **.getDistanceTo()** (2 connections) — `src/main/java/qouteall/q_misc_util/my_util/Plane.java`
- **.getOpposite()** (2 connections) — `src/main/java/qouteall/q_misc_util/my_util/Plane.java`
- **.interpolate()** (2 connections) — `src/main/java/qouteall/q_misc_util/my_util/Plane.java`
- **.toString()** (2 connections) — `src/main/java/qouteall/q_misc_util/my_util/Plane.java`

## Relationships

- [Вспомогательные структуры и диагностика IPSable](Вспомогательные_структуры_и_диагностика_IPSable.md) (21 shared connections)
- [Состояние портала и динамическая телепортация](Состояние_портала_и_динамическая_телепортация.md) (13 shared connections)
- [Клиентский рендер порталов и телепортация IP](Клиентский_рендер_порталов_и_телепортация_IP.md) (12 shared connections)
- [Геометрические формы порталов (PortalShape, Box, Rectangular)](Геометрические_формы_порталов_PortalShape,_Box,_Rectangular.md) (12 shared connections)
- [Сущность портала, зеркала и флип корабля (Portal, IplShipFlip)](Сущность_портала,_зеркала_и_флип_корабля_Portal,_IplShipFlip.md) (8 shared connections)
- [Базовые утилиты и ядро Immersive Portals (Helper, McHelper)](Базовые_утилиты_и_ядро_Immersive_Portals_Helper,_McHelper.md) (7 shared connections)
- [Ближняя плоскость отсечения перед порталом (FrontClipping, IplPieceClip)](Ближняя_плоскость_отсечения_перед_порталом_FrontClipping,_IplPieceClip.md) (7 shared connections)
- [Перенос частиц сквозь порталы (ParticleTeleportation)](Перенос_частиц_сквозь_порталы_ParticleTeleportation.md) (6 shared connections)
- [Отсечение невидимых зон за порталом (FrustumCuller)](Отсечение_невидимых_зон_за_порталом_FrustumCuller.md) (6 shared connections)
- [Клиентское перетаскивание порталов жезлом (PortalWandDrag)](Клиентское_перетаскивание_порталов_жезлом_PortalWandDrag.md) (6 shared connections)
- [Экранное отсечение и секции апертуры портала (PortalScreenCulling)](Экранное_отсечение_и_секции_апертуры_портала_PortalScreenCulling.md) (5 shared connections)
- [Триангуляция 2D-сеток формы портала (Mesh2D)](Триангуляция_2D-сеток_формы_портала_Mesh2D.md) (3 shared connections)

## Source Files

- `src/main/java/qouteall/imm_ptl/core/render/context_management/PortalRendering.java`
- `src/main/java/qouteall/imm_ptl/core/teleportation/ParticleTeleportation.java`
- `src/main/java/qouteall/q_misc_util/my_util/Plane.java`
- `src/main/java/qouteall/q_misc_util/my_util/Sphere.java`

## Audit Trail

- EXTRACTED: 143 (92%)
- INFERRED: 13 (8%)
- AMBIGUOUS: 0 (0%)

---

*Part of the graphify knowledge wiki. See [index](index.md) to navigate.*