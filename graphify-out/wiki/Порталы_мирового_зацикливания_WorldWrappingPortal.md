# Порталы мирового зацикливания (WorldWrappingPortal)

> 86 nodes · cohesion 0.05

## Key Concepts

- **net.minecraft.server.level.ServerLevel** (264 connections)
- **.log()** (36 connections) — `src/main/java/qouteall/q_misc_util/Helper.java`
- **.get()** (22 connections) — `src/main/java/qouteall/imm_ptl/core/portal/global_portals/GlobalPortalStorage.java`
- **WorldWrappingPortal** (19 connections) — `src/main/java/qouteall/imm_ptl/core/portal/global_portals/WorldWrappingPortal.java`
- **.perform()** (17 connections) — `src/main/java/qouteall/imm_ptl/core/portal/custom_portal_gen/form/OneWayForm.java`
- **.perform()** (15 connections) — `src/main/java/qouteall/imm_ptl/core/portal/custom_portal_gen/form/ConvertConventionalPortalForm.java`
- **.perform()** (14 connections) — `src/main/java/qouteall/imm_ptl/core/portal/custom_portal_gen/form/FlippingFloorSquareForm.java`
- **.invokeAddWrappingZone()** (14 connections) — `src/main/java/qouteall/imm_ptl/core/portal/global_portals/WorldWrappingPortal.java`
- **MixinServerPlayer.java** (13 connections) — `src/main/java/qouteall/imm_ptl/core/mixin/common/entity_sync/MixinServerPlayer.java`
- **MixinServerPlayer** (12 connections) — `src/main/java/qouteall/imm_ptl/core/mixin/common/entity_sync/MixinServerPlayer.java`
- **WrappingZone** (12 connections) — `src/main/java/qouteall/imm_ptl/core/portal/global_portals/WorldWrappingPortal.java`
- **IntrinsicPortalGeneration** (12 connections) — `src/main/java/qouteall/imm_ptl/peripheral/portal_generation/IntrinsicPortalGeneration.java`
- **.getWrappingZones()** (11 connections) — `src/main/java/qouteall/imm_ptl/core/portal/global_portals/WorldWrappingPortal.java`
- **.perform()** (10 connections) — `src/main/java/qouteall/imm_ptl/core/portal/custom_portal_gen/CustomPortalGeneration.java`
- **.startFillingBorder()** (10 connections) — `src/main/java/qouteall/imm_ptl/core/portal/global_portals/BorderBarrierFiller.java`
- **.createSyncPacket()** (10 connections) — `src/main/java/qouteall/imm_ptl/core/portal/global_portals/GlobalPortalStorage.java`
- **.onUseFlintAndSteel()** (10 connections) — `src/main/java/qouteall/imm_ptl/peripheral/mixin/common/nether_portal/MixinFlintAndSteelItem_CVB.java`
- **.getMaxYExclusive()** (9 connections) — `src/main/java/qouteall/imm_ptl/core/McHelper.java`
- **.tryToMatch()** (9 connections) — `src/main/java/qouteall/imm_ptl/core/portal/custom_portal_gen/form/ConvertConventionalPortalForm.java`
- **.doInvoke()** (9 connections) — `src/main/java/qouteall/imm_ptl/core/portal/global_portals/BorderBarrierFiller.java`
- **.findFrameShape()** (9 connections) — `src/main/java/qouteall/imm_ptl/core/portal/nether_portal/NetherPortalGeneration.java`
- **.serverToClient()** (8 connections) — `src/main/java/qouteall/imm_ptl/core/commands/ClientDebugCommand.java`
- **.mapPosition()** (8 connections) — `src/main/java/qouteall/imm_ptl/core/portal/custom_portal_gen/CustomPortalGeneration.java`
- **BorderBarrierFiller** (8 connections) — `src/main/java/qouteall/imm_ptl/core/portal/global_portals/BorderBarrierFiller.java`
- **.invokeRemoveWrappingZone()** (8 connections) — `src/main/java/qouteall/imm_ptl/core/portal/global_portals/WorldWrappingPortal.java`
- *... and 61 more nodes in this community*

## Relationships

- [Базовые утилиты и ядро Immersive Portals (Helper, McHelper)](Базовые_утилиты_и_ядро_Immersive_Portals_Helper,_McHelper.md) (66 shared connections)
- [Целочисленные коробки и поиск рамок Незер-портала (IntBox)](Целочисленные_коробки_и_поиск_рамок_Незер-портала_IntBox.md) (36 shared connections)
- [Серверная телепортация игроков и сущностей](Серверная_телепортация_игроков_и_сущностей.md) (28 shared connections)
- [Управление измерениями и глобальные порталы IP](Управление_измерениями_и_глобальные_порталы_IP.md) (25 shared connections)
- [Серверный трекинг чанков через порталы и жезл порталов](Серверный_трекинг_чанков_через_порталы_и_жезл_порталов.md) (24 shared connections)
- [Команды управления порталами и кораблями (/portal, /ipxsable)](Команды_управления_порталами_и_кораблями_-portal,_-ipxsable.md) (24 shared connections)
- [Стек измерений и загрузчики чанков (Dimension Stack)](Стек_измерений_и_загрузчики_чанков_Dimension_Stack.md) (20 shared connections)
- [Сопоставление блочных рамок кастомных порталов (BlockPortalShape)](Сопоставление_блочных_рамок_кастомных_порталов_BlockPortalShape.md) (18 shared connections)
- [Формы зажигания порталов и блок-помощник (NetherPortalLikeForm)](Формы_зажигания_порталов_и_блок-помощник_NetherPortalLikeForm.md) (17 shared connections)
- [Мост Sable и правка блоков на проекции (SableBridge, BlockManipulation)](Мост_Sable_и_правка_блоков_на_проекции_SableBridge,_BlockManipulation.md) (16 shared connections)
- [Вспомогательные структуры и диагностика IPSable](Вспомогательные_структуры_и_диагностика_IPSable.md) (15 shared connections)
- [Перенаправление сетевых пакетов по измерениям (PacketRedirection)](Перенаправление_сетевых_пакетов_по_измерениям_PacketRedirection.md) (13 shared connections)

## Source Files

- `src/main/java/qouteall/imm_ptl/core/McHelper.java`
- `src/main/java/qouteall/imm_ptl/core/api/PortalAPI.java`
- `src/main/java/qouteall/imm_ptl/core/commands/ClientDebugCommand.java`
- `src/main/java/qouteall/imm_ptl/core/ducks/IEServerPlayerEntity.java`
- `src/main/java/qouteall/imm_ptl/core/mixin/common/entity_sync/MixinServerPlayer.java`
- `src/main/java/qouteall/imm_ptl/core/mixin/common/other_sync/MixinPlayerList.java`
- `src/main/java/qouteall/imm_ptl/core/portal/Portal.java`
- `src/main/java/qouteall/imm_ptl/core/portal/custom_portal_gen/CustomPortalGeneration.java`
- `src/main/java/qouteall/imm_ptl/core/portal/custom_portal_gen/form/ConvertConventionalPortalForm.java`
- `src/main/java/qouteall/imm_ptl/core/portal/custom_portal_gen/form/FlippingFloorSquareForm.java`
- `src/main/java/qouteall/imm_ptl/core/portal/custom_portal_gen/form/FlippingFloorSquareNewForm.java`
- `src/main/java/qouteall/imm_ptl/core/portal/custom_portal_gen/form/OneWayForm.java`
- `src/main/java/qouteall/imm_ptl/core/portal/custom_portal_gen/form/PortalGenForm.java`
- `src/main/java/qouteall/imm_ptl/core/portal/global_portals/BorderBarrierFiller.java`
- `src/main/java/qouteall/imm_ptl/core/portal/global_portals/GlobalPortalStorage.java`
- `src/main/java/qouteall/imm_ptl/core/portal/global_portals/VerticalConnectingPortal.java`
- `src/main/java/qouteall/imm_ptl/core/portal/global_portals/WorldWrappingPortal.java`
- `src/main/java/qouteall/imm_ptl/core/portal/nether_portal/BlockPortalShape.java`
- `src/main/java/qouteall/imm_ptl/core/portal/nether_portal/NetherPortalGeneration.java`
- `src/main/java/qouteall/imm_ptl/core/render/context_management/DimensionRenderHelper.java`

## Audit Trail

- EXTRACTED: 646 (93%)
- INFERRED: 51 (7%)
- AMBIGUOUS: 0 (0%)

---

*Part of the graphify knowledge wiki. See [index](index.md) to navigate.*