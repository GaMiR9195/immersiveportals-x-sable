# Луч посоха Sable через цепочки порталов (IplStaffBeamRoutes)

> 74 nodes · cohesion 0.06

## Key Concepts

- **IplGrabLink** (44 connections) — `src/main/java/ipl/sable/transit/IplGrabLink.java`
- **IplStaffBeamRoutes** (35 connections) — `src/main/java/ipl/sable/client/IplStaffBeamRoutes.java`
- **.render()** (22 connections) — `src/main/java/ipl/sable/client/IplStaffPortalBeamRenderer.java`
- **.build()** (16 connections) — `src/main/java/ipl/sable/client/IplStaffBeamRoutes.java`
- **IplStaffPortalBeamRenderer** (15 connections) — `src/main/java/ipl/sable/client/IplStaffPortalBeamRenderer.java`
- **Route** (14 connections) — `src/main/java/ipl/sable/client/IplStaffBeamRoutes.java`
- **IplGrabChainClient** (13 connections) — `src/main/java/ipl/sable/client/IplGrabChainClient.java`
- **.runs()** (12 connections) — `src/main/java/ipl/sable/client/IplStaffBeamRoutes.java`
- **Run** (11 connections) — `src/main/java/ipl/sable/client/IplStaffBeamRoutes.java`
- **.axisRotation()** (10 connections) — `src/main/java/ipl/sable/client/IplStaffBeamRoutes.java`
- **.peek()** (10 connections) — `src/main/java/ipl/sable/client/IplStaffBeamRoutes.java`
- **.resolve()** (10 connections) — `src/main/java/ipl/sable/client/IplStaffBeamRoutes.java`
- **.ipl$seedBeamLength()** (9 connections) — `src/main/java/ipl/sable/mixin/client/StaffClientHandlerMixin.java`
- **.staffAimPoint()** (8 connections) — `src/main/java/ipl/sable/client/IplStaffBeamRoutes.java`
- **.visualChain()** (8 connections) — `src/main/java/ipl/sable/client/IplStaffBeamRoutes.java`
- **IplBeamRouteSolver.java** (7 connections) — `src/main/java/ipl/sable/client/IplBeamRouteSolver.java`
- **Iso** (7 connections) — `src/main/java/ipl/sable/client/IplBeamRouteSolver.java`
- **.findLivePortal()** (7 connections) — `src/main/java/ipl/sable/client/IplStaffBeamRoutes.java`
- **.append()** (7 connections) — `src/main/java/ipl/sable/transit/IplGrabLink.java`
- **.removeIdentityStretch()** (6 connections) — `src/main/java/ipl/sable/client/IplBeamRouteSolver.java`
- **ChainState** (6 connections) — `src/main/java/ipl/sable/client/IplGrabChainClient.java`
- **.clampToAperture()** (6 connections) — `src/main/java/ipl/sable/client/IplStaffBeamRoutes.java`
- **.endpointInFrame()** (6 connections) — `src/main/java/ipl/sable/client/IplStaffBeamRoutes.java`
- **.segments()** (6 connections) — `src/main/java/ipl/sable/client/IplStaffBeamRoutes.java`
- **Vertex** (6 connections) — `src/main/java/ipl/sable/client/IplStaffBeamRoutes.java`
- *... and 49 more nodes in this community*

## Relationships

- [Состояние портала и динамическая телепортация](Состояние_портала_и_динамическая_телепортация.md) (27 shared connections)
- [Вспомогательные структуры и диагностика IPSable](Вспомогательные_структуры_и_диагностика_IPSable.md) (18 shared connections)
- [Цепочка захвата посоха при флипе корабля (IplGrabChain)](Цепочка_захвата_посоха_при_флипе_корабля_IplGrabChain.md) (15 shared connections)
- [Управление измерениями и глобальные порталы IP](Управление_измерениями_и_глобальные_порталы_IP.md) (15 shared connections)
- [Переезд корабля между измерениями и призрак (IplParentDimSync)](Переезд_корабля_между_измерениями_и_призрак_IplParentDimSync.md) (12 shared connections)
- [Сущность портала, зеркала и флип корабля (Portal, IplShipFlip)](Сущность_портала,_зеркала_и_флип_корабля_Portal,_IplShipFlip.md) (10 shared connections)
- [Переключение миров при рендере и буферы (MixinLevelRenderer)](Переключение_миров_при_рендере_и_буферы_MixinLevelRenderer.md) (10 shared connections)
- [Матрицы камеры и обёртки рендера (GameRenderer, Staff)](Матрицы_камеры_и_обёртки_рендера_GameRenderer,_Staff.md) (6 shared connections)
- [Миксины контейнеров, инвентарей и отправки чанков](Миксины_контейнеров,_инвентарей_и_отправки_чанков.md) (5 shared connections)
- [NBT-сериализация меток кусков и сессий](NBT-сериализация_меток_кусков_и_сессий.md) (4 shared connections)
- [Чтение и декодирование NBT-данных порталов](Чтение_и_декодирование_NBT-данных_порталов.md) (4 shared connections)
- [Хуки взаимодействия игрока с блоками и освещения Flywheel](Хуки_взаимодействия_игрока_с_блоками_и_освещения_Flywheel.md) (4 shared connections)

## Source Files

- `src/main/java/ipl/sable/client/IplBeamRouteSolver.java`
- `src/main/java/ipl/sable/client/IplGrabChainClient.java`
- `src/main/java/ipl/sable/client/IplParentDimSync.java`
- `src/main/java/ipl/sable/client/IplStaffBeamRoutes.java`
- `src/main/java/ipl/sable/client/IplStaffPortalBeamRenderer.java`
- `src/main/java/ipl/sable/client/IplStraddleStaffPick.java`
- `src/main/java/ipl/sable/mixin/client/StaffClientHandlerAccessor.java`
- `src/main/java/ipl/sable/mixin/client/StaffClientHandlerMixin.java`
- `src/main/java/ipl/sable/transit/IplGrabLink.java`

## Audit Trail

- EXTRACTED: 292 (95%)
- INFERRED: 15 (5%)
- AMBIGUOUS: 0 (0%)

---

*Part of the graphify knowledge wiki. See [index](index.md) to navigate.*