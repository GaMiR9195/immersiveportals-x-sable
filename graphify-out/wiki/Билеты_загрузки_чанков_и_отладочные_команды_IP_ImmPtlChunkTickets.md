# Билеты загрузки чанков и отладочные команды IP (ImmPtlChunkTickets)

> 55 nodes · cohesion 0.06

## Key Concepts

- **net.minecraft.world.level.ChunkPos** (39 connections)
- **ImmPtlChunkTickets** (31 connections) — `src/main/java/qouteall/imm_ptl/core/chunk_loading/ImmPtlChunkTickets.java`
- **.registerDebugCommands()** (24 connections) — `src/main/java/qouteall/imm_ptl/core/commands/PortalDebugCommands.java`
- **DimensionalChunkPos** (14 connections) — `src/main/java/qouteall/imm_ptl/core/chunk_loading/DimensionalChunkPos.java`
- **.doReportChunkStatus()** (12 connections) — `src/main/java/qouteall/imm_ptl/core/commands/PortalDebugCommands.java`
- **.flushThrottling()** (10 connections) — `src/main/java/qouteall/imm_ptl/core/chunk_loading/ImmPtlChunkTickets.java`
- **PortalDebugCommands** (10 connections) — `src/main/java/qouteall/imm_ptl/core/commands/PortalDebugCommands.java`
- **.getServerWorldResourceConsumption()** (10 connections) — `src/main/java/qouteall/imm_ptl/core/commands/PortalDebugCommands.java`
- **.getDistanceManager()** (9 connections) — `src/main/java/qouteall/imm_ptl/core/chunk_loading/ImmPtlChunkTickets.java`
- **.invokeEraseChunk()** (8 connections) — `src/main/java/qouteall/imm_ptl/core/commands/PortalDebugCommands.java`
- **RateStat** (8 connections) — `src/main/java/qouteall/q_misc_util/my_util/RateStat.java`
- **.isPlotChunk()** (7 connections) — `src/main/java/ipl/sable/SableBridge.java`
- **.purge()** (7 connections) — `src/main/java/qouteall/imm_ptl/core/chunk_loading/ImmPtlChunkTickets.java`
- **.ip_overrideGetPlayers()** (7 connections) — `src/main/java/qouteall/imm_ptl/core/mixin/common/chunk_sync/MixinChunkMap_C.java`
- **.addTicket()** (6 connections) — `src/main/java/qouteall/imm_ptl/core/chunk_loading/ImmPtlChunkTickets.java`
- **DimensionalChunkPos.java** (5 connections) — `src/main/java/qouteall/imm_ptl/core/chunk_loading/DimensionalChunkPos.java`
- **.getChunkHolder()** (5 connections) — `src/main/java/qouteall/imm_ptl/core/chunk_loading/ImmPtlChunkTickets.java`
- **.getQueueByDistance()** (5 connections) — `src/main/java/qouteall/imm_ptl/core/chunk_loading/ImmPtlChunkTickets.java`
- **.markForLoading()** (5 connections) — `src/main/java/qouteall/imm_ptl/core/chunk_loading/ImmPtlChunkTickets.java`
- **.removeAllTicketsInWorld()** (5 connections) — `src/main/java/qouteall/imm_ptl/core/chunk_loading/ImmPtlChunkTickets.java`
- **.ip_getDistanceManager()** (5 connections) — `src/main/java/qouteall/imm_ptl/core/ducks/IEServerChunkCache.java`
- **.serverLog()** (5 connections) — `src/main/java/qouteall/imm_ptl/core/McHelper.java`
- **.from()** (5 connections) — `src/main/java/qouteall/imm_ptl/core/portal/nether_portal/FastBlockAccess.java`
- **.isPlotChunk()** (4 connections) — `src/main/java/ipl/sable/SableImpl.java`
- **.createFastBlockAccess()** (4 connections) — `src/main/java/qouteall/imm_ptl/core/chunk_loading/ChunkLoader.java`
- *... and 30 more nodes in this community*

## Relationships

- [Базовые утилиты и ядро Immersive Portals (Helper, McHelper)](Базовые_утилиты_и_ядро_Immersive_Portals_Helper,_McHelper.md) (21 shared connections)
- [Серверный трекинг чанков через порталы и жезл порталов](Серверный_трекинг_чанков_через_порталы_и_жезл_порталов.md) (17 shared connections)
- [Управление измерениями и глобальные порталы IP](Управление_измерениями_и_глобальные_порталы_IP.md) (12 shared connections)
- [Порталы мирового зацикливания (WorldWrappingPortal)](Порталы_мирового_зацикливания_WorldWrappingPortal.md) (11 shared connections)
- [Менеджер дистанции загрузки чанков сервера (IEDistanceManager)](Менеджер_дистанции_загрузки_чанков_сервера_IEDistanceManager.md) (9 shared connections)
- [Серверная телепортация игроков и сущностей](Серверная_телепортация_игроков_и_сущностей.md) (7 shared connections)
- [Стек измерений и загрузчики чанков (Dimension Stack)](Стек_измерений_и_загрузчики_чанков_Dimension_Stack.md) (7 shared connections)
- [Быстрый обход блоков при поиске рамок порталов (FastBlockAccess)](Быстрый_обход_блоков_при_поиске_рамок_порталов_FastBlockAccess.md) (6 shared connections)
- [Трекеры сущностей и карты чанков сервера (MixinTrackedEntity)](Трекеры_сущностей_и_карты_чанков_сервера_MixinTrackedEntity.md) (6 shared connections)
- [Команды управления порталами и кораблями (/portal, /ipxsable)](Команды_управления_порталами_и_кораблями_-portal,_-ipxsable.md) (5 shared connections)
- [Логирование с лимитом частоты и проверка окружения](Логирование_с_лимитом_частоты_и_проверка_окружения.md) (4 shared connections)
- [Вспомогательные структуры и диагностика IPSable](Вспомогательные_структуры_и_диагностика_IPSable.md) (3 shared connections)

## Source Files

- `src/main/java/ipl/sable/SableBridge.java`
- `src/main/java/ipl/sable/SableImpl.java`
- `src/main/java/qouteall/imm_ptl/core/McHelper.java`
- `src/main/java/qouteall/imm_ptl/core/chunk_loading/ChunkLoader.java`
- `src/main/java/qouteall/imm_ptl/core/chunk_loading/DimensionalChunkPos.java`
- `src/main/java/qouteall/imm_ptl/core/chunk_loading/ImmPtlChunkTickets.java`
- `src/main/java/qouteall/imm_ptl/core/commands/PortalDebugCommands.java`
- `src/main/java/qouteall/imm_ptl/core/ducks/IEServerChunkCache.java`
- `src/main/java/qouteall/imm_ptl/core/mixin/common/chunk_sync/MixinChunkMap_C.java`
- `src/main/java/qouteall/imm_ptl/core/mixin/common/chunk_sync/MixinPlayerChunkSender.java`
- `src/main/java/qouteall/imm_ptl/core/portal/nether_portal/FastBlockAccess.java`
- `src/main/java/qouteall/q_misc_util/my_util/RateStat.java`

## Audit Trail

- EXTRACTED: 211 (88%)
- INFERRED: 29 (12%)
- AMBIGUOUS: 0 (0%)

---

*Part of the graphify knowledge wiki. See [index](index.md) to navigate.*