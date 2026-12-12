# Островной солвер и ограничения контактов Rapier

> 258 nodes · cohesion 0.02

## Key Concepts

- **IslandManager** (74 connections) — `natives/engine/rapier/src/dynamics/island_manager/manager.rs`
- **SolverBodies** (65 connections) — `natives/engine/rapier/src/dynamics/solver/solver_body.rs`
- **ContactManifold** (53 connections) — `natives/engine/rapier/src/geometry/mod.rs`
- **alloc_prelude** (40 connections)
- **parallel_solver_constraints.rs** (34 connections) — `natives/engine/rapier/src/dynamics/solver/parallel_solver_constraints.rs`
- **SolverVel** (34 connections) — `natives/engine/rapier/src/dynamics/solver/solver_body.rs`
- **JointGraphEdge** (32 connections) — `natives/engine/rapier/src/dynamics/joint/impulse_joint/impulse_joint_set.rs`
- **ContactConstraintsSet** (31 connections) — `natives/engine/rapier/src/dynamics/solver/contact_constraint/contact_constraints_set.rs`
- **JointConstraintsSet** (29 connections) — `natives/engine/rapier/src/dynamics/solver/joint_constraint/joint_constraints_set.rs`
- **ContactManifoldIndex** (29 connections) — `natives/engine/rapier/src/geometry/narrow_phase.rs`
- **contact_constraints_set.rs** (27 connections) — `natives/engine/rapier/src/dynamics/solver/contact_constraint/contact_constraints_set.rs`
- **solver_body.rs** (26 connections) — `natives/engine/rapier/src/dynamics/solver/solver_body.rs`
- **joint_constraints_set.rs** (24 connections) — `natives/engine/rapier/src/dynamics/solver/joint_constraint/joint_constraints_set.rs`
- **parallel_island_solver.rs** (21 connections) — `natives/engine/rapier/src/dynamics/solver/parallel_island_solver.rs`
- **velocity_solver.rs** (21 connections) — `natives/engine/rapier/src/dynamics/solver/velocity_solver.rs`
- **GenericContactConstraint** (18 connections) — `natives/engine/rapier/src/dynamics/solver/contact_constraint/generic_contact_constraint.rs`
- **parallel_velocity_solver.rs** (17 connections) — `natives/engine/rapier/src/dynamics/solver/parallel_velocity_solver.rs`
- **solver/interaction_groups.rs** (16 connections) — `natives/engine/rapier/src/dynamics/solver/interaction_groups.rs`
- **VelocitySolver** (15 connections) — `natives/engine/rapier/src/dynamics/solver/velocity_solver.rs`
- **AnyContactConstraintMut** (14 connections) — `natives/engine/rapier/src/dynamics/solver/contact_constraint/any_contact_constraint.rs`
- **.init()** (14 connections) — `natives/engine/rapier/src/dynamics/solver/contact_constraint/contact_constraints_set.rs`
- **island_solver.rs** (14 connections) — `natives/engine/rapier/src/dynamics/solver/island_solver.rs`
- **SolverPose** (14 connections) — `natives/engine/rapier/src/dynamics/solver/solver_body.rs`
- **ContactWithTwistFriction** (13 connections) — `natives/engine/rapier/src/dynamics/solver/contact_constraint/contact_with_twist_friction.rs`
- **.init_and_solve()** (13 connections) — `natives/engine/rapier/src/dynamics/solver/parallel_island_solver.rs`
- *... and 233 more nodes in this community*

## Relationships

- [Ядро геометрии и узкой фазы Rapier (ColliderSet, NarrowPhase)](Ядро_геометрии_и_узкой_фазы_Rapier_ColliderSet,_NarrowPhase.md) (135 shared connections)
- [Построители ограничений джойнтов солвера Rapier](Построители_ограничений_джойнтов_солвера_Rapier.md) (108 shared connections)
- [Математика вращений и трения контактов Rapier](Математика_вращений_и_трения_контактов_Rapier.md) (53 shared connections)
- [Многозвенные механизмы и инверсная кинематика Rapier (Multibody)](Многозвенные_механизмы_и_инверсная_кинематика_Rapier_Multibody.md) (42 shared connections)
- [Коллайдеры, верёвочные связи и транспорт Rapier](Коллайдеры,_верёвочные_связи_и_транспорт_Rapier.md) (33 shared connections)
- [Диспетчер пар столкновений кораблей и террайна (dispatcher.rs)](Диспетчер_пар_столкновений_кораблей_и_террайна_dispatcher.rs.md) (7 shared connections)
- [Пайплайн пространственных запросов и контроллер персонажа Rapier](Пайплайн_пространственных_запросов_и_контроллер_персонажа_Rapier.md) (6 shared connections)
- [Твёрдые тела, плавучесть и CCD в Rapier (RigidBody)](Твёрдые_тела,_плавучесть_и_CCD_в_Rapier_RigidBody.md) (5 shared connections)
- [Векторные срезы скоростей тел в солвере Rapier](Векторные_срезы_скоростей_тел_в_солвере_Rapier.md) (5 shared connections)
- [Скорости, массы тел и PID-регуляторы Rapier](Скорости,_массы_тел_и_PID-регуляторы_Rapier.md) (2 shared connections)
- [Отладочный рендер физической сцены Rapier](Отладочный_рендер_физической_сцены_Rapier.md) (2 shared connections)
- [Счётчики профилирования физического шага Rapier](Счётчики_профилирования_физического_шага_Rapier.md) (2 shared connections)

## Source Files

- `natives/engine/rapier/src/dynamics/island_manager/island.rs`
- `natives/engine/rapier/src/dynamics/island_manager/manager.rs`
- `natives/engine/rapier/src/dynamics/joint/impulse_joint/impulse_joint_set.rs`
- `natives/engine/rapier/src/dynamics/solver/categorization.rs`
- `natives/engine/rapier/src/dynamics/solver/contact_constraint/any_contact_constraint.rs`
- `natives/engine/rapier/src/dynamics/solver/contact_constraint/contact_constraint_element.rs`
- `natives/engine/rapier/src/dynamics/solver/contact_constraint/contact_constraints_set.rs`
- `natives/engine/rapier/src/dynamics/solver/contact_constraint/contact_with_coulomb_friction.rs`
- `natives/engine/rapier/src/dynamics/solver/contact_constraint/contact_with_twist_friction.rs`
- `natives/engine/rapier/src/dynamics/solver/contact_constraint/generic_contact_constraint.rs`
- `natives/engine/rapier/src/dynamics/solver/interaction_groups.rs`
- `natives/engine/rapier/src/dynamics/solver/island_solver.rs`
- `natives/engine/rapier/src/dynamics/solver/joint_constraint/generic_joint_constraint.rs`
- `natives/engine/rapier/src/dynamics/solver/joint_constraint/joint_constraints_set.rs`
- `natives/engine/rapier/src/dynamics/solver/joint_constraint/joint_velocity_constraint.rs`
- `natives/engine/rapier/src/dynamics/solver/mod.rs`
- `natives/engine/rapier/src/dynamics/solver/parallel_island_solver.rs`
- `natives/engine/rapier/src/dynamics/solver/parallel_solver_constraints.rs`
- `natives/engine/rapier/src/dynamics/solver/parallel_velocity_solver.rs`
- `natives/engine/rapier/src/dynamics/solver/solver_body.rs`

## Audit Trail

- EXTRACTED: 948 (97%)
- INFERRED: 32 (3%)
- AMBIGUOUS: 0 (0%)

---

*Part of the graphify knowledge wiki. See [index](index.md) to navigate.*