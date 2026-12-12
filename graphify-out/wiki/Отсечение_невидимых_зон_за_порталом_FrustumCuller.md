# Отсечение невидимых зон за порталом (FrustumCuller)

> 43 nodes · cohesion 0.10

## Key Concepts

- **FrustumCuller** (34 connections) — `src/main/java/qouteall/imm_ptl/core/render/FrustumCuller.java`
- **BoxPredicateF** (22 connections) — `src/main/java/qouteall/q_misc_util/my_util/BoxPredicateF.java`
- **.getFlatPortalOuterFrustumCullingFunc()** (14 connections) — `src/main/java/qouteall/imm_ptl/core/render/FrustumCuller.java`
- **.getCanDetermineInvisibleFunc()** (10 connections) — `src/main/java/qouteall/imm_ptl/core/render/FrustumCuller.java`
- **.getInnerFrustumCullingFunc()** (8 connections) — `src/main/java/qouteall/imm_ptl/core/portal/shape/PortalShape.java`
- **.getInnerFrustumCullingFunc()** (8 connections) — `src/main/java/qouteall/imm_ptl/core/portal/shape/RectangularPortalShape.java`
- **.getOuterFrustumCullingFunc()** (8 connections) — `src/main/java/qouteall/imm_ptl/core/portal/shape/RectangularPortalShape.java`
- **.addPassCulling()** (8 connections) — `src/main/java/qouteall/imm_ptl/core/render/FrustumCuller.java`
- **.getFlatPortalInnerFrustumCullingFunc()** (8 connections) — `src/main/java/qouteall/imm_ptl/core/render/FrustumCuller.java`
- **.getOuterFrustumCullingFunc()** (7 connections) — `src/main/java/qouteall/imm_ptl/core/portal/shape/PortalShape.java`
- **.getInnerFrustumCullingFunc()** (7 connections) — `src/main/java/qouteall/imm_ptl/core/portal/shape/SpecialFlatPortalShape.java`
- **.getOuterFrustumCullingFunc()** (7 connections) — `src/main/java/qouteall/imm_ptl/core/portal/shape/SpecialFlatPortalShape.java`
- **.addOuterCulling()** (7 connections) — `src/main/java/qouteall/imm_ptl/core/render/FrustumCuller.java`
- **BatchTestResult** (7 connections) — `src/main/java/qouteall/imm_ptl/core/render/FrustumCuller.java`
- **.getBehindPlaneCullingFunc()** (7 connections) — `src/main/java/qouteall/imm_ptl/core/render/FrustumCuller.java`
- **.getRectPortalFourVerticesCounterClockwise()** (6 connections) — `src/main/java/qouteall/imm_ptl/core/render/FrustumCuller.java`
- **.canDetermineInvisibleWithCameraCoord()** (5 connections) — `src/main/java/qouteall/imm_ptl/core/render/FrustumCuller.java`
- **.getFrustumPlanesFromFourVerticesCounterClockwise()** (5 connections) — `src/main/java/qouteall/imm_ptl/core/render/FrustumCuller.java`
- **.getRegionCullingFunc()** (5 connections) — `src/main/java/qouteall/imm_ptl/core/render/FrustumCuller.java`
- **.testBoxTwoVertices()** (5 connections) — `src/main/java/qouteall/imm_ptl/core/render/FrustumCuller.java`
- **.testBoxTwoVertices()** (5 connections) — `src/main/java/qouteall/imm_ptl/core/render/FrustumCuller.java`
- **.addIfPresent()** (4 connections) — `src/main/java/qouteall/imm_ptl/core/render/FrustumCuller.java`
- **.anyOf()** (4 connections) — `src/main/java/qouteall/imm_ptl/core/render/FrustumCuller.java`
- **Frustum4Planes** (4 connections) — `src/main/java/qouteall/imm_ptl/core/render/FrustumCuller.java`
- **.isFullyBehindPlane()** (4 connections) — `src/main/java/qouteall/imm_ptl/core/render/FrustumCuller.java`
- *... and 18 more nodes in this community*

## Relationships

- [Состояние портала и динамическая телепортация](Состояние_портала_и_динамическая_телепортация.md) (15 shared connections)
- [Геометрические формы порталов (PortalShape, Box, Rectangular)](Геометрические_формы_порталов_PortalShape,_Box,_Rectangular.md) (15 shared connections)
- [Сущность портала, зеркала и флип корабля (Portal, IplShipFlip)](Сущность_портала,_зеркала_и_флип_корабля_Portal,_IplShipFlip.md) (9 shared connections)
- [Вспомогательные структуры и диагностика IPSable](Вспомогательные_структуры_и_диагностика_IPSable.md) (6 shared connections)
- [Геометрическая плоскость и проекции точек (Plane)](Геометрическая_плоскость_и_проекции_точек_Plane.md) (6 shared connections)
- [Клиентский рендер порталов и телепортация IP](Клиентский_рендер_порталов_и_телепортация_IP.md) (5 shared connections)
- [Клиентские хуки Minecraft, сети и частиц](Клиентские_хуки_Minecraft,_сети_и_частиц.md) (4 shared connections)
- [Синхронизация карт верёвок и совместимость с Sodium](Синхронизация_карт_верёвок_и_совместимость_с_Sodium.md) (3 shared connections)
- [Базовые утилиты и ядро Immersive Portals (Helper, McHelper)](Базовые_утилиты_и_ядро_Immersive_Portals_Helper,_McHelper.md) (2 shared connections)
- [Инъекции миксинов рендера, сборки и совместимости](Инъекции_миксинов_рендера,_сборки_и_совместимости.md) (2 shared connections)
- [Экранное отсечение и секции апертуры портала (PortalScreenCulling)](Экранное_отсечение_и_секции_апертуры_портала_PortalScreenCulling.md) (2 shared connections)
- [Переключение миров при рендере и буферы (MixinLevelRenderer)](Переключение_миров_при_рендере_и_буферы_MixinLevelRenderer.md) (1 shared connections)

## Source Files

- `src/main/java/qouteall/imm_ptl/core/portal/shape/PortalShape.java`
- `src/main/java/qouteall/imm_ptl/core/portal/shape/RectangularPortalShape.java`
- `src/main/java/qouteall/imm_ptl/core/portal/shape/SpecialFlatPortalShape.java`
- `src/main/java/qouteall/imm_ptl/core/render/FrustumCuller.java`
- `src/main/java/qouteall/q_misc_util/my_util/BoxPredicateF.java`
- `src/main/java/qouteall/q_misc_util/my_util/Plane.java`

## Audit Trail

- EXTRACTED: 138 (86%)
- INFERRED: 22 (14%)
- AMBIGUOUS: 0 (0%)

---

*Part of the graphify knowledge wiki. See [index](index.md) to navigate.*