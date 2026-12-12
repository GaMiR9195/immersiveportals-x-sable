# Целочисленные коробки и поиск рамок Незер-портала (IntBox)

> 87 nodes · cohesion 0.07

## Key Concepts

- **net.minecraft.core.BlockPos** (272 connections)
- **IntBox** (112 connections) — `src/main/java/qouteall/q_misc_util/my_util/IntBox.java`
- **net.minecraft.world.level.LevelAccessor** (27 connections)
- **.createConnectedRooms()** (22 connections) — `src/main/java/qouteall/imm_ptl/core/commands/PortalCommand.java`
- **.getMinY()** (19 connections) — `src/main/java/qouteall/imm_ptl/core/McHelper.java`
- **.IntBox()** (19 connections) — `src/main/java/qouteall/q_misc_util/my_util/IntBox.java`
- **NetherPortalMatcher** (18 connections) — `src/main/java/qouteall/imm_ptl/core/portal/nether_portal/NetherPortalMatcher.java`
- **.findAirCubePlacement()** (15 connections) — `src/main/java/qouteall/imm_ptl/core/portal/nether_portal/NetherPortalGeneration.java`
- **.getAirCubeOnGround()** (13 connections) — `src/main/java/qouteall/imm_ptl/core/portal/nether_portal/NetherPortalMatcher.java`
- **.findCubeAirAreaAtAnywhere()** (12 connections) — `src/main/java/qouteall/imm_ptl/core/portal/nether_portal/NetherPortalMatcher.java`
- **.findVerticalPortalPlacement()** (11 connections) — `src/main/java/qouteall/imm_ptl/core/portal/nether_portal/NetherPortalMatcher.java`
- **.getWallBox()** (10 connections) — `src/main/java/qouteall/imm_ptl/core/McHelper.java`
- **.isAirCubeMediumPlace()** (10 connections) — `src/main/java/qouteall/imm_ptl/core/portal/nether_portal/NetherPortalMatcher.java`
- **.stream()** (10 connections) — `src/main/java/qouteall/q_misc_util/my_util/IntBox.java`
- **.findPortalPlacement()** (9 connections) — `src/main/java/qouteall/imm_ptl/core/portal/custom_portal_gen/form/FlippingFloorSquareForm.java`
- **.expandArea()** (9 connections) — `src/main/java/qouteall/q_misc_util/Helper.java`
- **.getSurfaceLayer()** (9 connections) — `src/main/java/qouteall/q_misc_util/my_util/IntBox.java`
- **.getMaxContentYExclusive()** (8 connections) — `src/main/java/qouteall/imm_ptl/core/McHelper.java`
- **.levitateBox()** (8 connections) — `src/main/java/qouteall/imm_ptl/core/portal/nether_portal/NetherPortalMatcher.java`
- **.expandRectangle()** (8 connections) — `src/main/java/qouteall/q_misc_util/Helper.java`
- **.scale()** (8 connections) — `src/main/java/qouteall/q_misc_util/Helper.java`
- **.fromBasePointAndSize()** (8 connections) — `src/main/java/qouteall/q_misc_util/my_util/IntBox.java`
- **.getSubBoxInCenter()** (8 connections) — `src/main/java/qouteall/q_misc_util/my_util/IntBox.java`
- **.fillRoomFrame()** (7 connections) — `src/main/java/qouteall/imm_ptl/core/commands/PortalCommand.java`
- **.findHorizontalPortalPlacementWithVerticalSpaceReserved()** (7 connections) — `src/main/java/qouteall/imm_ptl/core/portal/nether_portal/NetherPortalMatcher.java`
- *... and 62 more nodes in this community*

## Relationships

- [Базовые утилиты и ядро Immersive Portals (Helper, McHelper)](Базовые_утилиты_и_ядро_Immersive_Portals_Helper,_McHelper.md) (66 shared connections)
- [Порталы мирового зацикливания (WorldWrappingPortal)](Порталы_мирового_зацикливания_WorldWrappingPortal.md) (36 shared connections)
- [Сопоставление блочных рамок кастомных порталов (BlockPortalShape)](Сопоставление_блочных_рамок_кастомных_порталов_BlockPortalShape.md) (32 shared connections)
- [Инъекции миксинов рендера, сборки и совместимости](Инъекции_миксинов_рендера,_сборки_и_совместимости.md) (23 shared connections)
- [Мост Sable и правка блоков на проекции (SableBridge, BlockManipulation)](Мост_Sable_и_правка_блоков_на_проекции_SableBridge,_BlockManipulation.md) (18 shared connections)
- [Вспомогательные структуры и диагностика IPSable](Вспомогательные_структуры_и_диагностика_IPSable.md) (17 shared connections)
- [Команды управления порталами и кораблями (/portal, /ipxsable)](Команды_управления_порталами_и_кораблями_-portal,_-ipxsable.md) (13 shared connections)
- [Матрицы камеры и обёртки рендера (GameRenderer, Staff)](Матрицы_камеры_и_обёртки_рендера_GameRenderer,_Staff.md) (12 shared connections)
- [Предикаты блоков для форм генерации порталов](Предикаты_блоков_для_форм_генерации_порталов.md) (11 shared connections)
- [Ортогональные повороты сетки блоков (AARotation, IntMatrix3)](Ортогональные_повороты_сетки_блоков_AARotation,_IntMatrix3.md) (10 shared connections)
- [Реестр и рендер контрапций Create на кораблях (IplContraptions)](Реестр_и_рендер_контрапций_Create_на_кораблях_IplContraptions.md) (9 shared connections)
- [Отображение поз проекций корабля (IplStraddlePoseMap)](Отображение_поз_проекций_корабля_IplStraddlePoseMap.md) (9 shared connections)

## Source Files

- `src/main/java/ipl/sable/duck/IplClusterOutlineAnchor.java`
- `src/main/java/ipl/sable/mixin/client/BlockClusterOutlineMixin.java`
- `src/main/java/qouteall/imm_ptl/core/McHelper.java`
- `src/main/java/qouteall/imm_ptl/core/commands/PortalCommand.java`
- `src/main/java/qouteall/imm_ptl/core/mixin/common/miscellaneous/MixinBlockGetter.java`
- `src/main/java/qouteall/imm_ptl/core/portal/custom_portal_gen/form/FlippingFloorSquareForm.java`
- `src/main/java/qouteall/imm_ptl/core/portal/nether_portal/BlockTraverse.java`
- `src/main/java/qouteall/imm_ptl/core/portal/nether_portal/NetherPortalGeneration.java`
- `src/main/java/qouteall/imm_ptl/core/portal/nether_portal/NetherPortalMatcher.java`
- `src/main/java/qouteall/q_misc_util/Helper.java`
- `src/main/java/qouteall/q_misc_util/my_util/IntBox.java`

## Audit Trail

- EXTRACTED: 620 (95%)
- INFERRED: 34 (5%)
- AMBIGUOUS: 0 (0%)

---

*Part of the graphify knowledge wiki. See [index](index.md) to navigate.*