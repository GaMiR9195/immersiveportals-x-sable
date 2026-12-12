# Сопоставление блочных рамок кастомных порталов (BlockPortalShape)

> 56 nodes · cohesion 0.08

## Key Concepts

- **BlockPortalShape** (95 connections) — `src/main/java/qouteall/imm_ptl/core/portal/nether_portal/BlockPortalShape.java`
- **ScalingSquareForm** (16 connections) — `src/main/java/qouteall/imm_ptl/core/portal/custom_portal_gen/form/ScalingSquareForm.java`
- **.BlockPortalShape()** (15 connections) — `src/main/java/qouteall/imm_ptl/core/portal/nether_portal/BlockPortalShape.java`
- **.getFrameMatchingFunc()** (14 connections) — `src/main/java/qouteall/imm_ptl/core/portal/custom_portal_gen/form/ScalingSquareForm.java`
- **.getMatchableShapeVariants()** (12 connections) — `src/main/java/qouteall/imm_ptl/core/portal/custom_portal_gen/form/DiligentMatcher.java`
- **.getNewPortalPlacement()** (12 connections) — `src/main/java/qouteall/imm_ptl/core/portal/custom_portal_gen/form/ScalingSquareForm.java`
- **.getNewPortalPlacement()** (11 connections) — `src/main/java/qouteall/imm_ptl/core/portal/custom_portal_gen/form/FlippingFloorSquareNewForm.java`
- **.getNewPortalPlacement()** (11 connections) — `src/main/java/qouteall/imm_ptl/core/portal/custom_portal_gen/form/NetherPortalLikeForm.java`
- **DiligentMatcher** (10 connections) — `src/main/java/qouteall/imm_ptl/core/portal/custom_portal_gen/form/DiligentMatcher.java`
- **Override** (9 connections)
- **.findShapeWithoutRegardingStartingPos()** (9 connections) — `src/main/java/qouteall/imm_ptl/core/portal/nether_portal/BlockPortalShape.java`
- **.getNewPortalPlacement()** (8 connections) — `src/main/java/qouteall/imm_ptl/peripheral/portal_generation/IntrinsicNetherPortalForm.java`
- **.getAnotherFourDirections()** (8 connections) — `src/main/java/qouteall/q_misc_util/Helper.java`
- **.getAnotherTwoAxis()** (8 connections) — `src/main/java/qouteall/q_misc_util/Helper.java`
- **.splitBoxFromArea()** (7 connections) — `src/main/java/qouteall/imm_ptl/core/portal/custom_portal_gen/form/DiligentMatcher.java`
- **.findArea()** (7 connections) — `src/main/java/qouteall/imm_ptl/core/portal/nether_portal/BlockPortalShape.java`
- **.getShapeWithMovedAnchor()** (7 connections) — `src/main/java/qouteall/imm_ptl/core/portal/nether_portal/BlockPortalShape.java`
- **.getShapeWithMovedTotalAreaBox()** (7 connections) — `src/main/java/qouteall/imm_ptl/core/portal/nether_portal/BlockPortalShape.java`
- **Axis** (7 connections)
- **.decomposeShape()** (6 connections) — `src/main/java/qouteall/imm_ptl/core/portal/custom_portal_gen/form/DiligentMatcher.java`
- **.getShapeShrinkFactor()** (6 connections) — `src/main/java/qouteall/imm_ptl/core/portal/custom_portal_gen/form/DiligentMatcher.java`
- **TransformedShape** (6 connections) — `src/main/java/qouteall/imm_ptl/core/portal/custom_portal_gen/form/DiligentMatcher.java`
- **.findArea()** (6 connections) — `src/main/java/qouteall/imm_ptl/core/portal/nether_portal/BlockPortalShape.java`
- **.findShapeWithoutRegardingStartingPos()** (6 connections) — `src/main/java/qouteall/imm_ptl/core/portal/nether_portal/BlockPortalShape.java`
- **.matchShape()** (6 connections) — `src/main/java/qouteall/imm_ptl/core/portal/nether_portal/BlockPortalShape.java`
- *... and 31 more nodes in this community*

## Relationships

- [Целочисленные коробки и поиск рамок Незер-портала (IntBox)](Целочисленные_коробки_и_поиск_рамок_Незер-портала_IntBox.md) (32 shared connections)
- [Базовые утилиты и ядро Immersive Portals (Helper, McHelper)](Базовые_утилиты_и_ядро_Immersive_Portals_Helper,_McHelper.md) (29 shared connections)
- [Порталы мирового зацикливания (WorldWrappingPortal)](Порталы_мирового_зацикливания_WorldWrappingPortal.md) (18 shared connections)
- [Формы зажигания порталов и блок-помощник (NetherPortalLikeForm)](Формы_зажигания_порталов_и_блок-помощник_NetherPortalLikeForm.md) (16 shared connections)
- [Ортогональные повороты сетки блоков (AARotation, IntMatrix3)](Ортогональные_повороты_сетки_блоков_AARotation,_IntMatrix3.md) (8 shared connections)
- [Предикаты блоков для форм генерации порталов](Предикаты_блоков_для_форм_генерации_порталов.md) (8 shared connections)
- [Интеграция смены гравитации (GravityChangerInterface)](Интеграция_смены_гравитации_GravityChangerInterface.md) (8 shared connections)
- [Быстрое хранение блочной формы портала (FastBlockPortalShape)](Быстрое_хранение_блочной_формы_портала_FastBlockPortalShape.md) (8 shared connections)
- [Вспомогательные структуры и диагностика IPSable](Вспомогательные_структуры_и_диагностика_IPSable.md) (7 shared connections)
- [Формы и триггеры генерации кастомных порталов (PortalGenForm)](Формы_и_триггеры_генерации_кастомных_порталов_PortalGenForm.md) (6 shared connections)
- [Чтение и декодирование NBT-данных порталов](Чтение_и_декодирование_NBT-данных_порталов.md) (5 shared connections)
- [Реестр и рендер контрапций Create на кораблях (IplContraptions)](Реестр_и_рендер_контрапций_Create_на_кораблях_IplContraptions.md) (4 shared connections)

## Source Files

- `src/main/java/qouteall/imm_ptl/core/portal/custom_portal_gen/form/DiligentMatcher.java`
- `src/main/java/qouteall/imm_ptl/core/portal/custom_portal_gen/form/FlippingFloorSquareNewForm.java`
- `src/main/java/qouteall/imm_ptl/core/portal/custom_portal_gen/form/NetherPortalLikeForm.java`
- `src/main/java/qouteall/imm_ptl/core/portal/custom_portal_gen/form/ScalingSquareForm.java`
- `src/main/java/qouteall/imm_ptl/core/portal/nether_portal/BlockPortalShape.java`
- `src/main/java/qouteall/imm_ptl/peripheral/portal_generation/IntrinsicNetherPortalForm.java`
- `src/main/java/qouteall/q_misc_util/Helper.java`

## Audit Trail

- EXTRACTED: 281 (95%)
- INFERRED: 16 (5%)
- AMBIGUOUS: 0 (0%)

---

*Part of the graphify knowledge wiki. See [index](index.md) to navigate.*