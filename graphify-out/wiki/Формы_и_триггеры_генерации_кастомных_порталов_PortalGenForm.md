# Формы и триггеры генерации кастомных порталов (PortalGenForm)

> 47 nodes · cohesion 0.08

## Key Concepts

- **com.mojang.serialization.MapCodec** (55 connections)
- **PortalGenForm** (39 connections) — `src/main/java/qouteall/imm_ptl/core/portal/custom_portal_gen/form/PortalGenForm.java`
- **FlippingFloorSquareForm** (13 connections) — `src/main/java/qouteall/imm_ptl/core/portal/custom_portal_gen/form/FlippingFloorSquareForm.java`
- **PortalGenTrigger** (13 connections) — `src/main/java/qouteall/imm_ptl/core/portal/custom_portal_gen/PortalGenTrigger.java`
- **ClassicalForm** (11 connections) — `src/main/java/qouteall/imm_ptl/core/portal/custom_portal_gen/form/ClassicalForm.java`
- **DiligentForm** (11 connections) — `src/main/java/qouteall/imm_ptl/core/portal/custom_portal_gen/form/DiligentForm.java`
- **OneWayForm** (8 connections) — `src/main/java/qouteall/imm_ptl/core/portal/custom_portal_gen/form/OneWayForm.java`
- **Override** (6 connections)
- **Override** (6 connections)
- **.generateNewFrame()** (5 connections) — `src/main/java/qouteall/imm_ptl/core/portal/custom_portal_gen/form/ClassicalForm.java`
- **UseItemTrigger** (5 connections) — `src/main/java/qouteall/imm_ptl/core/portal/custom_portal_gen/PortalGenTrigger.java`
- **.getCodec()** (4 connections) — `src/main/java/qouteall/imm_ptl/core/portal/custom_portal_gen/form/ClassicalForm.java`
- **.getReverse()** (4 connections) — `src/main/java/qouteall/imm_ptl/core/portal/custom_portal_gen/form/ClassicalForm.java`
- **.getCodec()** (4 connections) — `src/main/java/qouteall/imm_ptl/core/portal/custom_portal_gen/form/ConvertConventionalPortalForm.java`
- **.generateNewFrame()** (4 connections) — `src/main/java/qouteall/imm_ptl/core/portal/custom_portal_gen/form/DiligentForm.java`
- **.getCodec()** (4 connections) — `src/main/java/qouteall/imm_ptl/core/portal/custom_portal_gen/form/DiligentForm.java`
- **.getReverse()** (4 connections) — `src/main/java/qouteall/imm_ptl/core/portal/custom_portal_gen/form/DiligentForm.java`
- **.getCodec()** (4 connections) — `src/main/java/qouteall/imm_ptl/core/portal/custom_portal_gen/form/FlippingFloorSquareForm.java`
- **.getCodec()** (4 connections) — `src/main/java/qouteall/imm_ptl/core/portal/custom_portal_gen/form/OneWayForm.java`
- **.getCodec()** (4 connections) — `src/main/java/qouteall/imm_ptl/core/portal/custom_portal_gen/PortalGenTrigger.java`
- **ThrowItemTrigger** (4 connections) — `src/main/java/qouteall/imm_ptl/core/portal/custom_portal_gen/PortalGenTrigger.java`
- **.getCodec()** (4 connections) — `src/main/java/qouteall/imm_ptl/core/portal/custom_portal_gen/PortalGenTrigger.java`
- **.getCodec()** (4 connections) — `src/main/java/qouteall/imm_ptl/core/portal/custom_portal_gen/PortalGenTrigger.java`
- **.ClassicalForm()** (3 connections) — `src/main/java/qouteall/imm_ptl/core/portal/custom_portal_gen/form/ClassicalForm.java`
- **.getAreaPredicate()** (3 connections) — `src/main/java/qouteall/imm_ptl/core/portal/custom_portal_gen/form/ClassicalForm.java`
- *... and 22 more nodes in this community*

## Relationships

- [Базовые утилиты и ядро Immersive Portals (Helper, McHelper)](Базовые_утилиты_и_ядро_Immersive_Portals_Helper,_McHelper.md) (33 shared connections)
- [Предикаты блоков для форм генерации порталов](Предикаты_блоков_для_форм_генерации_порталов.md) (16 shared connections)
- [Удалённые вызовы RPC и события жизненного цикла порталов](Удалённые_вызовы_RPC_и_события_жизненного_цикла_порталов.md) (11 shared connections)
- [Порталы мирового зацикливания (WorldWrappingPortal)](Порталы_мирового_зацикливания_WorldWrappingPortal.md) (9 shared connections)
- [Менеджер датапаков кастомной генерации порталов](Менеджер_датапаков_кастомной_генерации_порталов.md) (6 shared connections)
- [Сопоставление блочных рамок кастомных порталов (BlockPortalShape)](Сопоставление_блочных_рамок_кастомных_порталов_BlockPortalShape.md) (6 shared connections)
- [Предметы-инструменты IP и периферия (PortalWandItem)](Предметы-инструменты_IP_и_периферия_PortalWandItem.md) (6 shared connections)
- [Ускоренный поиск обсидиановых рамок Незер-порталов](Ускоренный_поиск_обсидиановых_рамок_Незер-порталов.md) (6 shared connections)
- [Формы зажигания порталов и блок-помощник (NetherPortalLikeForm)](Формы_зажигания_порталов_и_блок-помощник_NetherPortalLikeForm.md) (5 shared connections)
- [Генератор мира ошибок и хаоса (ErrorTerrainGenerator)](Генератор_мира_ошибок_и_хаоса_ErrorTerrainGenerator.md) (4 shared connections)
- [Источник биомов для альтернативных измерений (ChaosBiomeSource)](Источник_биомов_для_альтернативных_измерений_ChaosBiomeSource.md) (2 shared connections)
- [Генератор парящих островов (NormalSkylandGenerator)](Генератор_парящих_островов_NormalSkylandGenerator.md) (2 shared connections)

## Source Files

- `src/main/java/qouteall/imm_ptl/core/portal/custom_portal_gen/PortalGenTrigger.java`
- `src/main/java/qouteall/imm_ptl/core/portal/custom_portal_gen/form/ClassicalForm.java`
- `src/main/java/qouteall/imm_ptl/core/portal/custom_portal_gen/form/ConvertConventionalPortalForm.java`
- `src/main/java/qouteall/imm_ptl/core/portal/custom_portal_gen/form/DiligentForm.java`
- `src/main/java/qouteall/imm_ptl/core/portal/custom_portal_gen/form/FlippingFloorSquareForm.java`
- `src/main/java/qouteall/imm_ptl/core/portal/custom_portal_gen/form/OneWayForm.java`
- `src/main/java/qouteall/imm_ptl/core/portal/custom_portal_gen/form/PortalGenForm.java`

## Audit Trail

- EXTRACTED: 196 (99%)
- INFERRED: 1 (1%)
- AMBIGUOUS: 0 (0%)

---

*Part of the graphify knowledge wiki. See [index](index.md) to navigate.*