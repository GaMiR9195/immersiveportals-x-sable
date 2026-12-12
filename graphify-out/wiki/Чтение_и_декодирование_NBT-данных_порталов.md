# Чтение и декодирование NBT-данных порталов

> 45 nodes · cohesion 0.10

## Key Concepts

- **.readAdditionalSaveData()** (25 connections) — `src/main/java/qouteall/imm_ptl/core/portal/Portal.java`
- **.contains()** (19 connections) — `tests/pieces/fixtures/net/minecraft/nbt/CompoundTag.java`
- **.decode()** (17 connections) — `src/main/java/ipl/sable/transit/IplPieceMap.java`
- **.getList()** (15 connections) — `tests/pieces/fixtures/net/minecraft/nbt/CompoundTag.java`
- **.getDouble()** (14 connections) — `tests/pieces/fixtures/net/minecraft/nbt/CompoundTag.java`
- **.getInt()** (14 connections) — `tests/pieces/fixtures/net/minecraft/nbt/CompoundTag.java`
- **.size()** (14 connections) — `tests/pieces/fixtures/net/minecraft/nbt/ListTag.java`
- **.getBoolean()** (13 connections) — `tests/pieces/fixtures/net/minecraft/nbt/CompoundTag.java`
- **.deserialize()** (11 connections) — `src/main/java/qouteall/imm_ptl/core/portal/animation/NormalAnimation.java`
- **.readFromTag()** (11 connections) — `src/main/java/qouteall/imm_ptl/core/portal/animation/PortalAnimation.java`
- **.getPortalsFromTag()** (11 connections) — `src/main/java/qouteall/imm_ptl/core/portal/global_portals/GlobalPortalStorage.java`
- **.readAdditionalSaveData()** (11 connections) — `src/main/java/qouteall/imm_ptl/core/portal/nether_portal/BreakablePortalEntity.java`
- **.deserialize()** (9 connections) — `src/main/java/qouteall/imm_ptl/core/portal/animation/RotationAnimation.java`
- **.fromTag()** (9 connections) — `src/main/java/qouteall/imm_ptl/core/portal/animation/UnilateralPortalState.java`
- **.readAdditionalSaveData()** (9 connections) — `src/main/java/qouteall/imm_ptl/core/portal/BreakableMirror.java`
- **.getVec3d()** (9 connections) — `src/main/java/qouteall/q_misc_util/Helper.java`
- **.getLong()** (9 connections) — `tests/pieces/fixtures/net/minecraft/nbt/CompoundTag.java`
- **.fromNbt()** (8 connections) — `src/main/java/qouteall/imm_ptl/core/portal/animation/DefaultPortalAnimation.java`
- **.fromTag()** (8 connections) — `src/main/java/qouteall/imm_ptl/core/portal/animation/DeltaUnilateralPortalState.java`
- **.readOldMeshFromTag()** (8 connections) — `src/main/java/qouteall/imm_ptl/core/portal/GeometryPortalShape.java`
- **.readOldMeshFromTagNonNormalized()** (8 connections) — `src/main/java/qouteall/imm_ptl/core/portal/GeometryPortalShape.java`
- **.fromTag()** (8 connections) — `src/main/java/qouteall/imm_ptl/core/portal/PortalState.java`
- **.fromNbt()** (7 connections) — `src/main/java/qouteall/imm_ptl/core/portal/global_portals/GlobalPortalStorage.java`
- **.readAdditionalSaveData()** (7 connections) — `src/main/java/qouteall/imm_ptl/core/portal/global_portals/WorldWrappingPortal.java`
- **.fromTag()** (7 connections) — `src/main/java/qouteall/q_misc_util/dimension/DimIntIdMap.java`
- *... and 20 more nodes in this community*

## Relationships

- [NBT-сериализация меток кусков и сессий](NBT-сериализация_меток_кусков_и_сессий.md) (54 shared connections)
- [Базовые утилиты и ядро Immersive Portals (Helper, McHelper)](Базовые_утилиты_и_ядро_Immersive_Portals_Helper,_McHelper.md) (13 shared connections)
- [Управление измерениями и глобальные порталы IP](Управление_измерениями_и_глобальные_порталы_IP.md) (9 shared connections)
- [Состояние портала и динамическая телепортация](Состояние_портала_и_динамическая_телепортация.md) (8 shared connections)
- [Сериализация форм и колебательная анимация порталов](Сериализация_форм_и_колебательная_анимация_порталов.md) (8 shared connections)
- [Триангуляция 2D-сеток формы портала (Mesh2D)](Триангуляция_2D-сеток_формы_портала_Mesh2D.md) (8 shared connections)
- [Анимации движения и вращения порталов (NormalAnimation)](Анимации_движения_и_вращения_порталов_NormalAnimation.md) (7 shared connections)
- [Кватернионы и привязка порталов к кораблям (IplShipPortalAnchor)](Кватернионы_и_привязка_порталов_к_кораблям_IplShipPortalAnchor.md) (7 shared connections)
- [Таймлайн применения клиентских кадров сессий (IplSessionTimeline)](Таймлайн_применения_клиентских_кадров_сессий_IplSessionTimeline.md) (7 shared connections)
- [Вспомогательные структуры и диагностика IPSable](Вспомогательные_структуры_и_диагностика_IPSable.md) (6 shared connections)
- [Сущность портала, зеркала и флип корабля (Portal, IplShipFlip)](Сущность_портала,_зеркала_и_флип_корабля_Portal,_IplShipFlip.md) (5 shared connections)
- [Сопоставление блочных рамок кастомных порталов (BlockPortalShape)](Сопоставление_блочных_рамок_кастомных_порталов_BlockPortalShape.md) (5 shared connections)

## Source Files

- `src/main/java/ipl/sable/client/IplGrabChainClient.java`
- `src/main/java/ipl/sable/transit/IplGrabLink.java`
- `src/main/java/ipl/sable/transit/IplPieceMap.java`
- `src/main/java/qouteall/imm_ptl/core/portal/BreakableMirror.java`
- `src/main/java/qouteall/imm_ptl/core/portal/GeometryPortalShape.java`
- `src/main/java/qouteall/imm_ptl/core/portal/Portal.java`
- `src/main/java/qouteall/imm_ptl/core/portal/PortalExtension.java`
- `src/main/java/qouteall/imm_ptl/core/portal/PortalState.java`
- `src/main/java/qouteall/imm_ptl/core/portal/animation/DefaultPortalAnimation.java`
- `src/main/java/qouteall/imm_ptl/core/portal/animation/DeltaUnilateralPortalState.java`
- `src/main/java/qouteall/imm_ptl/core/portal/animation/NormalAnimation.java`
- `src/main/java/qouteall/imm_ptl/core/portal/animation/PortalAnimation.java`
- `src/main/java/qouteall/imm_ptl/core/portal/animation/RotationAnimation.java`
- `src/main/java/qouteall/imm_ptl/core/portal/animation/TimingFunction.java`
- `src/main/java/qouteall/imm_ptl/core/portal/animation/UnilateralPortalState.java`
- `src/main/java/qouteall/imm_ptl/core/portal/global_portals/GlobalPortalStorage.java`
- `src/main/java/qouteall/imm_ptl/core/portal/global_portals/WorldWrappingPortal.java`
- `src/main/java/qouteall/imm_ptl/core/portal/nether_portal/BlockPortalShape.java`
- `src/main/java/qouteall/imm_ptl/core/portal/nether_portal/BreakablePortalEntity.java`
- `src/main/java/qouteall/imm_ptl/peripheral/CommandStickItem.java`

## Audit Trail

- EXTRACTED: 172 (61%)
- INFERRED: 109 (39%)
- AMBIGUOUS: 0 (0%)

---

*Part of the graphify knowledge wiki. See [index](index.md) to navigate.*