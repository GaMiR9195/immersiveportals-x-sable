# Синхронизация реестра измерений по сети (DimIdSyncPacket)

> 37 nodes · cohesion 0.08

## Key Concepts

- **imm_ptl/networking/Payloads.java** (14 connections) — `src/main/java/de/nick1st/imm_ptl/networking/Payloads.java`
- **DimIdSyncPacket** (14 connections) — `src/main/java/qouteall/q_misc_util/MiscNetworking.java`
- **q_misc_util/networking/Payloads.java** (10 connections) — `src/main/java/de/nick1st/q_misc_util/networking/Payloads.java`
- **MiscNetworking** (10 connections) — `src/main/java/qouteall/q_misc_util/MiscNetworking.java`
- **MiscUtilModEntry.java** (9 connections) — `src/main/java/qouteall/q_misc_util/MiscUtilModEntry.java`
- **net.neoforged.neoforge.network.handling.IPayloadContext** (8 connections)
- **.register()** (7 connections) — `src/main/java/de/nick1st/q_misc_util/networking/Payloads.java`
- **.register()** (6 connections) — `src/main/java/de/nick1st/imm_ptl/networking/Payloads.java`
- **ClientPayloadHandler.java** (5 connections) — `src/main/java/de/nick1st/q_misc_util/networking/ClientPayloadHandler.java`
- **ClientPayloadHandler** (5 connections) — `src/main/java/de/nick1st/q_misc_util/networking/ClientPayloadHandler.java`
- **.handle()** (5 connections) — `src/main/java/de/nick1st/q_misc_util/networking/ClientPayloadHandler.java`
- **.handle()** (5 connections) — `src/main/java/qouteall/imm_ptl/core/network/ImmPtlNetworkConfig.java`
- **.type()** (5 connections) — `src/main/java/qouteall/q_misc_util/MiscNetworking.java`
- **MiscUtilModEntry** (5 connections) — `src/main/java/qouteall/q_misc_util/MiscUtilModEntry.java`
- **net.neoforged.bus.api.SubscribeEvent** (4 connections)
- **net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent** (4 connections)
- **.handle()** (4 connections) — `src/main/java/qouteall/imm_ptl/core/network/ImmPtlNetworkConfig.java`
- **.handle()** (4 connections) — `src/main/java/qouteall/q_misc_util/ImplRemoteProcedureCall.java`
- **.handle()** (4 connections) — `src/main/java/qouteall/q_misc_util/ImplRemoteProcedureCall.java`
- **.handleOnNetworkingThread()** (4 connections) — `src/main/java/qouteall/q_misc_util/MiscNetworking.java`
- **.MiscUtilModEntry()** (4 connections) — `src/main/java/qouteall/q_misc_util/MiscUtilModEntry.java`
- **net.neoforged.neoforge.network.handling.ServerPayloadContext** (3 connections)
- **Payloads** (3 connections) — `src/main/java/de/nick1st/imm_ptl/networking/Payloads.java`
- **Payloads** (3 connections) — `src/main/java/de/nick1st/q_misc_util/networking/Payloads.java`
- **.clientTellFailure()** (3 connections) — `src/main/java/qouteall/q_misc_util/ImplRemoteProcedureCall.java`
- *... and 12 more nodes in this community*

## Relationships

- [Сетевой транспорт RPC-пакетов Immersive Portals](Сетевой_транспорт_RPC-пакетов_Immersive_Portals.md) (9 shared connections)
- [Предметы-инструменты IP и периферия (PortalWandItem)](Предметы-инструменты_IP_и_периферия_PortalWandItem.md) (6 shared connections)
- [Рукопожатие конфигурации при входе на сервер](Рукопожатие_конфигурации_при_входе_на_сервер.md) (6 shared connections)
- [Удалённые вызовы RPC и события жизненного цикла порталов](Удалённые_вызовы_RPC_и_события_жизненного_цикла_порталов.md) (5 shared connections)
- [Базовые утилиты и ядро Immersive Portals (Helper, McHelper)](Базовые_утилиты_и_ядро_Immersive_Portals_Helper,_McHelper.md) (4 shared connections)
- [Клиентские хуки Minecraft, сети и частиц](Клиентские_хуки_Minecraft,_сети_и_частиц.md) (4 shared connections)
- [Перенаправление сетевых пакетов по измерениям (PacketRedirection)](Перенаправление_сетевых_пакетов_по_измерениям_PacketRedirection.md) (3 shared connections)
- [Точка входа мода для NeoForge (IPModEntry)](Точка_входа_мода_для_NeoForge_IPModEntry.md) (3 shared connections)
- [Клиентский рендер порталов и телепортация IP](Клиентский_рендер_порталов_и_телепортация_IP.md) (3 shared connections)
- [Загрузчик клиентских миров и звук через порталы (ClientWorldLoader)](Загрузчик_клиентских_миров_и_звук_через_порталы_ClientWorldLoader.md) (2 shared connections)
- [Сериализация форм и колебательная анимация порталов](Сериализация_форм_и_колебательная_анимация_порталов.md) (2 shared connections)
- [Клиентские отладочные команды и стартовые уведомления](Клиентские_отладочные_команды_и_стартовые_уведомления.md) (2 shared connections)

## Source Files

- `src/main/java/de/nick1st/imm_ptl/networking/Payloads.java`
- `src/main/java/de/nick1st/q_misc_util/networking/ClientPayloadHandler.java`
- `src/main/java/de/nick1st/q_misc_util/networking/Payloads.java`
- `src/main/java/qouteall/imm_ptl/core/network/ImmPtlNetworkConfig.java`
- `src/main/java/qouteall/q_misc_util/ImplRemoteProcedureCall.java`
- `src/main/java/qouteall/q_misc_util/MiscNetworking.java`
- `src/main/java/qouteall/q_misc_util/MiscUtilModEntry.java`
- `src/main/java/qouteall/q_misc_util/dimension/DimensionIntId.java`

## Audit Trail

- EXTRACTED: 108 (94%)
- INFERRED: 7 (6%)
- AMBIGUOUS: 0 (0%)

---

*Part of the graphify knowledge wiki. See [index](index.md) to navigate.*