# Пайплайн пространственных запросов и контроллер персонажа Rapier

> 160 nodes · cohesion 0.03

## Key Concepts

- **Pose** (130 connections) — `natives/engine/rapier/src/utils/pos_ops.rs`
- **rapier3d-urdf/src/lib.rs** (47 connections) — `natives/engine/rapier/crates/rapier3d-urdf/src/lib.rs`
- **query_pipeline.rs** (31 connections) — `natives/engine/rapier/src/pipeline/query_pipeline.rs`
- **character_controller.rs** (30 connections) — `natives/engine/rapier/src/control/character_controller.rs`
- **QueryPipeline** (22 connections) — `natives/engine/rapier/src/pipeline/query_pipeline.rs`
- **KinematicCharacterController** (21 connections) — `natives/engine/rapier/src/control/character_controller.rs`
- **ColliderPosition** (20 connections) — `natives/engine/rapier/src/geometry/collider_components.rs`
- **pipeline/mod.rs** (20 connections) — `natives/engine/rapier/src/pipeline/mod.rs`
- **.move_shape()** (19 connections) — `natives/engine/rapier/src/control/character_controller.rs`
- **QueryFilter** (15 connections) — `natives/engine/rapier/src/pipeline/query_pipeline.rs`
- **PoseOps** (15 connections) — `natives/engine/rapier/src/utils/pos_ops.rs`
- **.handle_stairs()** (14 connections) — `natives/engine/rapier/src/control/character_controller.rs`
- **ShapeCastHit** (14 connections) — `natives/engine/rapier/src/geometry/mod.rs`
- **QueryPipelineMut** (14 connections) — `natives/engine/rapier/src/pipeline/query_pipeline.rs`
- **Vector** (13 connections)
- **UrdfLoaderOptions** (12 connections) — `natives/engine/rapier/crates/rapier3d-urdf/src/lib.rs`
- **QueryPipeline<'a>** (12 connections) — `natives/engine/rapier/src/pipeline/query_pipeline.rs`
- **.snap_to_ground()** (11 connections) — `natives/engine/rapier/src/control/character_controller.rs`
- **control/mod.rs** (11 connections) — `natives/engine/rapier/src/control/mod.rs`
- **CharacterLength** (10 connections) — `natives/engine/rapier/src/control/character_controller.rs`
- **.detect_grounded_status_and_apply_friction()** (10 connections) — `natives/engine/rapier/src/control/character_controller.rs`
- **.test()** (10 connections) — `natives/engine/rapier/src/pipeline/query_pipeline.rs`
- **UrdfRobot** (9 connections) — `natives/engine/rapier/crates/rapier3d-urdf/src/lib.rs`
- **CharacterCollision** (9 connections) — `natives/engine/rapier/src/control/character_controller.rs`
- **.handle_slopes()** (9 connections) — `natives/engine/rapier/src/control/character_controller.rs`
- *... and 135 more nodes in this community*

## Relationships

- [Коллайдеры, верёвочные связи и транспорт Rapier](Коллайдеры,_верёвочные_связи_и_транспорт_Rapier.md) (75 shared connections)
- [Ядро геометрии и узкой фазы Rapier (ColliderSet, NarrowPhase)](Ядро_геометрии_и_узкой_фазы_Rapier_ColliderSet,_NarrowPhase.md) (62 shared connections)
- [Математика вращений и трения контактов Rapier](Математика_вращений_и_трения_контактов_Rapier.md) (21 shared connections)
- [Многозвенные механизмы и инверсная кинематика Rapier (Multibody)](Многозвенные_механизмы_и_инверсная_кинематика_Rapier_Multibody.md) (21 shared connections)
- [Твёрдые тела, плавучесть и CCD в Rapier (RigidBody)](Твёрдые_тела,_плавучесть_и_CCD_в_Rapier_RigidBody.md) (19 shared connections)
- [Шарниры, оси и моторы Rapier (GenericJoint)](Шарниры,_оси_и_моторы_Rapier_GenericJoint.md) (18 shared connections)
- [Построители ограничений джойнтов солвера Rapier](Построители_ограничений_джойнтов_солвера_Rapier.md) (12 shared connections)
- [Отладочный рендер физической сцены Rapier](Отладочный_рендер_физической_сцены_Rapier.md) (10 shared connections)
- [Скорости, массы тел и PID-регуляторы Rapier](Скорости,_массы_тел_и_PID-регуляторы_Rapier.md) (9 shared connections)
- [Нативная фильтрация контактов по кускам в Rust (hooks.rs, LevelCollider)](Нативная_фильтрация_контактов_по_кускам_в_Rust_hooks.rs,_LevelCollider.md) (7 shared connections)
- [Островной солвер и ограничения контактов Rapier](Островной_солвер_и_ограничения_контактов_Rapier.md) (6 shared connections)
- [Жёсткое соединение тел в Rapier (FixedJoint)](Жёсткое_соединение_тел_в_Rapier_FixedJoint.md) (6 shared connections)

## Source Files

- `natives/engine/rapier/crates/rapier3d-urdf/src/lib.rs`
- `natives/engine/rapier/src/control/character_controller.rs`
- `natives/engine/rapier/src/control/mod.rs`
- `natives/engine/rapier/src/dynamics/joint/generic_joint.rs`
- `natives/engine/rapier/src/dynamics/rigid_body.rs`
- `natives/engine/rapier/src/dynamics/rigid_body_components.rs`
- `natives/engine/rapier/src/dynamics/solver/solver_body.rs`
- `natives/engine/rapier/src/geometry/collider.rs`
- `natives/engine/rapier/src/geometry/collider_components.rs`
- `natives/engine/rapier/src/geometry/mod.rs`
- `natives/engine/rapier/src/pipeline/mod.rs`
- `natives/engine/rapier/src/pipeline/query_pipeline.rs`
- `natives/engine/rapier/src/utils/pos_ops.rs`
- `natives/rapier/src/collider.rs`

## Audit Trail

- EXTRACTED: 598 (92%)
- INFERRED: 54 (8%)
- AMBIGUOUS: 0 (0%)

---

*Part of the graphify knowledge wiki. See [index](index.md) to navigate.*