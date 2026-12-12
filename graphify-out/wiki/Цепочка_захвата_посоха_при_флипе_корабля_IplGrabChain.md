# Цепочка захвата посоха при флипе корабля (IplGrabChain)

> 39 nodes · cohesion 0.10

## Key Concepts

- **IplGrabChain** (31 connections) — `src/main/java/ipl/sable/transit/IplGrabChain.java`
- **org.joml.Quaterniond** (29 connections)
- **.tellClientToInvoke()** (20 connections) — `src/main/java/qouteall/q_misc_util/api/McRemoteProcedureCall.java`
- **.onBodyTransit()** (16 connections) — `src/main/java/ipl/sable/transit/IplGrabChain.java`
- **.seedChain()** (14 connections) — `src/main/java/ipl/sable/transit/IplGrabChain.java`
- **.resolveSeed()** (12 connections) — `src/main/java/ipl/sable/transit/IplGrabChain.java`
- **.recipients()** (10 connections) — `src/main/java/ipl/sable/transit/IplShipFlip.java`
- **.broadcast()** (9 connections) — `src/main/java/ipl/sable/transit/IplGrabChain.java`
- **.mapGoal()** (8 connections) — `src/main/java/ipl/sable/transit/IplGrabChain.java`
- **.afterCrossMove()** (7 connections) — `src/main/java/ipl/sable/transit/IplGrabChain.java`
- **.liveSession()** (7 connections) — `src/main/java/ipl/sable/transit/IplGrabChain.java`
- **.sessionsOf()** (7 connections) — `src/main/java/ipl/sable/transit/IplGrabChain.java`
- **.ownerLevel()** (6 connections) — `src/main/java/ipl/sable/atlas/IplScenes.java`
- **Segment** (6 connections) — `src/main/java/ipl/sable/client/IplStaffBeamRoutes.java`
- **.chainEnd()** (6 connections) — `src/main/java/ipl/sable/transit/IplGrabChain.java`
- **.failSeed()** (6 connections) — `src/main/java/ipl/sable/transit/IplGrabChain.java`
- **.findPortal()** (6 connections) — `src/main/java/ipl/sable/transit/IplGrabChain.java`
- **.flushHandoffs()** (6 connections) — `src/main/java/ipl/sable/transit/IplShipFlip.java`
- **dev.simulated_team.simulated.content.physics_staff.PhysicsStaffServerHandler** (5 connections)
- **.accessor()** (5 connections) — `src/main/java/ipl/sable/transit/IplGrabChain.java`
- **.begin()** (5 connections) — `src/main/java/ipl/sable/transit/IplGrabChain.java`
- **.end()** (5 connections) — `src/main/java/ipl/sable/transit/IplGrabChain.java`
- **Frame** (5 connections) — `src/main/java/ipl/sable/transit/IplGrabChain.java`
- **PendingRotation** (5 connections) — `src/main/java/ipl/sable/transit/IplGrabChain.java`
- **.beforeCrossMove()** (4 connections) — `src/main/java/ipl/sable/transit/IplGrabChain.java`
- *... and 14 more nodes in this community*

## Relationships

- [Сущность портала, зеркала и флип корабля (Portal, IplShipFlip)](Сущность_портала,_зеркала_и_флип_корабля_Portal,_IplShipFlip.md) (18 shared connections)
- [Вспомогательные структуры и диагностика IPSable](Вспомогательные_структуры_и_диагностика_IPSable.md) (16 shared connections)
- [Луч посоха Sable через цепочки порталов (IplStaffBeamRoutes)](Луч_посоха_Sable_через_цепочки_порталов_IplStaffBeamRoutes.md) (15 shared connections)
- [Перетаскивание корабля посохом через портал (StaffDragSession)](Перетаскивание_корабля_посохом_через_портал_StaffDragSession.md) (14 shared connections)
- [Серверный трекинг чанков через порталы и жезл порталов](Серверный_трекинг_чанков_через_порталы_и_жезл_порталов.md) (12 shared connections)
- [Стек измерений и загрузчики чанков (Dimension Stack)](Стек_измерений_и_загрузчики_чанков_Dimension_Stack.md) (9 shared connections)
- [Сетевая рассылка сессий и дельт меток кусков (IplStraddleSessionSync)](Сетевая_рассылка_сессий_и_дельт_меток_кусков_IplStraddleSessionSync.md) (6 shared connections)
- [Управление измерениями и глобальные порталы IP](Управление_измерениями_и_глобальные_порталы_IP.md) (5 shared connections)
- [NBT-сериализация меток кусков и сессий](NBT-сериализация_меток_кусков_и_сессий.md) (5 shared connections)
- [Отображение поз проекций корабля (IplStraddlePoseMap)](Отображение_поз_проекций_корабля_IplStraddlePoseMap.md) (4 shared connections)
- [Состояние портала и динамическая телепортация](Состояние_портала_и_динамическая_телепортация.md) (4 shared connections)
- [Трекер истории кусков и протяжка проёмов (IplPieceTracker)](Трекер_истории_кусков_и_протяжка_проёмов_IplPieceTracker.md) (4 shared connections)

## Source Files

- `src/main/java/ipl/sable/atlas/IplScenes.java`
- `src/main/java/ipl/sable/client/IplStaffBeamRoutes.java`
- `src/main/java/ipl/sable/mixin/StaffServerHandlerAccessor.java`
- `src/main/java/ipl/sable/transit/IplGrabChain.java`
- `src/main/java/ipl/sable/transit/IplGrabLink.java`
- `src/main/java/ipl/sable/transit/IplShipFlip.java`
- `src/main/java/qouteall/q_misc_util/api/McRemoteProcedureCall.java`

## Audit Trail

- EXTRACTED: 205 (97%)
- INFERRED: 7 (3%)
- AMBIGUOUS: 0 (0%)

---

*Part of the graphify knowledge wiki. See [index](index.md) to navigate.*