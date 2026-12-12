# Мониторинг сборщика мусора и памяти клиента (GcMonitor)

> 24 nodes · cohesion 0.13

## Key Concepts

- **.initClient()** (16 connections) — `src/main/java/qouteall/imm_ptl/core/compat/IPModInfoChecking.java`
- **GcMonitor** (14 connections) — `src/main/java/qouteall/imm_ptl/core/miscellaneous/GcMonitor.java`
- **.getLinkText()** (12 connections) — `src/main/java/qouteall/imm_ptl/core/McHelper.java`
- **.initClient()** (11 connections) — `src/main/java/qouteall/imm_ptl/core/miscellaneous/GcMonitor.java`
- **.initDedicatedServer()** (10 connections) — `src/main/java/qouteall/imm_ptl/core/compat/IPModInfoChecking.java`
- **.getDisableWarningText()** (8 connections) — `src/main/java/qouteall/imm_ptl/core/IPMcHelper.java`
- **.check()** (8 connections) — `src/main/java/qouteall/imm_ptl/core/miscellaneous/GcMonitor.java`
- **.shouldDisplayWarning()** (7 connections) — `src/main/java/qouteall/imm_ptl/core/platform_specific/IPConfig.java`
- **.tryDecrement()** (7 connections) — `src/main/java/qouteall/q_misc_util/my_util/CountDownInt.java`
- **.toMiB()** (6 connections) — `src/main/java/qouteall/imm_ptl/core/commands/PortalDebugCommands.java`
- **.update()** (6 connections) — `src/main/java/qouteall/imm_ptl/core/miscellaneous/GcMonitor.java`
- **.setClientPlayerGravityDirection()** (5 connections) — `src/main/java/qouteall/imm_ptl/core/compat/GravityChangerInterface.java`
- **.getTextWithCommand()** (5 connections) — `src/main/java/qouteall/imm_ptl/core/IPMcHelper.java`
- **.informMemoryNotEnoughClient()** (5 connections) — `src/main/java/qouteall/imm_ptl/core/miscellaneous/GcMonitor.java`
- **.warnGravityChangerNotPresent()** (4 connections) — `src/main/java/qouteall/imm_ptl/core/compat/GravityChangerInterface.java`
- **.getDisableUpdateCheckText()** (4 connections) — `src/main/java/qouteall/imm_ptl/core/IPMcHelper.java`
- **.initCommon()** (3 connections) — `src/main/java/qouteall/imm_ptl/core/miscellaneous/GcMonitor.java`
- **.getIssueLink()** (3 connections) — `src/main/java/qouteall/imm_ptl/core/platform_specific/O_O.java`
- **.shouldUpdateImmPtl()** (3 connections) — `src/main/java/qouteall/imm_ptl/core/platform_specific/O_O.java`
- **.addOneShotTask()** (3 connections) — `src/main/java/qouteall/q_misc_util/my_util/MyTaskList.java`
- **java.lang.management.GarbageCollectorMXBean** (2 connections)
- **.getImmPtlVersionStr()** (2 connections) — `src/main/java/qouteall/imm_ptl/core/platform_specific/O_O.java`
- **.getModDownloadLink()** (2 connections) — `src/main/java/qouteall/imm_ptl/core/platform_specific/O_O.java`
- **.isZero()** (2 connections) — `src/main/java/qouteall/q_misc_util/my_util/CountDownInt.java`

## Relationships

- [Базовые утилиты и ядро Immersive Portals (Helper, McHelper)](Базовые_утилиты_и_ядро_Immersive_Portals_Helper,_McHelper.md) (11 shared connections)
- [Планировщик отложенных задач (MyTaskList)](Планировщик_отложенных_задач_MyTaskList.md) (8 shared connections)
- [Клиентские отладочные команды и стартовые уведомления](Клиентские_отладочные_команды_и_стартовые_уведомления.md) (7 shared connections)
- [Логирование с лимитом частоты и проверка окружения](Логирование_с_лимитом_частоты_и_проверка_окружения.md) (7 shared connections)
- [Предметы-инструменты IP и периферия (PortalWandItem)](Предметы-инструменты_IP_и_периферия_PortalWandItem.md) (7 shared connections)
- [Стек измерений и загрузчики чанков (Dimension Stack)](Стек_измерений_и_загрузчики_чанков_Dimension_Stack.md) (5 shared connections)
- [Точка входа мода для NeoForge (IPModEntry)](Точка_входа_мода_для_NeoForge_IPModEntry.md) (4 shared connections)
- [Загрузчик клиентских миров и звук через порталы (ClientWorldLoader)](Загрузчик_клиентских_миров_и_звук_через_порталы_ClientWorldLoader.md) (4 shared connections)
- [Билеты загрузки чанков и отладочные команды IP (ImmPtlChunkTickets)](Билеты_загрузки_чанков_и_отладочные_команды_IP_ImmPtlChunkTickets.md) (2 shared connections)
- [Интеграция смены гравитации (GravityChangerInterface)](Интеграция_смены_гравитации_GravityChangerInterface.md) (2 shared connections)
- [Рукопожатие конфигурации при входе на сервер](Рукопожатие_конфигурации_при_входе_на_сервер.md) (2 shared connections)
- [Клиентская карта загруженных чанков IP (ImmPtlClientChunkMap)](Клиентская_карта_загруженных_чанков_IP_ImmPtlClientChunkMap.md) (2 shared connections)

## Source Files

- `src/main/java/qouteall/imm_ptl/core/IPMcHelper.java`
- `src/main/java/qouteall/imm_ptl/core/McHelper.java`
- `src/main/java/qouteall/imm_ptl/core/commands/PortalDebugCommands.java`
- `src/main/java/qouteall/imm_ptl/core/compat/GravityChangerInterface.java`
- `src/main/java/qouteall/imm_ptl/core/compat/IPModInfoChecking.java`
- `src/main/java/qouteall/imm_ptl/core/miscellaneous/GcMonitor.java`
- `src/main/java/qouteall/imm_ptl/core/platform_specific/IPConfig.java`
- `src/main/java/qouteall/imm_ptl/core/platform_specific/O_O.java`
- `src/main/java/qouteall/q_misc_util/my_util/CountDownInt.java`
- `src/main/java/qouteall/q_misc_util/my_util/MyTaskList.java`

## Audit Trail

- EXTRACTED: 97 (87%)
- INFERRED: 15 (13%)
- AMBIGUOUS: 0 (0%)

---

*Part of the graphify knowledge wiki. See [index](index.md) to navigate.*