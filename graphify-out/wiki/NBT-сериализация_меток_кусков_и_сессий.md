# NBT-сериализация меток кусков и сессий

> 73 nodes · cohesion 0.08

## Key Concepts

- **CompoundTag** (209 connections) — `tests/pieces/fixtures/net/minecraft/nbt/CompoundTag.java`
- **ListTag** (46 connections) — `tests/pieces/fixtures/net/minecraft/nbt/ListTag.java`
- **.put()** (29 connections) — `tests/pieces/fixtures/net/minecraft/nbt/CompoundTag.java`
- **.addAdditionalSaveData()** (21 connections) — `src/main/java/qouteall/imm_ptl/core/portal/Portal.java`
- **.add()** (17 connections) — `tests/pieces/fixtures/net/minecraft/nbt/ListTag.java`
- **Tag** (17 connections) — `tests/pieces/fixtures/net/minecraft/nbt/Tag.java`
- **.putDouble()** (15 connections) — `tests/pieces/fixtures/net/minecraft/nbt/CompoundTag.java`
- **.putInt()** (14 connections) — `tests/pieces/fixtures/net/minecraft/nbt/CompoundTag.java`
- **.encode()** (13 connections) — `src/main/java/ipl/sable/transit/IplPieceMap.java`
- **.seedLocal()** (12 connections) — `src/main/java/ipl/sable/client/IplGrabChainClient.java`
- **.labelPackets()** (12 connections) — `src/main/java/ipl/sable/transit/IplStraddleSessionSync.java`
- **.putBoolean()** (12 connections) — `tests/pieces/fixtures/net/minecraft/nbt/CompoundTag.java`
- **.toTag()** (10 connections) — `src/main/java/qouteall/imm_ptl/core/portal/animation/NormalAnimation.java`
- **.save()** (10 connections) — `src/main/java/qouteall/imm_ptl/core/portal/global_portals/GlobalPortalStorage.java`
- **.toTag()** (10 connections) — `src/main/java/qouteall/imm_ptl/core/portal/nether_portal/BlockPortalShape.java`
- **.addAdditionalSaveData()** (10 connections) — `src/main/java/qouteall/imm_ptl/core/portal/nether_portal/BreakablePortalEntity.java`
- **.save()** (9 connections) — `src/main/java/ipl/sable/transit/IplShipPortalAnchor.java`
- **.writeToTag()** (9 connections) — `src/main/java/qouteall/imm_ptl/core/portal/animation/PortalAnimation.java`
- **.putVec3d()** (9 connections) — `src/main/java/qouteall/q_misc_util/Helper.java`
- **.putLong()** (9 connections) — `tests/pieces/fixtures/net/minecraft/nbt/CompoundTag.java`
- **.encode()** (8 connections) — `src/main/java/ipl/sable/transit/IplStraddleSessionSync.java`
- **.sendLabels()** (8 connections) — `src/main/java/ipl/sable/transit/IplStraddleSessionSync.java`
- **.sendSnapshotTo()** (8 connections) — `src/main/java/ipl/sable/transit/IplStraddleSessionSync.java`
- **.testRemoteProcedureCall()** (8 connections) — `src/main/java/qouteall/imm_ptl/core/commands/ClientDebugCommand.java`
- **.toTag()** (8 connections) — `src/main/java/qouteall/imm_ptl/core/portal/animation/OscillationAnimation.java`
- *... and 48 more nodes in this community*

## Relationships

- [Чтение и декодирование NBT-данных порталов](Чтение_и_декодирование_NBT-данных_порталов.md) (54 shared connections)
- [Вспомогательные структуры и диагностика IPSable](Вспомогательные_структуры_и_диагностика_IPSable.md) (42 shared connections)
- [Базовые утилиты и ядро Immersive Portals (Helper, McHelper)](Базовые_утилиты_и_ядро_Immersive_Portals_Helper,_McHelper.md) (41 shared connections)
- [Сущность портала, зеркала и флип корабля (Portal, IplShipFlip)](Сущность_портала,_зеркала_и_флип_корабля_Portal,_IplShipFlip.md) (19 shared connections)
- [Сериализация форм и колебательная анимация порталов](Сериализация_форм_и_колебательная_анимация_порталов.md) (13 shared connections)
- [Кватернионы и привязка порталов к кораблям (IplShipPortalAnchor)](Кватернионы_и_привязка_порталов_к_кораблям_IplShipPortalAnchor.md) (11 shared connections)
- [Сетевая рассылка сессий и дельт меток кусков (IplStraddleSessionSync)](Сетевая_рассылка_сессий_и_дельт_меток_кусков_IplStraddleSessionSync.md) (9 shared connections)
- [Анимации движения и вращения порталов (NormalAnimation)](Анимации_движения_и_вращения_порталов_NormalAnimation.md) (8 shared connections)
- [Таймлайн применения клиентских кадров сессий (IplSessionTimeline)](Таймлайн_применения_клиентских_кадров_сессий_IplSessionTimeline.md) (8 shared connections)
- [Быстрое хранение блочной формы портала (FastBlockPortalShape)](Быстрое_хранение_блочной_формы_портала_FastBlockPortalShape.md) (7 shared connections)
- [Триангуляция 2D-сеток формы портала (Mesh2D)](Триангуляция_2D-сеток_формы_портала_Mesh2D.md) (7 shared connections)
- [Повоксельная карта кусков и материал контрапций (IplPieceMap)](Повоксельная_карта_кусков_и_материал_контрапций_IplPieceMap.md) (6 shared connections)

## Source Files

- `src/main/java/de/nick1st/imm_ptl/events/ReadPortalDataEvent.java`
- `src/main/java/de/nick1st/imm_ptl/events/WritePortalDataEvent.java`
- `src/main/java/ipl/sable/client/IplGrabChainClient.java`
- `src/main/java/ipl/sable/transit/IplGrabLink.java`
- `src/main/java/ipl/sable/transit/IplPieceMap.java`
- `src/main/java/ipl/sable/transit/IplPieceTracker.java`
- `src/main/java/ipl/sable/transit/IplShipPortalAnchor.java`
- `src/main/java/ipl/sable/transit/IplStraddleSessionSync.java`
- `src/main/java/qouteall/imm_ptl/core/commands/ClientDebugCommand.java`
- `src/main/java/qouteall/imm_ptl/core/portal/BreakableMirror.java`
- `src/main/java/qouteall/imm_ptl/core/portal/Portal.java`
- `src/main/java/qouteall/imm_ptl/core/portal/PortalExtension.java`
- `src/main/java/qouteall/imm_ptl/core/portal/PortalState.java`
- `src/main/java/qouteall/imm_ptl/core/portal/animation/DefaultPortalAnimation.java`
- `src/main/java/qouteall/imm_ptl/core/portal/animation/DeltaUnilateralPortalState.java`
- `src/main/java/qouteall/imm_ptl/core/portal/animation/NormalAnimation.java`
- `src/main/java/qouteall/imm_ptl/core/portal/animation/OscillationAnimation.java`
- `src/main/java/qouteall/imm_ptl/core/portal/animation/PortalAnimation.java`
- `src/main/java/qouteall/imm_ptl/core/portal/animation/PortalAnimationDriver.java`
- `src/main/java/qouteall/imm_ptl/core/portal/animation/RotationAnimation.java`

## Audit Trail

- EXTRACTED: 419 (78%)
- INFERRED: 117 (22%)
- AMBIGUOUS: 0 (0%)

---

*Part of the graphify knowledge wiki. See [index](index.md) to navigate.*