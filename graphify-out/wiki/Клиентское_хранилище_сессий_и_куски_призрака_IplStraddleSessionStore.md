# Клиентское хранилище сессий и куски призрака (IplStraddleSessionStore)

> 41 nodes · cohesion 0.10

## Key Concepts

- **IplStraddleSessionStore** (55 connections) — `src/main/java/ipl/sable/client/IplStraddleSessionStore.java`
- **GhostView** (13 connections) — `src/main/java/ipl/sable/client/IplStraddleSessionStore.java`
- **RenderView** (12 connections) — `src/main/java/ipl/sable/client/IplStraddleSessionStore.java`
- **.resolve()** (12 connections) — `src/main/java/ipl/sable/client/IplStraddleSessionStore.java`
- **.isGhost()** (10 connections) — `src/main/java/ipl/sable/client/IplParentDimSync.java`
- **ResolvedSession** (9 connections) — `src/main/java/ipl/sable/client/IplStraddleSessionStore.java`
- **.surrogate()** (9 connections) — `src/main/java/ipl/sable/client/IplStraddleSessionStore.java`
- **.applySessions()** (8 connections) — `src/main/java/ipl/sable/client/IplStraddleSessionStore.java`
- **.changed()** (8 connections) — `src/main/java/ipl/sable/client/IplStraddleSessionStore.java`
- **.computeView()** (8 connections) — `src/main/java/ipl/sable/client/IplStraddleSessionStore.java`
- **.findLivePortal()** (7 connections) — `src/main/java/ipl/sable/client/IplStraddleSessionStore.java`
- **.lookupPortal()** (6 connections) — `src/main/java/ipl/sable/client/IplStraddleSessionStore.java`
- **.missSurrogate()** (6 connections) — `src/main/java/ipl/sable/client/IplStraddleSessionStore.java`
- **.resolveHandoffPortal()** (6 connections) — `src/main/java/ipl/sable/client/IplStraddleSessionStore.java`
- **SessionPortal** (6 connections) — `src/main/java/ipl/sable/client/IplStraddleSessionStore.java`
- **.captureGhostView()** (5 connections) — `src/main/java/ipl/sable/client/IplStraddleSessionStore.java`
- **.enterFrame()** (5 connections) — `src/main/java/ipl/sable/client/IplStraddleSessionStore.java`
- **.sessions()** (5 connections) — `src/main/java/ipl/sable/client/IplStraddleSessionStore.java`
- **.treeEntries()** (5 connections) — `src/main/java/ipl/sable/client/IplStraddleSessionStore.java`
- **.deferred()** (4 connections) — `src/main/java/ipl/sable/client/IplStraddleSessionStore.java`
- **DeferredFrame** (4 connections) — `src/main/java/ipl/sable/client/IplStraddleSessionStore.java`
- **.discardUnreferencedSurrogates()** (4 connections) — `src/main/java/ipl/sable/client/IplStraddleSessionStore.java`
- **.pieces()** (4 connections) — `src/main/java/ipl/sable/client/IplStraddleSessionStore.java`
- **.portal()** (4 connections) — `src/main/java/ipl/sable/client/IplStraddleSessionStore.java`
- **.invalidate()** (4 connections) — `src/main/java/ipl/sable/transit/IplProjectionTree.java`
- *... and 16 more nodes in this community*

## Relationships

- [Переезд корабля между измерениями и призрак (IplParentDimSync)](Переезд_корабля_между_измерениями_и_призрак_IplParentDimSync.md) (16 shared connections)
- [Таймлайн применения клиентских кадров сессий (IplSessionTimeline)](Таймлайн_применения_клиентских_кадров_сессий_IplSessionTimeline.md) (16 shared connections)
- [Вспомогательные структуры и диагностика IPSable](Вспомогательные_структуры_и_диагностика_IPSable.md) (12 shared connections)
- [Сущность портала, зеркала и флип корабля (Portal, IplShipFlip)](Сущность_портала,_зеркала_и_флип_корабля_Portal,_IplShipFlip.md) (9 shared connections)
- [Загрузчик клиентских миров и звук через порталы (ClientWorldLoader)](Загрузчик_клиентских_миров_и_звук_через_порталы_ClientWorldLoader.md) (7 shared connections)
- [Повоксельная карта кусков и материал контрапций (IplPieceMap)](Повоксельная_карта_кусков_и_материал_контрапций_IplPieceMap.md) (6 shared connections)
- [NBT-сериализация меток кусков и сессий](NBT-сериализация_меток_кусков_и_сессий.md) (3 shared connections)
- [Отрисовка секций корабля по кускам (IplPieceRender)](Отрисовка_секций_корабля_по_кускам_IplPieceRender.md) (3 shared connections)
- [Чтение и декодирование NBT-данных порталов](Чтение_и_декодирование_NBT-данных_порталов.md) (2 shared connections)
- [Отображение поз проекций корабля (IplStraddlePoseMap)](Отображение_поз_проекций_корабля_IplStraddlePoseMap.md) (1 shared connections)
- [Матрицы камеры и обёртки рендера (GameRenderer, Staff)](Матрицы_камеры_и_обёртки_рендера_GameRenderer,_Staff.md) (1 shared connections)
- [Обрезка коллизий сущностей и контрапций по плоскости проёма](Обрезка_коллизий_сущностей_и_контрапций_по_плоскости_проёма.md) (1 shared connections)

## Source Files

- `src/main/java/ipl/sable/client/IplParentDimSync.java`
- `src/main/java/ipl/sable/client/IplStraddleSessionStore.java`
- `src/main/java/ipl/sable/transit/IplProjectionTree.java`

## Audit Trail

- EXTRACTED: 162 (96%)
- INFERRED: 6 (4%)
- AMBIGUOUS: 0 (0%)

---

*Part of the graphify knowledge wiki. See [index](index.md) to navigate.*