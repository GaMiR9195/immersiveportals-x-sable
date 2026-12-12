# Коллайдеры, верёвочные связи и транспорт Rapier

> 247 nodes · cohesion 0.02

## Key Concepts

- **Real** (466 connections) — `natives/marten/src/lib.rs`
- **Collider** (97 connections) — `natives/engine/rapier/src/geometry/collider.rs`
- **ColliderBuilder** (82 connections) — `natives/engine/rapier/src/geometry/collider.rs`
- **geometry/collider.rs** (42 connections) — `natives/engine/rapier/src/geometry/collider.rs`
- **.new()** (32 connections) — `natives/engine/rapier/src/geometry/collider.rs`
- **Vector** (29 connections)
- **RopeJoint** (25 connections) — `natives/engine/rapier/src/dynamics/joint/rope_joint.rs`
- **ray_cast_vehicle_controller.rs** (24 connections) — `natives/engine/rapier/src/control/ray_cast_vehicle_controller.rs`
- **collider_components.rs** (24 connections) — `natives/engine/rapier/src/geometry/collider_components.rs`
- **Aabb** (20 connections) — `natives/engine/rapier/src/geometry/mod.rs`
- **CoefficientCombineRule** (19 connections) — `natives/engine/rapier/src/dynamics/coefficient_combine_rule.rs`
- **DynamicRayCastVehicleController** (16 connections) — `natives/engine/rapier/src/control/ray_cast_vehicle_controller.rs`
- **RopeJointBuilder** (16 connections) — `natives/engine/rapier/src/dynamics/joint/rope_joint.rs`
- **inv()** (16 connections) — `natives/engine/rapier/src/utils/mod.rs`
- **Wheel** (14 connections) — `natives/engine/rapier/src/control/ray_cast_vehicle_controller.rs`
- **Vector** (13 connections)
- **rotation_from_angle()** (13 connections) — `natives/engine/rapier/src/lib.rs`
- **ActiveEvents** (13 connections) — `natives/engine/rapier/src/pipeline/event_handler.rs`
- **ActiveHooks** (13 connections) — `natives/engine/rapier/src/pipeline/physics_hooks.rs`
- **rope_joint.rs** (12 connections) — `natives/engine/rapier/src/dynamics/joint/rope_joint.rs`
- **.update_friction()** (10 connections) — `natives/engine/rapier/src/control/ray_cast_vehicle_controller.rs`
- **ColliderFlags** (10 connections) — `natives/engine/rapier/src/geometry/collider_components.rs`
- **ActiveCollisionTypes** (8 connections) — `natives/engine/rapier/src/geometry/collider_components.rs`
- **ColliderMaterial** (8 connections) — `natives/engine/rapier/src/geometry/collider_components.rs`
- **InteractionGroups** (8 connections)
- *... and 222 more nodes in this community*

## Relationships

- [Ядро геометрии и узкой фазы Rapier (ColliderSet, NarrowPhase)](Ядро_геометрии_и_узкой_фазы_Rapier_ColliderSet,_NarrowPhase.md) (79 shared connections)
- [Шарниры, оси и моторы Rapier (GenericJoint)](Шарниры,_оси_и_моторы_Rapier_GenericJoint.md) (78 shared connections)
- [Пайплайн пространственных запросов и контроллер персонажа Rapier](Пайплайн_пространственных_запросов_и_контроллер_персонажа_Rapier.md) (75 shared connections)
- [Математика вращений и трения контактов Rapier](Математика_вращений_и_трения_контактов_Rapier.md) (66 shared connections)
- [Твёрдые тела, плавучесть и CCD в Rapier (RigidBody)](Твёрдые_тела,_плавучесть_и_CCD_в_Rapier_RigidBody.md) (53 shared connections)
- [Построители ограничений джойнтов солвера Rapier](Построители_ограничений_джойнтов_солвера_Rapier.md) (52 shared connections)
- [Многозвенные механизмы и инверсная кинематика Rapier (Multibody)](Многозвенные_механизмы_и_инверсная_кинематика_Rapier_Multibody.md) (36 shared connections)
- [Скорости, массы тел и PID-регуляторы Rapier](Скорости,_массы_тел_и_PID-регуляторы_Rapier.md) (34 shared connections)
- [Островной солвер и ограничения контактов Rapier](Островной_солвер_и_ограничения_контактов_Rapier.md) (33 shared connections)
- [Штифтово-пазовый шарнир Rapier (PinSlotJoint)](Штифтово-пазовый_шарнир_Rapier_PinSlotJoint.md) (14 shared connections)
- [Нативная фильтрация контактов по кускам в Rust (hooks.rs, LevelCollider)](Нативная_фильтрация_контактов_по_кускам_в_Rust_hooks.rs,_LevelCollider.md) (10 shared connections)
- [Нативная симуляция верёвок Sable в Rapier (rope.rs)](Нативная_симуляция_верёвок_Sable_в_Rapier_rope.rs.md) (7 shared connections)

## Source Files

- `natives/engine/rapier/src/control/ray_cast_vehicle_controller.rs`
- `natives/engine/rapier/src/dynamics/coefficient_combine_rule.rs`
- `natives/engine/rapier/src/dynamics/integration_parameters.rs`
- `natives/engine/rapier/src/dynamics/joint/motor_model.rs`
- `natives/engine/rapier/src/dynamics/joint/multibody_joint/multibody_joint.rs`
- `natives/engine/rapier/src/dynamics/joint/rope_joint.rs`
- `natives/engine/rapier/src/dynamics/rigid_body.rs`
- `natives/engine/rapier/src/geometry/broad_phase_bvh.rs`
- `natives/engine/rapier/src/geometry/collider.rs`
- `natives/engine/rapier/src/geometry/collider_components.rs`
- `natives/engine/rapier/src/geometry/mesh_converter.rs`
- `natives/engine/rapier/src/geometry/mod.rs`
- `natives/engine/rapier/src/lib.rs`
- `natives/engine/rapier/src/pipeline/event_handler.rs`
- `natives/engine/rapier/src/pipeline/physics_hooks.rs`
- `natives/engine/rapier/src/pipeline/query_pipeline.rs`
- `natives/engine/rapier/src/utils/mod.rs`
- `natives/marten/src/lib.rs`
- `natives/rapier/src/collider.rs`

## Audit Trail

- EXTRACTED: 1080 (97%)
- INFERRED: 33 (3%)
- AMBIGUOUS: 0 (0%)

---

*Part of the graphify knowledge wiki. See [index](index.md) to navigate.*