# Контроллер интерфейса настройки Dimension Stack

> 24 nodes · cohesion 0.17

## Key Concepts

- **DimStackGuiController** (30 connections) — `src/main/java/qouteall/imm_ptl/peripheral/dim_stack/DimStackGuiController.java`
- **.DimStackScreen()** (13 connections) — `src/main/java/qouteall/imm_ptl/peripheral/dim_stack/DimStackScreen.java`
- **.updateViewState()** (10 connections) — `src/main/java/qouteall/imm_ptl/peripheral/dim_stack/DimStackGuiController.java`
- **.initializeAsDefault()** (8 connections) — `src/main/java/qouteall/imm_ptl/peripheral/dim_stack/DimStackGuiController.java`
- **.ip_openDimStackScreen()** (6 connections) — `src/main/java/qouteall/imm_ptl/peripheral/mixin/client/dim_stack/MixinCreateWorldScreen_CVB.java`
- **.batchAddEntries()** (5 connections) — `src/main/java/qouteall/imm_ptl/peripheral/dim_stack/DimStackGuiController.java`
- **.onFinish()** (5 connections) — `src/main/java/qouteall/imm_ptl/peripheral/dim_stack/DimStackGuiController.java`
- **.setAsDefault()** (5 connections) — `src/main/java/qouteall/imm_ptl/peripheral/dim_stack/DimStackGuiController.java`
- **.setEnabled()** (5 connections) — `src/main/java/qouteall/imm_ptl/peripheral/dim_stack/DimStackGuiController.java`
- **.setLoopEnabled()** (5 connections) — `src/main/java/qouteall/imm_ptl/peripheral/dim_stack/DimStackGuiController.java`
- **.getResult()** (5 connections) — `src/main/java/qouteall/imm_ptl/peripheral/dim_stack/DimStackGuiModel.java`
- **.onDragged()** (4 connections) — `src/main/java/qouteall/imm_ptl/peripheral/dim_stack/DimStackGuiController.java`
- **.setGravityTransformEnabled()** (4 connections) — `src/main/java/qouteall/imm_ptl/peripheral/dim_stack/DimStackGuiController.java`
- **DimStackGuiModel** (4 connections) — `src/main/java/qouteall/imm_ptl/peripheral/dim_stack/DimStackGuiModel.java`
- **.removeEntry()** (3 connections) — `src/main/java/qouteall/imm_ptl/peripheral/dim_stack/DimStackGuiController.java`
- **.showConflictingAlert()** (3 connections) — `src/main/java/qouteall/imm_ptl/peripheral/dim_stack/DimStackGuiController.java`
- **.toggleEnabled()** (3 connections) — `src/main/java/qouteall/imm_ptl/peripheral/dim_stack/DimStackGuiController.java`
- **.toggleGravityMode()** (3 connections) — `src/main/java/qouteall/imm_ptl/peripheral/dim_stack/DimStackGuiController.java`
- **.toggleLoop()** (3 connections) — `src/main/java/qouteall/imm_ptl/peripheral/dim_stack/DimStackGuiController.java`
- **.clientOpenScreen()** (3 connections) — `src/main/java/qouteall/imm_ptl/peripheral/dim_stack/DimStackManagement.java`
- **.onRemoveEntry()** (3 connections) — `src/main/java/qouteall/imm_ptl/peripheral/dim_stack/DimStackScreen.java`
- **.clear()** (2 connections) — `src/main/java/qouteall/imm_ptl/peripheral/dim_stack/DimStackGuiController.java`
- **.swapListElement()** (2 connections) — `src/main/java/qouteall/q_misc_util/Helper.java`
- **Override** (1 connections)

## Relationships

- [Экран настройки стека измерений (DimStackScreen)](Экран_настройки_стека_измерений_DimStackScreen.md) (12 shared connections)
- [Стек измерений и загрузчики чанков (Dimension Stack)](Стек_измерений_и_загрузчики_чанков_Dimension_Stack.md) (8 shared connections)
- [Экран настроек мода и вкладка создания мира](Экран_настроек_мода_и_вкладка_создания_мира.md) (5 shared connections)
- [Управление измерениями и глобальные порталы IP](Управление_измерениями_и_глобальные_порталы_IP.md) (4 shared connections)
- [Модуль SelectDimensionScreen (DimStackEntry)](Модуль_SelectDimensionScreen_DimStackEntry.md) (4 shared connections)
- [Базовые утилиты и ядро Immersive Portals (Helper, McHelper)](Базовые_утилиты_и_ядро_Immersive_Portals_Helper,_McHelper.md) (2 shared connections)
- [Вспомогательные структуры и диагностика IPSable](Вспомогательные_структуры_и_диагностика_IPSable.md) (2 shared connections)
- [Копирование порталов жезлом на клиенте](Копирование_порталов_жезлом_на_клиенте.md) (1 shared connections)
- [Модуль IECreateWorldScreen](Модуль_IECreateWorldScreen.md) (1 shared connections)

## Source Files

- `src/main/java/qouteall/imm_ptl/peripheral/dim_stack/DimStackGuiController.java`
- `src/main/java/qouteall/imm_ptl/peripheral/dim_stack/DimStackGuiModel.java`
- `src/main/java/qouteall/imm_ptl/peripheral/dim_stack/DimStackManagement.java`
- `src/main/java/qouteall/imm_ptl/peripheral/dim_stack/DimStackScreen.java`
- `src/main/java/qouteall/imm_ptl/peripheral/mixin/client/dim_stack/MixinCreateWorldScreen_CVB.java`
- `src/main/java/qouteall/q_misc_util/Helper.java`

## Audit Trail

- EXTRACTED: 69 (79%)
- INFERRED: 18 (21%)
- AMBIGUOUS: 0 (0%)

---

*Part of the graphify knowledge wiki. See [index](index.md) to navigate.*