# Дерево проекций корабля и запросы по кускам (IplProjectionTree)

> 82 nodes · cohesion 0.08

## Key Concepts

- **dev.ryanhcode.sable.sublevel.SubLevel** (99 connections)
- **Pose3dc** (88 connections) — `tests/pieces/fixtures/dev/ryanhcode/sable/companion/math/Pose3dc.java`
- **IplProjectionTree** (45 connections) — `src/main/java/ipl/sable/transit/IplProjectionTree.java`
- **Node** (30 connections) — `src/main/java/ipl/sable/transit/IplProjectionTree.java`
- **.of()** (30 connections) — `src/main/java/ipl/sable/transit/IplProjectionTree.java`
- **IplProjectionEntities** (25 connections) — `src/main/java/ipl/sable/transit/IplProjectionEntities.java`
- **.typedPlotQuery()** (20 connections) — `src/main/java/ipl/sable/transit/IplProjectionEntities.java`
- **.clipFrame()** (18 connections) — `src/main/java/ipl/sable/transit/IplProjectionRaycast.java`
- **.plotQuery()** (17 connections) — `src/main/java/ipl/sable/transit/IplProjectionEntities.java`
- **.isEmpty()** (17 connections) — `src/main/java/ipl/sable/transit/IplProjectionTree.java`
- **.chooseCollisionFrame()** (17 connections) — `src/main/java/ipl/sable/transit/IplStraddlePoseMap.java`
- **.typedOtherShipQuery()** (16 connections) — `src/main/java/ipl/sable/transit/IplProjectionEntities.java`
- **.forEachFrameIn()** (16 connections) — `src/main/java/ipl/sable/transit/IplProjectionTree.java`
- **.transformPositionInverse()** (16 connections) — `tests/pieces/fixtures/dev/ryanhcode/sable/companion/math/Pose3dc.java`
- **.entityInsideLevel()** (14 connections) — `src/main/java/ipl/sable/transit/IplProjectionEntities.java`
- **.otherShipQuery()** (14 connections) — `src/main/java/ipl/sable/transit/IplProjectionEntities.java`
- **.clipSubLevel()** (14 connections) — `src/main/java/ipl/sable/transit/IplProjectionRaycast.java`
- **.pieceAt()** (13 connections) — `src/main/java/ipl/sable/transit/IplProjectionTree.java`
- **.getBlockCollisionCut()** (13 connections) — `src/main/java/ipl/sable/transit/IplStraddlePoseMap.java`
- **Attachment** (12 connections) — `src/main/java/ipl/sable/transit/IplEntityFrames.java`
- **.touchedPieces()** (12 connections) — `src/main/java/ipl/sable/transit/IplProjectionEntities.java`
- **.worldPointIn()** (12 connections) — `src/main/java/ipl/sable/transit/IplProjectionTree.java`
- **PieceCut** (12 connections) — `src/main/java/ipl/sable/transit/IplStraddlePoseMap.java`
- **.pieceNear()** (11 connections) — `src/main/java/ipl/sable/transit/IplProjectionEntities.java`
- **.ipl$canInteractWithPieceBlock()** (10 connections) — `src/main/java/ipl/sable/mixin/PlayerMixin.java`
- *... and 57 more nodes in this community*

## Relationships

- [Отображение поз проекций корабля (IplStraddlePoseMap)](Отображение_поз_проекций_корабля_IplStraddlePoseMap.md) (63 shared connections)
- [Вспомогательные структуры и диагностика IPSable](Вспомогательные_структуры_и_диагностика_IPSable.md) (44 shared connections)
- [Управление измерениями и глобальные порталы IP](Управление_измерениями_и_глобальные_порталы_IP.md) (25 shared connections)
- [Рейкасты и захват посохом сквозь проекции (IplProjectionRaycast)](Рейкасты_и_захват_посохом_сквозь_проекции_IplProjectionRaycast.md) (24 shared connections)
- [Обрезка коллизий сущностей и контрапций по плоскости проёма](Обрезка_коллизий_сущностей_и_контрапций_по_плоскости_проёма.md) (23 shared connections)
- [Повоксельная карта кусков и материал контрапций (IplPieceMap)](Повоксельная_карта_кусков_и_материал_контрапций_IplPieceMap.md) (22 shared connections)
- [Реестр и рендер контрапций Create на кораблях (IplContraptions)](Реестр_и_рендер_контрапций_Create_на_кораблях_IplContraptions.md) (21 shared connections)
- [Поиск сущностей и контакты с блоками на проекциях (IplProjectionEntities)](Поиск_сущностей_и_контакты_с_блоками_на_проекциях_IplProjectionEntities.md) (20 shared connections)
- [Матрицы камеры и обёртки рендера (GameRenderer, Staff)](Матрицы_камеры_и_обёртки_рендера_GameRenderer,_Staff.md) (13 shared connections)
- [Коллизии сущностей на границе портала (PortalCollisionHandler)](Коллизии_сущностей_на_границе_портала_PortalCollisionHandler.md) (13 shared connections)
- [Отрисовка секций корабля по кускам (IplPieceRender)](Отрисовка_секций_корабля_по_кускам_IplPieceRender.md) (13 shared connections)
- [Инъекции миксинов рендера, сборки и совместимости](Инъекции_миксинов_рендера,_сборки_и_совместимости.md) (10 shared connections)

## Source Files

- `src/main/java/ipl/sable/client/IplClientProjections.java`
- `src/main/java/ipl/sable/mixin/PlayerMixin.java`
- `src/main/java/ipl/sable/transit/IplAtlasStraddleSession.java`
- `src/main/java/ipl/sable/transit/IplContraptionCollision.java`
- `src/main/java/ipl/sable/transit/IplEntityFrames.java`
- `src/main/java/ipl/sable/transit/IplMaterialSnapshot.java`
- `src/main/java/ipl/sable/transit/IplProjectionEntities.java`
- `src/main/java/ipl/sable/transit/IplProjectionRaycast.java`
- `src/main/java/ipl/sable/transit/IplProjectionTree.java`
- `src/main/java/ipl/sable/transit/IplStraddlePoseMap.java`
- `src/main/java/qouteall/imm_ptl/core/compat/iris_compatibility/IrisViewContexts.java`
- `tests/pieces/fixtures/dev/ryanhcode/sable/companion/math/Pose3dc.java`

## Audit Trail

- EXTRACTED: 569 (87%)
- INFERRED: 83 (13%)
- AMBIGUOUS: 0 (0%)

---

*Part of the graphify knowledge wiki. See [index](index.md) to navigate.*