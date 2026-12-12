# Быстрый обход блоков при поиске рамок порталов (FastBlockAccess)

> 20 nodes · cohesion 0.18

## Key Concepts

- **FastBlockAccess** (26 connections) — `src/main/java/qouteall/imm_ptl/core/portal/nether_portal/FastBlockAccess.java`
- **.searchPortalFrame()** (13 connections) — `src/main/java/qouteall/imm_ptl/core/portal/nether_portal/FrameSearching.java`
- **.searchPortalFrameWithYRange()** (11 connections) — `src/main/java/qouteall/imm_ptl/core/portal/nether_portal/FrameSearching.java`
- **FrameSearchingFunc** (10 connections) — `src/main/java/qouteall/imm_ptl/core/portal/nether_portal/FrameSearching.java`
- **FrameSearching** (9 connections) — `src/main/java/qouteall/imm_ptl/core/portal/nether_portal/FrameSearching.java`
- **.startSearchingPortalFrameAsync()** (8 connections) — `src/main/java/qouteall/imm_ptl/core/portal/nether_portal/FrameSearching.java`
- **.getChunksFromNearToFar()** (6 connections) — `src/main/java/qouteall/imm_ptl/core/portal/nether_portal/FrameSearching.java`
- **.chunkPoses()** (3 connections) — `src/main/java/qouteall/imm_ptl/core/portal/nether_portal/FastBlockAccess.java`
- **.maxSectionYExclusive()** (3 connections) — `src/main/java/qouteall/imm_ptl/core/portal/nether_portal/FastBlockAccess.java`
- **.minSectionY()** (3 connections) — `src/main/java/qouteall/imm_ptl/core/portal/nether_portal/FastBlockAccess.java`
- **.searchAt()** (3 connections) — `src/main/java/qouteall/imm_ptl/core/portal/nether_portal/FrameSearching.java`
- **.sectionPoses()** (2 connections) — `src/main/java/qouteall/imm_ptl/core/portal/nether_portal/FastBlockAccess.java`
- **.maxSectionXExclusive()** (1 connections) — `src/main/java/qouteall/imm_ptl/core/portal/nether_portal/FastBlockAccess.java`
- **.maxSectionXInclusive()** (1 connections) — `src/main/java/qouteall/imm_ptl/core/portal/nether_portal/FastBlockAccess.java`
- **.maxSectionYInclusive()** (1 connections) — `src/main/java/qouteall/imm_ptl/core/portal/nether_portal/FastBlockAccess.java`
- **.maxSectionZExclusive()** (1 connections) — `src/main/java/qouteall/imm_ptl/core/portal/nether_portal/FastBlockAccess.java`
- **.maxSectionZInclusive()** (1 connections) — `src/main/java/qouteall/imm_ptl/core/portal/nether_portal/FastBlockAccess.java`
- **.minSectionX()** (1 connections) — `src/main/java/qouteall/imm_ptl/core/portal/nether_portal/FastBlockAccess.java`
- **.minSectionZ()** (1 connections) — `src/main/java/qouteall/imm_ptl/core/portal/nether_portal/FastBlockAccess.java`
- **FunctionalInterface** (1 connections)

## Relationships

- [Базовые утилиты и ядро Immersive Portals (Helper, McHelper)](Базовые_утилиты_и_ядро_Immersive_Portals_Helper,_McHelper.md) (9 shared connections)
- [Билеты загрузки чанков и отладочные команды IP (ImmPtlChunkTickets)](Билеты_загрузки_чанков_и_отладочные_команды_IP_ImmPtlChunkTickets.md) (6 shared connections)
- [Стек измерений и загрузчики чанков (Dimension Stack)](Стек_измерений_и_загрузчики_чанков_Dimension_Stack.md) (4 shared connections)
- [Вспомогательные структуры и диагностика IPSable](Вспомогательные_структуры_и_диагностика_IPSable.md) (4 shared connections)
- [Целочисленные коробки и поиск рамок Незер-портала (IntBox)](Целочисленные_коробки_и_поиск_рамок_Незер-портала_IntBox.md) (4 shared connections)
- [Формы зажигания порталов и блок-помощник (NetherPortalLikeForm)](Формы_зажигания_порталов_и_блок-помощник_NetherPortalLikeForm.md) (2 shared connections)
- [Модуль LevelChunkSectionAccessor (net.minecraft.world.level.chunk.Lev)](Модуль_LevelChunkSectionAccessor_net.minecraft.world.level.chunk.Lev.md) (1 shared connections)
- [Управление измерениями и глобальные порталы IP](Управление_измерениями_и_глобальные_порталы_IP.md) (1 shared connections)
- [Адаптация окклюзии чанков Sodium к порталам](Адаптация_окклюзии_чанков_Sodium_к_порталам.md) (1 shared connections)
- [Сопоставление блочных рамок кастомных порталов (BlockPortalShape)](Сопоставление_блочных_рамок_кастомных_порталов_BlockPortalShape.md) (1 shared connections)
- [Порталы мирового зацикливания (WorldWrappingPortal)](Порталы_мирового_зацикливания_WorldWrappingPortal.md) (1 shared connections)
- [Серверная телепортация игроков и сущностей](Серверная_телепортация_игроков_и_сущностей.md) (1 shared connections)

## Source Files

- `src/main/java/qouteall/imm_ptl/core/portal/nether_portal/FastBlockAccess.java`
- `src/main/java/qouteall/imm_ptl/core/portal/nether_portal/FrameSearching.java`

## Audit Trail

- EXTRACTED: 63 (90%)
- INFERRED: 7 (10%)
- AMBIGUOUS: 0 (0%)

---

*Part of the graphify knowledge wiki. See [index](index.md) to navigate.*