# Видимость порталов и аппаратные GL-запросы (PortalRenderInfo)

> 37 nodes · cohesion 0.11

## Key Concepts

- **PortalRenderInfo** (27 connections) — `src/main/java/qouteall/imm_ptl/core/portal/PortalRenderInfo.java`
- **.renderAndDecideVisibility()** (19 connections) — `src/main/java/qouteall/imm_ptl/core/portal/PortalRenderInfo.java`
- **GlQueryObject** (14 connections) — `src/main/java/qouteall/imm_ptl/core/render/GlQueryObject.java`
- **Visibility** (12 connections) — `src/main/java/qouteall/imm_ptl/core/portal/PortalRenderInfo.java`
- **.disposeInfoMap()** (6 connections) — `src/main/java/qouteall/imm_ptl/core/portal/PortalRenderInfo.java`
- **.getVisibility()** (6 connections) — `src/main/java/qouteall/imm_ptl/core/portal/PortalRenderInfo.java`
- **.init()** (5 connections) — `src/main/java/qouteall/imm_ptl/core/portal/PortalRenderInfo.java`
- **.updatePredictionStatus()** (5 connections) — `src/main/java/qouteall/imm_ptl/core/portal/PortalRenderInfo.java`
- **.returnQueryObject()** (5 connections) — `src/main/java/qouteall/imm_ptl/core/render/GlQueryObject.java`
- **.dispose()** (4 connections) — `src/main/java/qouteall/imm_ptl/core/portal/PortalRenderInfo.java`
- **.fetchNow()** (4 connections) — `src/main/java/qouteall/imm_ptl/core/portal/PortalRenderInfo.java`
- **.get()** (4 connections) — `src/main/java/qouteall/imm_ptl/core/portal/PortalRenderInfo.java`
- **.getOptional()** (4 connections) — `src/main/java/qouteall/imm_ptl/core/portal/PortalRenderInfo.java`
- **.isFrequentlyMispredicted()** (4 connections) — `src/main/java/qouteall/imm_ptl/core/portal/PortalRenderInfo.java`
- **.updateQuerySet()** (4 connections) — `src/main/java/qouteall/imm_ptl/core/portal/PortalRenderInfo.java`
- **.acquireThisFrameQuery()** (4 connections) — `src/main/java/qouteall/imm_ptl/core/portal/PortalRenderInfo.java`
- **.updateSteady()** (4 connections) — `src/main/java/qouteall/imm_ptl/core/portal/PortalRenderInfo.java`
- **.fetchSampleCount()** (4 connections) — `src/main/java/qouteall/imm_ptl/core/render/GlQueryObject.java`
- **.close()** (3 connections) — `src/main/java/qouteall/imm_ptl/core/portal/PortalRenderInfo.java`
- **.getGcDirectedCleaningFunc()** (3 connections) — `src/main/java/qouteall/imm_ptl/core/portal/PortalRenderInfo.java`
- **.PortalRenderInfo()** (3 connections) — `src/main/java/qouteall/imm_ptl/core/portal/PortalRenderInfo.java`
- **.tick()** (3 connections) — `src/main/java/qouteall/imm_ptl/core/portal/PortalRenderInfo.java`
- **.dispose()** (3 connections) — `src/main/java/qouteall/imm_ptl/core/portal/PortalRenderInfo.java`
- **.update()** (3 connections) — `src/main/java/qouteall/imm_ptl/core/portal/PortalRenderInfo.java`
- **.getRenderingDescription()** (3 connections) — `src/main/java/qouteall/imm_ptl/core/render/context_management/WorldRenderInfo.java`
- *... and 12 more nodes in this community*

## Relationships

- [Клиентский рендер порталов и телепортация IP](Клиентский_рендер_порталов_и_телепортация_IP.md) (9 shared connections)
- [Сущность портала, зеркала и флип корабля (Portal, IplShipFlip)](Сущность_портала,_зеркала_и_флип_корабля_Portal,_IplShipFlip.md) (7 shared connections)
- [Состояние портала и динамическая телепортация](Состояние_портала_и_динамическая_телепортация.md) (2 shared connections)
- [Ориентация камеры внутри прохода портала (PortalPassView)](Ориентация_камеры_внутри_прохода_портала_PortalPassView.md) (2 shared connections)
- [Логирование с лимитом частоты и проверка окружения](Логирование_с_лимитом_частоты_и_проверка_окружения.md) (1 shared connections)
- [Вспомогательные структуры и диагностика IPSable](Вспомогательные_структуры_и_диагностика_IPSable.md) (1 shared connections)
- [Базовые утилиты и ядро Immersive Portals (Helper, McHelper)](Базовые_утилиты_и_ядро_Immersive_Portals_Helper,_McHelper.md) (1 shared connections)
- [Кэш OpenGL-ресурсов для вложенных проходов порталов](Кэш_OpenGL-ресурсов_для_вложенных_проходов_порталов.md) (1 shared connections)
- [Клиентское перетаскивание порталов жезлом (PortalWandDrag)](Клиентское_перетаскивание_порталов_жезлом_PortalWandDrag.md) (1 shared connections)
- [Экспериментальный рендерер порталов для Iris](Экспериментальный_рендерер_порталов_для_Iris.md) (1 shared connections)
- [Режим совместимости рендера порталов с Iris](Режим_совместимости_рендера_порталов_с_Iris.md) (1 shared connections)
- [Рендер порталов через отдельный фреймбуфер (RendererUsingFrameBuffer)](Рендер_порталов_через_отдельный_фреймбуфер_RendererUsingFrameBuffer.md) (1 shared connections)

## Source Files

- `src/main/java/qouteall/imm_ptl/core/portal/PortalRenderInfo.java`
- `src/main/java/qouteall/imm_ptl/core/render/GlQueryObject.java`
- `src/main/java/qouteall/imm_ptl/core/render/context_management/WorldRenderInfo.java`

## Audit Trail

- EXTRACTED: 93 (87%)
- INFERRED: 14 (13%)
- AMBIGUOUS: 0 (0%)

---

*Part of the graphify knowledge wiki. See [index](index.md) to navigate.*