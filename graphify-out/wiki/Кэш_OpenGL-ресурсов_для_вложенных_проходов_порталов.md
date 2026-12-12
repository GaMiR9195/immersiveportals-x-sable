# Кэш OpenGL-ресурсов для вложенных проходов порталов

> 19 nodes · cohesion 0.12

## Key Concepts

- **.init()** (27 connections) — `src/main/java/qouteall/imm_ptl/core/IPModMainClient.java`
- **GLResourceCache** (9 connections) — `src/main/java/qouteall/imm_ptl/core/render/optimization/GLResourceCache.java`
- **DubiousThings** (4 connections) — `src/main/java/qouteall/imm_ptl/core/miscellaneous/DubiousThings.java`
- **SharedBlockMeshBuffers** (4 connections) — `src/main/java/qouteall/imm_ptl/core/render/optimization/SharedBlockMeshBuffers.java`
- **.init()** (3 connections) — `src/main/java/qouteall/imm_ptl/core/compat/IPFlywheelCompat.java`
- **.init()** (3 connections) — `src/main/java/qouteall/imm_ptl/core/miscellaneous/DubiousThings.java`
- **.initClient()** (3 connections) — `src/main/java/qouteall/imm_ptl/core/network/ImmPtlNetworkConfig.java`
- **.reserve()** (3 connections) — `src/main/java/qouteall/imm_ptl/core/render/optimization/GLResourceCache.java`
- **.init()** (3 connections) — `src/main/java/qouteall/imm_ptl/core/teleportation/ClientTeleportationManager.java`
- **.tick()** (3 connections) — `src/main/java/qouteall/imm_ptl/core/teleportation/ClientTeleportationManager.java`
- **it.unimi.dsi.fastutil.ints.IntList** (2 connections)
- **.tick()** (2 connections) — `src/main/java/qouteall/imm_ptl/core/miscellaneous/DubiousThings.java`
- **._init()** (2 connections) — `src/main/java/qouteall/imm_ptl/core/render/GuiPortalRendering.java`
- **.init()** (2 connections) — `src/main/java/qouteall/imm_ptl/core/render/optimization/GLResourceCache.java`
- **.supportsDirectStateAccess()** (2 connections) — `src/main/java/qouteall/imm_ptl/core/render/optimization/GLResourceCache.java`
- **SharedBlockMeshBuffers.java** (2 connections) — `src/main/java/qouteall/imm_ptl/core/render/optimization/SharedBlockMeshBuffers.java`
- **.init()** (2 connections) — `src/main/java/qouteall/imm_ptl/core/render/optimization/SharedBlockMeshBuffers.java`
- **.GLResourceCache()** (1 connections) — `src/main/java/qouteall/imm_ptl/core/render/optimization/GLResourceCache.java`
- **Deprecated** (1 connections)

## Relationships

- [Клиентский рендер порталов и телепортация IP](Клиентский_рендер_порталов_и_телепортация_IP.md) (11 shared connections)
- [Планировщик отложенных задач (MyTaskList)](Планировщик_отложенных_задач_MyTaskList.md) (3 shared connections)
- [Клиентские хуки Minecraft, сети и частиц](Клиентские_хуки_Minecraft,_сети_и_частиц.md) (3 shared connections)
- [Хуки привязки GL-шейдеров и диагностика клипа (IplProgramBindHook)](Хуки_привязки_GL-шейдеров_и_диагностика_клипа_IplProgramBindHook.md) (2 shared connections)
- [Порталы мирового зацикливания (WorldWrappingPortal)](Порталы_мирового_зацикливания_WorldWrappingPortal.md) (1 shared connections)
- [Мониторинг сборщика мусора и памяти клиента (GcMonitor)](Мониторинг_сборщика_мусора_и_памяти_клиента_GcMonitor.md) (1 shared connections)
- [Клиентские отладочные команды и стартовые уведомления](Клиентские_отладочные_команды_и_стартовые_уведомления.md) (1 shared connections)
- [Поиск видимых секций чанков через проём портала](Поиск_видимых_секций_чанков_через_проём_портала.md) (1 shared connections)
- [Синхронизация клиентских миров и пакетов верёвок](Синхронизация_клиентских_миров_и_пакетов_верёвок.md) (1 shared connections)
- [Управление измерениями и глобальные порталы IP](Управление_измерениями_и_глобальные_порталы_IP.md) (1 shared connections)
- [Загрузчик клиентских миров и звук через порталы (ClientWorldLoader)](Загрузчик_клиентских_миров_и_звук_через_порталы_ClientWorldLoader.md) (1 shared connections)
- [Утилиты отрисовки фреймбуферов на экран (MyRenderHelper)](Утилиты_отрисовки_фреймбуферов_на_экран_MyRenderHelper.md) (1 shared connections)

## Source Files

- `src/main/java/qouteall/imm_ptl/core/IPModMainClient.java`
- `src/main/java/qouteall/imm_ptl/core/compat/IPFlywheelCompat.java`
- `src/main/java/qouteall/imm_ptl/core/miscellaneous/DubiousThings.java`
- `src/main/java/qouteall/imm_ptl/core/network/ImmPtlNetworkConfig.java`
- `src/main/java/qouteall/imm_ptl/core/render/GuiPortalRendering.java`
- `src/main/java/qouteall/imm_ptl/core/render/optimization/GLResourceCache.java`
- `src/main/java/qouteall/imm_ptl/core/render/optimization/SharedBlockMeshBuffers.java`
- `src/main/java/qouteall/imm_ptl/core/teleportation/ClientTeleportationManager.java`

## Audit Trail

- EXTRACTED: 58 (100%)
- INFERRED: 0 (0%)
- AMBIGUOUS: 0 (0%)

---

*Part of the graphify knowledge wiki. See [index](index.md) to navigate.*