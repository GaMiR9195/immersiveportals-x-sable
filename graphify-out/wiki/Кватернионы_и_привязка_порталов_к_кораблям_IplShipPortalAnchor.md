# Кватернионы и привязка порталов к кораблям (IplShipPortalAnchor)

> 79 nodes · cohesion 0.07

## Key Concepts

- **DQuaternion** (164 connections) — `src/main/java/qouteall/q_misc_util/my_util/DQuaternion.java`
- **IplShipPortalAnchor** (33 connections) — `src/main/java/ipl/sable/transit/IplShipPortalAnchor.java`
- **.hamiltonProduct()** (26 connections) — `src/main/java/qouteall/q_misc_util/my_util/DQuaternion.java`
- **.tick()** (20 connections) — `src/main/java/ipl/sable/transit/IplShipPortalAnchor.java`
- **.managePlayerRotationAndChangeGravity()** (18 connections) — `src/main/java/qouteall/imm_ptl/core/render/TransformationManager.java`
- **.rotationByDegrees()** (18 connections) — `src/main/java/qouteall/q_misc_util/my_util/DQuaternion.java`
- **.createPortals()** (16 connections) — `src/main/java/qouteall/imm_ptl/core/portal/custom_portal_gen/form/FlippingFloorSquareForm.java`
- **.getConjugated()** (14 connections) — `src/main/java/qouteall/q_misc_util/my_util/DQuaternion.java`
- **.DQuaternion()** (13 connections) — `src/main/java/qouteall/q_misc_util/my_util/DQuaternion.java`
- **.fixFloatingPointErrorAccumulation()** (13 connections) — `src/main/java/qouteall/q_misc_util/my_util/DQuaternion.java`
- **.drivePortal()** (12 connections) — `src/main/java/ipl/sable/transit/IplShipPortalAnchor.java`
- **.register()** (12 connections) — `src/main/java/ipl/sable/transit/IplShipPortalAnchor.java`
- **Anchor** (11 connections) — `src/main/java/ipl/sable/transit/IplShipPortalAnchor.java`
- **.anchorToShip()** (10 connections) — `src/main/java/ipl/sable/transit/IplShipPortalAnchor.java`
- **.getW()** (10 connections) — `src/main/java/qouteall/q_misc_util/my_util/DQuaternion.java`
- **.getX()** (10 connections) — `src/main/java/qouteall/q_misc_util/my_util/DQuaternion.java`
- **.getY()** (10 connections) — `src/main/java/qouteall/q_misc_util/my_util/DQuaternion.java`
- **.getZ()** (10 connections) — `src/main/java/qouteall/q_misc_util/my_util/DQuaternion.java`
- **.putQuat()** (9 connections) — `src/main/java/ipl/sable/transit/IplShipPortalAnchor.java`
- **Mirror.java** (9 connections) — `src/main/java/qouteall/imm_ptl/core/portal/Mirror.java`
- **.putQuaternion()** (9 connections) — `src/main/java/qouteall/q_misc_util/Helper.java`
- **.interpolate()** (9 connections) — `src/main/java/qouteall/q_misc_util/my_util/DQuaternion.java`
- **.restoreFromDisk()** (8 connections) — `src/main/java/ipl/sable/transit/IplShipPortalAnchor.java`
- **.setRotationTransformationD()** (8 connections) — `src/main/java/qouteall/imm_ptl/core/portal/Portal.java`
- **.getCameraRotationWithGravity()** (8 connections) — `src/main/java/qouteall/imm_ptl/core/render/TransformationManager.java`
- *... and 54 more nodes in this community*

## Relationships

- [Состояние портала и динамическая телепортация](Состояние_портала_и_динамическая_телепортация.md) (44 shared connections)
- [Сущность портала, зеркала и флип корабля (Portal, IplShipFlip)](Сущность_портала,_зеркала_и_флип_корабля_Portal,_IplShipFlip.md) (28 shared connections)
- [Команды управления порталами и кораблями (/portal, /ipxsable)](Команды_управления_порталами_и_кораблями_-portal,_-ipxsable.md) (23 shared connections)
- [Вспомогательные структуры и диагностика IPSable](Вспомогательные_структуры_и_диагностика_IPSable.md) (22 shared connections)
- [Базовые утилиты и ядро Immersive Portals (Helper, McHelper)](Базовые_утилиты_и_ядро_Immersive_Portals_Helper,_McHelper.md) (20 shared connections)
- [Портал Энда и разрушаемые зеркала (EndPortalEntity)](Портал_Энда_и_разрушаемые_зеркала_EndPortalEntity.md) (12 shared connections)
- [NBT-сериализация меток кусков и сессий](NBT-сериализация_меток_кусков_и_сессий.md) (11 shared connections)
- [Управление измерениями и глобальные порталы IP](Управление_измерениями_и_глобальные_порталы_IP.md) (11 shared connections)
- [Клиентский рендер порталов и телепортация IP](Клиентский_рендер_порталов_и_телепортация_IP.md) (11 shared connections)
- [Отрисовка каркасных линий и рамок жезла (WireRenderingHelper)](Отрисовка_каркасных_линий_и_рамок_жезла_WireRenderingHelper.md) (10 shared connections)
- [Стек измерений и загрузчики чанков (Dimension Stack)](Стек_измерений_и_загрузчики_чанков_Dimension_Stack.md) (8 shared connections)
- [Порталы мирового зацикливания (WorldWrappingPortal)](Порталы_мирового_зацикливания_WorldWrappingPortal.md) (8 shared connections)

## Source Files

- `src/main/java/ipl/sable/SableImpl.java`
- `src/main/java/ipl/sable/transit/IplShipPortalAnchor.java`
- `src/main/java/qouteall/imm_ptl/core/api/PortalAPI.java`
- `src/main/java/qouteall/imm_ptl/core/compat/GravityChangerInterface.java`
- `src/main/java/qouteall/imm_ptl/core/portal/Mirror.java`
- `src/main/java/qouteall/imm_ptl/core/portal/Portal.java`
- `src/main/java/qouteall/imm_ptl/core/portal/PortalManipulation.java`
- `src/main/java/qouteall/imm_ptl/core/portal/animation/UnilateralPortalState.java`
- `src/main/java/qouteall/imm_ptl/core/portal/custom_portal_gen/PortalGenInfo.java`
- `src/main/java/qouteall/imm_ptl/core/portal/custom_portal_gen/form/FlippingFloorSquareForm.java`
- `src/main/java/qouteall/imm_ptl/core/render/TransformationManager.java`
- `src/main/java/qouteall/q_misc_util/Helper.java`
- `src/main/java/qouteall/q_misc_util/my_util/DQuaternion.java`

## Audit Trail

- EXTRACTED: 435 (84%)
- INFERRED: 85 (16%)
- AMBIGUOUS: 0 (0%)

---

*Part of the graphify knowledge wiki. See [index](index.md) to navigate.*