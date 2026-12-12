# Переезд корабля между измерениями и призрак (IplParentDimSync)

> 77 nodes · cohesion 0.06

## Key Concepts

- **ClientSubLevel** (160 connections) — `tests/render/fixtures/dev/ryanhcode/sable/sublevel/ClientSubLevel.java`
- **IplParentDimSync** (57 connections) — `src/main/java/ipl/sable/client/IplParentDimSync.java`
- **Ghost** (14 connections) — `src/main/java/ipl/sable/client/IplParentDimSync.java`
- **PortalMapping** (13 connections) — `src/main/java/ipl/sable/client/IplParentDimSync.java`
- **.frame()** (12 connections) — `src/main/java/ipl/sable/client/IplParentDimSync.java`
- **.ghostOf()** (12 connections) — `src/main/java/ipl/sable/client/IplParentDimSync.java`
- **RemoteCallables** (12 connections) — `src/main/java/ipl/sable/client/IplParentDimSync.java`
- **.applyHandoff()** (12 connections) — `src/main/java/ipl/sable/client/IplParentDimSync.java`
- **.clientLevels()** (10 connections) — `src/main/java/ipl/sable/client/IplClientProjections.java`
- **.applyHandoffWhenVisuallyClear()** (10 connections) — `src/main/java/ipl/sable/client/IplParentDimSync.java`
- **.finalizeGhost()** (9 connections) — `src/main/java/ipl/sable/client/IplParentDimSync.java`
- **.move()** (9 connections) — `src/main/java/ipl/sable/client/IplParentDimSync.java`
- **.continueFromGhost()** (8 connections) — `src/main/java/ipl/sable/client/IplParentDimSync.java`
- **.ghostPointInDestination()** (8 connections) — `src/main/java/ipl/sable/client/IplParentDimSync.java`
- **.isVisuallyClear()** (8 connections) — `src/main/java/ipl/sable/client/IplParentDimSync.java`
- **.invalidateActivePasses()** (8 connections) — `src/main/java/ipl/sable/client/IplStraddleRenderCache.java`
- **.plotShift()** (7 connections) — `src/main/java/ipl/sable/client/IplParentDimSync.java`
- **.dimensionKey()** (7 connections) — `src/main/java/ipl/sable/client/IplParentDimSync.java`
- **.seedFrom()** (7 connections) — `src/main/java/ipl/sable/client/IplStraddleStaffPick.java`
- **.findSubLevelAtPlot()** (6 connections) — `src/main/java/ipl/sable/client/IplClientProjections.java`
- **.plotSub()** (6 connections) — `src/main/java/ipl/sable/client/IplClientProjections.java`
- **.rebindDragToSuccessor()** (6 connections) — `src/main/java/ipl/sable/client/IplGrabChainClient.java`
- **.dropGhost()** (6 connections) — `src/main/java/ipl/sable/client/IplParentDimSync.java`
- **.enterFrame()** (6 connections) — `src/main/java/ipl/sable/client/IplParentDimSync.java`
- **.ghostPortalFor()** (6 connections) — `src/main/java/ipl/sable/client/IplParentDimSync.java`
- *... and 52 more nodes in this community*

## Relationships

- [Вспомогательные структуры и диагностика IPSable](Вспомогательные_структуры_и_диагностика_IPSable.md) (36 shared connections)
- [Управление измерениями и глобальные порталы IP](Управление_измерениями_и_глобальные_порталы_IP.md) (20 shared connections)
- [Инъекции миксинов рендера, сборки и совместимости](Инъекции_миксинов_рендера,_сборки_и_совместимости.md) (17 shared connections)
- [Клиентское хранилище сессий и куски призрака (IplStraddleSessionStore)](Клиентское_хранилище_сессий_и_куски_призрака_IplStraddleSessionStore.md) (16 shared connections)
- [Проходы отрисовки проекций и трекинг кораблей (LevelRendererProjection)](Проходы_отрисовки_проекций_и_трекинг_кораблей_LevelRendererProjection.md) (15 shared connections)
- [Отрисовка секций корабля по кускам (IplPieceRender)](Отрисовка_секций_корабля_по_кускам_IplPieceRender.md) (14 shared connections)
- [Отображение поз проекций корабля (IplStraddlePoseMap)](Отображение_поз_проекций_корабля_IplStraddlePoseMap.md) (13 shared connections)
- [Кэш проходов проекций и проверка фрустума (IplStraddleRenderCache)](Кэш_проходов_проекций_и_проверка_фрустума_IplStraddleRenderCache.md) (13 shared connections)
- [Луч посоха Sable через цепочки порталов (IplStaffBeamRoutes)](Луч_посоха_Sable_через_цепочки_порталов_IplStaffBeamRoutes.md) (12 shared connections)
- [Рейкасты и захват посохом сквозь проекции (IplProjectionRaycast)](Рейкасты_и_захват_посохом_сквозь_проекции_IplProjectionRaycast.md) (10 shared connections)
- [Отрисовка блок-сущностей корабля по кускам (IplSubLevelBlockEntityPass)](Отрисовка_блок-сущностей_корабля_по_кускам_IplSubLevelBlockEntityPass.md) (10 shared connections)
- [Синхронизация карт верёвок и совместимость с Sodium](Синхронизация_карт_верёвок_и_совместимость_с_Sodium.md) (9 shared connections)

## Source Files

- `src/main/java/ipl/sable/client/IplClientProjections.java`
- `src/main/java/ipl/sable/client/IplGrabChainClient.java`
- `src/main/java/ipl/sable/client/IplParentDimSync.java`
- `src/main/java/ipl/sable/client/IplProjectionRenderSequence.java`
- `src/main/java/ipl/sable/client/IplStraddleRenderCache.java`
- `src/main/java/ipl/sable/client/IplStraddleStaffPick.java`
- `src/main/java/ipl/sable/mixin/client/ClientSubLevelAccessor.java`
- `src/main/java/ipl/sable/mixin/client/InterpolationClockMixin.java`
- `src/main/java/ipl/sable/render/IplBlockEntityRenderScope.java`
- `tests/render/fixtures/dev/ryanhcode/sable/sublevel/ClientSubLevel.java`

## Audit Trail

- EXTRACTED: 437 (97%)
- INFERRED: 15 (3%)
- AMBIGUOUS: 0 (0%)

---

*Part of the graphify knowledge wiki. See [index](index.md) to navigate.*