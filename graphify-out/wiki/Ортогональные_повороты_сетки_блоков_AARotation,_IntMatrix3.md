# Ортогональные повороты сетки блоков (AARotation, IntMatrix3)

> 58 nodes · cohesion 0.05

## Key Concepts

- **AARotation** (45 connections) — `src/main/java/qouteall/q_misc_util/my_util/AARotation.java`
- **net.minecraft.core.Vec3i** (20 connections)
- **IntMatrix3** (16 connections) — `src/main/java/qouteall/q_misc_util/my_util/IntMatrix3.java`
- **Axis** (10 connections)
- **.transform()** (8 connections) — `src/main/java/qouteall/q_misc_util/my_util/IntMatrix3.java`
- **.rotateShape()** (6 connections) — `src/main/java/qouteall/imm_ptl/core/portal/custom_portal_gen/form/DiligentMatcher.java`
- **.dirCrossProduct()** (5 connections) — `src/main/java/qouteall/q_misc_util/my_util/AARotation.java`
- **.transform()** (5 connections) — `src/main/java/qouteall/q_misc_util/my_util/AARotation.java`
- **.IntMatrix3()** (5 connections) — `src/main/java/qouteall/q_misc_util/my_util/IntMatrix3.java`
- **.translate()** (4 connections) — `src/main/java/ipl/sable/transit/IplShipNetherPortal.java`
- **.getCoordinate()** (4 connections) — `src/main/java/qouteall/q_misc_util/Helper.java`
- **.getDistanceSqrOnAxisPlane()** (4 connections) — `src/main/java/qouteall/q_misc_util/Helper.java`
- **.putCoordinate()** (4 connections) — `src/main/java/qouteall/q_misc_util/Helper.java`
- **.AARotation()** (4 connections) — `src/main/java/qouteall/q_misc_util/my_util/AARotation.java`
- **.get90DegreesRotationAlong()** (4 connections) — `src/main/java/qouteall/q_misc_util/my_util/AARotation.java`
- **.rotateDir90DegreesAlong()** (4 connections) — `src/main/java/qouteall/q_misc_util/my_util/AARotation.java`
- **.transformDirection()** (4 connections) — `src/main/java/qouteall/q_misc_util/my_util/AARotation.java`
- **.toQuaternion()** (4 connections) — `src/main/java/qouteall/q_misc_util/my_util/IntMatrix3.java`
- **.transformDirection()** (4 connections) — `src/main/java/qouteall/q_misc_util/my_util/IntMatrix3.java`
- **.floorDiv()** (3 connections) — `src/main/java/qouteall/q_misc_util/Helper.java`
- **.getCoordinate()** (3 connections) — `src/main/java/qouteall/q_misc_util/Helper.java`
- **.getUnitFromAxis()** (3 connections) — `src/main/java/qouteall/q_misc_util/Helper.java`
- **.getAARotationFromXY()** (3 connections) — `src/main/java/qouteall/q_misc_util/my_util/AARotation.java`
- **.getAARotationFromZX()** (3 connections) — `src/main/java/qouteall/q_misc_util/my_util/AARotation.java`
- **.rawMultiply()** (3 connections) — `src/main/java/qouteall/q_misc_util/my_util/AARotation.java`
- *... and 33 more nodes in this community*

## Relationships

- [Базовые утилиты и ядро Immersive Portals (Helper, McHelper)](Базовые_утилиты_и_ядро_Immersive_Portals_Helper,_McHelper.md) (15 shared connections)
- [Интеграция смены гравитации (GravityChangerInterface)](Интеграция_смены_гравитации_GravityChangerInterface.md) (15 shared connections)
- [Целочисленные коробки и поиск рамок Незер-портала (IntBox)](Целочисленные_коробки_и_поиск_рамок_Незер-портала_IntBox.md) (10 shared connections)
- [Сопоставление блочных рамок кастомных порталов (BlockPortalShape)](Сопоставление_блочных_рамок_кастомных_порталов_BlockPortalShape.md) (8 shared connections)
- [Вспомогательные структуры и диагностика IPSable](Вспомогательные_структуры_и_диагностика_IPSable.md) (4 shared connections)
- [Автопривязка Незер-порталов на борту кораблей (IplShipNetherPortal)](Автопривязка_Незер-порталов_на_борту_кораблей_IplShipNetherPortal.md) (4 shared connections)
- [Состояние портала и динамическая телепортация](Состояние_портала_и_динамическая_телепортация.md) (4 shared connections)
- [Кватернионы и привязка порталов к кораблям (IplShipPortalAnchor)](Кватернионы_и_привязка_порталов_к_кораблям_IplShipPortalAnchor.md) (2 shared connections)
- [NBT-сериализация меток кусков и сессий](NBT-сериализация_меток_кусков_и_сессий.md) (1 shared connections)
- [Коллизии сущностей на границе портала (PortalCollisionHandler)](Коллизии_сущностей_на_границе_портала_PortalCollisionHandler.md) (1 shared connections)
- [Отрисовка каркасных линий и рамок жезла (WireRenderingHelper)](Отрисовка_каркасных_линий_и_рамок_жезла_WireRenderingHelper.md) (1 shared connections)

## Source Files

- `src/main/java/ipl/sable/transit/IplShipNetherPortal.java`
- `src/main/java/qouteall/imm_ptl/core/portal/custom_portal_gen/form/DiligentMatcher.java`
- `src/main/java/qouteall/q_misc_util/Helper.java`
- `src/main/java/qouteall/q_misc_util/my_util/AARotation.java`
- `src/main/java/qouteall/q_misc_util/my_util/IntMatrix3.java`

## Audit Trail

- EXTRACTED: 137 (96%)
- INFERRED: 5 (4%)
- AMBIGUOUS: 0 (0%)

---

*Part of the graphify knowledge wiki. See [index](index.md) to navigate.*