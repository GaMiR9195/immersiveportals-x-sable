# Планировщик отложенных задач (MyTaskList)

> 54 nodes · cohesion 0.07

## Key Concepts

- **MyTaskList** (40 connections) — `src/main/java/qouteall/q_misc_util/my_util/MyTaskList.java`
- **Override** (18 connections)
- **MyTask** (17 connections) — `src/main/java/qouteall/q_misc_util/my_util/MyTaskList.java`
- **MyTask** (11 connections) — `src/main/java/qouteall/q_misc_util/my_util/MyTaskList.java`
- **.oneShotTask()** (11 connections) — `src/main/java/qouteall/q_misc_util/my_util/MyTaskList.java`
- **.withDelayCondition()** (11 connections) — `src/main/java/qouteall/q_misc_util/my_util/MyTaskList.java`
- **.showQuiltWarning()** (9 connections) — `src/main/java/qouteall/imm_ptl/core/IPModMainClient.java`
- **.showNvidiaVideoCardWarning()** (8 connections) — `src/main/java/qouteall/imm_ptl/core/IPModMainClient.java`
- **.withDelay()** (7 connections) — `src/main/java/qouteall/q_misc_util/my_util/MyTaskList.java`
- **.withRetryNumberLimit()** (6 connections) — `src/main/java/qouteall/q_misc_util/my_util/MyTaskList.java`
- **java.util.function.BooleanSupplier** (5 connections)
- **IPModMainClient** (5 connections) — `src/main/java/qouteall/imm_ptl/core/IPModMainClient.java`
- **.init()** (5 connections) — `src/main/java/qouteall/imm_ptl/core/mc_utils/ServerTaskList.java`
- **.chainTask()** (5 connections) — `src/main/java/qouteall/q_misc_util/my_util/MyTaskList.java`
- **.chainTasks()** (5 connections) — `src/main/java/qouteall/q_misc_util/my_util/MyTaskList.java`
- **.withCancelCondition()** (5 connections) — `src/main/java/qouteall/q_misc_util/my_util/MyTaskList.java`
- **.repeat()** (4 connections) — `src/main/java/qouteall/q_misc_util/my_util/MyTaskList.java`
- **.withInterval()** (4 connections) — `src/main/java/qouteall/q_misc_util/my_util/MyTaskList.java`
- **.withMacroLifecycle()** (4 connections) — `src/main/java/qouteall/q_misc_util/my_util/MyTaskList.java`
- **.withMicroLifecycle()** (4 connections) — `src/main/java/qouteall/q_misc_util/my_util/MyTaskList.java`
- **.withTimeDelayedFromNow()** (4 connections) — `src/main/java/qouteall/q_misc_util/my_util/MyTaskList.java`
- **.isNvidiaVideocard()** (3 connections) — `src/main/java/qouteall/imm_ptl/core/IPMcHelper.java`
- **MyTask** (3 connections) — `src/main/java/qouteall/q_misc_util/my_util/MyTaskList.java`
- **.processTasks()** (3 connections) — `src/main/java/qouteall/q_misc_util/my_util/MyTaskList.java`
- **MyTask** (3 connections) — `src/main/java/qouteall/q_misc_util/my_util/MyTaskList.java`
- *... and 29 more nodes in this community*

## Relationships

- [Базовые утилиты и ядро Immersive Portals (Helper, McHelper)](Базовые_утилиты_и_ядро_Immersive_Portals_Helper,_McHelper.md) (20 shared connections)
- [Стек измерений и загрузчики чанков (Dimension Stack)](Стек_измерений_и_загрузчики_чанков_Dimension_Stack.md) (10 shared connections)
- [Мониторинг сборщика мусора и памяти клиента (GcMonitor)](Мониторинг_сборщика_мусора_и_памяти_клиента_GcMonitor.md) (8 shared connections)
- [Клиентские отладочные команды и стартовые уведомления](Клиентские_отладочные_команды_и_стартовые_уведомления.md) (4 shared connections)
- [Целочисленные коробки и поиск рамок Незер-портала (IntBox)](Целочисленные_коробки_и_поиск_рамок_Незер-портала_IntBox.md) (4 shared connections)
- [Кэш OpenGL-ресурсов для вложенных проходов порталов](Кэш_OpenGL-ресурсов_для_вложенных_проходов_порталов.md) (3 shared connections)
- [Клиентский рендер порталов и телепортация IP](Клиентский_рендер_порталов_и_телепортация_IP.md) (2 shared connections)
- [Доступ к хранилищу миров MinecraftServer](Доступ_к_хранилищу_миров_MinecraftServer.md) (2 shared connections)
- [Триангуляция 2D-сеток формы портала (Mesh2D)](Триангуляция_2D-сеток_формы_портала_Mesh2D.md) (2 shared connections)
- [Основной рендерер порталов под шейдеры Iris (IrisPortalRenderer)](Основной_рендерер_порталов_под_шейдеры_Iris_IrisPortalRenderer.md) (1 shared connections)
- [Предметы-инструменты IP и периферия (PortalWandItem)](Предметы-инструменты_IP_и_периферия_PortalWandItem.md) (1 shared connections)
- [Переключение миров при рендере и буферы (MixinLevelRenderer)](Переключение_миров_при_рендере_и_буферы_MixinLevelRenderer.md) (1 shared connections)

## Source Files

- `src/main/java/qouteall/imm_ptl/core/IPMcHelper.java`
- `src/main/java/qouteall/imm_ptl/core/IPModMainClient.java`
- `src/main/java/qouteall/imm_ptl/core/mc_utils/ServerTaskList.java`
- `src/main/java/qouteall/imm_ptl/core/platform_specific/O_O.java`
- `src/main/java/qouteall/q_misc_util/my_util/MyTaskList.java`

## Audit Trail

- EXTRACTED: 160 (98%)
- INFERRED: 4 (2%)
- AMBIGUOUS: 0 (0%)

---

*Part of the graphify knowledge wiki. See [index](index.md) to navigate.*