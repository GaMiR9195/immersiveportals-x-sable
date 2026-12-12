# Кэши регионов и списков чанков Sodium для порталов

> 20 nodes · cohesion 0.17

## Key Concepts

- **MixinSodiumRenderRegion** (15 connections) — `src/main/java/qouteall/imm_ptl/core/compat/mixin/sodium/MixinSodiumRenderRegion.java`
- **MixinSodiumChunkRenderList.java** (11 connections) — `src/main/java/qouteall/imm_ptl/core/compat/mixin/sodium/MixinSodiumChunkRenderList.java`
- **.ip_getCachedBatches()** (6 connections) — `src/main/java/qouteall/imm_ptl/core/compat/mixin/sodium/MixinSodiumRenderRegion.java`
- **net.caffeinemc.mods.sodium.client.render.chunk.lists.ChunkRenderList** (5 connections)
- **net.caffeinemc.mods.sodium.client.render.chunk.terrain.TerrainRenderPass** (5 connections)
- **.getCachedBatch()** (5 connections) — `src/main/java/qouteall/imm_ptl/core/compat/mixin/sodium/MixinSodiumRenderRegion.java`
- **IESodiumRenderRegion** (5 connections) — `src/main/java/qouteall/imm_ptl/core/compat/sodium_compatibility/IESodiumRenderRegion.java`
- **.arrayListComputeIfAbsent()** (5 connections) — `src/main/java/qouteall/q_misc_util/Helper.java`
- **net.caffeinemc.mods.sodium.client.gl.device.MultiDrawBatch** (4 connections)
- **MixinSodiumChunkRenderList** (4 connections) — `src/main/java/qouteall/imm_ptl/core/compat/mixin/sodium/MixinSodiumChunkRenderList.java`
- **.ip_clearPortalCachedBatches()** (4 connections) — `src/main/java/qouteall/imm_ptl/core/compat/mixin/sodium/MixinSodiumChunkRenderList.java`
- **.getRenderList()** (4 connections) — `src/main/java/qouteall/imm_ptl/core/compat/mixin/sodium/MixinSodiumRenderRegion.java`
- **.ip_clearPortalCachedBatchFor()** (4 connections) — `src/main/java/qouteall/imm_ptl/core/compat/mixin/sodium/MixinSodiumRenderRegion.java`
- **net.caffeinemc.mods.sodium.client.render.chunk.region.RenderRegion** (3 connections)
- **.ip_clearPortalCachedBatches()** (3 connections) — `src/main/java/qouteall/imm_ptl/core/compat/mixin/sodium/MixinSodiumRenderRegion.java`
- **.ip_clearPortalCachedBatchesForList()** (3 connections) — `src/main/java/qouteall/imm_ptl/core/compat/mixin/sodium/MixinSodiumRenderRegion.java`
- **.ip_deletePortalCachedBatches()** (3 connections) — `src/main/java/qouteall/imm_ptl/core/compat/mixin/sodium/MixinSodiumRenderRegion.java`
- **.ip_clearPortalCachedBatchesForList()** (3 connections) — `src/main/java/qouteall/imm_ptl/core/compat/sodium_compatibility/IESodiumRenderRegion.java`
- **Override** (1 connections)
- **IESodiumRenderRegion.java** (1 connections) — `src/main/java/qouteall/imm_ptl/core/compat/sodium_compatibility/IESodiumRenderRegion.java`

## Relationships

- [Клиентские хуки Minecraft, сети и частиц](Клиентские_хуки_Minecraft,_сети_и_частиц.md) (10 shared connections)
- [Вспомогательные структуры и диагностика IPSable](Вспомогательные_структуры_и_диагностика_IPSable.md) (6 shared connections)
- [Инъекции миксинов рендера, сборки и совместимости](Инъекции_миксинов_рендера,_сборки_и_совместимости.md) (4 shared connections)
- [Клиентский рендер порталов и телепортация IP](Клиентский_рендер_порталов_и_телепортация_IP.md) (3 shared connections)
- [Миксины контейнеров, инвентарей и отправки чанков](Миксины_контейнеров,_инвентарей_и_отправки_чанков.md) (2 shared connections)
- [Поиск видимых секций чанков через проём портала](Поиск_видимых_секций_чанков_через_проём_портала.md) (1 shared connections)
- [Проходы отрисовки проекций и трекинг кораблей (LevelRendererProjection)](Проходы_отрисовки_проекций_и_трекинг_кораблей_LevelRendererProjection.md) (1 shared connections)
- [Билеты загрузки чанков и отладочные команды IP (ImmPtlChunkTickets)](Билеты_загрузки_чанков_и_отладочные_команды_IP_ImmPtlChunkTickets.md) (1 shared connections)
- [Серверный трекинг чанков через порталы и жезл порталов](Серверный_трекинг_чанков_через_порталы_и_жезл_порталов.md) (1 shared connections)
- [Базовые утилиты и ядро Immersive Portals (Helper, McHelper)](Базовые_утилиты_и_ядро_Immersive_Portals_Helper,_McHelper.md) (1 shared connections)

## Source Files

- `src/main/java/qouteall/imm_ptl/core/compat/mixin/sodium/MixinSodiumChunkRenderList.java`
- `src/main/java/qouteall/imm_ptl/core/compat/mixin/sodium/MixinSodiumRenderRegion.java`
- `src/main/java/qouteall/imm_ptl/core/compat/sodium_compatibility/IESodiumRenderRegion.java`
- `src/main/java/qouteall/q_misc_util/Helper.java`

## Audit Trail

- EXTRACTED: 60 (97%)
- INFERRED: 2 (3%)
- AMBIGUOUS: 0 (0%)

---

*Part of the graphify knowledge wiki. See [index](index.md) to navigate.*