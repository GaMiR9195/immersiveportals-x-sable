# Ядро геометрии и узкой фазы Rapier (ColliderSet, NarrowPhase)

> 397 nodes · cohesion 0.01

## Key Concepts

- **RigidBodySet** (180 connections) — `natives/engine/rapier/src/dynamics/rigid_body_set.rs`
- **RigidBodyHandle** (127 connections) — `natives/engine/rapier/src/dynamics/rigid_body_components.rs`
- **ColliderSet** (118 connections) — `natives/engine/rapier/src/geometry/collider_set.rs`
- **ColliderHandle** (114 connections) — `natives/engine/rapier/src/geometry/collider_components.rs`
- **NarrowPhase** (64 connections) — `natives/engine/rapier/src/geometry/narrow_phase.rs`
- **ImpulseJointSet** (62 connections) — `natives/engine/rapier/src/dynamics/joint/impulse_joint/impulse_joint_set.rs`
- **geometry/mod.rs** (62 connections) — `natives/engine/rapier/src/geometry/mod.rs`
- **narrow_phase.rs** (58 connections) — `natives/engine/rapier/src/geometry/narrow_phase.rs`
- **scene.rs** (44 connections) — `natives/rapier/src/scene.rs`
- **physics_pipeline.rs** (41 connections) — `natives/engine/rapier/src/pipeline/physics_pipeline.rs`
- **ContactPair** (37 connections) — `natives/engine/rapier/src/geometry/contact_pair.rs`
- **ImpulseJoint** (32 connections) — `natives/engine/rapier/src/dynamics/joint/impulse_joint/impulse_joint.rs`
- **ImpulseJointHandle** (31 connections) — `natives/engine/rapier/src/dynamics/joint/impulse_joint/impulse_joint_set.rs`
- **EventHandler** (30 connections) — `natives/engine/rapier/src/pipeline/event_handler.rs`
- **.step()** (29 connections) — `natives/engine/rapier/src/pipeline/physics_pipeline.rs`
- **ccd_solver.rs** (27 connections) — `natives/engine/rapier/src/dynamics/ccd/ccd_solver.rs`
- **contact_pair.rs** (27 connections) — `natives/engine/rapier/src/geometry/contact_pair.rs`
- **PhysicsScene** (25 connections) — `natives/rapier/src/scene.rs`
- **BroadPhaseBvh** (23 connections) — `natives/engine/rapier/src/geometry/broad_phase_bvh.rs`
- **PhysicsPipeline** (22 connections) — `natives/engine/rapier/src/pipeline/physics_pipeline.rs`
- **Collider** (21 connections) — `natives/engine/rapier/src/geometry/collider_set.rs`
- **PhysicsHooks** (21 connections) — `natives/engine/rapier/src/pipeline/physics_hooks.rs`
- **SimulationSceneData** (21 connections) — `natives/rapier/src/scene.rs`
- **ContactManifoldData** (20 connections) — `natives/engine/rapier/src/geometry/contact_pair.rs`
- **CollisionEvent** (20 connections) — `natives/engine/rapier/src/geometry/mod.rs`
- *... and 372 more nodes in this community*

## Relationships

- [Островной солвер и ограничения контактов Rapier](Островной_солвер_и_ограничения_контактов_Rapier.md) (135 shared connections)
- [Коллайдеры, верёвочные связи и транспорт Rapier](Коллайдеры,_верёвочные_связи_и_транспорт_Rapier.md) (79 shared connections)
- [Многозвенные механизмы и инверсная кинематика Rapier (Multibody)](Многозвенные_механизмы_и_инверсная_кинематика_Rapier_Multibody.md) (77 shared connections)
- [Пайплайн пространственных запросов и контроллер персонажа Rapier](Пайплайн_пространственных_запросов_и_контроллер_персонажа_Rapier.md) (62 shared connections)
- [Математика вращений и трения контактов Rapier](Математика_вращений_и_трения_контактов_Rapier.md) (39 shared connections)
- [Нативная фильтрация контактов по кускам в Rust (hooks.rs, LevelCollider)](Нативная_фильтрация_контактов_по_кускам_в_Rust_hooks.rs,_LevelCollider.md) (34 shared connections)
- [Построители ограничений джойнтов солвера Rapier](Построители_ограничений_джойнтов_солвера_Rapier.md) (32 shared connections)
- [Отладочный рендер физической сцены Rapier](Отладочный_рендер_физической_сцены_Rapier.md) (29 shared connections)
- [Твёрдые тела, плавучесть и CCD в Rapier (RigidBody)](Твёрдые_тела,_плавучесть_и_CCD_в_Rapier_RigidBody.md) (27 shared connections)
- [Нативная симуляция верёвок Sable в Rapier (rope.rs)](Нативная_симуляция_верёвок_Sable_в_Rapier_rope.rs.md) (16 shared connections)
- [Диспетчер пар столкновений кораблей и террайна (dispatcher.rs)](Диспетчер_пар_столкновений_кораблей_и_террайна_dispatcher.rs.md) (13 shared connections)
- [Граф взаимодействий коллайдеров Rapier (InteractionGraph)](Граф_взаимодействий_коллайдеров_Rapier_InteractionGraph.md) (11 shared connections)

## Source Files

- `natives/engine/rapier/crates/rapier3d-urdf/src/lib.rs`
- `natives/engine/rapier/src/data/arena.rs`
- `natives/engine/rapier/src/data/mod.rs`
- `natives/engine/rapier/src/data/modified_objects.rs`
- `natives/engine/rapier/src/dynamics/ccd/ccd_solver.rs`
- `natives/engine/rapier/src/dynamics/island_manager/island.rs`
- `natives/engine/rapier/src/dynamics/island_manager/manager.rs`
- `natives/engine/rapier/src/dynamics/island_manager/mod.rs`
- `natives/engine/rapier/src/dynamics/island_manager/optimizer.rs`
- `natives/engine/rapier/src/dynamics/island_manager/sleep.rs`
- `natives/engine/rapier/src/dynamics/island_manager/utils.rs`
- `natives/engine/rapier/src/dynamics/island_manager/validation.rs`
- `natives/engine/rapier/src/dynamics/joint/impulse_joint/impulse_joint.rs`
- `natives/engine/rapier/src/dynamics/joint/impulse_joint/impulse_joint_set.rs`
- `natives/engine/rapier/src/dynamics/joint/impulse_joint/mod.rs`
- `natives/engine/rapier/src/dynamics/rigid_body_components.rs`
- `natives/engine/rapier/src/dynamics/rigid_body_set.rs`
- `natives/engine/rapier/src/dynamics/solver/contact_constraint/contact_constraints_set.rs`
- `natives/engine/rapier/src/dynamics/solver/joint_constraint/joint_constraint_builder.rs`
- `natives/engine/rapier/src/dynamics/solver/parallel_solver_constraints.rs`

## Audit Trail

- EXTRACTED: 1659 (94%)
- INFERRED: 107 (6%)
- AMBIGUOUS: 0 (0%)

---

*Part of the graphify knowledge wiki. See [index](index.md) to navigate.*