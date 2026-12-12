# Мост вызовов при активном моде Iris (IrisInterface)

> 23 nodes · cohesion 0.13

## Key Concepts

- **OnIrisPresent** (12 connections) — `src/main/java/qouteall/imm_ptl/core/compat/iris_compatibility/IrisInterface.java`
- **Invoker** (10 connections) — `src/main/java/qouteall/imm_ptl/core/compat/iris_compatibility/IrisInterface.java`
- **.noError()** (10 connections) — `src/main/java/qouteall/q_misc_util/Helper.java`
- **.isShaders()** (9 connections) — `src/main/java/qouteall/imm_ptl/core/compat/iris_compatibility/IrisInterface.java`
- **Override** (8 connections)
- **.switchToCorrectRenderer()** (7 connections) — `src/main/java/qouteall/imm_ptl/core/render/renderer/PortalRenderer.java`
- **.checkShaderpack()** (5 connections) — `src/main/java/qouteall/imm_ptl/core/compat/IPModInfoChecking.java`
- **.switchRenderer()** (5 connections) — `src/main/java/qouteall/imm_ptl/core/render/renderer/PortalRenderer.java`
- **.init()** (4 connections) — `src/main/java/qouteall/imm_ptl/core/compat/IPPortingLibCompat.java`
- **.getPipeline()** (4 connections) — `src/main/java/qouteall/imm_ptl/core/compat/iris_compatibility/IrisInterface.java`
- **.setPipeline()** (4 connections) — `src/main/java/qouteall/imm_ptl/core/compat/iris_compatibility/IrisInterface.java`
- **.getShaderpackName()** (3 connections) — `src/main/java/qouteall/imm_ptl/core/compat/iris_compatibility/IrisInterface.java`
- **.getShaderpackName()** (3 connections) — `src/main/java/qouteall/imm_ptl/core/compat/iris_compatibility/IrisInterface.java`
- **.init()** (3 connections) — `src/main/java/qouteall/imm_ptl/core/platform_specific/RequiemCompat.java`
- **.getHandDepthScale()** (2 connections) — `src/main/java/qouteall/imm_ptl/core/compat/iris_compatibility/IrisInterface.java`
- **.isIrisPresent()** (2 connections) — `src/main/java/qouteall/imm_ptl/core/compat/iris_compatibility/IrisInterface.java`
- **.reloadPipelines()** (2 connections) — `src/main/java/qouteall/imm_ptl/core/compat/iris_compatibility/IrisInterface.java`
- **.getHandDepthScale()** (2 connections) — `src/main/java/qouteall/imm_ptl/core/compat/iris_compatibility/IrisInterface.java`
- **.isIrisPresent()** (2 connections) — `src/main/java/qouteall/imm_ptl/core/compat/iris_compatibility/IrisInterface.java`
- **.isRenderingShadowMap()** (2 connections) — `src/main/java/qouteall/imm_ptl/core/compat/iris_compatibility/IrisInterface.java`
- **.isShaders()** (2 connections) — `src/main/java/qouteall/imm_ptl/core/compat/iris_compatibility/IrisInterface.java`
- **.reloadPipelines()** (2 connections) — `src/main/java/qouteall/imm_ptl/core/compat/iris_compatibility/IrisInterface.java`
- **.reflectionInvoke()** (2 connections) — `src/main/java/qouteall/q_misc_util/Helper.java`

## Relationships

- [Клиентский рендер порталов и телепортация IP](Клиентский_рендер_порталов_и_телепортация_IP.md) (6 shared connections)
- [Переключение миров при рендере и буферы (MixinLevelRenderer)](Переключение_миров_при_рендере_и_буферы_MixinLevelRenderer.md) (4 shared connections)
- [Клиентские отладочные команды и стартовые уведомления](Клиентские_отладочные_команды_и_стартовые_уведомления.md) (3 shared connections)
- [Матрицы камеры и обёртки рендера (GameRenderer, Staff)](Матрицы_камеры_и_обёртки_рендера_GameRenderer,_Staff.md) (3 shared connections)
- [Порталы мирового зацикливания (WorldWrappingPortal)](Порталы_мирового_зацикливания_WorldWrappingPortal.md) (2 shared connections)
- [Вспомогательные структуры и диагностика IPSable](Вспомогательные_структуры_и_диагностика_IPSable.md) (2 shared connections)
- [Геометрические формы порталов (PortalShape, Box, Rectangular)](Геометрические_формы_порталов_PortalShape,_Box,_Rectangular.md) (2 shared connections)
- [Точка входа мода для NeoForge (IPModEntry)](Точка_входа_мода_для_NeoForge_IPModEntry.md) (2 shared connections)
- [Серверная телепортация игроков и сущностей](Серверная_телепортация_игроков_и_сущностей.md) (2 shared connections)
- [Рендер порталов через отдельный фреймбуфер (RendererUsingFrameBuffer)](Рендер_порталов_через_отдельный_фреймбуфер_RendererUsingFrameBuffer.md) (2 shared connections)
- [Базовые утилиты и ядро Immersive Portals (Helper, McHelper)](Базовые_утилиты_и_ядро_Immersive_Portals_Helper,_McHelper.md) (2 shared connections)
- [Логирование с лимитом частоты и проверка окружения](Логирование_с_лимитом_частоты_и_проверка_окружения.md) (1 shared connections)

## Source Files

- `src/main/java/qouteall/imm_ptl/core/compat/IPModInfoChecking.java`
- `src/main/java/qouteall/imm_ptl/core/compat/IPPortingLibCompat.java`
- `src/main/java/qouteall/imm_ptl/core/compat/iris_compatibility/IrisInterface.java`
- `src/main/java/qouteall/imm_ptl/core/platform_specific/RequiemCompat.java`
- `src/main/java/qouteall/imm_ptl/core/render/renderer/PortalRenderer.java`
- `src/main/java/qouteall/q_misc_util/Helper.java`

## Audit Trail

- EXTRACTED: 58 (82%)
- INFERRED: 13 (18%)
- AMBIGUOUS: 0 (0%)

---

*Part of the graphify knowledge wiki. See [index](index.md) to navigate.*