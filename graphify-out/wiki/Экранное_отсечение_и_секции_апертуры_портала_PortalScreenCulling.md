# Экранное отсечение и секции апертуры портала (PortalScreenCulling)

> 33 nodes · cohesion 0.11

## Key Concepts

- **PortalScreenCulling** (28 connections) — `src/main/java/qouteall/imm_ptl/core/render/PortalScreenCulling.java`
- **PortalApertureSections** (11 connections) — `src/main/java/qouteall/imm_ptl/core/render/PortalApertureSections.java`
- **.collect()** (9 connections) — `src/main/java/qouteall/imm_ptl/core/render/PortalApertureSections.java`
- **.isSupported()** (9 connections) — `src/main/java/qouteall/imm_ptl/core/render/PortalApertureSections.java`
- **.accept()** (7 connections) — `src/main/java/qouteall/imm_ptl/core/render/PortalScreenCulling.java`
- **.boxRegion()** (7 connections) — `src/main/java/qouteall/imm_ptl/core/render/PortalScreenCulling.java`
- **.flatRegion()** (7 connections) — `src/main/java/qouteall/imm_ptl/core/render/PortalScreenCulling.java`
- **.isRenderable()** (7 connections) — `src/main/java/qouteall/imm_ptl/core/render/renderer/PortalRenderer.java`
- **.seedsCurrentPass()** (6 connections) — `src/main/java/qouteall/imm_ptl/core/render/PortalApertureSections.java`
- **.unproject()** (6 connections) — `src/main/java/qouteall/imm_ptl/core/render/PortalScreenCulling.java`
- **.destinationCorners()** (5 connections) — `src/main/java/qouteall/imm_ptl/core/render/PortalApertureSections.java`
- **.isFlat()** (5 connections) — `src/main/java/qouteall/imm_ptl/core/render/PortalScreenCulling.java`
- **.onPushLayer()** (5 connections) — `src/main/java/qouteall/imm_ptl/core/render/PortalScreenCulling.java`
- **.project()** (5 connections) — `src/main/java/qouteall/imm_ptl/core/render/PortalScreenCulling.java`
- **.pushPortalLayer()** (4 connections) — `src/main/java/qouteall/imm_ptl/core/render/context_management/PortalRendering.java`
- **.updateCache()** (4 connections) — `src/main/java/qouteall/imm_ptl/core/render/context_management/PortalRendering.java`
- **.isInsideWorld()** (4 connections) — `src/main/java/qouteall/imm_ptl/core/render/PortalApertureSections.java`
- **.sectionBounds()** (4 connections) — `src/main/java/qouteall/imm_ptl/core/render/PortalApertureSections.java`
- **.computeRegionPlanes()** (4 connections) — `src/main/java/qouteall/imm_ptl/core/render/PortalScreenCulling.java`
- **.popPortalLayer()** (3 connections) — `src/main/java/qouteall/imm_ptl/core/render/context_management/PortalRendering.java`
- **.volume()** (3 connections) — `src/main/java/qouteall/imm_ptl/core/render/PortalApertureSections.java`
- **.bounds()** (3 connections) — `src/main/java/qouteall/imm_ptl/core/render/PortalScreenCulling.java`
- **.setPoint()** (3 connections) — `src/main/java/qouteall/imm_ptl/core/render/PortalScreenCulling.java`
- **.toClipSpace()** (3 connections) — `src/main/java/qouteall/imm_ptl/core/render/PortalScreenCulling.java`
- **.getPortalLayer()** (2 connections) — `src/main/java/qouteall/imm_ptl/core/render/context_management/PortalRendering.java`
- *... and 8 more nodes in this community*

## Relationships

- [Сущность портала, зеркала и флип корабля (Portal, IplShipFlip)](Сущность_портала,_зеркала_и_флип_корабля_Portal,_IplShipFlip.md) (17 shared connections)
- [Клиентский рендер порталов и телепортация IP](Клиентский_рендер_порталов_и_телепортация_IP.md) (12 shared connections)
- [Геометрическая плоскость и проекции точек (Plane)](Геометрическая_плоскость_и_проекции_точек_Plane.md) (5 shared connections)
- [Состояние портала и динамическая телепортация](Состояние_портала_и_динамическая_телепортация.md) (4 shared connections)
- [Адаптация окклюзии чанков Sodium к порталам](Адаптация_окклюзии_чанков_Sodium_к_порталам.md) (2 shared connections)
- [Отсечение невидимых зон за порталом (FrustumCuller)](Отсечение_невидимых_зон_за_порталом_FrustumCuller.md) (2 shared connections)
- [Матрицы камеры и обёртки рендера (GameRenderer, Staff)](Матрицы_камеры_и_обёртки_рендера_GameRenderer,_Staff.md) (2 shared connections)
- [Режим совместимости рендера порталов с Iris](Режим_совместимости_рендера_порталов_с_Iris.md) (2 shared connections)
- [Трекер истории кусков и протяжка проёмов (IplPieceTracker)](Трекер_истории_кусков_и_протяжка_проёмов_IplPieceTracker.md) (1 shared connections)
- [Переключение миров при рендере и буферы (MixinLevelRenderer)](Переключение_миров_при_рендере_и_буферы_MixinLevelRenderer.md) (1 shared connections)
- [Хуки привязки GL-шейдеров и диагностика клипа (IplProgramBindHook)](Хуки_привязки_GL-шейдеров_и_диагностика_клипа_IplProgramBindHook.md) (1 shared connections)
- [Вспомогательные структуры и диагностика IPSable](Вспомогательные_структуры_и_диагностика_IPSable.md) (1 shared connections)

## Source Files

- `src/main/java/qouteall/imm_ptl/core/render/PortalApertureSections.java`
- `src/main/java/qouteall/imm_ptl/core/render/PortalScreenCulling.java`
- `src/main/java/qouteall/imm_ptl/core/render/context_management/PortalRendering.java`
- `src/main/java/qouteall/imm_ptl/core/render/renderer/PortalRenderer.java`

## Audit Trail

- EXTRACTED: 108 (99%)
- INFERRED: 1 (1%)
- AMBIGUOUS: 0 (0%)

---

*Part of the graphify knowledge wiki. See [index](index.md) to navigate.*