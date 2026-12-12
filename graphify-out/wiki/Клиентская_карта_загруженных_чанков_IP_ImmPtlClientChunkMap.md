# Клиентская карта загруженных чанков IP (ImmPtlClientChunkMap)

> 28 nodes · cohesion 0.15

## Key Concepts

- **net.minecraft.world.level.chunk.LevelChunk** (33 connections)
- **ImmPtlClientChunkMap** (28 connections) — `src/main/java/qouteall/imm_ptl/core/chunk_loading/ImmPtlClientChunkMap.java`
- **it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap** (17 connections)
- **.replaceWithPacketData()** (11 connections) — `src/main/java/qouteall/imm_ptl/core/chunk_loading/ImmPtlClientChunkMap.java`
- **.loadChunkDataFromPacket()** (9 connections) — `src/main/java/qouteall/imm_ptl/core/chunk_loading/ImmPtlClientChunkMap.java`
- **Override** (9 connections)
- **.drop()** (7 connections) — `src/main/java/qouteall/imm_ptl/core/chunk_loading/ImmPtlClientChunkMap.java`
- **.readChunkMap()** (7 connections) — `src/main/java/qouteall/imm_ptl/core/chunk_loading/ImmPtlClientChunkMap.java`
- **.getChunk()** (6 connections) — `src/main/java/qouteall/imm_ptl/core/chunk_loading/ImmPtlClientChunkMap.java`
- **.modifyChunkMap()** (5 connections) — `src/main/java/qouteall/imm_ptl/core/chunk_loading/ImmPtlClientChunkMap.java`
- **.getLoadedChunksCount()** (4 connections) — `src/main/java/qouteall/imm_ptl/core/chunk_loading/ImmPtlClientChunkMap.java`
- **.onChunkReadyToSend()** (4 connections) — `src/main/java/qouteall/imm_ptl/core/mixin/common/chunk_sync/MixinChunkMap_C.java`
- **.emit()** (4 connections) — `src/main/java/qouteall/q_misc_util/my_util/SignalArged.java`
- **.onChunkProvidedDeferred()** (3 connections) — `src/main/java/qouteall/imm_ptl/core/chunk_loading/ImmPtlChunkTracking.java`
- **.gatherStats()** (3 connections) — `src/main/java/qouteall/imm_ptl/core/chunk_loading/ImmPtlClientChunkMap.java`
- **.getCopiedChunkList()** (3 connections) — `src/main/java/qouteall/imm_ptl/core/chunk_loading/ImmPtlClientChunkMap.java`
- **.ImmPtlClientChunkMap()** (3 connections) — `src/main/java/qouteall/imm_ptl/core/chunk_loading/ImmPtlClientChunkMap.java`
- **.ipl$getPlotEmptyChunk()** (3 connections) — `src/main/java/qouteall/imm_ptl/core/chunk_loading/ImmPtlClientChunkMap.java`
- **.replaceBiomes()** (3 connections) — `src/main/java/qouteall/imm_ptl/core/chunk_loading/ImmPtlClientChunkMap.java`
- **.onClientChunkUnloaded()** (3 connections) — `src/main/java/qouteall/imm_ptl/core/compat/sodium_compatibility/SodiumInterface.java`
- **.ip_getRunningThread()** (3 connections) — `src/main/java/qouteall/imm_ptl/core/ducks/IEMinecraftClient.java`
- **.postClientChunkLoadEvent()** (3 connections) — `src/main/java/qouteall/imm_ptl/core/platform_specific/O_O.java`
- **.postClientChunkUnloadEvent()** (3 connections) — `src/main/java/qouteall/imm_ptl/core/platform_specific/O_O.java`
- **.isChunkLoaded()** (2 connections) — `src/main/java/qouteall/imm_ptl/core/chunk_loading/ImmPtlClientChunkMap.java`
- **.updateViewCenter()** (2 connections) — `src/main/java/qouteall/imm_ptl/core/chunk_loading/ImmPtlClientChunkMap.java`
- *... and 3 more nodes in this community*

## Relationships

- [Загрузчик клиентских миров и звук через порталы (ClientWorldLoader)](Загрузчик_клиентских_миров_и_звук_через_порталы_ClientWorldLoader.md) (11 shared connections)
- [Базовые утилиты и ядро Immersive Portals (Helper, McHelper)](Базовые_утилиты_и_ядро_Immersive_Portals_Helper,_McHelper.md) (9 shared connections)
- [Вспомогательные структуры и диагностика IPSable](Вспомогательные_структуры_и_диагностика_IPSable.md) (5 shared connections)
- [Серверный трекинг чанков через порталы и жезл порталов](Серверный_трекинг_чанков_через_порталы_и_жезл_порталов.md) (4 shared connections)
- [Клиентские хуки Minecraft, сети и частиц](Клиентские_хуки_Minecraft,_сети_и_частиц.md) (4 shared connections)
- [Перенаправление сетевых пакетов по измерениям (PacketRedirection)](Перенаправление_сетевых_пакетов_по_измерениям_PacketRedirection.md) (3 shared connections)
- [Инъекции миксинов рендера, сборки и совместимости](Инъекции_миксинов_рендера,_сборки_и_совместимости.md) (3 shared connections)
- [Миксины контейнеров, инвентарей и отправки чанков](Миксины_контейнеров,_инвентарей_и_отправки_чанков.md) (3 shared connections)
- [Билеты загрузки чанков и отладочные команды IP (ImmPtlChunkTickets)](Билеты_загрузки_чанков_и_отладочные_команды_IP_ImmPtlChunkTickets.md) (2 shared connections)
- [Менеджер дистанции загрузки чанков сервера (IEDistanceManager)](Менеджер_дистанции_загрузки_чанков_сервера_IEDistanceManager.md) (2 shared connections)
- [Клиентский рендер порталов и телепортация IP](Клиентский_рендер_порталов_и_телепортация_IP.md) (2 shared connections)
- [Серверная телепортация игроков и сущностей](Серверная_телепортация_игроков_и_сущностей.md) (2 shared connections)

## Source Files

- `src/main/java/qouteall/imm_ptl/core/McHelper.java`
- `src/main/java/qouteall/imm_ptl/core/chunk_loading/ImmPtlChunkTracking.java`
- `src/main/java/qouteall/imm_ptl/core/chunk_loading/ImmPtlClientChunkMap.java`
- `src/main/java/qouteall/imm_ptl/core/compat/sodium_compatibility/SodiumInterface.java`
- `src/main/java/qouteall/imm_ptl/core/ducks/IEMinecraftClient.java`
- `src/main/java/qouteall/imm_ptl/core/mixin/common/chunk_sync/MixinChunkMap_C.java`
- `src/main/java/qouteall/imm_ptl/core/platform_specific/O_O.java`
- `src/main/java/qouteall/q_misc_util/my_util/SignalArged.java`

## Audit Trail

- EXTRACTED: 120 (94%)
- INFERRED: 7 (6%)
- AMBIGUOUS: 0 (0%)

---

*Part of the graphify knowledge wiki. See [index](index.md) to navigate.*