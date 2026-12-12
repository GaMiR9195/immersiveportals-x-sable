# Генераторы чанков альтернативных измерений (DelegatedChunkGenerator)

> 45 nodes · cohesion 0.12

## Key Concepts

- **DelegatedChunkGenerator.java** (40 connections) — `src/main/java/qouteall/imm_ptl/peripheral/alternate_dimension/DelegatedChunkGenerator.java`
- **DelegatedChunkGenerator** (29 connections) — `src/main/java/qouteall/imm_ptl/peripheral/alternate_dimension/DelegatedChunkGenerator.java`
- **Override** (23 connections)
- **net.minecraft.world.level.chunk.ChunkAccess** (19 connections)
- **net.minecraft.world.level.levelgen.RandomState** (17 connections)
- **net.minecraft.world.level.StructureManager** (13 connections)
- **.findNearestMapStructure()** (9 connections) — `src/main/java/qouteall/imm_ptl/peripheral/alternate_dimension/DelegatedChunkGenerator.java`
- **net.minecraft.world.level.LevelHeightAccessor** (8 connections)
- **.applyCarvers()** (8 connections) — `src/main/java/qouteall/imm_ptl/peripheral/alternate_dimension/DelegatedChunkGenerator.java`
- **.fillFromNoise()** (8 connections) — `src/main/java/qouteall/imm_ptl/peripheral/alternate_dimension/ErrorTerrainGenerator.java`
- **net.minecraft.world.level.levelgen.blending.Blender** (7 connections)
- **.createStructures()** (7 connections) — `src/main/java/qouteall/imm_ptl/peripheral/alternate_dimension/DelegatedChunkGenerator.java`
- **.fillFromNoise()** (7 connections) — `src/main/java/qouteall/imm_ptl/peripheral/alternate_dimension/DelegatedChunkGenerator.java`
- **.fillFromNoise()** (7 connections) — `src/main/java/qouteall/imm_ptl/peripheral/alternate_dimension/NormalSkylandGenerator.java`
- **.buildSurface()** (6 connections) — `src/main/java/qouteall/imm_ptl/peripheral/alternate_dimension/DelegatedChunkGenerator.java`
- **.createBiomes()** (6 connections) — `src/main/java/qouteall/imm_ptl/peripheral/alternate_dimension/DelegatedChunkGenerator.java`
- **.createState()** (6 connections) — `src/main/java/qouteall/imm_ptl/peripheral/alternate_dimension/DelegatedChunkGenerator.java`
- **net.minecraft.server.level.WorldGenRegion** (5 connections)
- **net.minecraft.world.level.chunk.ChunkGeneratorStructureState** (5 connections)
- **.applyBiomeDecoration()** (5 connections) — `src/main/java/qouteall/imm_ptl/peripheral/alternate_dimension/DelegatedChunkGenerator.java`
- **.createReferences()** (5 connections) — `src/main/java/qouteall/imm_ptl/peripheral/alternate_dimension/DelegatedChunkGenerator.java`
- **.getBaseColumn()** (5 connections) — `src/main/java/qouteall/imm_ptl/peripheral/alternate_dimension/DelegatedChunkGenerator.java`
- **.getBaseHeight()** (5 connections) — `src/main/java/qouteall/imm_ptl/peripheral/alternate_dimension/DelegatedChunkGenerator.java`
- **.getBiomeGenerationSettings()** (5 connections) — `src/main/java/qouteall/imm_ptl/peripheral/alternate_dimension/DelegatedChunkGenerator.java`
- **.getFirstFreeHeight()** (5 connections) — `src/main/java/qouteall/imm_ptl/peripheral/alternate_dimension/DelegatedChunkGenerator.java`
- *... and 20 more nodes in this community*

## Relationships

- [Генератор мира ошибок и хаоса (ErrorTerrainGenerator)](Генератор_мира_ошибок_и_хаоса_ErrorTerrainGenerator.md) (16 shared connections)
- [Источник биомов для альтернативных измерений (ChaosBiomeSource)](Источник_биомов_для_альтернативных_измерений_ChaosBiomeSource.md) (12 shared connections)
- [Генератор парящих островов (NormalSkylandGenerator)](Генератор_парящих_островов_NormalSkylandGenerator.md) (9 shared connections)
- [Модуль NormalSkylandGenerator (net.minecraft.world.level.levelgen.)](Модуль_NormalSkylandGenerator_net.minecraft.world.level.levelgen.md) (6 shared connections)
- [Базовые утилиты и ядро Immersive Portals (Helper, McHelper)](Базовые_утилиты_и_ядро_Immersive_Portals_Helper,_McHelper.md) (6 shared connections)
- [Вспомогательные структуры и диагностика IPSable](Вспомогательные_структуры_и_диагностика_IPSable.md) (5 shared connections)
- [Модуль IEChunkAccess_AlternateDim.java](Модуль_IEChunkAccess_AlternateDim.java.md) (3 shared connections)
- [Целочисленные коробки и поиск рамок Незер-портала (IntBox)](Целочисленные_коробки_и_поиск_рамок_Незер-портала_IntBox.md) (3 shared connections)
- [Модуль MixinChunkStatusTasks_BedrockReplacement.java](Модуль_MixinChunkStatusTasks_BedrockReplacement.java.md) (2 shared connections)
- [Перенаправление сетевых пакетов по измерениям (PacketRedirection)](Перенаправление_сетевых_пакетов_по_измерениям_PacketRedirection.md) (2 shared connections)
- [Управление измерениями и глобальные порталы IP](Управление_измерениями_и_глобальные_порталы_IP.md) (2 shared connections)
- [Порталы мирового зацикливания (WorldWrappingPortal)](Порталы_мирового_зацикливания_WorldWrappingPortal.md) (2 shared connections)

## Source Files

- `src/main/java/qouteall/imm_ptl/peripheral/alternate_dimension/DelegatedChunkGenerator.java`
- `src/main/java/qouteall/imm_ptl/peripheral/alternate_dimension/ErrorTerrainGenerator.java`
- `src/main/java/qouteall/imm_ptl/peripheral/alternate_dimension/NormalSkylandGenerator.java`

## Audit Trail

- EXTRACTED: 197 (99%)
- INFERRED: 2 (1%)
- AMBIGUOUS: 0 (0%)

---

*Part of the graphify knowledge wiki. See [index](index.md) to navigate.*