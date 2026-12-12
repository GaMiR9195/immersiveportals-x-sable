# Трансформация кода шейдеров Sodium и Iris под клип

> 38 nodes · cohesion 0.09

## Key Concepts

- **MixinIrisTransformPatcher.java** (17 connections) — `src/main/java/qouteall/imm_ptl/core/compat/mixin/iris/MixinIrisTransformPatcher.java`
- **MixinProgram.java** (16 connections) — `src/main/java/qouteall/imm_ptl/core/mixin/client/render/shader/MixinProgram.java`
- **MixinSodiumShaderLoader.java** (12 connections) — `src/main/java/qouteall/imm_ptl/core/compat/mixin/sodium/MixinSodiumShaderLoader.java`
- **MixinEffectInstance.java** (10 connections) — `src/main/java/qouteall/imm_ptl/core/mixin/client/render/shader/MixinEffectInstance.java`
- **ShaderCodeTransformation.java** (10 connections) — `src/main/java/qouteall/imm_ptl/core/render/ShaderCodeTransformation.java`
- **IplClipShaderInjector.java** (9 connections) — `src/main/java/ipl/sable/render/clip/IplClipShaderInjector.java`
- **net.minecraft.server.packs.resources.ResourceProvider** (8 connections)
- **.ip_compileUnclipped()** (7 connections) — `src/main/java/qouteall/imm_ptl/core/mixin/client/render/shader/MixinEffectInstance.java`
- **MixinProgram** (7 connections) — `src/main/java/qouteall/imm_ptl/core/mixin/client/render/shader/MixinProgram.java`
- **ShaderCodeTransformation** (7 connections) — `src/main/java/qouteall/imm_ptl/core/render/ShaderCodeTransformation.java`
- **com.mojang.blaze3d.shaders.Program** (6 connections)
- **MixinIrisTransformPatcher** (6 connections) — `src/main/java/qouteall/imm_ptl/core/compat/mixin/iris/MixinIrisTransformPatcher.java`
- **.onTransformInternal()** (6 connections) — `src/main/java/qouteall/imm_ptl/core/compat/mixin/iris/MixinIrisTransformPatcher.java`
- **.wrapGetShaderSource()** (6 connections) — `src/main/java/qouteall/imm_ptl/core/compat/mixin/sodium/MixinSodiumShaderLoader.java`
- **.inject()** (5 connections) — `src/main/java/qouteall/imm_ptl/core/compat/mixin/iris/MixinIrisTransformPatcher.java`
- **.onLoadShaders()** (5 connections) — `src/main/java/qouteall/imm_ptl/core/mixin/client/render/shader/MixinGameRenderer_Shaders.java`
- **.onBeginCompileShaderInternal()** (5 connections) — `src/main/java/qouteall/imm_ptl/core/mixin/client/render/shader/MixinProgram.java`
- **.onEndCompileShaderInternal()** (5 connections) — `src/main/java/qouteall/imm_ptl/core/mixin/client/render/shader/MixinProgram.java`
- **.transform()** (5 connections) — `src/main/java/qouteall/imm_ptl/core/render/ShaderCodeTransformation.java`
- **MixinSodiumShaderLoader** (4 connections) — `src/main/java/qouteall/imm_ptl/core/compat/mixin/sodium/MixinSodiumShaderLoader.java`
- **MixinEffectInstance** (4 connections) — `src/main/java/qouteall/imm_ptl/core/mixin/client/render/shader/MixinEffectInstance.java`
- **.redirectReadShaderSource()** (4 connections) — `src/main/java/qouteall/imm_ptl/core/mixin/client/render/shader/MixinProgram.java`
- **.DrawFbInAreaShader()** (4 connections) — `src/main/java/qouteall/imm_ptl/core/render/MyRenderHelper.java`
- **com.mojang.blaze3d.preprocessor.GlslPreprocessor** (3 connections)
- **inputstream** (3 connections)
- *... and 13 more nodes in this community*

## Relationships

- [Инъекции миксинов рендера, сборки и совместимости](Инъекции_миксинов_рендера,_сборки_и_совместимости.md) (22 shared connections)
- [Базовые утилиты и ядро Immersive Portals (Helper, McHelper)](Базовые_утилиты_и_ядро_Immersive_Portals_Helper,_McHelper.md) (11 shared connections)
- [Инжектор плоскостей среза в GLSL-шейдеры и Veil (IplClipShaderInjector)](Инжектор_плоскостей_среза_в_GLSL-шейдеры_и_Veil_IplClipShaderInjector.md) (8 shared connections)
- [Клиентские хуки Minecraft, сети и частиц](Клиентские_хуки_Minecraft,_сети_и_частиц.md) (7 shared connections)
- [Матрицы камеры и обёртки рендера (GameRenderer, Staff)](Матрицы_камеры_и_обёртки_рендера_GameRenderer,_Staff.md) (6 shared connections)
- [Рукопожатие конфигурации при входе на сервер](Рукопожатие_конфигурации_при_входе_на_сервер.md) (5 shared connections)
- [Утилиты отрисовки фреймбуферов на экран (MyRenderHelper)](Утилиты_отрисовки_фреймбуферов_на_экран_MyRenderHelper.md) (4 shared connections)
- [Вспомогательные структуры и диагностика IPSable](Вспомогательные_структуры_и_диагностика_IPSable.md) (3 shared connections)
- [Клиентский рендер порталов и телепортация IP](Клиентский_рендер_порталов_и_телепортация_IP.md) (2 shared connections)
- [Предметы-инструменты IP и периферия (PortalWandItem)](Предметы-инструменты_IP_и_периферия_PortalWandItem.md) (2 shared connections)
- [Позы рендера контрапций на проекциях (IplContraptionRenderPoses)](Позы_рендера_контрапций_на_проекциях_IplContraptionRenderPoses.md) (2 shared connections)
- [Хуки взаимодействия игрока с блоками и освещения Flywheel](Хуки_взаимодействия_игрока_с_блоками_и_освещения_Flywheel.md) (2 shared connections)

## Source Files

- `src/main/java/ipl/sable/render/clip/IplClipShaderInjector.java`
- `src/main/java/qouteall/imm_ptl/core/compat/mixin/iris/MixinIrisTransformPatcher.java`
- `src/main/java/qouteall/imm_ptl/core/compat/mixin/sodium/MixinSodiumShaderLoader.java`
- `src/main/java/qouteall/imm_ptl/core/mixin/client/render/shader/MixinEffectInstance.java`
- `src/main/java/qouteall/imm_ptl/core/mixin/client/render/shader/MixinGameRenderer_Shaders.java`
- `src/main/java/qouteall/imm_ptl/core/mixin/client/render/shader/MixinProgram.java`
- `src/main/java/qouteall/imm_ptl/core/render/MyRenderHelper.java`
- `src/main/java/qouteall/imm_ptl/core/render/ShaderCodeTransformation.java`

## Audit Trail

- EXTRACTED: 138 (99%)
- INFERRED: 1 (1%)
- AMBIGUOUS: 0 (0%)

---

*Part of the graphify knowledge wiki. See [index](index.md) to navigate.*