# Удалённые вызовы RPC и события жизненного цикла порталов

> 45 nodes · cohesion 0.07

## Key Concepts

- **ImplRemoteProcedureCall.java** (63 connections) — `src/main/java/qouteall/q_misc_util/ImplRemoteProcedureCall.java`
- **CustomPortalGeneration.java** (35 connections) — `src/main/java/qouteall/imm_ptl/core/portal/custom_portal_gen/CustomPortalGeneration.java`
- **resourcekey** (34 connections)
- **MiscNetworking.java** (31 connections) — `src/main/java/qouteall/q_misc_util/MiscNetworking.java`
- **IPOuterClientMisc.java** (30 connections) — `src/main/java/qouteall/imm_ptl/peripheral/IPOuterClientMisc.java`
- **Mesh2D.java** (27 connections) — `src/main/java/qouteall/q_misc_util/my_util/Mesh2D.java`
- **function** (26 connections)
- **com.mojang.serialization.Codec** (23 connections)
- **registries** (23 connections)
- **SimpleBlockPredicate.java** (23 connections) — `src/main/java/qouteall/imm_ptl/core/portal/custom_portal_gen/SimpleBlockPredicate.java`
- **ImmPtlNetworkingClient.java** (22 connections) — `src/main/java/qouteall/imm_ptl/core/network/ImmPtlNetworkingClient.java`
- **PortalGenForm.java** (19 connections) — `src/main/java/qouteall/imm_ptl/core/portal/custom_portal_gen/form/PortalGenForm.java`
- **PortalGenTrigger.java** (15 connections) — `src/main/java/qouteall/imm_ptl/core/portal/custom_portal_gen/PortalGenTrigger.java`
- **PortalEvent** (10 connections) — `src/main/java/de/nick1st/imm_ptl/events/PortalEvent.java`
- **IplSessionTimeline.java** (7 connections) — `src/main/java/ipl/sable/client/IplSessionTimeline.java`
- **net.minecraft.core.Registry** (6 connections)
- **ClientPortalSpawnEvent** (6 connections) — `src/main/java/de/nick1st/imm_ptl/events/ClientPortalSpawnEvent.java`
- **ioexception** (5 connections)
- **ClientPortalSpawnEvent.java** (5 connections) — `src/main/java/de/nick1st/imm_ptl/events/ClientPortalSpawnEvent.java`
- **PortalDisposeEvent** (5 connections) — `src/main/java/de/nick1st/imm_ptl/events/PortalDisposeEvent.java`
- **com.google.common.collect.ImmutableMap** (4 connections)
- **lifecycle** (4 connections)
- **net.minecraft.core.MappedRegistry** (4 connections)
- **packet** (4 connections)
- **PortalDisposeEvent.java** (4 connections) — `src/main/java/de/nick1st/imm_ptl/events/PortalDisposeEvent.java`
- *... and 20 more nodes in this community*

## Relationships

- [Базовые утилиты и ядро Immersive Portals (Helper, McHelper)](Базовые_утилиты_и_ядро_Immersive_Portals_Helper,_McHelper.md) (85 shared connections)
- [Вспомогательные структуры и диагностика IPSable](Вспомогательные_структуры_и_диагностика_IPSable.md) (60 shared connections)
- [Клиентский рендер порталов и телепортация IP](Клиентский_рендер_порталов_и_телепортация_IP.md) (26 shared connections)
- [Клиентские хуки Minecraft, сети и частиц](Клиентские_хуки_Minecraft,_сети_и_частиц.md) (22 shared connections)
- [Предметы-инструменты IP и периферия (PortalWandItem)](Предметы-инструменты_IP_и_периферия_PortalWandItem.md) (14 shared connections)
- [Сетевой транспорт RPC-пакетов Immersive Portals](Сетевой_транспорт_RPC-пакетов_Immersive_Portals.md) (13 shared connections)
- [Формы и триггеры генерации кастомных порталов (PortalGenForm)](Формы_и_триггеры_генерации_кастомных_порталов_PortalGenForm.md) (11 shared connections)
- [Сущность портала, зеркала и флип корабля (Portal, IplShipFlip)](Сущность_портала,_зеркала_и_флип_корабля_Portal,_IplShipFlip.md) (11 shared connections)
- [Серверная телепортация игроков и сущностей](Серверная_телепортация_игроков_и_сущностей.md) (10 shared connections)
- [Загрузчик клиентских миров и звук через порталы (ClientWorldLoader)](Загрузчик_клиентских_миров_и_звук_через_порталы_ClientWorldLoader.md) (10 shared connections)
- [Менеджер датапаков кастомной генерации порталов](Менеджер_датапаков_кастомной_генерации_порталов.md) (6 shared connections)
- [Предикаты блоков для форм генерации порталов](Предикаты_блоков_для_форм_генерации_порталов.md) (5 shared connections)

## Source Files

- `src/main/java/de/nick1st/imm_ptl/events/ClientPortalSpawnEvent.java`
- `src/main/java/de/nick1st/imm_ptl/events/PortalDisposeEvent.java`
- `src/main/java/de/nick1st/imm_ptl/events/PortalEvent.java`
- `src/main/java/ipl/sable/client/IplSessionTimeline.java`
- `src/main/java/qouteall/imm_ptl/core/network/ImmPtlNetworkingClient.java`
- `src/main/java/qouteall/imm_ptl/core/portal/custom_portal_gen/CustomPortalGeneration.java`
- `src/main/java/qouteall/imm_ptl/core/portal/custom_portal_gen/PortalGenTrigger.java`
- `src/main/java/qouteall/imm_ptl/core/portal/custom_portal_gen/SimpleBlockPredicate.java`
- `src/main/java/qouteall/imm_ptl/core/portal/custom_portal_gen/form/PortalGenForm.java`
- `src/main/java/qouteall/imm_ptl/peripheral/IPOuterClientMisc.java`
- `src/main/java/qouteall/q_misc_util/ImplRemoteProcedureCall.java`
- `src/main/java/qouteall/q_misc_util/MiscNetworking.java`
- `src/main/java/qouteall/q_misc_util/my_util/Mesh2D.java`

## Audit Trail

- EXTRACTED: 403 (100%)
- INFERRED: 1 (0%)
- AMBIGUOUS: 0 (0%)

---

*Part of the graphify knowledge wiki. See [index](index.md) to navigate.*