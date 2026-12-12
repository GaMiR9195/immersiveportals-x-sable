# Менеджер дистанции загрузки чанков сервера (IEDistanceManager)

> 31 nodes · cohesion 0.10

## Key Concepts

- **net.minecraft.server.level.DistanceManager** (12 connections)
- **chunk_sync/IEDistanceManager.java** (9 connections) — `src/main/java/qouteall/imm_ptl/core/mixin/common/chunk_sync/IEDistanceManager.java`
- **net.minecraft.util.SortedArraySet** (7 connections)
- **.portal_getTicketSet()** (7 connections) — `src/main/java/qouteall/imm_ptl/core/ducks/IEDistanceManager.java`
- **MixinServerChunkCache.java** (7 connections) — `src/main/java/qouteall/imm_ptl/core/mixin/common/MixinServerChunkCache.java`
- **IEDistanceManager** (6 connections) — `src/main/java/qouteall/imm_ptl/core/ducks/IEDistanceManager.java`
- **IEServerChunkCache** (6 connections) — `src/main/java/qouteall/imm_ptl/core/ducks/IEServerChunkCache.java`
- **IEChunkTaskPriorityQueueSorter.java** (6 connections) — `src/main/java/qouteall/imm_ptl/core/mixin/common/chunk_sync/IEChunkTaskPriorityQueueSorter.java`
- **IEDistanceManager** (6 connections) — `src/main/java/qouteall/imm_ptl/core/mixin/common/chunk_sync/IEDistanceManager.java`
- **.portal_getTicketSet()** (6 connections) — `src/main/java/qouteall/imm_ptl/core/mixin/common/chunk_sync/MixinDistanceManager.java`
- **MixinServerChunkCache** (6 connections) — `src/main/java/qouteall/imm_ptl/core/mixin/common/MixinServerChunkCache.java`
- **.ip_getTickets()** (5 connections) — `src/main/java/qouteall/imm_ptl/core/mixin/common/chunk_sync/IEDistanceManager.java`
- **.getTickets()** (5 connections) — `src/main/java/qouteall/imm_ptl/core/mixin/common/chunk_sync/MixinDistanceManager.java`
- **net.minecraft.server.level.ChunkTaskPriorityQueueSorter** (4 connections)
- **net.minecraft.server.level.ServerChunkCache** (4 connections)
- **net.minecraft.server.level.Ticket** (4 connections)
- **IEChunkTaskPriorityQueueSorter** (4 connections) — `src/main/java/qouteall/imm_ptl/core/mixin/common/chunk_sync/IEChunkTaskPriorityQueueSorter.java`
- **.ip_getMailBox()** (4 connections) — `src/main/java/qouteall/imm_ptl/core/mixin/common/chunk_sync/IEChunkTaskPriorityQueueSorter.java`
- **.ip_getDistanceManager()** (4 connections) — `src/main/java/qouteall/imm_ptl/core/mixin/common/MixinServerChunkCache.java`
- **net.minecraft.util.thread.ProcessorMailbox** (3 connections)
- **ducks/IEDistanceManager.java** (3 connections) — `src/main/java/qouteall/imm_ptl/core/ducks/IEDistanceManager.java`
- **.ip_getMainThreadExecutor()** (3 connections) — `src/main/java/qouteall/imm_ptl/core/mixin/common/chunk_sync/IEDistanceManager.java`
- **.ip_getTicketThrottler()** (3 connections) — `src/main/java/qouteall/imm_ptl/core/mixin/common/chunk_sync/IEDistanceManager.java`
- **MixinDistanceManager_Debug.java** (3 connections) — `src/main/java/qouteall/imm_ptl/core/mixin/common/debug/MixinDistanceManager_Debug.java`
- **MixinDistanceManager_Debug** (3 connections) — `src/main/java/qouteall/imm_ptl/core/mixin/common/debug/MixinDistanceManager_Debug.java`
- *... and 6 more nodes in this community*

## Relationships

- [Инъекции миксинов рендера, сборки и совместимости](Инъекции_миксинов_рендера,_сборки_и_совместимости.md) (10 shared connections)
- [Билеты загрузки чанков и отладочные команды IP (ImmPtlChunkTickets)](Билеты_загрузки_чанков_и_отладочные_команды_IP_ImmPtlChunkTickets.md) (9 shared connections)
- [Базовые утилиты и ядро Immersive Portals (Helper, McHelper)](Базовые_утилиты_и_ядро_Immersive_Portals_Helper,_McHelper.md) (6 shared connections)
- [Аксессоры часов интерполяции, луча посоха и масс](Аксессоры_часов_интерполяции,_луча_посоха_и_масс.md) (6 shared connections)
- [Позы рендера контрапций на проекциях (IplContraptionRenderPoses)](Позы_рендера_контрапций_на_проекциях_IplContraptionRenderPoses.md) (5 shared connections)
- [Маршрутизация плотов между измерениями и масштаб Pocket Sized](Маршрутизация_плотов_между_измерениями_и_масштаб_Pocket_Sized.md) (3 shared connections)
- [Клиентская карта загруженных чанков IP (ImmPtlClientChunkMap)](Клиентская_карта_загруженных_чанков_IP_ImmPtlClientChunkMap.md) (2 shared connections)
- [Трекеры сущностей и карты чанков сервера (MixinTrackedEntity)](Трекеры_сущностей_и_карты_чанков_сервера_MixinTrackedEntity.md) (1 shared connections)

## Source Files

- `src/main/java/qouteall/imm_ptl/core/ducks/IEDistanceManager.java`
- `src/main/java/qouteall/imm_ptl/core/ducks/IEServerChunkCache.java`
- `src/main/java/qouteall/imm_ptl/core/mixin/common/MixinServerChunkCache.java`
- `src/main/java/qouteall/imm_ptl/core/mixin/common/chunk_sync/IEChunkTaskPriorityQueueSorter.java`
- `src/main/java/qouteall/imm_ptl/core/mixin/common/chunk_sync/IEDistanceManager.java`
- `src/main/java/qouteall/imm_ptl/core/mixin/common/chunk_sync/MixinDistanceManager.java`
- `src/main/java/qouteall/imm_ptl/core/mixin/common/debug/MixinDistanceManager_Debug.java`

## Audit Trail

- EXTRACTED: 84 (93%)
- INFERRED: 6 (7%)
- AMBIGUOUS: 0 (0%)

---

*Part of the graphify knowledge wiki. See [index](index.md) to navigate.*