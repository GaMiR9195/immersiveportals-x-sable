# Интеграция смены гравитации (GravityChangerInterface)

> 40 nodes · cohesion 0.10

## Key Concepts

- **net.minecraft.core.Direction** (75 connections)
- **OnGravityChangerPresent** (17 connections) — `src/main/java/qouteall/imm_ptl/core/compat/GravityChangerInterface.java`
- **Invoker** (15 connections) — `src/main/java/qouteall/imm_ptl/core/compat/GravityChangerInterface.java`
- **.getCoordinate()** (14 connections) — `src/main/java/qouteall/q_misc_util/Helper.java`
- **Override** (13 connections)
- **.initPortalAxisShape()** (13 connections) — `src/main/java/qouteall/imm_ptl/core/portal/nether_portal/BlockPortalShape.java`
- **.initWrappingPortal()** (11 connections) — `src/main/java/qouteall/imm_ptl/core/portal/global_portals/WorldWrappingPortal.java`
- **.setPortalOrthodoxShape()** (10 connections) — `src/main/java/qouteall/imm_ptl/core/api/PortalAPI.java`
- **.getBoxSize()** (10 connections) — `src/main/java/qouteall/q_misc_util/Helper.java`
- **.getPerpendicularDirections()** (9 connections) — `src/main/java/qouteall/q_misc_util/Helper.java`
- **.getBoxSurfaceInversed()** (8 connections) — `src/main/java/qouteall/q_misc_util/Helper.java`
- **.getBoxSurface()** (6 connections) — `src/main/java/qouteall/q_misc_util/Helper.java`
- **.getFacingExcludingAxis()** (6 connections) — `src/main/java/qouteall/q_misc_util/Helper.java`
- **.getExtraCameraRotation()** (5 connections) — `src/main/java/qouteall/imm_ptl/core/compat/GravityChangerInterface.java`
- **.setClientPlayerGravityDirection()** (5 connections) — `src/main/java/qouteall/imm_ptl/core/compat/GravityChangerInterface.java`
- **.getBaseGravityDirection()** (4 connections) — `src/main/java/qouteall/imm_ptl/core/compat/GravityChangerInterface.java`
- **.getWorldVelocity()** (4 connections) — `src/main/java/qouteall/imm_ptl/core/compat/GravityChangerInterface.java`
- **.setBaseGravityDirectionServer()** (4 connections) — `src/main/java/qouteall/imm_ptl/core/compat/GravityChangerInterface.java`
- **.getBaseGravityDirection()** (4 connections) — `src/main/java/qouteall/imm_ptl/core/compat/GravityChangerInterface.java`
- **.getEyeOffset()** (4 connections) — `src/main/java/qouteall/imm_ptl/core/compat/GravityChangerInterface.java`
- **.getGravityDirection()** (4 connections) — `src/main/java/qouteall/imm_ptl/core/compat/GravityChangerInterface.java`
- **.getWorldVelocity()** (4 connections) — `src/main/java/qouteall/imm_ptl/core/compat/GravityChangerInterface.java`
- **.setBaseGravityDirectionServer()** (4 connections) — `src/main/java/qouteall/imm_ptl/core/compat/GravityChangerInterface.java`
- **.setClientPlayerGravityDirectionClientOnly()** (4 connections) — `src/main/java/qouteall/imm_ptl/core/compat/GravityChangerInterface.java`
- **.setWorldVelocity()** (4 connections) — `src/main/java/qouteall/imm_ptl/core/compat/GravityChangerInterface.java`
- *... and 15 more nodes in this community*

## Relationships

- [Базовые утилиты и ядро Immersive Portals (Helper, McHelper)](Базовые_утилиты_и_ядро_Immersive_Portals_Helper,_McHelper.md) (23 shared connections)
- [Состояние портала и динамическая телепортация](Состояние_портала_и_динамическая_телепортация.md) (17 shared connections)
- [Ортогональные повороты сетки блоков (AARotation, IntMatrix3)](Ортогональные_повороты_сетки_блоков_AARotation,_IntMatrix3.md) (15 shared connections)
- [Коллизии сущностей на границе портала (PortalCollisionHandler)](Коллизии_сущностей_на_границе_портала_PortalCollisionHandler.md) (13 shared connections)
- [Команды управления порталами и кораблями (/portal, /ipxsable)](Команды_управления_порталами_и_кораблями_-portal,_-ipxsable.md) (11 shared connections)
- [Реестр и рендер контрапций Create на кораблях (IplContraptions)](Реестр_и_рендер_контрапций_Create_на_кораблях_IplContraptions.md) (9 shared connections)
- [Сопоставление блочных рамок кастомных порталов (BlockPortalShape)](Сопоставление_блочных_рамок_кастомных_порталов_BlockPortalShape.md) (8 shared connections)
- [Портал Энда и разрушаемые зеркала (EndPortalEntity)](Портал_Энда_и_разрушаемые_зеркала_EndPortalEntity.md) (7 shared connections)
- [Сущность портала, зеркала и флип корабля (Portal, IplShipFlip)](Сущность_портала,_зеркала_и_флип_корабля_Portal,_IplShipFlip.md) (7 shared connections)
- [Кватернионы и привязка порталов к кораблям (IplShipPortalAnchor)](Кватернионы_и_привязка_порталов_к_кораблям_IplShipPortalAnchor.md) (5 shared connections)
- [Порталы мирового зацикливания (WorldWrappingPortal)](Порталы_мирового_зацикливания_WorldWrappingPortal.md) (5 shared connections)
- [Хуки взаимодействия игрока с блоками и освещения Flywheel](Хуки_взаимодействия_игрока_с_блоками_и_освещения_Flywheel.md) (3 shared connections)

## Source Files

- `src/main/java/qouteall/imm_ptl/core/api/PortalAPI.java`
- `src/main/java/qouteall/imm_ptl/core/compat/GravityChangerInterface.java`
- `src/main/java/qouteall/imm_ptl/core/portal/global_portals/WorldWrappingPortal.java`
- `src/main/java/qouteall/imm_ptl/core/portal/nether_portal/BlockPortalShape.java`
- `src/main/java/qouteall/q_misc_util/Helper.java`

## Audit Trail

- EXTRACTED: 216 (96%)
- INFERRED: 9 (4%)
- AMBIGUOUS: 0 (0%)

---

*Part of the graphify knowledge wiki. See [index](index.md) to navigate.*