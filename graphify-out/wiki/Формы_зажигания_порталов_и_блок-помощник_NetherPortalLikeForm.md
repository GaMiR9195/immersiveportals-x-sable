# Формы зажигания порталов и блок-помощник (NetherPortalLikeForm)

> 30 nodes · cohesion 0.13

## Key Concepts

- **PortalGenInfo** (35 connections) — `src/main/java/qouteall/imm_ptl/core/portal/custom_portal_gen/PortalGenInfo.java`
- **.perform()** (20 connections) — `src/main/java/qouteall/imm_ptl/core/portal/custom_portal_gen/form/NetherPortalLikeForm.java`
- **NetherPortalLikeForm** (18 connections) — `src/main/java/qouteall/imm_ptl/core/portal/custom_portal_gen/form/NetherPortalLikeForm.java`
- **.getFrameMatchingFunc()** (12 connections) — `src/main/java/qouteall/imm_ptl/core/portal/custom_portal_gen/form/NetherPortalLikeForm.java`
- **.generateBiWayBiFacedPortal()** (12 connections) — `src/main/java/qouteall/imm_ptl/core/portal/custom_portal_gen/PortalGenInfo.java`
- **PortalHelperForm** (11 connections) — `src/main/java/qouteall/imm_ptl/peripheral/portal_generation/PortalHelperForm.java`
- **.getFrameMatchingFunc()** (10 connections) — `src/main/java/qouteall/imm_ptl/core/portal/custom_portal_gen/form/AbstractDiligentForm.java`
- **.generatePortalEntitiesAndPlaceholder()** (10 connections) — `src/main/java/qouteall/imm_ptl/peripheral/portal_generation/PortalHelperForm.java`
- **.generatePlaceholderBlocks()** (8 connections) — `src/main/java/qouteall/imm_ptl/core/portal/custom_portal_gen/PortalGenInfo.java`
- **Override** (7 connections)
- **.generatePortalEntitiesAndPlaceholder()** (6 connections) — `src/main/java/qouteall/imm_ptl/core/portal/custom_portal_gen/form/NetherPortalLikeForm.java`
- **.createTemplatePortal()** (6 connections) — `src/main/java/qouteall/imm_ptl/core/portal/custom_portal_gen/PortalGenInfo.java`
- **.generatePortalEntitiesAndPlaceholder()** (6 connections) — `src/main/java/qouteall/imm_ptl/peripheral/portal_generation/DiligentNetherPortalForm.java`
- **.generatePortalEntitiesAndPlaceholder()** (6 connections) — `src/main/java/qouteall/imm_ptl/peripheral/portal_generation/IntrinsicNetherPortalForm.java`
- **.getAreaPredicate()** (5 connections) — `src/main/java/qouteall/imm_ptl/core/portal/custom_portal_gen/form/NetherPortalLikeForm.java`
- **.getOtherSideFramePredicate()** (5 connections) — `src/main/java/qouteall/imm_ptl/core/portal/custom_portal_gen/form/NetherPortalLikeForm.java`
- **.generateNewFrame()** (5 connections) — `src/main/java/qouteall/imm_ptl/peripheral/portal_generation/PortalHelperForm.java`
- **.generateNewFrame()** (4 connections) — `src/main/java/qouteall/imm_ptl/core/portal/custom_portal_gen/form/NetherPortalLikeForm.java`
- **.testThisSideShape()** (4 connections) — `src/main/java/qouteall/imm_ptl/core/portal/custom_portal_gen/form/NetherPortalLikeForm.java`
- **.getCodec()** (4 connections) — `src/main/java/qouteall/imm_ptl/peripheral/portal_generation/PortalHelperForm.java`
- **.postPortalSpawnEventForge()** (3 connections) — `src/main/java/qouteall/imm_ptl/core/platform_specific/O_O.java`
- **.getThisSideFramePredicate()** (3 connections) — `src/main/java/qouteall/imm_ptl/core/portal/custom_portal_gen/form/NetherPortalLikeForm.java`
- **.getAreaPredicate()** (3 connections) — `src/main/java/qouteall/imm_ptl/peripheral/portal_generation/PortalHelperForm.java`
- **.getOtherSideFramePredicate()** (3 connections) — `src/main/java/qouteall/imm_ptl/peripheral/portal_generation/PortalHelperForm.java`
- **.getReverse()** (3 connections) — `src/main/java/qouteall/imm_ptl/peripheral/portal_generation/PortalHelperForm.java`
- *... and 5 more nodes in this community*

## Relationships

- [Базовые утилиты и ядро Immersive Portals (Helper, McHelper)](Базовые_утилиты_и_ядро_Immersive_Portals_Helper,_McHelper.md) (24 shared connections)
- [Порталы мирового зацикливания (WorldWrappingPortal)](Порталы_мирового_зацикливания_WorldWrappingPortal.md) (17 shared connections)
- [Сопоставление блочных рамок кастомных порталов (BlockPortalShape)](Сопоставление_блочных_рамок_кастомных_порталов_BlockPortalShape.md) (16 shared connections)
- [Команды управления порталами и кораблями (/portal, /ipxsable)](Команды_управления_порталами_и_кораблями_-portal,_-ipxsable.md) (9 shared connections)
- [Формы и триггеры генерации кастомных порталов (PortalGenForm)](Формы_и_триггеры_генерации_кастомных_порталов_PortalGenForm.md) (5 shared connections)
- [Ускоренный поиск обсидиановых рамок Незер-порталов](Ускоренный_поиск_обсидиановых_рамок_Незер-порталов.md) (5 shared connections)
- [Серверная телепортация игроков и сущностей](Серверная_телепортация_игроков_и_сущностей.md) (5 shared connections)
- [Быстрое хранение блочной формы портала (FastBlockPortalShape)](Быстрое_хранение_блочной_формы_портала_FastBlockPortalShape.md) (4 shared connections)
- [Стек измерений и загрузчики чанков (Dimension Stack)](Стек_измерений_и_загрузчики_чанков_Dimension_Stack.md) (3 shared connections)
- [Сущность портала, зеркала и флип корабля (Portal, IplShipFlip)](Сущность_портала,_зеркала_и_флип_корабля_Portal,_IplShipFlip.md) (3 shared connections)
- [Разрушаемые и Незер-порталы (BreakablePortalEntity)](Разрушаемые_и_Незер-порталы_BreakablePortalEntity.md) (3 shared connections)
- [Быстрый обход блоков при поиске рамок порталов (FastBlockAccess)](Быстрый_обход_блоков_при_поиске_рамок_порталов_FastBlockAccess.md) (2 shared connections)

## Source Files

- `src/main/java/qouteall/imm_ptl/core/platform_specific/O_O.java`
- `src/main/java/qouteall/imm_ptl/core/portal/custom_portal_gen/PortalGenInfo.java`
- `src/main/java/qouteall/imm_ptl/core/portal/custom_portal_gen/form/AbstractDiligentForm.java`
- `src/main/java/qouteall/imm_ptl/core/portal/custom_portal_gen/form/NetherPortalLikeForm.java`
- `src/main/java/qouteall/imm_ptl/peripheral/portal_generation/DiligentNetherPortalForm.java`
- `src/main/java/qouteall/imm_ptl/peripheral/portal_generation/IntrinsicNetherPortalForm.java`
- `src/main/java/qouteall/imm_ptl/peripheral/portal_generation/PortalHelperForm.java`

## Audit Trail

- EXTRACTED: 144 (89%)
- INFERRED: 17 (11%)
- AMBIGUOUS: 0 (0%)

---

*Part of the graphify knowledge wiki. See [index](index.md) to navigate.*