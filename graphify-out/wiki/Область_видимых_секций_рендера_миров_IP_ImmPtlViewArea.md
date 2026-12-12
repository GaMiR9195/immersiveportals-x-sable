# Область видимых секций рендера миров IP (ImmPtlViewArea)

> 32 nodes · cohesion 0.11

## Key Concepts

- **ImmPtlViewArea** (39 connections) — `src/main/java/qouteall/imm_ptl/core/render/ImmPtlViewArea.java`
- **.createPresetByChunkPos()** (6 connections) — `src/main/java/qouteall/imm_ptl/core/render/ImmPtlViewArea.java`
- **.ImmPtlViewArea()** (6 connections) — `src/main/java/qouteall/imm_ptl/core/render/ImmPtlViewArea.java`
- **.provideBuiltChunkByChunkPos()** (6 connections) — `src/main/java/qouteall/imm_ptl/core/render/ImmPtlViewArea.java`
- **.provideColumn()** (6 connections) — `src/main/java/qouteall/imm_ptl/core/render/ImmPtlViewArea.java`
- **.purge()** (6 connections) — `src/main/java/qouteall/imm_ptl/core/render/ImmPtlViewArea.java`
- **.getMinSectionY()** (5 connections) — `src/main/java/qouteall/imm_ptl/core/McHelper.java`
- **.getYSectionNumber()** (5 connections) — `src/main/java/qouteall/imm_ptl/core/McHelper.java`
- **Column** (5 connections) — `src/main/java/qouteall/imm_ptl/core/render/ImmPtlViewArea.java`
- **.createColumn()** (5 connections) — `src/main/java/qouteall/imm_ptl/core/render/ImmPtlViewArea.java`
- **.getSectionFromRawArray()** (5 connections) — `src/main/java/qouteall/imm_ptl/core/render/ImmPtlViewArea.java`
- **Preset** (5 connections) — `src/main/java/qouteall/imm_ptl/core/render/ImmPtlViewArea.java`
- **.rawFetch()** (5 connections) — `src/main/java/qouteall/imm_ptl/core/render/ImmPtlViewArea.java`
- **Override** (5 connections)
- **.getMaxSectionYExclusive()** (4 connections) — `src/main/java/qouteall/imm_ptl/core/McHelper.java`
- **.getChunkIndex()** (4 connections) — `src/main/java/qouteall/imm_ptl/core/render/ImmPtlViewArea.java`
- **.rawGet()** (4 connections) — `src/main/java/qouteall/imm_ptl/core/render/ImmPtlViewArea.java`
- **.isMemoryNotEnough()** (3 connections) — `src/main/java/qouteall/imm_ptl/core/miscellaneous/GcMonitor.java`
- **.Column()** (3 connections) — `src/main/java/qouteall/imm_ptl/core/render/ImmPtlViewArea.java`
- **.createSections()** (3 connections) — `src/main/java/qouteall/imm_ptl/core/render/ImmPtlViewArea.java`
- **.foreachPresetCoveredChunkPoses()** (3 connections) — `src/main/java/qouteall/imm_ptl/core/render/ImmPtlViewArea.java`
- **.getAllActiveBuiltChunks()** (3 connections) — `src/main/java/qouteall/imm_ptl/core/render/ImmPtlViewArea.java`
- **.Preset()** (3 connections) — `src/main/java/qouteall/imm_ptl/core/render/ImmPtlViewArea.java`
- **.releaseAllBuffers()** (3 connections) — `src/main/java/qouteall/imm_ptl/core/render/ImmPtlViewArea.java`
- **.repositionCamera()** (3 connections) — `src/main/java/qouteall/imm_ptl/core/render/ImmPtlViewArea.java`
- *... and 7 more nodes in this community*

## Relationships

- [Поиск видимых секций чанков через проём портала](Поиск_видимых_секций_чанков_через_проём_портала.md) (10 shared connections)
- [Целочисленные коробки и поиск рамок Незер-портала (IntBox)](Целочисленные_коробки_и_поиск_рамок_Незер-портала_IntBox.md) (6 shared connections)
- [Адаптация окклюзии чанков Sodium к порталам](Адаптация_окклюзии_чанков_Sodium_к_порталам.md) (4 shared connections)
- [Доступ к секциям рендера чанков (IERenderSection)](Доступ_к_секциям_рендера_чанков_IERenderSection.md) (4 shared connections)
- [Базовые утилиты и ядро Immersive Portals (Helper, McHelper)](Базовые_утилиты_и_ядро_Immersive_Portals_Helper,_McHelper.md) (3 shared connections)
- [Серверная телепортация игроков и сущностей](Серверная_телепортация_игроков_и_сущностей.md) (3 shared connections)
- [Клиентский рендер порталов и телепортация IP](Клиентский_рендер_порталов_и_телепортация_IP.md) (3 shared connections)
- [Переключение миров при рендере и буферы (MixinLevelRenderer)](Переключение_миров_при_рендере_и_буферы_MixinLevelRenderer.md) (3 shared connections)
- [Компиляция секций чанков и диспетчеры уровней (SectionCompilerMixin)](Компиляция_секций_чанков_и_диспетчеры_уровней_SectionCompilerMixin.md) (3 shared connections)
- [Клиентские отладочные команды и стартовые уведомления](Клиентские_отладочные_команды_и_стартовые_уведомления.md) (2 shared connections)
- [Вспомогательные структуры и диагностика IPSable](Вспомогательные_структуры_и_диагностика_IPSable.md) (2 shared connections)
- [Мониторинг сборщика мусора и памяти клиента (GcMonitor)](Мониторинг_сборщика_мусора_и_памяти_клиента_GcMonitor.md) (1 shared connections)

## Source Files

- `src/main/java/qouteall/imm_ptl/core/McHelper.java`
- `src/main/java/qouteall/imm_ptl/core/miscellaneous/GcMonitor.java`
- `src/main/java/qouteall/imm_ptl/core/render/ImmPtlViewArea.java`

## Audit Trail

- EXTRACTED: 100 (96%)
- INFERRED: 4 (4%)
- AMBIGUOUS: 0 (0%)

---

*Part of the graphify knowledge wiki. See [index](index.md) to navigate.*