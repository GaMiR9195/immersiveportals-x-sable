# Управление уравнениями плоскостей среза (IplClipPlanes)

> 32 nodes · cohesion 0.13

## Key Concepts

- **IplClipPlanes** (34 connections) — `src/main/java/ipl/sable/render/clip/IplClipPlanes.java`
- **IplProgramBindHook** (21 connections) — `src/main/java/ipl/sable/render/IplProgramBindHook.java`
- **.apply()** (14 connections) — `src/main/java/ipl/sable/render/IplProgramBindHook.java`
- **.anyActive()** (11 connections) — `src/main/java/ipl/sable/render/clip/IplClipPlanes.java`
- **.changed()** (8 connections) — `src/main/java/ipl/sable/render/clip/IplClipPlanes.java`
- **.isActive()** (8 connections) — `src/main/java/ipl/sable/render/clip/IplClipPlanes.java`
- **.suppress()** (8 connections) — `src/main/java/ipl/sable/render/clip/IplClipPlanes.java`
- **.unsuppress()** (8 connections) — `src/main/java/ipl/sable/render/clip/IplClipPlanes.java`
- **.beginPass()** (7 connections) — `src/main/java/ipl/sable/render/clip/IplClipPlanes.java`
- **.beforeDraw()** (6 connections) — `src/main/java/ipl/sable/render/IplProgramBindHook.java`
- **.state()** (6 connections) — `src/main/java/ipl/sable/render/IplProgramBindHook.java`
- **.endPass()** (5 connections) — `src/main/java/ipl/sable/render/clip/IplClipPlanes.java`
- **.fill()** (5 connections) — `src/main/java/ipl/sable/render/clip/IplClipPlanes.java`
- **.clipSpaceEquations()** (4 connections) — `src/main/java/ipl/sable/render/clip/IplClipPlanes.java`
- **.clipSpaceEquations()** (4 connections) — `src/main/java/ipl/sable/render/clip/IplClipPlanes.java`
- **.revision()** (4 connections) — `src/main/java/ipl/sable/render/clip/IplClipPlanes.java`
- **.afterShaderApply()** (4 connections) — `src/main/java/ipl/sable/render/IplProgramBindHook.java`
- **.onBind()** (4 connections) — `src/main/java/ipl/sable/render/IplProgramBindHook.java`
- **.refreshCurrentProgram()** (4 connections) — `src/main/java/ipl/sable/render/IplProgramBindHook.java`
- **.hasPlane()** (3 connections) — `src/main/java/ipl/sable/render/clip/IplClipPlanes.java`
- **.isObjectCutActive()** (3 connections) — `src/main/java/ipl/sable/render/clip/IplClipPlanes.java`
- **Pass** (3 connections) — `src/main/java/ipl/sable/render/clip/IplClipPlanes.java`
- **.Pass()** (3 connections) — `src/main/java/ipl/sable/render/clip/IplClipPlanes.java`
- **.plane()** (3 connections) — `src/main/java/ipl/sable/render/clip/IplClipPlanes.java`
- **ProgramState** (3 connections) — `src/main/java/ipl/sable/render/IplProgramBindHook.java`
- *... and 7 more nodes in this community*

## Relationships

- [Клиентский рендер порталов и телепортация IP](Клиентский_рендер_порталов_и_телепортация_IP.md) (9 shared connections)
- [Ближняя плоскость отсечения перед порталом (FrontClipping, IplPieceClip)](Ближняя_плоскость_отсечения_перед_порталом_FrontClipping,_IplPieceClip.md) (7 shared connections)
- [Хуки привязки GL-шейдеров и диагностика клипа (IplProgramBindHook)](Хуки_привязки_GL-шейдеров_и_диагностика_клипа_IplProgramBindHook.md) (6 shared connections)
- [Отрисовка секций корабля по кускам (IplPieceRender)](Отрисовка_секций_корабля_по_кускам_IplPieceRender.md) (6 shared connections)
- [Рендер порталов через отдельный фреймбуфер (RendererUsingFrameBuffer)](Рендер_порталов_через_отдельный_фреймбуфер_RendererUsingFrameBuffer.md) (6 shared connections)
- [Клиентские хуки Minecraft, сети и частиц](Клиентские_хуки_Minecraft,_сети_и_частиц.md) (6 shared connections)
- [Позы рендера контрапций на проекциях (IplContraptionRenderPoses)](Позы_рендера_контрапций_на_проекциях_IplContraptionRenderPoses.md) (4 shared connections)
- [Матрицы камеры и обёртки рендера (GameRenderer, Staff)](Матрицы_камеры_и_обёртки_рендера_GameRenderer,_Staff.md) (4 shared connections)
- [Юниформы плоскостей среза в ванильном ShaderInstance](Юниформы_плоскостей_среза_в_ванильном_ShaderInstance.md) (3 shared connections)
- [Контексты рендера шейдеров Iris в порталах (IrisViewContexts)](Контексты_рендера_шейдеров_Iris_в_порталах_IrisViewContexts.md) (3 shared connections)
- [Разрезание и маршрутизация 3D-моделей через проёмы (IplRouteSolver)](Разрезание_и_маршрутизация_3D-моделей_через_проёмы_IplRouteSolver.md) (3 shared connections)
- [Вспомогательные структуры и диагностика IPSable](Вспомогательные_структуры_и_диагностика_IPSable.md) (2 shared connections)

## Source Files

- `src/main/java/ipl/sable/render/IplProgramBindHook.java`
- `src/main/java/ipl/sable/render/clip/IplClipPlanes.java`
- `src/main/java/qouteall/imm_ptl/core/render/FrontClipping.java`
- `tests/gl/fixtures/org/lwjgl/opengl/GL20.java`

## Audit Trail

- EXTRACTED: 132 (99%)
- INFERRED: 1 (1%)
- AMBIGUOUS: 0 (0%)

---

*Part of the graphify knowledge wiki. See [index](index.md) to navigate.*