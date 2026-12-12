# Сетевые кадры координат игроков на проекциях (IplEntityFrames)

> 23 nodes · cohesion 0.13

## Key Concepts

- **MixinServerEntity.java** (23 connections) — `src/main/java/qouteall/imm_ptl/core/mixin/common/entity_sync/MixinServerEntity.java`
- **ServerGamePacketListenerMixin.java** (18 connections) — `src/main/java/ipl/sable/mixin/ServerGamePacketListenerMixin.java`
- **IplEntityFrames.java** (17 connections) — `src/main/java/ipl/sable/transit/IplEntityFrames.java`
- **MixinServerEntity** (14 connections) — `src/main/java/qouteall/imm_ptl/core/mixin/common/entity_sync/MixinServerEntity.java`
- **LocalPlayerMixin.java** (13 connections) — `src/main/java/ipl/sable/mixin/client/LocalPlayerMixin.java`
- **IplEntityFrames** (13 connections) — `src/main/java/ipl/sable/transit/IplEntityFrames.java`
- **net.minecraft.network.protocol.game.ServerboundMovePlayerPacket** (10 connections)
- **ServerEntityMixin.java** (10 connections) — `src/main/java/ipl/sable/mixin/ServerEntityMixin.java`
- **MovePlayerPacketMixin.java** (8 connections) — `src/main/java/ipl/sable/mixin/MovePlayerPacketMixin.java`
- **ServerPlayerMixin.java** (8 connections) — `src/main/java/ipl/sable/mixin/ServerPlayerMixin.java`
- **net.minecraft.server.level.ServerEntity** (6 connections)
- **.ipl$decodeInAttachedFrame()** (5 connections) — `src/main/java/ipl/sable/mixin/ServerGamePacketListenerMixin.java`
- **IEEntityTrackerEntry** (5 connections) — `src/main/java/qouteall/imm_ptl/core/ducks/IEEntityTrackerEntry.java`
- **LocalPlayerMixin** (4 connections) — `src/main/java/ipl/sable/mixin/client/LocalPlayerMixin.java`
- **ServerEntityMixin** (4 connections) — `src/main/java/ipl/sable/mixin/ServerEntityMixin.java`
- **.onTick()** (4 connections) — `src/main/java/qouteall/imm_ptl/core/mixin/common/entity_sync/MixinServerEntity.java`
- **.ip_updateTrackedEntityPosition()** (3 connections) — `src/main/java/qouteall/imm_ptl/core/ducks/IEEntityTrackerEntry.java`
- **.ip_updateTrackedEntityPosition()** (3 connections) — `src/main/java/qouteall/imm_ptl/core/mixin/common/entity_sync/MixinServerEntity.java`
- **.onSendChanges()** (3 connections) — `src/main/java/qouteall/imm_ptl/core/mixin/common/entity_sync/MixinServerEntity.java`
- **net.minecraft.network.protocol.game.VecDeltaCodec** (2 connections)
- **.IplEntityFrames()** (1 connections) — `src/main/java/ipl/sable/transit/IplEntityFrames.java`
- **IEEntityTrackerEntry.java** (1 connections) — `src/main/java/qouteall/imm_ptl/core/ducks/IEEntityTrackerEntry.java`
- **Override** (1 connections)

## Relationships

- [Инъекции миксинов рендера, сборки и совместимости](Инъекции_миксинов_рендера,_сборки_и_совместимости.md) (20 shared connections)
- [Клиентские хуки Minecraft, сети и частиц](Клиентские_хуки_Minecraft,_сети_и_частиц.md) (15 shared connections)
- [Перенаправление сетевых пакетов по измерениям (PacketRedirection)](Перенаправление_сетевых_пакетов_по_измерениям_PacketRedirection.md) (11 shared connections)
- [Вспомогательные структуры и диагностика IPSable](Вспомогательные_структуры_и_диагностика_IPSable.md) (9 shared connections)
- [Базовые утилиты и ядро Immersive Portals (Helper, McHelper)](Базовые_утилиты_и_ядро_Immersive_Portals_Helper,_McHelper.md) (7 shared connections)
- [Матрицы камеры и обёртки рендера (GameRenderer, Staff)](Матрицы_камеры_и_обёртки_рендера_GameRenderer,_Staff.md) (6 shared connections)
- [Мост Sable и правка блоков на проекции (SableBridge, BlockManipulation)](Мост_Sable_и_правка_блоков_на_проекции_SableBridge,_BlockManipulation.md) (6 shared connections)
- [Дерево проекций корабля и запросы по кускам (IplProjectionTree)](Дерево_проекций_корабля_и_запросы_по_кускам_IplProjectionTree.md) (6 shared connections)
- [Декодирование пакетов позиции игрока на проекции](Декодирование_пакетов_позиции_игрока_на_проекции.md) (5 shared connections)
- [Реестр и рендер контрапций Create на кораблях (IplContraptions)](Реестр_и_рендер_контрапций_Create_на_кораблях_IplContraptions.md) (4 shared connections)
- [Управление измерениями и глобальные порталы IP](Управление_измерениями_и_глобальные_порталы_IP.md) (3 shared connections)
- [Хуки взаимодействия игрока с блоками и освещения Flywheel](Хуки_взаимодействия_игрока_с_блоками_и_освещения_Flywheel.md) (3 shared connections)

## Source Files

- `src/main/java/ipl/sable/mixin/MovePlayerPacketMixin.java`
- `src/main/java/ipl/sable/mixin/ServerEntityMixin.java`
- `src/main/java/ipl/sable/mixin/ServerGamePacketListenerMixin.java`
- `src/main/java/ipl/sable/mixin/ServerPlayerMixin.java`
- `src/main/java/ipl/sable/mixin/client/LocalPlayerMixin.java`
- `src/main/java/ipl/sable/transit/IplEntityFrames.java`
- `src/main/java/qouteall/imm_ptl/core/ducks/IEEntityTrackerEntry.java`
- `src/main/java/qouteall/imm_ptl/core/mixin/common/entity_sync/MixinServerEntity.java`

## Audit Trail

- EXTRACTED: 141 (99%)
- INFERRED: 2 (1%)
- AMBIGUOUS: 0 (0%)

---

*Part of the graphify knowledge wiki. See [index](index.md) to navigate.*