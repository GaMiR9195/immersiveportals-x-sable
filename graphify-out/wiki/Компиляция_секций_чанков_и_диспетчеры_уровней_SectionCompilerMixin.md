# Компиляция секций чанков и диспетчеры уровней (SectionCompilerMixin)

> 40 nodes · cohesion 0.08

## Key Concepts

- **SectionCompilerMixin.java** (26 connections) — `src/main/java/ipl/sable/mixin/client/SectionCompilerMixin.java`
- **net.minecraft.client.renderer.chunk.SectionRenderDispatcher** (17 connections)
- **org.spongepowered.asm.mixin.Mutable** (12 connections)
- **.ipl$shadeBySectionLevel()** (10 connections) — `src/main/java/ipl/sable/mixin/client/SectionCompilerMixin.java`
- **net.minecraft.client.renderer.SectionBufferBuilderPack** (8 connections)
- **SectionCompilerMixin** (8 connections) — `src/main/java/ipl/sable/mixin/client/SectionCompilerMixin.java`
- **net.minecraft.client.renderer.SectionBufferBuilderPool** (7 connections)
- **.ipl$trackLayer()** (7 connections) — `src/main/java/ipl/sable/mixin/client/SectionCompilerMixin.java`
- **SectionRenderDispatcherAccessor.java** (7 connections) — `src/main/java/ipl/sable/mixin/client/SectionRenderDispatcherAccessor.java`
- **Pipeline** (7 connections) — `src/main/java/ipl/sable/render/IplLevelRenderDispatcher.java`
- **IERenderSystem.java** (7 connections) — `src/main/java/qouteall/imm_ptl/core/mixin/client/render/IERenderSystem.java`
- **IESectionRenderDispatcher.java** (7 connections) — `src/main/java/qouteall/imm_ptl/core/mixin/client/render/IESectionRenderDispatcher.java`
- **com.mojang.blaze3d.vertex.MeshData** (6 connections)
- **IERenderSystem** (6 connections) — `src/main/java/qouteall/imm_ptl/core/mixin/client/render/IERenderSystem.java`
- **IESectionRenderDispatcher** (6 connections) — `src/main/java/qouteall/imm_ptl/core/mixin/client/render/IESectionRenderDispatcher.java`
- **.redirectSectionBufferBuilderPool()** (6 connections) — `src/main/java/qouteall/imm_ptl/core/mixin/client/render/MixinSectionRenderDispatcher.java`
- **.ipl$endRanges()** (5 connections) — `src/main/java/ipl/sable/mixin/client/SectionCompilerMixin.java`
- **SectionRenderDispatcherAccessor** (5 connections) — `src/main/java/ipl/sable/mixin/client/SectionRenderDispatcherAccessor.java`
- **.ipl$setBufferPool()** (5 connections) — `src/main/java/ipl/sable/mixin/client/SectionRenderDispatcherAccessor.java`
- **.ipl$takeRanges()** (5 connections) — `src/main/java/ipl/sable/mixin/client/VertexBufferMixin.java`
- **.create()** (5 connections) — `src/main/java/ipl/sable/render/IplLevelRenderDispatcher.java`
- **.rendererOf()** (5 connections) — `src/main/java/ipl/sable/render/IplLevelRenderDispatcher.java`
- **.ip_setModelViewStack()** (5 connections) — `src/main/java/qouteall/imm_ptl/core/mixin/client/render/IERenderSystem.java`
- **.ip_setFixedBuffers()** (5 connections) — `src/main/java/qouteall/imm_ptl/core/mixin/client/render/IESectionRenderDispatcher.java`
- **MixinSectionRenderDispatcher** (5 connections) — `src/main/java/qouteall/imm_ptl/core/mixin/client/render/MixinSectionRenderDispatcher.java`
- *... and 15 more nodes in this community*

## Relationships

- [Инъекции миксинов рендера, сборки и совместимости](Инъекции_миксинов_рендера,_сборки_и_совместимости.md) (20 shared connections)
- [Вспомогательные структуры и диагностика IPSable](Вспомогательные_структуры_и_диагностика_IPSable.md) (9 shared connections)
- [Переключение миров при рендере и буферы (MixinLevelRenderer)](Переключение_миров_при_рендере_и_буферы_MixinLevelRenderer.md) (9 shared connections)
- [Аксессоры часов интерполяции, луча посоха и масс](Аксессоры_часов_интерполяции,_луча_посоха_и_масс.md) (8 shared connections)
- [Клиентские хуки Minecraft, сети и частиц](Клиентские_хуки_Minecraft,_сети_и_частиц.md) (7 shared connections)
- [Матрицы камеры и обёртки рендера (GameRenderer, Staff)](Матрицы_камеры_и_обёртки_рендера_GameRenderer,_Staff.md) (6 shared connections)
- [Клиентский рендер порталов и телепортация IP](Клиентский_рендер_порталов_и_телепортация_IP.md) (6 shared connections)
- [Запись диапазонов квадов при сборке чанка (IplSectionRanges)](Запись_диапазонов_квадов_при_сборке_чанка_IplSectionRanges.md) (6 shared connections)
- [Модуль IplLevelRenderDispatcher](Модуль_IplLevelRenderDispatcher.md) (4 shared connections)
- [Область видимых секций рендера миров IP (ImmPtlViewArea)](Область_видимых_секций_рендера_миров_IP_ImmPtlViewArea.md) (3 shared connections)
- [Хуки взаимодействия игрока с блоками и освещения Flywheel](Хуки_взаимодействия_игрока_с_блоками_и_освещения_Flywheel.md) (3 shared connections)
- [Загрузчик клиентских миров и звук через порталы (ClientWorldLoader)](Загрузчик_клиентских_миров_и_звук_через_порталы_ClientWorldLoader.md) (3 shared connections)

## Source Files

- `src/main/java/ipl/sable/mixin/client/SectionCompilerMixin.java`
- `src/main/java/ipl/sable/mixin/client/SectionRenderDispatcherAccessor.java`
- `src/main/java/ipl/sable/mixin/client/VertexBufferMixin.java`
- `src/main/java/ipl/sable/render/IplLevelRenderDispatcher.java`
- `src/main/java/qouteall/imm_ptl/core/mixin/client/render/IERenderSystem.java`
- `src/main/java/qouteall/imm_ptl/core/mixin/client/render/IESectionRenderDispatcher.java`
- `src/main/java/qouteall/imm_ptl/core/mixin/client/render/MixinSectionRenderDispatcher.java`

## Audit Trail

- EXTRACTED: 157 (96%)
- INFERRED: 6 (4%)
- AMBIGUOUS: 0 (0%)

---

*Part of the graphify knowledge wiki. See [index](index.md) to navigate.*