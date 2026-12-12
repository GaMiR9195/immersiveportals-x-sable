# Запись и обрезка квадов моделей (IplModelRecorder, ClippedQuadConsumer)

> 47 nodes · cohesion 0.10

## Key Concepts

- **com.mojang.blaze3d.vertex.VertexConsumer** (64 connections)
- **Recording** (32 connections) — `src/main/java/ipl/sable/render/route/IplModelRecorder.java`
- **ClippedQuadConsumer** (16 connections) — `src/main/java/qouteall/imm_ptl/core/teleportation/ClippedQuadConsumer.java`
- **Override** (9 connections)
- **Placement** (8 connections) — `src/main/java/ipl/sable/render/route/IplModelRecorder.java`
- **Corner** (7 connections) — `src/main/java/qouteall/imm_ptl/core/teleportation/ClippedQuadConsumer.java`
- **.current()** (7 connections) — `src/main/java/qouteall/imm_ptl/core/teleportation/ClippedQuadConsumer.java`
- **.write()** (6 connections) — `src/main/java/ipl/sable/render/route/IplModelRecorder.java`
- **Override** (6 connections)
- **.getBuffer()** (5 connections) — `src/main/java/ipl/sable/render/route/IplModelRecorder.java`
- **.lerp()** (5 connections) — `src/main/java/ipl/sable/render/route/IplModelRecorder.java`
- **.writeAll()** (5 connections) — `src/main/java/ipl/sable/render/route/IplModelRecorder.java`
- **.addVertex()** (4 connections) — `src/main/java/ipl/sable/render/route/IplModelRecorder.java`
- **.grow()** (4 connections) — `src/main/java/ipl/sable/render/route/IplModelRecorder.java`
- **.Recording()** (4 connections) — `src/main/java/ipl/sable/render/route/IplModelRecorder.java`
- **.writePart()** (4 connections) — `src/main/java/ipl/sable/render/route/IplModelRecorder.java`
- **.writePrimitives()** (4 connections) — `src/main/java/ipl/sable/render/route/IplModelRecorder.java`
- **.addVertex()** (4 connections) — `src/main/java/qouteall/imm_ptl/core/teleportation/ClippedQuadConsumer.java`
- **.begin()** (4 connections) — `src/main/java/qouteall/imm_ptl/core/teleportation/ClippedQuadConsumer.java`
- **.emit()** (4 connections) — `src/main/java/qouteall/imm_ptl/core/teleportation/ClippedQuadConsumer.java`
- **.setColor()** (4 connections) — `src/main/java/qouteall/imm_ptl/core/teleportation/ClippedQuadConsumer.java`
- **.setNormal()** (4 connections) — `src/main/java/qouteall/imm_ptl/core/teleportation/ClippedQuadConsumer.java`
- **.setUv()** (4 connections) — `src/main/java/qouteall/imm_ptl/core/teleportation/ClippedQuadConsumer.java`
- **.setUv1()** (4 connections) — `src/main/java/qouteall/imm_ptl/core/teleportation/ClippedQuadConsumer.java`
- **.setUv2()** (4 connections) — `src/main/java/qouteall/imm_ptl/core/teleportation/ClippedQuadConsumer.java`
- *... and 22 more nodes in this community*

## Relationships

- [Отрисовка каркасных линий и рамок жезла (WireRenderingHelper)](Отрисовка_каркасных_линий_и_рамок_жезла_WireRenderingHelper.md) (17 shared connections)
- [Перенос частиц сквозь порталы (ParticleTeleportation)](Перенос_частиц_сквозь_порталы_ParticleTeleportation.md) (7 shared connections)
- [Разрезание и маршрутизация 3D-моделей через проёмы (IplRouteSolver)](Разрезание_и_маршрутизация_3D-моделей_через_проёмы_IplRouteSolver.md) (7 shared connections)
- [Вспомогательные структуры и диагностика IPSable](Вспомогательные_структуры_и_диагностика_IPSable.md) (5 shared connections)
- [Состояние портала и динамическая телепортация](Состояние_портала_и_динамическая_телепортация.md) (5 shared connections)
- [Якоря и меж-кадровая память маршрутов моделей (IplRouteMemory)](Якоря_и_меж-кадровая_память_маршрутов_моделей_IplRouteMemory.md) (5 shared connections)
- [Клиентский рендер порталов и телепортация IP](Клиентский_рендер_порталов_и_телепортация_IP.md) (3 shared connections)
- [Модуль IplOutlineBuffer](Модуль_IplOutlineBuffer.md) (3 shared connections)
- [Проходы отрисовки проекций и трекинг кораблей (LevelRendererProjection)](Проходы_отрисовки_проекций_и_трекинг_кораблей_LevelRendererProjection.md) (3 shared connections)
- [Модуль IplRoutedModel](Модуль_IplRoutedModel.md) (3 shared connections)
- [Тени и поверхности порталов в Iris (IrisPortalSurface)](Тени_и_поверхности_порталов_в_Iris_IrisPortalSurface.md) (2 shared connections)
- [Переключение миров при рендере и буферы (MixinLevelRenderer)](Переключение_миров_при_рендере_и_буферы_MixinLevelRenderer.md) (1 shared connections)

## Source Files

- `src/main/java/ipl/sable/render/route/IplModelRecorder.java`
- `src/main/java/qouteall/imm_ptl/core/teleportation/ClippedQuadConsumer.java`

## Audit Trail

- EXTRACTED: 170 (98%)
- INFERRED: 4 (2%)
- AMBIGUOUS: 0 (0%)

---

*Part of the graphify knowledge wiki. See [index](index.md) to navigate.*