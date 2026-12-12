# Драйверы анимации углов портала (PortalAnimation)

> 63 nodes · cohesion 0.07

## Key Concepts

- **PortalAnimation** (28 connections) — `src/main/java/qouteall/imm_ptl/core/portal/animation/PortalAnimation.java`
- **Builder** (20 connections) — `src/main/java/qouteall/imm_ptl/core/portal/animation/UnilateralPortalState.java`
- **PortalCorner** (18 connections) — `src/main/java/qouteall/imm_ptl/peripheral/wand/PortalCorner.java`
- **.updateAnimationDriver()** (15 connections) — `src/main/java/qouteall/imm_ptl/core/portal/animation/PortalAnimation.java`
- **.performDragWith2LockedCorners()** (15 connections) — `src/main/java/qouteall/imm_ptl/peripheral/wand/PortalCorner.java`
- **.setPaused()** (14 connections) — `src/main/java/qouteall/imm_ptl/core/portal/animation/PortalAnimation.java`
- **.build()** (14 connections) — `src/main/java/qouteall/imm_ptl/core/portal/animation/UnilateralPortalState.java`
- **.performDragWith1LockedCorner()** (14 connections) — `src/main/java/qouteall/imm_ptl/peripheral/wand/PortalCorner.java`
- **.from()** (13 connections) — `src/main/java/qouteall/imm_ptl/core/portal/animation/UnilateralPortalState.java`
- **.extractOtherSide()** (13 connections) — `src/main/java/qouteall/imm_ptl/core/portal/animation/UnilateralPortalState.java`
- **.applyDrag()** (13 connections) — `src/main/java/qouteall/imm_ptl/peripheral/wand/PortalWandInteraction.java`
- **.clearAnimationDrivers()** (12 connections) — `src/main/java/qouteall/imm_ptl/core/portal/animation/PortalAnimation.java`
- **.combine()** (12 connections) — `src/main/java/qouteall/imm_ptl/core/portal/animation/UnilateralPortalState.java`
- **.UnilateralPortalState()** (12 connections) — `src/main/java/qouteall/imm_ptl/core/portal/animation/UnilateralPortalState.java`
- **.extractThisSide()** (11 connections) — `src/main/java/qouteall/imm_ptl/core/portal/animation/UnilateralPortalState.java`
- **.forClusterPortals()** (10 connections) — `src/main/java/qouteall/imm_ptl/core/portal/PortalExtension.java`
- **.withThisSideUpdated()** (10 connections) — `src/main/java/qouteall/imm_ptl/core/portal/PortalState.java`
- **.getAnimationEndingState()** (9 connections) — `src/main/java/qouteall/imm_ptl/core/portal/animation/PortalAnimation.java`
- **.tick()** (9 connections) — `src/main/java/qouteall/imm_ptl/core/portal/animation/PortalAnimation.java`
- **.getDraggingConstraintWith2LockedCorners()** (8 connections) — `src/main/java/qouteall/imm_ptl/peripheral/wand/PortalCorner.java`
- **.getOffset()** (8 connections) — `src/main/java/qouteall/imm_ptl/peripheral/wand/PortalCorner.java`
- **.applyEndingState()** (7 connections) — `src/main/java/qouteall/imm_ptl/core/portal/animation/PortalAnimation.java`
- **.apply()** (7 connections) — `src/main/java/qouteall/imm_ptl/core/portal/animation/UnilateralPortalState.java`
- **.performDragWithNoLockedCorner()** (7 connections) — `src/main/java/qouteall/imm_ptl/peripheral/wand/PortalCorner.java`
- **.apply()** (6 connections) — `src/main/java/qouteall/imm_ptl/core/portal/animation/DeltaUnilateralPortalState.java`
- *... and 38 more nodes in this community*

## Relationships

- [Состояние портала и динамическая телепортация](Состояние_портала_и_динамическая_телепортация.md) (32 shared connections)
- [Сущность портала, зеркала и флип корабля (Portal, IplShipFlip)](Сущность_портала,_зеркала_и_флип_корабля_Portal,_IplShipFlip.md) (27 shared connections)
- [Анимации движения и вращения порталов (NormalAnimation)](Анимации_движения_и_вращения_порталов_NormalAnimation.md) (20 shared connections)
- [Геометрические формы порталов (PortalShape, Box, Rectangular)](Геометрические_формы_порталов_PortalShape,_Box,_Rectangular.md) (19 shared connections)
- [Команды управления порталами и кораблями (/portal, /ipxsable)](Команды_управления_порталами_и_кораблями_-portal,_-ipxsable.md) (14 shared connections)
- [Вспомогательные структуры и диагностика IPSable](Вспомогательные_структуры_и_диагностика_IPSable.md) (9 shared connections)
- [Кватернионы и привязка порталов к кораблям (IplShipPortalAnchor)](Кватернионы_и_привязка_порталов_к_кораблям_IplShipPortalAnchor.md) (7 shared connections)
- [Управление измерениями и глобальные порталы IP](Управление_измерениями_и_глобальные_порталы_IP.md) (6 shared connections)
- [Базовые утилиты и ядро Immersive Portals (Helper, McHelper)](Базовые_утилиты_и_ядро_Immersive_Portals_Helper,_McHelper.md) (4 shared connections)
- [Портал Энда и разрушаемые зеркала (EndPortalEntity)](Портал_Энда_и_разрушаемые_зеркала_EndPortalEntity.md) (3 shared connections)
- [Порталы мирового зацикливания (WorldWrappingPortal)](Порталы_мирового_зацикливания_WorldWrappingPortal.md) (2 shared connections)
- [Клиентский рендер порталов и телепортация IP](Клиентский_рендер_порталов_и_телепортация_IP.md) (2 shared connections)

## Source Files

- `src/main/java/qouteall/imm_ptl/core/portal/Portal.java`
- `src/main/java/qouteall/imm_ptl/core/portal/PortalExtension.java`
- `src/main/java/qouteall/imm_ptl/core/portal/PortalState.java`
- `src/main/java/qouteall/imm_ptl/core/portal/animation/ClientPortalAnimationManagement.java`
- `src/main/java/qouteall/imm_ptl/core/portal/animation/DeltaUnilateralPortalState.java`
- `src/main/java/qouteall/imm_ptl/core/portal/animation/PortalAnimation.java`
- `src/main/java/qouteall/imm_ptl/core/portal/animation/UnilateralPortalState.java`
- `src/main/java/qouteall/imm_ptl/peripheral/wand/ClientPortalWandPortalDrag.java`
- `src/main/java/qouteall/imm_ptl/peripheral/wand/PortalCorner.java`
- `src/main/java/qouteall/imm_ptl/peripheral/wand/PortalWandInteraction.java`

## Audit Trail

- EXTRACTED: 228 (76%)
- INFERRED: 72 (24%)
- AMBIGUOUS: 0 (0%)

---

*Part of the graphify knowledge wiki. See [index](index.md) to navigate.*