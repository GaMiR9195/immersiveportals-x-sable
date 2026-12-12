# Мост Sable и правка блоков на проекции (SableBridge, BlockManipulation)

> 64 nodes · cohesion 0.06

## Key Concepts

- **SableBridge** (33 connections) — `src/main/java/ipl/sable/SableBridge.java`
- **BlockManipulationServer** (24 connections) — `src/main/java/qouteall/imm_ptl/core/block_manipulation/BlockManipulationServer.java`
- **BlockManipulationClient** (22 connections) — `src/main/java/qouteall/imm_ptl/core/block_manipulation/BlockManipulationClient.java`
- **SableImpl** (20 connections) — `src/main/java/ipl/sable/SableImpl.java`
- **.subLevelAtPlotPos()** (14 connections) — `src/main/java/ipl/sable/SableImpl.java`
- **.canPlayerReach()** (12 connections) — `src/main/java/qouteall/imm_ptl/core/block_manipulation/BlockManipulationServer.java`
- **.processInteractPacket()** (11 connections) — `src/main/java/qouteall/imm_ptl/core/block_manipulation/BlockManipulationServer.java`
- **.isPlotPos()** (10 connections) — `src/main/java/ipl/sable/SableBridge.java`
- **.isProjectedBlockWithinReach()** (9 connections) — `src/main/java/ipl/sable/SableImpl.java`
- **.processPlayerActionIn()** (9 connections) — `src/main/java/qouteall/imm_ptl/core/block_manipulation/BlockManipulationServer.java`
- **.processUseItemOnIn()** (9 connections) — `src/main/java/qouteall/imm_ptl/core/block_manipulation/BlockManipulationServer.java`
- **.frameAwareDistanceSqr()** (8 connections) — `src/main/java/ipl/sable/SableBridge.java`
- **.updatePointedBlock()** (8 connections) — `src/main/java/qouteall/imm_ptl/core/block_manipulation/BlockManipulationClient.java`
- **.updateTargetedBlockThroughPortal()** (8 connections) — `src/main/java/qouteall/imm_ptl/core/block_manipulation/BlockManipulationClient.java`
- **.doProcessPlayerAction()** (8 connections) — `src/main/java/qouteall/imm_ptl/core/block_manipulation/BlockManipulationServer.java`
- **.doProcessUseItemOn()** (8 connections) — `src/main/java/qouteall/imm_ptl/core/block_manipulation/BlockManipulationServer.java`
- **.processPlayerActionPacket()** (8 connections) — `src/main/java/qouteall/imm_ptl/core/block_manipulation/BlockManipulationServer.java`
- **.processUseItemOnPacket()** (8 connections) — `src/main/java/qouteall/imm_ptl/core/block_manipulation/BlockManipulationServer.java`
- **ServerGamePacketListenerMixin** (7 connections) — `src/main/java/ipl/sable/mixin/ServerGamePacketListenerMixin.java`
- **.ipl$playerActionOnProjectedShip()** (7 connections) — `src/main/java/ipl/sable/mixin/ServerGamePacketListenerMixin.java`
- **.clientPlotOwnerDimension()** (7 connections) — `src/main/java/ipl/sable/SableBridge.java`
- **.foreignPlotOwnerLevel()** (7 connections) — `src/main/java/ipl/sable/SableBridge.java`
- **.isProjectedBlockWithinReach()** (7 connections) — `src/main/java/ipl/sable/SableBridge.java`
- **.lookupNonAirSubLevelBlockAt()** (7 connections) — `src/main/java/ipl/sable/SableBridge.java`
- **.plotAwareLevel()** (7 connections) — `src/main/java/ipl/sable/SableBridge.java`
- *... and 39 more nodes in this community*

## Relationships

- [Управление измерениями и глобальные порталы IP](Управление_измерениями_и_глобальные_порталы_IP.md) (31 shared connections)
- [Целочисленные коробки и поиск рамок Незер-портала (IntBox)](Целочисленные_коробки_и_поиск_рамок_Незер-портала_IntBox.md) (18 shared connections)
- [Порталы мирового зацикливания (WorldWrappingPortal)](Порталы_мирового_зацикливания_WorldWrappingPortal.md) (16 shared connections)
- [Серверный трекинг чанков через порталы и жезл порталов](Серверный_трекинг_чанков_через_порталы_и_жезл_порталов.md) (15 shared connections)
- [Состояние портала и динамическая телепортация](Состояние_портала_и_динамическая_телепортация.md) (12 shared connections)
- [Вспомогательные структуры и диагностика IPSable](Вспомогательные_структуры_и_диагностика_IPSable.md) (10 shared connections)
- [Клиентские хуки Minecraft, сети и частиц](Клиентские_хуки_Minecraft,_сети_и_частиц.md) (8 shared connections)
- [Реестр и рендер контрапций Create на кораблях (IplContraptions)](Реестр_и_рендер_контрапций_Create_на_кораблях_IplContraptions.md) (8 shared connections)
- [Перенаправление сетевых пакетов по измерениям (PacketRedirection)](Перенаправление_сетевых_пакетов_по_измерениям_PacketRedirection.md) (7 shared connections)
- [Клиентский рендер порталов и телепортация IP](Клиентский_рендер_порталов_и_телепортация_IP.md) (7 shared connections)
- [Сущность портала, зеркала и флип корабля (Portal, IplShipFlip)](Сущность_портала,_зеркала_и_флип_корабля_Portal,_IplShipFlip.md) (7 shared connections)
- [Сетевые кадры координат игроков на проекциях (IplEntityFrames)](Сетевые_кадры_координат_игроков_на_проекциях_IplEntityFrames.md) (6 shared connections)

## Source Files

- `src/main/java/ipl/sable/SableBridge.java`
- `src/main/java/ipl/sable/SableImpl.java`
- `src/main/java/ipl/sable/mixin/ServerGamePacketListenerMixin.java`
- `src/main/java/qouteall/imm_ptl/core/IPMcHelper.java`
- `src/main/java/qouteall/imm_ptl/core/block_manipulation/BlockManipulationClient.java`
- `src/main/java/qouteall/imm_ptl/core/block_manipulation/BlockManipulationServer.java`
- `src/main/java/qouteall/imm_ptl/core/block_manipulation/CrossPortalPresence.java`

## Audit Trail

- EXTRACTED: 326 (100%)
- INFERRED: 1 (0%)
- AMBIGUOUS: 0 (0%)

---

*Part of the graphify knowledge wiki. See [index](index.md) to navigate.*