# Точка входа мода для NeoForge (IPModEntry)

> 20 nodes · cohesion 0.16

## Key Concepts

- **net.neoforged.bus.api.IEventBus** (25 connections)
- **.onInitializeClient()** (15 connections) — `src/main/java/qouteall/imm_ptl/core/platform_specific/IPModEntryClient.java`
- **.IPModEntry()** (13 connections) — `src/main/java/qouteall/imm_ptl/core/platform_specific/IPModEntry.java`
- **.init()** (7 connections) — `src/main/java/qouteall/imm_ptl/core/network/ImmPtlNetworkConfig.java`
- **.onInitialize()** (7 connections) — `src/main/java/qouteall/imm_ptl/core/platform_specific/IPModEntry.java`
- **IEServerConfigurationPacketListenerImpl.java** (6 connections) — `src/main/java/qouteall/imm_ptl/core/mixin/common/other_sync/IEServerConfigurationPacketListenerImpl.java`
- **IEServerConfigurationPacketListenerImpl** (5 connections) — `src/main/java/qouteall/imm_ptl/core/mixin/common/other_sync/IEServerConfigurationPacketListenerImpl.java`
- **IPModEntry** (5 connections) — `src/main/java/qouteall/imm_ptl/core/platform_specific/IPModEntry.java`
- **.initPortalRenderers()** (5 connections) — `src/main/java/qouteall/imm_ptl/core/platform_specific/IPModEntryClient.java`
- **.init()** (4 connections) — `src/main/java/qouteall/imm_ptl/core/commands/SubCommandArgumentType.java`
- **.init()** (4 connections) — `src/main/java/qouteall/imm_ptl/core/commands/TimingFunctionArgumentType.java`
- **.ip_getGameProfile()** (4 connections) — `src/main/java/qouteall/imm_ptl/core/mixin/common/other_sync/IEServerConfigurationPacketListenerImpl.java`
- **IPModEntryClient** (4 connections) — `src/main/java/qouteall/imm_ptl/core/platform_specific/IPModEntryClient.java`
- **net.minecraft.server.network.ServerConfigurationPacketListenerImpl** (3 connections)
- **.init()** (3 connections) — `src/main/java/qouteall/imm_ptl/core/commands/AxisArgumentType.java`
- **IPModEntryDedicatedServer** (3 connections) — `src/main/java/qouteall/imm_ptl/core/platform_specific/IPModEntryDedicatedServer.java`
- **.onInitializeServer()** (3 connections) — `src/main/java/qouteall/imm_ptl/core/platform_specific/IPModEntryDedicatedServer.java`
- **.init()** (2 connections) — `src/main/java/ipl/sable/render/IplVeilCompat.java`
- **RegisterRenderers** (1 connections)
- **SuppressWarnings** (1 connections)

## Relationships

- [Предметы-инструменты IP и периферия (PortalWandItem)](Предметы-инструменты_IP_и_периферия_PortalWandItem.md) (11 shared connections)
- [Парсеры аргументов команд порталов](Парсеры_аргументов_команд_порталов.md) (6 shared connections)
- [Базовые утилиты и ядро Immersive Portals (Helper, McHelper)](Базовые_утилиты_и_ядро_Immersive_Portals_Helper,_McHelper.md) (5 shared connections)
- [Сериализация форм и колебательная анимация порталов](Сериализация_форм_и_колебательная_анимация_порталов.md) (5 shared connections)
- [Порталы мирового зацикливания (WorldWrappingPortal)](Порталы_мирового_зацикливания_WorldWrappingPortal.md) (4 shared connections)
- [Мониторинг сборщика мусора и памяти клиента (GcMonitor)](Мониторинг_сборщика_мусора_и_памяти_клиента_GcMonitor.md) (4 shared connections)
- [Логирование с лимитом частоты и проверка окружения](Логирование_с_лимитом_частоты_и_проверка_окружения.md) (3 shared connections)
- [Синхронизация реестра измерений по сети (DimIdSyncPacket)](Синхронизация_реестра_измерений_по_сети_DimIdSyncPacket.md) (3 shared connections)
- [Клиентские отладочные команды и стартовые уведомления](Клиентские_отладочные_команды_и_стартовые_уведомления.md) (3 shared connections)
- [Инъекции миксинов рендера, сборки и совместимости](Инъекции_миксинов_рендера,_сборки_и_совместимости.md) (2 shared connections)
- [Аксессоры часов интерполяции, луча посоха и масс](Аксессоры_часов_интерполяции,_луча_посоха_и_масс.md) (2 shared connections)
- [Мост вызовов при активном моде Iris (IrisInterface)](Мост_вызовов_при_активном_моде_Iris_IrisInterface.md) (2 shared connections)

## Source Files

- `src/main/java/ipl/sable/render/IplVeilCompat.java`
- `src/main/java/qouteall/imm_ptl/core/commands/AxisArgumentType.java`
- `src/main/java/qouteall/imm_ptl/core/commands/SubCommandArgumentType.java`
- `src/main/java/qouteall/imm_ptl/core/commands/TimingFunctionArgumentType.java`
- `src/main/java/qouteall/imm_ptl/core/mixin/common/other_sync/IEServerConfigurationPacketListenerImpl.java`
- `src/main/java/qouteall/imm_ptl/core/network/ImmPtlNetworkConfig.java`
- `src/main/java/qouteall/imm_ptl/core/platform_specific/IPModEntry.java`
- `src/main/java/qouteall/imm_ptl/core/platform_specific/IPModEntryClient.java`
- `src/main/java/qouteall/imm_ptl/core/platform_specific/IPModEntryDedicatedServer.java`

## Audit Trail

- EXTRACTED: 77 (86%)
- INFERRED: 13 (14%)
- AMBIGUOUS: 0 (0%)

---

*Part of the graphify knowledge wiki. See [index](index.md) to navigate.*