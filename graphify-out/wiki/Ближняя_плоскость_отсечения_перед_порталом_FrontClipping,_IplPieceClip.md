# Ближняя плоскость отсечения перед порталом (FrontClipping, IplPieceClip)

> 22 nodes · cohesion 0.19

## Key Concepts

- **FrontClipping** (24 connections) — `src/main/java/qouteall/imm_ptl/core/render/FrontClipping.java`
- **.setPlane()** (11 connections) — `src/main/java/ipl/sable/render/clip/IplClipPlanes.java`
- **.setupInnerClipping()** (9 connections) — `src/main/java/qouteall/imm_ptl/core/render/FrontClipping.java`
- **.set()** (7 connections) — `src/main/java/ipl/sable/render/IplPieceClip.java`
- **.setupProjectionClipping()** (7 connections) — `src/main/java/qouteall/imm_ptl/core/render/FrontClipping.java`
- **.setObjectCuts()** (6 connections) — `src/main/java/ipl/sable/render/clip/IplClipPlanes.java`
- **IplPieceClip** (6 connections) — `src/main/java/ipl/sable/render/IplPieceClip.java`
- **.clear()** (6 connections) — `src/main/java/ipl/sable/render/IplPieceClip.java`
- **.isPassOpening()** (6 connections) — `src/main/java/qouteall/imm_ptl/core/render/FrontClipping.java`
- **.passPlane()** (6 connections) — `src/main/java/qouteall/imm_ptl/core/render/FrontClipping.java`
- **.innerEquation()** (5 connections) — `src/main/java/qouteall/imm_ptl/core/render/FrontClipping.java`
- **.restorePassDefault()** (5 connections) — `src/main/java/qouteall/imm_ptl/core/render/FrontClipping.java`
- **.setupCrossingClipping()** (5 connections) — `src/main/java/qouteall/imm_ptl/core/render/FrontClipping.java`
- **.equation()** (4 connections) — `src/main/java/ipl/sable/render/IplPieceClip.java`
- **.disableClipping()** (4 connections) — `src/main/java/qouteall/imm_ptl/core/render/FrontClipping.java`
- **.isSamePlane()** (4 connections) — `src/main/java/qouteall/imm_ptl/core/render/FrontClipping.java`
- **.looksOutOf()** (4 connections) — `src/main/java/qouteall/imm_ptl/core/render/FrontClipping.java`
- **.setupOuterClipping()** (4 connections) — `src/main/java/qouteall/imm_ptl/core/render/FrontClipping.java`
- **.clearPieceCuts()** (3 connections) — `src/main/java/ipl/sable/render/clip/IplClipPlanes.java`
- **.withoutPassClip()** (3 connections) — `src/main/java/qouteall/imm_ptl/core/render/FrontClipping.java`
- **.beginLevelPass()** (2 connections) — `src/main/java/qouteall/imm_ptl/core/render/FrontClipping.java`
- **.IplPieceClip()** (1 connections) — `src/main/java/ipl/sable/render/IplPieceClip.java`

## Relationships

- [Клиентский рендер порталов и телепортация IP](Клиентский_рендер_порталов_и_телепортация_IP.md) (8 shared connections)
- [Управление уравнениями плоскостей среза (IplClipPlanes)](Управление_уравнениями_плоскостей_среза_IplClipPlanes.md) (7 shared connections)
- [Геометрическая плоскость и проекции точек (Plane)](Геометрическая_плоскость_и_проекции_точек_Plane.md) (7 shared connections)
- [Сущность портала, зеркала и флип корабля (Portal, IplShipFlip)](Сущность_портала,_зеркала_и_флип_корабля_Portal,_IplShipFlip.md) (4 shared connections)
- [Вспомогательные структуры и диагностика IPSable](Вспомогательные_структуры_и_диагностика_IPSable.md) (3 shared connections)
- [Отрисовка секций корабля по кускам (IplPieceRender)](Отрисовка_секций_корабля_по_кускам_IplPieceRender.md) (3 shared connections)
- [Разрушаемые и Незер-порталы (BreakablePortalEntity)](Разрушаемые_и_Незер-порталы_BreakablePortalEntity.md) (3 shared connections)
- [Реестр и рендер контрапций Create на кораблях (IplContraptions)](Реестр_и_рендер_контрапций_Create_на_кораблях_IplContraptions.md) (2 shared connections)
- [Матрицы камеры и обёртки рендера (GameRenderer, Staff)](Матрицы_камеры_и_обёртки_рендера_GameRenderer,_Staff.md) (2 shared connections)
- [Инъекции миксинов рендера, сборки и совместимости](Инъекции_миксинов_рендера,_сборки_и_совместимости.md) (1 shared connections)
- [Юниформы плоскостей среза в ванильном ShaderInstance](Юниформы_плоскостей_среза_в_ванильном_ShaderInstance.md) (1 shared connections)
- [Состояние портала и динамическая телепортация](Состояние_портала_и_динамическая_телепортация.md) (1 shared connections)

## Source Files

- `src/main/java/ipl/sable/render/IplPieceClip.java`
- `src/main/java/ipl/sable/render/clip/IplClipPlanes.java`
- `src/main/java/qouteall/imm_ptl/core/render/FrontClipping.java`

## Audit Trail

- EXTRACTED: 87 (100%)
- INFERRED: 0 (0%)
- AMBIGUOUS: 0 (0%)

---

*Part of the graphify knowledge wiki. See [index](index.md) to navigate.*