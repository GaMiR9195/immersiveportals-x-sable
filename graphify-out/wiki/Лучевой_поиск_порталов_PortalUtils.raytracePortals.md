# Лучевой поиск порталов (PortalUtils.raytracePortals)

> 31 nodes · cohesion 0.11

## Key Concepts

- **PortalUtils** (20 connections) — `src/main/java/qouteall/imm_ptl/core/portal/PortalUtils.java`
- **com.mojang.datafixers.util.Pair** (19 connections)
- **.raytracePortals()** (15 connections) — `src/main/java/qouteall/imm_ptl/core/portal/PortalUtils.java`
- **.portalAwareRayTraceFull()** (14 connections) — `src/main/java/qouteall/imm_ptl/core/portal/PortalUtils.java`
- **RectInvariant** (12 connections) — `src/main/java/qouteall/imm_ptl/core/portal/animation/UnilateralPortalState.java`
- **.lenientRayTracePortals()** (12 connections) — `src/main/java/qouteall/imm_ptl/core/portal/PortalUtils.java`
- **.portalAwareRayTrace()** (11 connections) — `src/main/java/qouteall/imm_ptl/core/portal/PortalUtils.java`
- **PortalAwareRaytraceResult** (10 connections) — `src/main/java/qouteall/imm_ptl/core/portal/PortalUtils.java`
- **.getPlayerPointingPortalRaw()** (9 connections) — `src/main/java/qouteall/imm_ptl/core/commands/PortalCommand.java`
- **.raytracePortal()** (9 connections) — `src/main/java/qouteall/imm_ptl/core/render/CrossPortalViewRendering.java`
- **.portalAwareRayTrace()** (8 connections) — `src/main/java/qouteall/imm_ptl/core/portal/PortalUtils.java`
- **.portalAwareRayTrace()** (8 connections) — `src/main/java/qouteall/imm_ptl/core/portal/PortalUtils.java`
- **.raytracePortalFromEntityView()** (8 connections) — `src/main/java/qouteall/imm_ptl/core/portal/PortalUtils.java`
- **.raytracePortals()** (7 connections) — `src/main/java/qouteall/imm_ptl/core/commands/PortalCommand.java`
- **.raytracePortals()** (7 connections) — `src/main/java/qouteall/imm_ptl/core/portal/PortalManipulation.java`
- **.portalAwareRayTrace()** (7 connections) — `src/main/java/qouteall/imm_ptl/core/portal/PortalUtils.java`
- **.turnToClosestTo()** (6 connections) — `src/main/java/qouteall/imm_ptl/core/portal/animation/UnilateralPortalState.java`
- **.portalAwareRayTrace()** (6 connections) — `src/main/java/qouteall/imm_ptl/core/portal/PortalUtils.java`
- **.getVariantOf()** (5 connections) — `src/main/java/qouteall/imm_ptl/core/portal/animation/UnilateralPortalState.java`
- **Block** (3 connections)
- **Deprecated** (2 connections)
- **FLIP_X** (1 connections) — `src/main/java/qouteall/imm_ptl/core/portal/animation/UnilateralPortalState.java`
- **FLIP_X_ROTATE_180** (1 connections) — `src/main/java/qouteall/imm_ptl/core/portal/animation/UnilateralPortalState.java`
- **FLIP_X_ROTATE_270** (1 connections) — `src/main/java/qouteall/imm_ptl/core/portal/animation/UnilateralPortalState.java`
- **FLIP_X_ROTATE_90** (1 connections) — `src/main/java/qouteall/imm_ptl/core/portal/animation/UnilateralPortalState.java`
- *... and 6 more nodes in this community*

## Relationships

- [Состояние портала и динамическая телепортация](Состояние_портала_и_динамическая_телепортация.md) (14 shared connections)
- [Вспомогательные структуры и диагностика IPSable](Вспомогательные_структуры_и_диагностика_IPSable.md) (12 shared connections)
- [Сущность портала, зеркала и флип корабля (Portal, IplShipFlip)](Сущность_портала,_зеркала_и_флип_корабля_Portal,_IplShipFlip.md) (11 shared connections)
- [Управление измерениями и глобальные порталы IP](Управление_измерениями_и_глобальные_порталы_IP.md) (11 shared connections)
- [Базовые утилиты и ядро Immersive Portals (Helper, McHelper)](Базовые_утилиты_и_ядро_Immersive_Portals_Helper,_McHelper.md) (9 shared connections)
- [Реестр и рендер контрапций Create на кораблях (IplContraptions)](Реестр_и_рендер_контрапций_Create_на_кораблях_IplContraptions.md) (8 shared connections)
- [Команды управления порталами и кораблями (/portal, /ipxsable)](Команды_управления_порталами_и_кораблями_-portal,_-ipxsable.md) (6 shared connections)
- [Геометрические формы порталов (PortalShape, Box, Rectangular)](Геометрические_формы_порталов_PortalShape,_Box,_Rectangular.md) (6 shared connections)
- [Клиентское перетаскивание порталов жезлом (PortalWandDrag)](Клиентское_перетаскивание_порталов_жезлом_PortalWandDrag.md) (4 shared connections)
- [Миксины контейнеров, инвентарей и отправки чанков](Миксины_контейнеров,_инвентарей_и_отправки_чанков.md) (4 shared connections)
- [Рейкасты и захват посохом сквозь проекции (IplProjectionRaycast)](Рейкасты_и_захват_посохом_сквозь_проекции_IplProjectionRaycast.md) (4 shared connections)
- [Кватернионы и привязка порталов к кораблям (IplShipPortalAnchor)](Кватернионы_и_привязка_порталов_к_кораблям_IplShipPortalAnchor.md) (3 shared connections)

## Source Files

- `src/main/java/qouteall/imm_ptl/core/commands/PortalCommand.java`
- `src/main/java/qouteall/imm_ptl/core/portal/PortalManipulation.java`
- `src/main/java/qouteall/imm_ptl/core/portal/PortalUtils.java`
- `src/main/java/qouteall/imm_ptl/core/portal/animation/UnilateralPortalState.java`
- `src/main/java/qouteall/imm_ptl/core/render/CrossPortalViewRendering.java`

## Audit Trail

- EXTRACTED: 155 (99%)
- INFERRED: 1 (1%)
- AMBIGUOUS: 0 (0%)

---

*Part of the graphify knowledge wiki. See [index](index.md) to navigate.*