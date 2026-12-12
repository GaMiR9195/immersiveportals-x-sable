# Отладочный рендер физической сцены Rapier

> 42 nodes · cohesion 0.10

## Key Concepts

- **debug_render_pipeline.rs** (29 connections) — `natives/engine/rapier/src/pipeline/debug_render_pipeline/debug_render_pipeline.rs`
- **DebugRenderObject** (26 connections) — `natives/engine/rapier/src/pipeline/debug_render_pipeline/debug_render_backend.rs`
- **DebugRenderPipeline** (15 connections) — `natives/engine/rapier/src/pipeline/debug_render_pipeline/debug_render_pipeline.rs`
- **DebugRenderBackend** (14 connections) — `natives/engine/rapier/src/pipeline/debug_render_pipeline/debug_render_backend.rs`
- **.render()** (11 connections) — `natives/engine/rapier/src/pipeline/debug_render_pipeline/debug_render_pipeline.rs`
- **DebugColor** (10 connections) — `natives/engine/rapier/src/pipeline/debug_render_pipeline/debug_render_style.rs`
- **DebugRenderStyle** (10 connections) — `natives/engine/rapier/src/pipeline/debug_render_pipeline/debug_render_style.rs`
- **outlines.rs** (10 connections) — `natives/engine/rapier/src/pipeline/debug_render_pipeline/outlines.rs`
- **.render_shape()** (7 connections) — `natives/engine/rapier/src/pipeline/debug_render_pipeline/debug_render_pipeline.rs`
- **.draw_line()** (6 connections) — `natives/engine/rapier/src/pipeline/debug_render_pipeline/debug_render_backend.rs`
- **.draw_line_strip()** (6 connections) — `natives/engine/rapier/src/pipeline/debug_render_pipeline/debug_render_backend.rs`
- **.draw_polyline()** (6 connections) — `natives/engine/rapier/src/pipeline/debug_render_pipeline/debug_render_backend.rs`
- **.new()** (6 connections) — `natives/engine/rapier/src/pipeline/debug_render_pipeline/debug_render_pipeline.rs`
- **.render_colliders()** (6 connections) — `natives/engine/rapier/src/pipeline/debug_render_pipeline/debug_render_pipeline.rs`
- **.render_joints()** (6 connections) — `natives/engine/rapier/src/pipeline/debug_render_pipeline/debug_render_pipeline.rs`
- **debug_render_pipeline/mod.rs** (6 connections) — `natives/engine/rapier/src/pipeline/debug_render_pipeline/mod.rs`
- **DebugRenderMode** (5 connections) — `natives/engine/rapier/src/pipeline/debug_render_pipeline/debug_render_pipeline.rs`
- **.render_contacts()** (5 connections) — `natives/engine/rapier/src/pipeline/debug_render_pipeline/debug_render_pipeline.rs`
- **Cuboid** (4 connections) — `natives/engine/rapier/src/geometry/mod.rs`
- **Vector** (4 connections)
- **.render_rigid_bodies()** (4 connections) — `natives/engine/rapier/src/pipeline/debug_render_pipeline/debug_render_pipeline.rs`
- **instances()** (4 connections) — `natives/engine/rapier/src/pipeline/debug_render_pipeline/outlines.rs`
- **Ball** (3 connections) — `natives/engine/rapier/src/geometry/mod.rs`
- **Cone** (3 connections) — `natives/engine/rapier/src/geometry/mod.rs`
- **Cylinder** (3 connections) — `natives/engine/rapier/src/geometry/mod.rs`
- *... and 17 more nodes in this community*

## Relationships

- [Ядро геометрии и узкой фазы Rapier (ColliderSet, NarrowPhase)](Ядро_геометрии_и_узкой_фазы_Rapier_ColliderSet,_NarrowPhase.md) (29 shared connections)
- [Пайплайн пространственных запросов и контроллер персонажа Rapier](Пайплайн_пространственных_запросов_и_контроллер_персонажа_Rapier.md) (10 shared connections)
- [Многозвенные механизмы и инверсная кинематика Rapier (Multibody)](Многозвенные_механизмы_и_инверсная_кинематика_Rapier_Multibody.md) (6 shared connections)
- [Коллайдеры, верёвочные связи и транспорт Rapier](Коллайдеры,_верёвочные_связи_и_транспорт_Rapier.md) (4 shared connections)
- [Математика вращений и трения контактов Rapier](Математика_вращений_и_трения_контактов_Rapier.md) (4 shared connections)
- [Твёрдые тела, плавучесть и CCD в Rapier (RigidBody)](Твёрдые_тела,_плавучесть_и_CCD_в_Rapier_RigidBody.md) (2 shared connections)
- [Островной солвер и ограничения контактов Rapier](Островной_солвер_и_ограничения_контактов_Rapier.md) (2 shared connections)
- [Вспомогательные структуры и диагностика IPSable](Вспомогательные_структуры_и_диагностика_IPSable.md) (2 shared connections)
- [Загрузчик 3D-мешей для коллайдеров Rapier (rapier3d-meshloader)](Загрузчик_3D-мешей_для_коллайдеров_Rapier_rapier3d-meshloader.md) (1 shared connections)
- [Нативная фильтрация контактов по кускам в Rust (hooks.rs, LevelCollider)](Нативная_фильтрация_контактов_по_кускам_в_Rust_hooks.rs,_LevelCollider.md) (1 shared connections)
- [Шарниры, оси и моторы Rapier (GenericJoint)](Шарниры,_оси_и_моторы_Rapier_GenericJoint.md) (1 shared connections)

## Source Files

- `natives/engine/rapier/src/geometry/mod.rs`
- `natives/engine/rapier/src/pipeline/debug_render_pipeline/debug_render_backend.rs`
- `natives/engine/rapier/src/pipeline/debug_render_pipeline/debug_render_pipeline.rs`
- `natives/engine/rapier/src/pipeline/debug_render_pipeline/debug_render_style.rs`
- `natives/engine/rapier/src/pipeline/debug_render_pipeline/mod.rs`
- `natives/engine/rapier/src/pipeline/debug_render_pipeline/outlines.rs`

## Audit Trail

- EXTRACTED: 151 (100%)
- INFERRED: 0 (0%)
- AMBIGUOUS: 0 (0%)

---

*Part of the graphify knowledge wiki. See [index](index.md) to navigate.*