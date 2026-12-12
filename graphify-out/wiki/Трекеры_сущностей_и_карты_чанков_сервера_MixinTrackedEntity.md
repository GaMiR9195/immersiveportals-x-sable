# Трекеры сущностей и карты чанков сервера (MixinTrackedEntity)

> 83 nodes · cohesion 0.04

## Key Concepts

- **MixinChunkMap_E.java** (26 connections) — `src/main/java/qouteall/imm_ptl/core/mixin/common/entity_sync/MixinChunkMap_E.java`
- **MixinTrackedEntity** (25 connections) — `src/main/java/qouteall/imm_ptl/core/mixin/common/entity_sync/MixinTrackedEntity.java`
- **IEChunkMap** (21 connections) — `src/main/java/qouteall/imm_ptl/core/ducks/IEChunkMap.java`
- **MixinChunkMap_E** (17 connections) — `src/main/java/qouteall/imm_ptl/core/mixin/common/entity_sync/MixinChunkMap_E.java`
- **MixinChunkMap_C** (15 connections) — `src/main/java/qouteall/imm_ptl/core/mixin/common/chunk_sync/MixinChunkMap_C.java`
- **IETrackedEntity** (13 connections) — `src/main/java/qouteall/imm_ptl/core/ducks/IETrackedEntity.java`
- **net.minecraft.server.level.ChunkHolder** (11 connections)
- **.ip_getChunkHolder()** (9 connections) — `src/main/java/qouteall/imm_ptl/core/ducks/IEChunkMap.java`
- **.ip_updateEntityTrackingStatus()** (9 connections) — `src/main/java/qouteall/imm_ptl/core/mixin/common/entity_sync/MixinTrackedEntity.java`
- **.ip_getEntityTrackerMap()** (8 connections) — `src/main/java/qouteall/imm_ptl/core/ducks/IEChunkMap.java`
- **Override** (8 connections)
- **.recWatches()** (7 connections) — `src/main/java/qouteall/imm_ptl/core/mixin/common/entity_sync/MixinTrackedEntity.java`
- **.watches()** (7 connections) — `src/main/java/qouteall/imm_ptl/core/mixin/common/entity_sync/MixinTrackedEntity.java`
- **net.minecraft.server.level.ChunkMap** (6 connections)
- **IEChunkMap_Accessor.java** (6 connections) — `src/main/java/qouteall/imm_ptl/core/mixin/common/chunk_sync/IEChunkMap_Accessor.java`
- **IEChunkHolder_Debug.java** (6 connections) — `src/main/java/qouteall/imm_ptl/core/mixin/common/debug/IEChunkHolder_Debug.java`
- **.ip_getUpdatingChunkIfPresent()** (6 connections) — `src/main/java/qouteall/imm_ptl/core/mixin/common/entity_sync/MixinChunkMap_E.java`
- **executor** (5 connections)
- **it.unimi.dsi.fastutil.ints.Int2ObjectMap** (5 connections)
- **.sendToTrackers()** (5 connections) — `src/main/java/qouteall/imm_ptl/core/McHelper.java`
- **IEChunkMap_Accessor** (5 connections) — `src/main/java/qouteall/imm_ptl/core/mixin/common/chunk_sync/IEChunkMap_Accessor.java`
- **.ip_getChunkHolder()** (5 connections) — `src/main/java/qouteall/imm_ptl/core/mixin/common/chunk_sync/MixinChunkMap_C.java`
- **.ip_getPlayerViewDistance()** (5 connections) — `src/main/java/qouteall/imm_ptl/core/mixin/common/chunk_sync/MixinChunkMap_C.java`
- **Override** (5 connections)
- **.getUpdatingChunkIfPresent()** (5 connections) — `src/main/java/qouteall/imm_ptl/core/mixin/common/entity_sync/MixinChunkMap_E.java`
- *... and 58 more nodes in this community*

## Relationships

- [Серверный трекинг чанков через порталы и жезл порталов](Серверный_трекинг_чанков_через_порталы_и_жезл_порталов.md) (23 shared connections)
- [Перенаправление сетевых пакетов по измерениям (PacketRedirection)](Перенаправление_сетевых_пакетов_по_измерениям_PacketRedirection.md) (16 shared connections)
- [Серверная телепортация игроков и сущностей](Серверная_телепортация_игроков_и_сущностей.md) (12 shared connections)
- [Инъекции миксинов рендера, сборки и совместимости](Инъекции_миксинов_рендера,_сборки_и_совместимости.md) (11 shared connections)
- [Реестр и рендер контрапций Create на кораблях (IplContraptions)](Реестр_и_рендер_контрапций_Create_на_кораблях_IplContraptions.md) (10 shared connections)
- [Вспомогательные структуры и диагностика IPSable](Вспомогательные_структуры_и_диагностика_IPSable.md) (9 shared connections)
- [Клиентские хуки Minecraft, сети и частиц](Клиентские_хуки_Minecraft,_сети_и_частиц.md) (9 shared connections)
- [Базовые утилиты и ядро Immersive Portals (Helper, McHelper)](Базовые_утилиты_и_ядро_Immersive_Portals_Helper,_McHelper.md) (6 shared connections)
- [Билеты загрузки чанков и отладочные команды IP (ImmPtlChunkTickets)](Билеты_загрузки_чанков_и_отладочные_команды_IP_ImmPtlChunkTickets.md) (6 shared connections)
- [Адаптация окклюзии чанков Sodium к порталам](Адаптация_окклюзии_чанков_Sodium_к_порталам.md) (6 shared connections)
- [Миксины пайплайна Rapier3D и перехват констрейнтов](Миксины_пайплайна_Rapier3D_и_перехват_констрейнтов.md) (4 shared connections)
- [Маршрутизация плотов между измерениями и масштаб Pocket Sized](Маршрутизация_плотов_между_измерениями_и_масштаб_Pocket_Sized.md) (4 shared connections)

## Source Files

- `src/main/java/qouteall/imm_ptl/core/McHelper.java`
- `src/main/java/qouteall/imm_ptl/core/ducks/IEChunkMap.java`
- `src/main/java/qouteall/imm_ptl/core/ducks/IETrackedEntity.java`
- `src/main/java/qouteall/imm_ptl/core/mixin/common/chunk_sync/IEChunkMap_Accessor.java`
- `src/main/java/qouteall/imm_ptl/core/mixin/common/chunk_sync/MixinChunkMap_C.java`
- `src/main/java/qouteall/imm_ptl/core/mixin/common/debug/IEChunkHolder_Debug.java`
- `src/main/java/qouteall/imm_ptl/core/mixin/common/entity_sync/MixinChunkMap_E.java`
- `src/main/java/qouteall/imm_ptl/core/mixin/common/entity_sync/MixinTrackedEntity.java`

## Audit Trail

- EXTRACTED: 243 (86%)
- INFERRED: 39 (14%)
- AMBIGUOUS: 0 (0%)

---

*Part of the graphify knowledge wiki. See [index](index.md) to navigate.*