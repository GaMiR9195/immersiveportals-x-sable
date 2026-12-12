# Юниформы плоскостей среза в ванильном ShaderInstance

> 23 nodes · cohesion 0.14

## Key Concepts

- **ShaderInstance** (30 connections) — `tests/gl/fixtures/net/minecraft/client/renderer/ShaderInstance.java`
- **ShaderInstanceClipMixin.java** (14 connections) — `src/main/java/ipl/sable/mixin/client/ShaderInstanceClipMixin.java`
- **Uniform** (13 connections) — `tests/gl/fixtures/com/mojang/blaze3d/shaders/Uniform.java`
- **ChunkedRenderDataMixin** (11 connections) — `src/main/java/ipl/sable/mixin/client/ChunkedRenderDataMixin.java`
- **.ipl$endPieceDraw()** (7 connections) — `src/main/java/ipl/sable/mixin/client/ChunkedRenderDataMixin.java`
- **ShaderInstanceClipMixin** (7 connections) — `src/main/java/ipl/sable/mixin/client/ShaderInstanceClipMixin.java`
- **.ipl$drawPieceSection()** (6 connections) — `src/main/java/ipl/sable/mixin/client/ChunkedRenderDataMixin.java`
- **.ipl$disarmForeignClipUniforms()** (5 connections) — `src/main/java/ipl/sable/mixin/client/ShaderInstanceClipMixin.java`
- **.ipl$reapplyClipPlanes()** (5 connections) — `src/main/java/ipl/sable/mixin/client/ShaderInstanceClipMixin.java`
- **DrawFbInAreaShader** (5 connections) — `src/main/java/qouteall/imm_ptl/core/render/MyRenderHelper.java`
- **.getId()** (4 connections) — `src/main/java/ipl/sable/mixin/client/ShaderInstanceClipMixin.java`
- **IEShader** (4 connections) — `tests/gl/fixtures/qouteall/imm_ptl/core/ducks/IEShader.java`
- **.loadWidthHeight()** (3 connections) — `src/main/java/qouteall/imm_ptl/core/render/MyRenderHelper.java`
- **.ip_getClippingEquationUniform()** (3 connections) — `tests/gl/fixtures/net/minecraft/client/renderer/ShaderInstance.java`
- **.ip_getClippingEquationUniform()** (3 connections) — `tests/gl/fixtures/qouteall/imm_ptl/core/ducks/IEShader.java`
- **ipl.sable.duck.IplSubLevelClipShader** (2 connections)
- **RenderSection** (2 connections)
- **.set()** (2 connections) — `tests/gl/fixtures/com/mojang/blaze3d/shaders/Uniform.java`
- **.ipl$getSubLevelClipUniform()** (2 connections) — `tests/gl/fixtures/net/minecraft/client/renderer/ShaderInstance.java`
- **.ipl$getSubLevelClipUniform2()** (2 connections) — `tests/gl/fixtures/net/minecraft/client/renderer/ShaderInstance.java`
- **IEShader.java** (2 connections) — `tests/gl/fixtures/qouteall/imm_ptl/core/ducks/IEShader.java`
- **Uniform.java** (1 connections) — `tests/gl/fixtures/com/mojang/blaze3d/shaders/Uniform.java`
- **.getId()** (1 connections) — `tests/gl/fixtures/net/minecraft/client/renderer/ShaderInstance.java`

## Relationships

- [Инъекции миксинов рендера, сборки и совместимости](Инъекции_миксинов_рендера,_сборки_и_совместимости.md) (13 shared connections)
- [Клиентский рендер порталов и телепортация IP](Клиентский_рендер_порталов_и_телепортация_IP.md) (11 shared connections)
- [Клиентские хуки Minecraft, сети и частиц](Клиентские_хуки_Minecraft,_сети_и_частиц.md) (8 shared connections)
- [Отрисовка секций корабля по кускам (IplPieceRender)](Отрисовка_секций_корабля_по_кускам_IplPieceRender.md) (5 shared connections)
- [Проходы отрисовки проекций и трекинг кораблей (LevelRendererProjection)](Проходы_отрисовки_проекций_и_трекинг_кораблей_LevelRendererProjection.md) (4 shared connections)
- [Утилиты отрисовки фреймбуферов на экран (MyRenderHelper)](Утилиты_отрисовки_фреймбуферов_на_экран_MyRenderHelper.md) (4 shared connections)
- [Матрицы камеры и обёртки рендера (GameRenderer, Staff)](Матрицы_камеры_и_обёртки_рендера_GameRenderer,_Staff.md) (3 shared connections)
- [Управление уравнениями плоскостей среза (IplClipPlanes)](Управление_уравнениями_плоскостей_среза_IplClipPlanes.md) (3 shared connections)
- [Вспомогательные структуры и диагностика IPSable](Вспомогательные_структуры_и_диагностика_IPSable.md) (2 shared connections)
- [Маршрутизация плотов между измерениями и масштаб Pocket Sized](Маршрутизация_плотов_между_измерениями_и_масштаб_Pocket_Sized.md) (2 shared connections)
- [Модуль ProgramBindTest (.main())](Модуль_ProgramBindTest_.main.md) (2 shared connections)
- [Базовые утилиты и ядро Immersive Portals (Helper, McHelper)](Базовые_утилиты_и_ядро_Immersive_Portals_Helper,_McHelper.md) (1 shared connections)

## Source Files

- `src/main/java/ipl/sable/mixin/client/ChunkedRenderDataMixin.java`
- `src/main/java/ipl/sable/mixin/client/ShaderInstanceClipMixin.java`
- `src/main/java/qouteall/imm_ptl/core/render/MyRenderHelper.java`
- `tests/gl/fixtures/com/mojang/blaze3d/shaders/Uniform.java`
- `tests/gl/fixtures/net/minecraft/client/renderer/ShaderInstance.java`
- `tests/gl/fixtures/qouteall/imm_ptl/core/ducks/IEShader.java`

## Audit Trail

- EXTRACTED: 95 (97%)
- INFERRED: 3 (3%)
- AMBIGUOUS: 0 (0%)

---

*Part of the graphify knowledge wiki. See [index](index.md) to navigate.*