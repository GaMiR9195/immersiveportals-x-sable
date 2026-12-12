# Ориентация камеры внутри прохода портала (PortalPassView)

> 22 nodes · cohesion 0.20

## Key Concepts

- **org.joml.Vector3f** (15 connections)
- **PortalPassView** (14 connections) — `src/main/java/qouteall/imm_ptl/core/render/PortalPassView.java`
- **.orientCamera()** (13 connections) — `src/main/java/qouteall/imm_ptl/core/render/PortalPassView.java`
- **IECameraOrientation** (12 connections) — `src/main/java/qouteall/imm_ptl/core/mixin/client/render/IECameraOrientation.java`
- **.restore()** (11 connections) — `src/main/java/qouteall/imm_ptl/core/render/PortalPassView.java`
- **org.joml.Quaternionf** (8 connections)
- **IECameraOrientation.java** (7 connections) — `src/main/java/qouteall/imm_ptl/core/mixin/client/render/IECameraOrientation.java`
- **Frame** (7 connections) — `src/main/java/qouteall/imm_ptl/core/render/PortalPassView.java`
- **.ip_forwards()** (5 connections) — `src/main/java/qouteall/imm_ptl/core/mixin/client/render/IECameraOrientation.java`
- **.ip_left()** (5 connections) — `src/main/java/qouteall/imm_ptl/core/mixin/client/render/IECameraOrientation.java`
- **.ip_rotation()** (5 connections) — `src/main/java/qouteall/imm_ptl/core/mixin/client/render/IECameraOrientation.java`
- **.ip_up()** (5 connections) — `src/main/java/qouteall/imm_ptl/core/mixin/client/render/IECameraOrientation.java`
- **.ip_setXRot()** (4 connections) — `src/main/java/qouteall/imm_ptl/core/mixin/client/render/IECameraOrientation.java`
- **.ip_setYRot()** (4 connections) — `src/main/java/qouteall/imm_ptl/core/mixin/client/render/IECameraOrientation.java`
- **.ip_getXRot()** (3 connections) — `src/main/java/qouteall/imm_ptl/core/mixin/client/render/IECameraOrientation.java`
- **.ip_getYRot()** (3 connections) — `src/main/java/qouteall/imm_ptl/core/mixin/client/render/IECameraOrientation.java`
- **.close()** (3 connections) — `src/main/java/qouteall/imm_ptl/core/render/PortalPassView.java`
- **.onFrameStart()** (3 connections) — `src/main/java/qouteall/imm_ptl/core/render/PortalPassView.java`
- **.onGameRenderLevelEnd()** (3 connections) — `src/main/java/qouteall/imm_ptl/core/render/PortalPassView.java`
- **.Frame()** (2 connections) — `src/main/java/qouteall/imm_ptl/core/render/PortalPassView.java`
- **.onGameRenderLevelBegin()** (2 connections) — `src/main/java/qouteall/imm_ptl/core/render/PortalPassView.java`
- **.PortalPassView()** (1 connections) — `src/main/java/qouteall/imm_ptl/core/render/PortalPassView.java`

## Relationships

- [Матрицы камеры и обёртки рендера (GameRenderer, Staff)](Матрицы_камеры_и_обёртки_рендера_GameRenderer,_Staff.md) (14 shared connections)
- [Аксессоры часов интерполяции, луча посоха и масс](Аксессоры_часов_интерполяции,_луча_посоха_и_масс.md) (9 shared connections)
- [Вспомогательные структуры и диагностика IPSable](Вспомогательные_структуры_и_диагностика_IPSable.md) (6 shared connections)
- [Клиентский рендер порталов и телепортация IP](Клиентский_рендер_порталов_и_телепортация_IP.md) (3 shared connections)
- [Отрисовка каркасных линий и рамок жезла (WireRenderingHelper)](Отрисовка_каркасных_линий_и_рамок_жезла_WireRenderingHelper.md) (2 shared connections)
- [Видимость порталов и аппаратные GL-запросы (PortalRenderInfo)](Видимость_порталов_и_аппаратные_GL-запросы_PortalRenderInfo.md) (2 shared connections)
- [Инъекции миксинов рендера, сборки и совместимости](Инъекции_миксинов_рендера,_сборки_и_совместимости.md) (2 shared connections)
- [Кватернионы и привязка порталов к кораблям (IplShipPortalAnchor)](Кватернионы_и_привязка_порталов_к_кораблям_IplShipPortalAnchor.md) (1 shared connections)
- [Тени и поверхности порталов в Iris (IrisPortalSurface)](Тени_и_поверхности_порталов_в_Iris_IrisPortalSurface.md) (1 shared connections)
- [Загрузчик клиентских миров и звук через порталы (ClientWorldLoader)](Загрузчик_клиентских_миров_и_звук_через_порталы_ClientWorldLoader.md) (1 shared connections)
- [Основной рендерер порталов под шейдеры Iris (IrisPortalRenderer)](Основной_рендерер_порталов_под_шейдеры_Iris_IrisPortalRenderer.md) (1 shared connections)
- [Синхронизация клиентских миров и пакетов верёвок](Синхронизация_клиентских_миров_и_пакетов_верёвок.md) (1 shared connections)

## Source Files

- `src/main/java/qouteall/imm_ptl/core/mixin/client/render/IECameraOrientation.java`
- `src/main/java/qouteall/imm_ptl/core/render/PortalPassView.java`

## Audit Trail

- EXTRACTED: 75 (84%)
- INFERRED: 14 (16%)
- AMBIGUOUS: 0 (0%)

---

*Part of the graphify knowledge wiki. See [index](index.md) to navigate.*