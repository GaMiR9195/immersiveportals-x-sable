# Запись диапазонов квадов при сборке чанка (IplSectionRanges)

> 18 nodes · cohesion 0.20

## Key Concepts

- **IplSectionRanges** (16 connections) — `src/main/java/ipl/sable/render/IplSectionRanges.java`
- **com.mojang.blaze3d.vertex.BufferBuilder** (15 connections)
- **Recorder** (9 connections) — `src/main/java/ipl/sable/render/IplSectionRanges.java`
- **Layer** (6 connections) — `src/main/java/ipl/sable/render/IplSectionRanges.java`
- **BufferBuilderAccessor.java** (5 connections) — `src/main/java/ipl/sable/mixin/client/BufferBuilderAccessor.java`
- **BufferBuilderAccessor** (5 connections) — `src/main/java/ipl/sable/mixin/client/BufferBuilderAccessor.java`
- **.track()** (5 connections) — `src/main/java/ipl/sable/render/IplSectionRanges.java`
- **.beginBlock()** (4 connections) — `src/main/java/ipl/sable/render/IplSectionRanges.java`
- **.track()** (4 connections) — `src/main/java/ipl/sable/render/IplSectionRanges.java`
- **.ipl$getVertices()** (3 connections) — `src/main/java/ipl/sable/mixin/client/BufferBuilderAccessor.java`
- **.begin()** (3 connections) — `src/main/java/ipl/sable/render/IplSectionRanges.java`
- **.Layer()** (3 connections) — `src/main/java/ipl/sable/render/IplSectionRanges.java`
- **.vertices()** (3 connections) — `src/main/java/ipl/sable/render/IplSectionRanges.java`
- **.beginBlock()** (3 connections) — `src/main/java/ipl/sable/render/IplSectionRanges.java`
- **.closeBlock()** (3 connections) — `src/main/java/ipl/sable/render/IplSectionRanges.java`
- **.end()** (2 connections) — `src/main/java/ipl/sable/render/IplSectionRanges.java`
- **.IplSectionRanges()** (1 connections) — `src/main/java/ipl/sable/render/IplSectionRanges.java`
- **.add()** (1 connections) — `src/main/java/ipl/sable/render/IplSectionRanges.java`

## Relationships

- [Прикрепление диапазонов квадов к MeshData](Прикрепление_диапазонов_квадов_к_MeshData.md) (7 shared connections)
- [Компиляция секций чанков и диспетчеры уровней (SectionCompilerMixin)](Компиляция_секций_чанков_и_диспетчеры_уровней_SectionCompilerMixin.md) (6 shared connections)
- [Вспомогательные структуры и диагностика IPSable](Вспомогательные_структуры_и_диагностика_IPSable.md) (5 shared connections)
- [Инъекции миксинов рендера, сборки и совместимости](Инъекции_миксинов_рендера,_сборки_и_совместимости.md) (3 shared connections)
- [Матрицы камеры и обёртки рендера (GameRenderer, Staff)](Матрицы_камеры_и_обёртки_рендера_GameRenderer,_Staff.md) (2 shared connections)
- [Аксессоры часов интерполяции, луча посоха и масс](Аксессоры_часов_интерполяции,_луча_посоха_и_масс.md) (2 shared connections)
- [Клиентский рендер порталов и телепортация IP](Клиентский_рендер_порталов_и_телепортация_IP.md) (1 shared connections)
- [Основной рендерер порталов под шейдеры Iris (IrisPortalRenderer)](Основной_рендерер_порталов_под_шейдеры_Iris_IrisPortalRenderer.md) (1 shared connections)
- [Модуль IplSectionRanges (BufferAccess)](Модуль_IplSectionRanges_BufferAccess.md) (1 shared connections)
- [Модуль VertexBufferMixin (.ipl$takeQuadOrder())](Модуль_VertexBufferMixin_.ipl$takeQuadOrder.md) (1 shared connections)
- [Целочисленные коробки и поиск рамок Незер-портала (IntBox)](Целочисленные_коробки_и_поиск_рамок_Незер-портала_IntBox.md) (1 shared connections)
- [Хуки привязки GL-шейдеров и диагностика клипа (IplProgramBindHook)](Хуки_привязки_GL-шейдеров_и_диагностика_клипа_IplProgramBindHook.md) (1 shared connections)

## Source Files

- `src/main/java/ipl/sable/mixin/client/BufferBuilderAccessor.java`
- `src/main/java/ipl/sable/render/IplSectionRanges.java`

## Audit Trail

- EXTRACTED: 57 (93%)
- INFERRED: 4 (7%)
- AMBIGUOUS: 0 (0%)

---

*Part of the graphify knowledge wiki. See [index](index.md) to navigate.*