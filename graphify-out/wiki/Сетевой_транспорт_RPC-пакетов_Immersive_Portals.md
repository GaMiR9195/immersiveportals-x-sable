# Сетевой транспорт RPC-пакетов Immersive Portals

> 37 nodes · cohesion 0.12

## Key Concepts

- **net.minecraft.network.protocol.common.custom.CustomPacketPayload** (34 connections)
- **ImplRemoteProcedureCall** (20 connections) — `src/main/java/qouteall/q_misc_util/ImplRemoteProcedureCall.java`
- **net.minecraft.network.RegistryFriendlyByteBuf** (17 connections)
- **net.minecraft.network.codec.StreamCodec** (14 connections)
- **PortalSyncPacket** (13 connections) — `src/main/java/qouteall/imm_ptl/core/network/ImmPtlNetworking.java`
- **GlobalPortalSyncPacket** (11 connections) — `src/main/java/qouteall/imm_ptl/core/network/ImmPtlNetworking.java`
- **TeleportPacket** (11 connections) — `src/main/java/qouteall/imm_ptl/core/network/ImmPtlNetworking.java`
- **C2SRPCPayload** (11 connections) — `src/main/java/qouteall/q_misc_util/ImplRemoteProcedureCall.java`
- **S2CRPCPayload** (11 connections) — `src/main/java/qouteall/q_misc_util/ImplRemoteProcedureCall.java`
- **java.lang.reflect.Type** (10 connections)
- **java.lang.reflect.Method** (8 connections)
- **.handleSyncPacket()** (8 connections) — `src/main/java/qouteall/imm_ptl/core/network/ImmPtlNetworkingClient.java`
- **.type()** (5 connections) — `src/main/java/qouteall/imm_ptl/core/network/ImmPtlNetworking.java`
- **.type()** (5 connections) — `src/main/java/qouteall/imm_ptl/core/network/ImmPtlNetworking.java`
- **.type()** (5 connections) — `src/main/java/qouteall/imm_ptl/core/network/ImmPtlNetworking.java`
- **.type()** (5 connections) — `src/main/java/qouteall/q_misc_util/ImplRemoteProcedureCall.java`
- **.deserializeArgument()** (5 connections) — `src/main/java/qouteall/q_misc_util/ImplRemoteProcedureCall.java`
- **.getMethodByPath()** (5 connections) — `src/main/java/qouteall/q_misc_util/ImplRemoteProcedureCall.java`
- **.type()** (5 connections) — `src/main/java/qouteall/q_misc_util/ImplRemoteProcedureCall.java`
- **.serializeArgument()** (5 connections) — `src/main/java/qouteall/q_misc_util/ImplRemoteProcedureCall.java`
- **.read()** (4 connections) — `src/main/java/qouteall/q_misc_util/ImplRemoteProcedureCall.java`
- **.deserializeByCodec()** (4 connections) — `src/main/java/qouteall/q_misc_util/ImplRemoteProcedureCall.java`
- **.read()** (4 connections) — `src/main/java/qouteall/q_misc_util/ImplRemoteProcedureCall.java`
- **.serializeByCodec()** (4 connections) — `src/main/java/qouteall/q_misc_util/ImplRemoteProcedureCall.java`
- **.read()** (3 connections) — `src/main/java/qouteall/imm_ptl/core/network/ImmPtlNetworking.java`
- *... and 12 more nodes in this community*

## Relationships

- [Рукопожатие конфигурации при входе на сервер](Рукопожатие_конфигурации_при_входе_на_сервер.md) (14 shared connections)
- [Удалённые вызовы RPC и события жизненного цикла порталов](Удалённые_вызовы_RPC_и_события_жизненного_цикла_порталов.md) (13 shared connections)
- [Базовые утилиты и ядро Immersive Portals (Helper, McHelper)](Базовые_утилиты_и_ядро_Immersive_Portals_Helper,_McHelper.md) (11 shared connections)
- [Синхронизация реестра измерений по сети (DimIdSyncPacket)](Синхронизация_реестра_измерений_по_сети_DimIdSyncPacket.md) (9 shared connections)
- [Перенаправление сетевых пакетов по измерениям (PacketRedirection)](Перенаправление_сетевых_пакетов_по_измерениям_PacketRedirection.md) (8 shared connections)
- [Клиентские хуки Minecraft, сети и частиц](Клиентские_хуки_Minecraft,_сети_и_частиц.md) (8 shared connections)
- [Управление измерениями и глобальные порталы IP](Управление_измерениями_и_глобальные_порталы_IP.md) (5 shared connections)
- [Серверная телепортация игроков и сущностей](Серверная_телепортация_игроков_и_сущностей.md) (4 shared connections)
- [Загрузчик клиентских миров и звук через порталы (ClientWorldLoader)](Загрузчик_клиентских_миров_и_звук_через_порталы_ClientWorldLoader.md) (4 shared connections)
- [Состояние портала и динамическая телепортация](Состояние_портала_и_динамическая_телепортация.md) (3 shared connections)
- [Предметы-инструменты IP и периферия (PortalWandItem)](Предметы-инструменты_IP_и_периферия_PortalWandItem.md) (2 shared connections)
- [Модуль MixinClientboundCustomPayloadPacket.java](Модуль_MixinClientboundCustomPayloadPacket.java.md) (2 shared connections)

## Source Files

- `src/main/java/qouteall/imm_ptl/core/network/ImmPtlNetworking.java`
- `src/main/java/qouteall/imm_ptl/core/network/ImmPtlNetworkingClient.java`
- `src/main/java/qouteall/q_misc_util/ImplRemoteProcedureCall.java`

## Audit Trail

- EXTRACTED: 172 (98%)
- INFERRED: 4 (2%)
- AMBIGUOUS: 0 (0%)

---

*Part of the graphify knowledge wiki. See [index](index.md) to navigate.*