# Портал Энда и разрушаемые зеркала (EndPortalEntity)

> 58 nodes · cohesion 0.07

## Key Concepts

- **.generateScaledViewEndPortal()** (28 connections) — `src/main/java/qouteall/imm_ptl/core/portal/EndPortalEntity.java`
- **EndPortalEntity** (23 connections) — `src/main/java/qouteall/imm_ptl/core/portal/EndPortalEntity.java`
- **.createMirror()** (22 connections) — `src/main/java/qouteall/imm_ptl/core/portal/BreakableMirror.java`
- **.invokeTurnIntoFakeEnterableMirror()** (21 connections) — `src/main/java/qouteall/imm_ptl/core/commands/PortalCommand.java`
- **BreakableMirror** (20 connections) — `src/main/java/qouteall/imm_ptl/core/portal/BreakableMirror.java`
- **.createConnectingPortal()** (20 connections) — `src/main/java/qouteall/imm_ptl/core/portal/global_portals/VerticalConnectingPortal.java`
- **.updateCache()** (17 connections) — `src/main/java/qouteall/imm_ptl/core/portal/Portal.java`
- **.initializeMirrorGeometryShape()** (14 connections) — `src/main/java/qouteall/imm_ptl/core/portal/BreakableMirror.java`
- **.setDestination()** (10 connections) — `src/main/java/qouteall/imm_ptl/core/portal/Portal.java`
- **.onEndPortalComplete()** (9 connections) — `src/main/java/qouteall/imm_ptl/core/portal/EndPortalEntity.java`
- **.tickClient()** (9 connections) — `src/main/java/qouteall/imm_ptl/core/portal/EndPortalEntity.java`
- **.setPortalState()** (9 connections) — `src/main/java/qouteall/imm_ptl/core/portal/Portal.java`
- **.setDestDim()** (8 connections) — `src/main/java/qouteall/imm_ptl/core/portal/Portal.java`
- **.setPortalShape()** (8 connections) — `src/main/java/qouteall/imm_ptl/core/portal/Portal.java`
- **.onEntityTeleportedOnServer()** (7 connections) — `src/main/java/qouteall/imm_ptl/core/portal/EndPortalEntity.java`
- **.transformVelocityRelativeToPortal()** (7 connections) — `src/main/java/qouteall/imm_ptl/core/portal/EndPortalEntity.java`
- **.setOrientationRotation()** (7 connections) — `src/main/java/qouteall/imm_ptl/core/portal/Portal.java`
- **.breakIntersectedMirror()** (6 connections) — `src/main/java/qouteall/imm_ptl/core/portal/BreakableMirror.java`
- **.isGlass()** (6 connections) — `src/main/java/qouteall/imm_ptl/core/portal/BreakableMirror.java`
- **.canTeleportEntity()** (6 connections) — `src/main/java/qouteall/imm_ptl/core/portal/EndPortalEntity.java`
- **Override** (6 connections)
- **.setAxisH()** (6 connections) — `src/main/java/qouteall/imm_ptl/core/portal/Portal.java`
- **.setAxisW()** (6 connections) — `src/main/java/qouteall/imm_ptl/core/portal/Portal.java`
- **.setHeight()** (6 connections) — `src/main/java/qouteall/imm_ptl/core/portal/Portal.java`
- **.setOriginPos()** (6 connections) — `src/main/java/qouteall/imm_ptl/core/portal/Portal.java`
- *... and 33 more nodes in this community*

## Relationships

- [Сущность портала, зеркала и флип корабля (Portal, IplShipFlip)](Сущность_портала,_зеркала_и_флип_корабля_Portal,_IplShipFlip.md) (46 shared connections)
- [Состояние портала и динамическая телепортация](Состояние_портала_и_динамическая_телепортация.md) (21 shared connections)
- [Команды управления порталами и кораблями (/portal, /ipxsable)](Команды_управления_порталами_и_кораблями_-portal,_-ipxsable.md) (14 shared connections)
- [Кватернионы и привязка порталов к кораблям (IplShipPortalAnchor)](Кватернионы_и_привязка_порталов_к_кораблям_IplShipPortalAnchor.md) (12 shared connections)
- [Базовые утилиты и ядро Immersive Portals (Helper, McHelper)](Базовые_утилиты_и_ядро_Immersive_Portals_Helper,_McHelper.md) (10 shared connections)
- [Управление измерениями и глобальные порталы IP](Управление_измерениями_и_глобальные_порталы_IP.md) (10 shared connections)
- [Порталы мирового зацикливания (WorldWrappingPortal)](Порталы_мирового_зацикливания_WorldWrappingPortal.md) (10 shared connections)
- [Целочисленные коробки и поиск рамок Незер-портала (IntBox)](Целочисленные_коробки_и_поиск_рамок_Незер-портала_IntBox.md) (8 shared connections)
- [Анимации движения и вращения порталов (NormalAnimation)](Анимации_движения_и_вращения_порталов_NormalAnimation.md) (8 shared connections)
- [Геометрические формы порталов (PortalShape, Box, Rectangular)](Геометрические_формы_порталов_PortalShape,_Box,_Rectangular.md) (7 shared connections)
- [Интеграция смены гравитации (GravityChangerInterface)](Интеграция_смены_гравитации_GravityChangerInterface.md) (7 shared connections)
- [Реестр и рендер контрапций Create на кораблях (IplContraptions)](Реестр_и_рендер_контрапций_Create_на_кораблях_IplContraptions.md) (5 shared connections)

## Source Files

- `src/main/java/qouteall/imm_ptl/core/commands/PortalCommand.java`
- `src/main/java/qouteall/imm_ptl/core/mixin/common/miscellaneous/IEEndDragonFight.java`
- `src/main/java/qouteall/imm_ptl/core/portal/BreakableMirror.java`
- `src/main/java/qouteall/imm_ptl/core/portal/EndPortalEntity.java`
- `src/main/java/qouteall/imm_ptl/core/portal/Portal.java`
- `src/main/java/qouteall/imm_ptl/core/portal/global_portals/VerticalConnectingPortal.java`

## Audit Trail

- EXTRACTED: 222 (76%)
- INFERRED: 72 (24%)
- AMBIGUOUS: 0 (0%)

---

*Part of the graphify knowledge wiki. See [index](index.md) to navigate.*