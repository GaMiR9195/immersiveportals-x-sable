# Коллизии сущностей на границе портала (PortalCollisionHandler)

> 100 nodes · cohesion 0.04

## Key Concepts

- **net.minecraft.world.phys.AABB** (176 connections)
- **MixinEntity** (43 connections) — `src/main/java/qouteall/imm_ptl/core/mixin/common/collision/MixinEntity.java`
- **PortalCollisionHandler** (35 connections) — `src/main/java/qouteall/imm_ptl/core/collision/PortalCollisionHandler.java`
- **CollisionHelper** (32 connections) — `src/main/java/qouteall/imm_ptl/core/collision/CollisionHelper.java`
- **IEEntity** (31 connections) — `src/main/java/qouteall/imm_ptl/core/ducks/IEEntity.java`
- **net.minecraft.world.phys.shapes.VoxelShape** (28 connections)
- **.handleOtherSideMove()** (19 connections) — `src/main/java/qouteall/imm_ptl/core/collision/PortalCollisionHandler.java`
- **.handleCollisionWithShapeProcessor()** (17 connections) — `src/main/java/qouteall/imm_ptl/core/collision/CollisionHelper.java`
- **.ip_getCollidingPortal()** (15 connections) — `src/main/java/qouteall/imm_ptl/core/ducks/IEEntity.java`
- **Override** (13 connections)
- **IEEntity.java** (11 connections) — `src/main/java/qouteall/imm_ptl/core/ducks/IEEntity.java`
- **.redirectHandleCollisions()** (11 connections) — `src/main/java/qouteall/imm_ptl/core/mixin/common/collision/MixinEntity.java`
- **.collideBoundingBox()** (10 connections) — `src/main/java/qouteall/imm_ptl/core/collision/CollisionHelper.java`
- **.getStretchedBoundingBox()** (10 connections) — `src/main/java/qouteall/imm_ptl/core/collision/CollisionHelper.java`
- **.updateCollidingPortalForWorld()** (10 connections) — `src/main/java/qouteall/imm_ptl/core/collision/CollisionHelper.java`
- **.handleThisSideMove()** (10 connections) — `src/main/java/qouteall/imm_ptl/core/collision/PortalCollisionHandler.java`
- **.mayEntityCollideWithPortal()** (9 connections) — `src/main/java/qouteall/imm_ptl/core/collision/CollisionHelper.java`
- **.doHandleCollision()** (9 connections) — `src/main/java/qouteall/imm_ptl/core/collision/PortalCollisionHandler.java`
- **.getGravityDirection()** (9 connections) — `src/main/java/qouteall/imm_ptl/core/compat/GravityChangerInterface.java`
- **.ip_passPortals()** (9 connections) — `src/main/java/qouteall/imm_ptl/core/mixin/client/particle/MixinParticle.java`
- **IEEntity_Collision.java** (9 connections) — `src/main/java/qouteall/imm_ptl/core/mixin/common/collision/IEEntity_Collision.java`
- **.clipVoxelShape()** (8 connections) — `src/main/java/qouteall/imm_ptl/core/collision/CollisionHelper.java`
- **.notifyCollidingPortals()** (8 connections) — `src/main/java/qouteall/imm_ptl/core/collision/CollisionHelper.java`
- **.processThisSideCollisionShape()** (8 connections) — `src/main/java/qouteall/imm_ptl/core/collision/PortalCollisionHandler.java`
- **.onSetPos()** (8 connections) — `src/main/java/qouteall/imm_ptl/core/mixin/common/collision/MixinEntity.java`
- *... and 75 more nodes in this community*

## Relationships

- [Базовые утилиты и ядро Immersive Portals (Helper, McHelper)](Базовые_утилиты_и_ядро_Immersive_Portals_Helper,_McHelper.md) (46 shared connections)
- [Состояние портала и динамическая телепортация](Состояние_портала_и_динамическая_телепортация.md) (46 shared connections)
- [Реестр и рендер контрапций Create на кораблях (IplContraptions)](Реестр_и_рендер_контрапций_Create_на_кораблях_IplContraptions.md) (35 shared connections)
- [Вспомогательные структуры и диагностика IPSable](Вспомогательные_структуры_и_диагностика_IPSable.md) (28 shared connections)
- [Геометрические формы порталов (PortalShape, Box, Rectangular)](Геометрические_формы_порталов_PortalShape,_Box,_Rectangular.md) (28 shared connections)
- [Серверная телепортация игроков и сущностей](Серверная_телепортация_игроков_и_сущностей.md) (24 shared connections)
- [Сущность портала, зеркала и флип корабля (Portal, IplShipFlip)](Сущность_портала,_зеркала_и_флип_корабля_Portal,_IplShipFlip.md) (21 shared connections)
- [Клиентские хуки Minecraft, сети и частиц](Клиентские_хуки_Minecraft,_сети_и_частиц.md) (17 shared connections)
- [Дерево проекций корабля и запросы по кускам (IplProjectionTree)](Дерево_проекций_корабля_и_запросы_по_кускам_IplProjectionTree.md) (13 shared connections)
- [Интеграция смены гравитации (GravityChangerInterface)](Интеграция_смены_гравитации_GravityChangerInterface.md) (13 shared connections)
- [Клиентский рендер порталов и телепортация IP](Клиентский_рендер_порталов_и_телепортация_IP.md) (11 shared connections)
- [Матрицы камеры и обёртки рендера (GameRenderer, Staff)](Матрицы_камеры_и_обёртки_рендера_GameRenderer,_Staff.md) (11 shared connections)

## Source Files

- `src/main/java/qouteall/imm_ptl/core/McHelper.java`
- `src/main/java/qouteall/imm_ptl/core/collision/CollisionHelper.java`
- `src/main/java/qouteall/imm_ptl/core/collision/PortalCollisionEntry.java`
- `src/main/java/qouteall/imm_ptl/core/collision/PortalCollisionHandler.java`
- `src/main/java/qouteall/imm_ptl/core/compat/GravityChangerInterface.java`
- `src/main/java/qouteall/imm_ptl/core/ducks/IEEntity.java`
- `src/main/java/qouteall/imm_ptl/core/mixin/client/particle/MixinParticle.java`
- `src/main/java/qouteall/imm_ptl/core/mixin/common/MixinServerLevel.java`
- `src/main/java/qouteall/imm_ptl/core/mixin/common/collision/IEEntity_Collision.java`
- `src/main/java/qouteall/imm_ptl/core/mixin/common/collision/MixinEntity.java`
- `src/main/java/qouteall/q_misc_util/Helper.java`

## Audit Trail

- EXTRACTED: 579 (92%)
- INFERRED: 49 (8%)
- AMBIGUOUS: 0 (0%)

---

*Part of the graphify knowledge wiki. See [index](index.md) to navigate.*