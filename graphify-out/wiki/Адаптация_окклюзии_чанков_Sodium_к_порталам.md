# Адаптация окклюзии чанков Sodium к порталам

> 25 nodes · cohesion 0.20

## Key Concepts

- **SectionPos** (49 connections) — `tests/pieces/fixtures/net/minecraft/core/SectionPos.java`
- **MixinSodiumOcclusionCuller** (15 connections) — `src/main/java/qouteall/imm_ptl/core/compat/mixin/sodium/MixinSodiumOcclusionCuller.java`
- **.discoverVisibleSections()** (15 connections) — `src/main/java/qouteall/imm_ptl/core/render/VisibleSectionDiscovery.java`
- **.z()** (15 connections) — `tests/pieces/fixtures/net/minecraft/core/SectionPos.java`
- **.ip_seedFromAperture()** (14 connections) — `src/main/java/qouteall/imm_ptl/core/compat/mixin/sodium/MixinSodiumOcclusionCuller.java`
- **.modifyUseOcclusionCulling()** (14 connections) — `src/main/java/qouteall/imm_ptl/core/compat/mixin/sodium/MixinSodiumOcclusionCuller.java`
- **.x()** (14 connections) — `tests/pieces/fixtures/net/minecraft/core/SectionPos.java`
- **.y()** (14 connections) — `tests/pieces/fixtures/net/minecraft/core/SectionPos.java`
- **.checkSection()** (10 connections) — `src/main/java/qouteall/imm_ptl/core/render/VisibleSectionDiscovery.java`
- **.translate()** (9 connections) — `src/main/java/ipl/sable/transit/IplPieceMap.java`
- **net.caffeinemc.mods.sodium.client.render.chunk.RenderSection** (8 connections)
- **.onLightUpdate()** (8 connections) — `src/main/java/qouteall/imm_ptl/core/chunk_loading/ImmPtlClientChunkMap.java`
- **.ip_isChunkCompiled()** (8 connections) — `src/main/java/qouteall/imm_ptl/core/mixin/client/render/MixinLevelRenderer.java`
- **.isWithinFrustum()** (6 connections) — `src/main/java/qouteall/imm_ptl/core/compat/mixin/sodium/MixinSodiumOcclusionCuller.java`
- **.discoverBottomOrTopLayerVisibleChunks()** (6 connections) — `src/main/java/qouteall/imm_ptl/core/render/VisibleSectionDiscovery.java`
- **.getOutwardDirections()** (5 connections) — `src/main/java/qouteall/imm_ptl/core/compat/mixin/sodium/MixinSodiumOcclusionCuller.java`
- **.getRenderSection()** (5 connections) — `src/main/java/qouteall/imm_ptl/core/compat/mixin/sodium/MixinSodiumOcclusionCuller.java`
- **.visitNeighbors()** (5 connections) — `src/main/java/qouteall/imm_ptl/core/compat/mixin/sodium/MixinSodiumOcclusionCuller.java`
- **.redirectGetChunkCoordInInit()** (4 connections) — `src/main/java/qouteall/imm_ptl/core/compat/mixin/sodium/MixinSodiumOcclusionCuller.java`
- **.redirectGetChunkCoordInInitWithinWorld()** (4 connections) — `src/main/java/qouteall/imm_ptl/core/compat/mixin/sodium/MixinSodiumOcclusionCuller.java`
- **net.caffeinemc.mods.sodium.client.render.chunk.lists.RenderSectionVisitor** (3 connections)
- **net.caffeinemc.mods.sodium.client.util.collections.WriteQueue** (3 connections)
- **IETrackedEntity.java** (3 connections) — `src/main/java/qouteall/imm_ptl/core/ducks/IETrackedEntity.java`
- **net.caffeinemc.mods.sodium.client.render.chunk.occlusion.OcclusionCuller** (2 connections)
- **SuppressWarnings** (1 connections)

## Relationships

- [Клиентский рендер порталов и телепортация IP](Клиентский_рендер_порталов_и_телепортация_IP.md) (9 shared connections)
- [Поиск видимых секций чанков через проём портала](Поиск_видимых_секций_чанков_через_проём_портала.md) (9 shared connections)
- [Трекер истории кусков и протяжка проёмов (IplPieceTracker)](Трекер_истории_кусков_и_протяжка_проёмов_IplPieceTracker.md) (8 shared connections)
- [Синхронизация карт верёвок и совместимость с Sodium](Синхронизация_карт_верёвок_и_совместимость_с_Sodium.md) (7 shared connections)
- [Геометрические формы порталов (PortalShape, Box, Rectangular)](Геометрические_формы_порталов_PortalShape,_Box,_Rectangular.md) (7 shared connections)
- [Трекеры сущностей и карты чанков сервера (MixinTrackedEntity)](Трекеры_сущностей_и_карты_чанков_сервера_MixinTrackedEntity.md) (6 shared connections)
- [Серверная телепортация игроков и сущностей](Серверная_телепортация_игроков_и_сущностей.md) (6 shared connections)
- [Переключение миров при рендере и буферы (MixinLevelRenderer)](Переключение_миров_при_рендере_и_буферы_MixinLevelRenderer.md) (5 shared connections)
- [Базовые утилиты и ядро Immersive Portals (Helper, McHelper)](Базовые_утилиты_и_ядро_Immersive_Portals_Helper,_McHelper.md) (5 shared connections)
- [Хранилище секций сущностей для быстрого поиска](Хранилище_секций_сущностей_для_быстрого_поиска.md) (5 shared connections)
- [Маршрутизация плотов между измерениями и масштаб Pocket Sized](Маршрутизация_плотов_между_измерениями_и_масштаб_Pocket_Sized.md) (4 shared connections)
- [Хуки взаимодействия игрока с блоками и освещения Flywheel](Хуки_взаимодействия_игрока_с_блоками_и_освещения_Flywheel.md) (4 shared connections)

## Source Files

- `src/main/java/ipl/sable/transit/IplPieceMap.java`
- `src/main/java/qouteall/imm_ptl/core/chunk_loading/ImmPtlClientChunkMap.java`
- `src/main/java/qouteall/imm_ptl/core/compat/mixin/sodium/MixinSodiumOcclusionCuller.java`
- `src/main/java/qouteall/imm_ptl/core/ducks/IETrackedEntity.java`
- `src/main/java/qouteall/imm_ptl/core/mixin/client/render/MixinLevelRenderer.java`
- `src/main/java/qouteall/imm_ptl/core/render/VisibleSectionDiscovery.java`
- `tests/pieces/fixtures/net/minecraft/core/SectionPos.java`

## Audit Trail

- EXTRACTED: 148 (83%)
- INFERRED: 31 (17%)
- AMBIGUOUS: 0 (0%)

---

*Part of the graphify knowledge wiki. See [index](index.md) to navigate.*