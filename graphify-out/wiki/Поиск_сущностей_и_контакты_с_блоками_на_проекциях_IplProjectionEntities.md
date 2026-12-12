# Поиск сущностей и контакты с блоками на проекциях (IplProjectionEntities)

> 23 nodes · cohesion 0.17

## Key Concepts

- **IplProjectionEntities.java** (41 connections) — `src/main/java/ipl/sable/transit/IplProjectionEntities.java`
- **EntityGetterProjectionMixin.java** (22 connections) — `src/main/java/ipl/sable/mixin/EntityGetterProjectionMixin.java`
- **net.minecraft.world.level.entity.LevelEntityGetter** (19 connections)
- **MixinLevel** (12 connections) — `src/main/java/qouteall/imm_ptl/core/mixin/common/MixinLevel.java`
- **net.minecraft.world.level.entity.EntityTypeTest** (11 connections)
- **EntityGetterProjectionMixin** (10 connections) — `src/main/java/ipl/sable/mixin/EntityGetterProjectionMixin.java`
- **.ipl$pieceAwareTypedOtherShip()** (10 connections) — `src/main/java/ipl/sable/mixin/EntityGetterProjectionMixin.java`
- **.ipl$pieceAwareOtherShip()** (8 connections) — `src/main/java/ipl/sable/mixin/EntityGetterProjectionMixin.java`
- **.ipl$pieceAwareTypedPlotQuery()** (8 connections) — `src/main/java/ipl/sable/mixin/EntityGetterProjectionMixin.java`
- **net.minecraft.util.AbortableIterationConsumer** (7 connections)
- **.ipl$pieceAwarePlotQuery()** (6 connections) — `src/main/java/ipl/sable/mixin/EntityGetterProjectionMixin.java`
- **.portal_getEntityLookup()** (6 connections) — `src/main/java/qouteall/imm_ptl/core/mixin/common/MixinLevel.java`
- **net.minecraft.world.level.storage.WritableLevelData** (5 connections)
- **.getEntities()** (5 connections) — `src/main/java/qouteall/imm_ptl/core/mixin/common/MixinLevel.java`
- **SuppressWarnings** (4 connections)
- **IEWorld.java** (4 connections) — `src/main/java/qouteall/imm_ptl/core/ducks/IEWorld.java`
- **.ip_getLevelData()** (4 connections) — `src/main/java/qouteall/imm_ptl/core/ducks/IEWorld.java`
- **Override** (4 connections)
- **.ip_getLevelData()** (4 connections) — `src/main/java/qouteall/imm_ptl/core/mixin/common/MixinLevel.java`
- **.portal_getThread()** (3 connections) — `src/main/java/qouteall/imm_ptl/core/mixin/common/MixinLevel.java`
- **.portal_setWeather()** (3 connections) — `src/main/java/qouteall/imm_ptl/core/mixin/common/MixinLevel.java`
- **.portal_setWeather()** (2 connections) — `src/main/java/qouteall/imm_ptl/core/ducks/IEWorld.java`
- **sublevelinclusivelevelentitygetter** (1 connections)

## Relationships

- [Дерево проекций корабля и запросы по кускам (IplProjectionTree)](Дерево_проекций_корабля_и_запросы_по_кускам_IplProjectionTree.md) (20 shared connections)
- [Вспомогательные структуры и диагностика IPSable](Вспомогательные_структуры_и_диагностика_IPSable.md) (20 shared connections)
- [Инъекции миксинов рендера, сборки и совместимости](Инъекции_миксинов_рендера,_сборки_и_совместимости.md) (11 shared connections)
- [Клиентские хуки Minecraft, сети и частиц](Клиентские_хуки_Minecraft,_сети_и_частиц.md) (7 shared connections)
- [Матрицы камеры и обёртки рендера (GameRenderer, Staff)](Матрицы_камеры_и_обёртки_рендера_GameRenderer,_Staff.md) (7 shared connections)
- [Реестр и рендер контрапций Create на кораблях (IplContraptions)](Реестр_и_рендер_контрапций_Create_на_кораблях_IplContraptions.md) (6 shared connections)
- [Управление измерениями и глобальные порталы IP](Управление_измерениями_и_глобальные_порталы_IP.md) (6 shared connections)
- [Коллизии сущностей на границе портала (PortalCollisionHandler)](Коллизии_сущностей_на_границе_портала_PortalCollisionHandler.md) (6 shared connections)
- [Базовые утилиты и ядро Immersive Portals (Helper, McHelper)](Базовые_утилиты_и_ядро_Immersive_Portals_Helper,_McHelper.md) (5 shared connections)
- [Серверная телепортация игроков и сущностей](Серверная_телепортация_игроков_и_сущностей.md) (5 shared connections)
- [Хранилище секций сущностей для быстрого поиска](Хранилище_секций_сущностей_для_быстрого_поиска.md) (4 shared connections)
- [Адаптер поиска сущностей в мире](Адаптер_поиска_сущностей_в_мире.md) (4 shared connections)

## Source Files

- `src/main/java/ipl/sable/mixin/EntityGetterProjectionMixin.java`
- `src/main/java/ipl/sable/transit/IplProjectionEntities.java`
- `src/main/java/qouteall/imm_ptl/core/ducks/IEWorld.java`
- `src/main/java/qouteall/imm_ptl/core/mixin/common/MixinLevel.java`

## Audit Trail

- EXTRACTED: 151 (97%)
- INFERRED: 5 (3%)
- AMBIGUOUS: 0 (0%)

---

*Part of the graphify knowledge wiki. See [index](index.md) to navigate.*