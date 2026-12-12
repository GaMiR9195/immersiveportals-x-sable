# Отрисовка сущностей на границе портала (CrossPortalEntityRenderer)

> 22 nodes · cohesion 0.16

## Key Concepts

- **CrossPortalEntityRenderer** (39 connections) — `src/main/java/qouteall/imm_ptl/core/render/CrossPortalEntityRenderer.java`
- **.getRenderingCameraPos()** (8 connections) — `src/main/java/qouteall/imm_ptl/core/render/CrossPortalEntityRenderer.java`
- **.beforeRenderingEntity()** (7 connections) — `src/main/java/qouteall/imm_ptl/core/render/CrossPortalEntityRenderer.java`
- **.isCrossPortalRenderingEnabled()** (6 connections) — `src/main/java/qouteall/imm_ptl/core/render/CrossPortalEntityRenderer.java`
- **.shouldRenderEntityNow()** (6 connections) — `src/main/java/qouteall/imm_ptl/core/render/CrossPortalEntityRenderer.java`
- **.entitiesNear()** (5 connections) — `src/main/java/qouteall/imm_ptl/core/render/CrossPortalEntityRenderer.java`
- **.getCuttingPortals()** (5 connections) — `src/main/java/qouteall/imm_ptl/core/render/CrossPortalEntityRenderer.java`
- **.isCrossing()** (5 connections) — `src/main/java/qouteall/imm_ptl/core/render/CrossPortalEntityRenderer.java`
- **.onEndRenderingEntitiesAndBlockEntities()** (5 connections) — `src/main/java/qouteall/imm_ptl/core/render/CrossPortalEntityRenderer.java`
- **.refreshPortals()** (5 connections) — `src/main/java/qouteall/imm_ptl/core/render/CrossPortalEntityRenderer.java`
- **.renderEntityProjections()** (5 connections) — `src/main/java/qouteall/imm_ptl/core/render/CrossPortalEntityRenderer.java`
- **.updateCrossings()** (5 connections) — `src/main/java/qouteall/imm_ptl/core/render/CrossPortalEntityRenderer.java`
- **.afterRenderingEntity()** (4 connections) — `src/main/java/qouteall/imm_ptl/core/render/CrossPortalEntityRenderer.java`
- **.init()** (4 connections) — `src/main/java/qouteall/imm_ptl/core/render/CrossPortalEntityRenderer.java`
- **.isSeenFromFarSide()** (4 connections) — `src/main/java/qouteall/imm_ptl/core/render/CrossPortalEntityRenderer.java`
- **.shouldRenderPlayerNormally()** (4 connections) — `src/main/java/qouteall/imm_ptl/core/render/CrossPortalEntityRenderer.java`
- **.isDrawnFromOutside()** (3 connections) — `src/main/java/qouteall/imm_ptl/core/render/CrossPortalEntityRenderer.java`
- **.beginDrawFromOutside()** (2 connections) — `src/main/java/qouteall/imm_ptl/core/render/CrossPortalEntityRenderer.java`
- **.cleanUp()** (2 connections) — `src/main/java/qouteall/imm_ptl/core/render/CrossPortalEntityRenderer.java`
- **.endDrawFromOutside()** (2 connections) — `src/main/java/qouteall/imm_ptl/core/render/CrossPortalEntityRenderer.java`
- **.hasIntersection()** (2 connections) — `src/main/java/qouteall/imm_ptl/core/render/CrossPortalEntityRenderer.java`
- **.isCameraEntitySeenFromOutside()** (2 connections) — `src/main/java/qouteall/imm_ptl/core/render/CrossPortalEntityRenderer.java`

## Relationships

- [Реестр и рендер контрапций Create на кораблях (IplContraptions)](Реестр_и_рендер_контрапций_Create_на_кораблях_IplContraptions.md) (12 shared connections)
- [Переключение миров при рендере и буферы (MixinLevelRenderer)](Переключение_миров_при_рендере_и_буферы_MixinLevelRenderer.md) (10 shared connections)
- [Клиентский рендер порталов и телепортация IP](Клиентский_рендер_порталов_и_телепортация_IP.md) (7 shared connections)
- [Состояние портала и динамическая телепортация](Состояние_портала_и_динамическая_телепортация.md) (6 shared connections)
- [Сущность портала, зеркала и флип корабля (Portal, IplShipFlip)](Сущность_портала,_зеркала_и_флип_корабля_Portal,_IplShipFlip.md) (5 shared connections)
- [Синхронизация карт верёвок и совместимость с Sodium](Синхронизация_карт_верёвок_и_совместимость_с_Sodium.md) (2 shared connections)
- [Загрузчик клиентских миров и звук через порталы (ClientWorldLoader)](Загрузчик_клиентских_миров_и_звук_через_порталы_ClientWorldLoader.md) (2 shared connections)
- [Матрицы камеры и обёртки рендера (GameRenderer, Staff)](Матрицы_камеры_и_обёртки_рендера_GameRenderer,_Staff.md) (2 shared connections)
- [Серверная телепортация игроков и сущностей](Серверная_телепортация_игроков_и_сущностей.md) (2 shared connections)
- [Синхронизация клиентских миров и пакетов верёвок](Синхронизация_клиентских_миров_и_пакетов_верёвок.md) (2 shared connections)
- [Хуки привязки GL-шейдеров и диагностика клипа (IplProgramBindHook)](Хуки_привязки_GL-шейдеров_и_диагностика_клипа_IplProgramBindHook.md) (1 shared connections)
- [Хуки взаимодействия игрока с блоками и освещения Flywheel](Хуки_взаимодействия_игрока_с_блоками_и_освещения_Flywheel.md) (1 shared connections)

## Source Files

- `src/main/java/qouteall/imm_ptl/core/render/CrossPortalEntityRenderer.java`

## Audit Trail

- EXTRACTED: 93 (99%)
- INFERRED: 1 (1%)
- AMBIGUOUS: 0 (0%)

---

*Part of the graphify knowledge wiki. See [index](index.md) to navigate.*