# Таймлайн применения клиентских кадров сессий (IplSessionTimeline)

> 23 nodes · cohesion 0.15

## Key Concepts

- **.holdUntilShown()** (9 connections) — `src/main/java/ipl/sable/client/IplStraddleSessionStore.java`
- **.parse()** (9 connections) — `src/main/java/ipl/sable/client/IplStraddleSessionStore.java`
- **.drainTimed()** (8 connections) — `src/main/java/ipl/sable/client/IplStraddleSessionStore.java`
- **.applyLabelPayload()** (8 connections) — `src/main/java/ipl/sable/client/IplStraddleSessionStore.java`
- **.applySnapshot()** (8 connections) — `src/main/java/ipl/sable/client/IplStraddleSessionStore.java`
- **.shown()** (7 connections) — `src/main/java/ipl/sable/client/IplStraddleSessionStore.java`
- **.get()** (6 connections) — `src/main/java/ipl/sable/client/IplSharedClock.java`
- **.applyLabels()** (6 connections) — `src/main/java/ipl/sable/client/IplStraddleSessionStore.java`
- **.previewAdditions()** (6 connections) — `src/main/java/ipl/sable/client/IplStraddleSessionStore.java`
- **.main()** (6 connections) — `tests/timeline/TimelineTest.java`
- **IplSessionTimeline** (5 connections) — `src/main/java/ipl/sable/client/IplSessionTimeline.java`
- **RemoteCallables** (5 connections) — `src/main/java/ipl/sable/client/IplStraddleSessionStore.java`
- **.renderTime()** (5 connections) — `src/main/java/ipl/sable/client/IplStraddleSessionStore.java`
- **.labels()** (4 connections) — `src/main/java/ipl/sable/client/IplStraddleSessionStore.java`
- **.snapshot()** (4 connections) — `src/main/java/ipl/sable/client/IplStraddleSessionStore.java`
- **Timed** (4 connections) — `src/main/java/ipl/sable/client/IplStraddleSessionStore.java`
- **TimelineTest** (4 connections) — `tests/timeline/TimelineTest.java`
- **.drain()** (3 connections) — `src/main/java/ipl/sable/client/IplSessionTimeline.java`
- **.renderTime()** (3 connections) — `src/main/java/ipl/sable/client/IplSessionTimeline.java`
- **.shown()** (3 connections) — `src/main/java/ipl/sable/client/IplSessionTimeline.java`
- **.check()** (2 connections) — `tests/timeline/TimelineTest.java`
- **Packet** (2 connections) — `tests/timeline/TimelineTest.java`
- **.IplSessionTimeline()** (1 connections) — `src/main/java/ipl/sable/client/IplSessionTimeline.java`

## Relationships

- [Клиентское хранилище сессий и куски призрака (IplStraddleSessionStore)](Клиентское_хранилище_сессий_и_куски_призрака_IplStraddleSessionStore.md) (16 shared connections)
- [NBT-сериализация меток кусков и сессий](NBT-сериализация_меток_кусков_и_сессий.md) (8 shared connections)
- [Чтение и декодирование NBT-данных порталов](Чтение_и_декодирование_NBT-данных_порталов.md) (7 shared connections)
- [Переезд корабля между измерениями и призрак (IplParentDimSync)](Переезд_корабля_между_измерениями_и_призрак_IplParentDimSync.md) (5 shared connections)
- [Инъекции миксинов рендера, сборки и совместимости](Инъекции_миксинов_рендера,_сборки_и_совместимости.md) (2 shared connections)
- [Удалённые вызовы RPC и события жизненного цикла порталов](Удалённые_вызовы_RPC_и_события_жизненного_цикла_порталов.md) (1 shared connections)
- [Клиентские хуки Minecraft, сети и частиц](Клиентские_хуки_Minecraft,_сети_и_частиц.md) (1 shared connections)
- [Единые клиентские часы интерполяции всех измерений (IplSharedClock)](Единые_клиентские_часы_интерполяции_всех_измерений_IplSharedClock.md) (1 shared connections)
- [Повоксельная карта кусков и материал контрапций (IplPieceMap)](Повоксельная_карта_кусков_и_материал_контрапций_IplPieceMap.md) (1 shared connections)
- [Аксессоры часов интерполяции, луча посоха и масс](Аксессоры_часов_интерполяции,_луча_посоха_и_масс.md) (1 shared connections)
- [Вспомогательные структуры и диагностика IPSable](Вспомогательные_структуры_и_диагностика_IPSable.md) (1 shared connections)

## Source Files

- `src/main/java/ipl/sable/client/IplSessionTimeline.java`
- `src/main/java/ipl/sable/client/IplSharedClock.java`
- `src/main/java/ipl/sable/client/IplStraddleSessionStore.java`
- `tests/timeline/TimelineTest.java`

## Audit Trail

- EXTRACTED: 73 (90%)
- INFERRED: 8 (10%)
- AMBIGUOUS: 0 (0%)

---

*Part of the graphify knowledge wiki. See [index](index.md) to navigate.*