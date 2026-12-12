# Доступ к хранилищу миров MinecraftServer

> 29 nodes · cohesion 0.10

## Key Concepts

- **MixinMinecraftServer_Misc.java** (24 connections) — `src/main/java/qouteall/q_misc_util/mixin/MixinMinecraftServer_Misc.java`
- **MixinMinecraftServer_Misc** (13 connections) — `src/main/java/qouteall/q_misc_util/mixin/MixinMinecraftServer_Misc.java`
- **.onConstruct()** (10 connections) — `src/main/java/qouteall/q_misc_util/mixin/MixinMinecraftServer_Misc.java`
- **levelstoragesource** (5 connections)
- **IEMinecraftServer_Misc** (5 connections) — `src/main/java/qouteall/q_misc_util/ducks/IEMinecraftServer_Misc.java`
- **MiscGlobals.java** (5 connections) — `src/main/java/qouteall/q_misc_util/MiscGlobals.java`
- **MiscGlobals** (5 connections) — `src/main/java/qouteall/q_misc_util/MiscGlobals.java`
- **IELevelStorageAccess_Misc.java** (5 connections) — `src/main/java/qouteall/q_misc_util/mixin/IELevelStorageAccess_Misc.java`
- **IELevelStorageAccess_Misc** (5 connections) — `src/main/java/qouteall/q_misc_util/mixin/IELevelStorageAccess_Misc.java`
- **.ip_getStorageSource()** (4 connections) — `src/main/java/qouteall/q_misc_util/ducks/IEMinecraftServer_Misc.java`
- **.getWorldSavingDirectory()** (4 connections) — `src/main/java/qouteall/q_misc_util/MiscHelper.java`
- **.ip_getLevelPath()** (4 connections) — `src/main/java/qouteall/q_misc_util/mixin/IELevelStorageAccess_Misc.java`
- **.ip_getStorageSource()** (4 connections) — `src/main/java/qouteall/q_misc_util/mixin/MixinMinecraftServer_Misc.java`
- **com.mojang.datafixers.DataFixer** (3 connections)
- **LevelStorageAccess** (3 connections)
- **java.net.Proxy** (2 connections)
- **net.minecraft.server.level.progress.ChunkProgressListenerFactory** (2 connections)
- **net.minecraft.server.packs.repository.PackRepository** (2 connections)
- **net.minecraft.server.Services** (2 connections)
- **net.minecraft.server.WorldStem** (2 connections)
- **IEMinecraftServer_Misc.java** (2 connections) — `src/main/java/qouteall/q_misc_util/ducks/IEMinecraftServer_Misc.java`
- **.isDedicatedServer()** (2 connections) — `src/main/java/qouteall/q_misc_util/mixin/MixinMinecraftServer_Misc.java`
- **.waitUntilNextTick()** (2 connections) — `src/main/java/qouteall/q_misc_util/mixin/MixinMinecraftServer_Misc.java`
- **LevelDirectory** (1 connections)
- **LevelStorageSource.LevelStorageAccess** (1 connections)
- *... and 4 more nodes in this community*

## Relationships

- [Инъекции миксинов рендера, сборки и совместимости](Инъекции_миксинов_рендера,_сборки_и_совместимости.md) (8 shared connections)
- [Базовые утилиты и ядро Immersive Portals (Helper, McHelper)](Базовые_утилиты_и_ядро_Immersive_Portals_Helper,_McHelper.md) (6 shared connections)
- [Клиентские хуки Minecraft, сети и частиц](Клиентские_хуки_Minecraft,_сети_и_частиц.md) (6 shared connections)
- [Стек измерений и загрузчики чанков (Dimension Stack)](Стек_измерений_и_загрузчики_чанков_Dimension_Stack.md) (5 shared connections)
- [Клиентский рендер порталов и телепортация IP](Клиентский_рендер_порталов_и_телепортация_IP.md) (3 shared connections)
- [Маршрутизация плотов между измерениями и масштаб Pocket Sized](Маршрутизация_плотов_между_измерениями_и_масштаб_Pocket_Sized.md) (3 shared connections)
- [Генератор парящих островов (NormalSkylandGenerator)](Генератор_парящих_островов_NormalSkylandGenerator.md) (2 shared connections)
- [Планировщик отложенных задач (MyTaskList)](Планировщик_отложенных_задач_MyTaskList.md) (2 shared connections)
- [Аксессоры часов интерполяции, луча посоха и масс](Аксессоры_часов_интерполяции,_луча_посоха_и_масс.md) (2 shared connections)
- [Управление измерениями и глобальные порталы IP](Управление_измерениями_и_глобальные_порталы_IP.md) (1 shared connections)
- [Трекеры сущностей и карты чанков сервера (MixinTrackedEntity)](Трекеры_сущностей_и_карты_чанков_сервера_MixinTrackedEntity.md) (1 shared connections)

## Source Files

- `src/main/java/qouteall/q_misc_util/MiscGlobals.java`
- `src/main/java/qouteall/q_misc_util/MiscHelper.java`
- `src/main/java/qouteall/q_misc_util/ducks/IEMinecraftServer_Misc.java`
- `src/main/java/qouteall/q_misc_util/mixin/IELevelStorageAccess_Misc.java`
- `src/main/java/qouteall/q_misc_util/mixin/MixinMinecraftServer_Misc.java`

## Audit Trail

- EXTRACTED: 77 (96%)
- INFERRED: 3 (4%)
- AMBIGUOUS: 0 (0%)

---

*Part of the graphify knowledge wiki. See [index](index.md) to navigate.*