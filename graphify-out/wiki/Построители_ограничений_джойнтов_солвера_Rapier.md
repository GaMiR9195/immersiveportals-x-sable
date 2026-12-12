# Построители ограничений джойнтов солвера Rapier

> 121 nodes · cohesion 0.05

## Key Concepts

- **IntegrationParameters** (83 connections) — `natives/engine/rapier/src/dynamics/integration_parameters.rs`
- **DVector** (74 connections) — `natives/engine/rapier/src/lib.rs`
- **JointIndex** (47 connections) — `natives/engine/rapier/src/dynamics/joint/impulse_joint/impulse_joint_set.rs`
- **SpringCoefficients** (43 connections) — `natives/engine/rapier/src/dynamics/integration_parameters.rs`
- **GenericJointConstraint** (37 connections) — `natives/engine/rapier/src/dynamics/solver/joint_constraint/generic_joint_constraint.rs`
- **generic_joint_constraint_builder.rs** (35 connections) — `natives/engine/rapier/src/dynamics/solver/joint_constraint/generic_joint_constraint_builder.rs`
- **joint_constraint_builder.rs** (34 connections) — `natives/engine/rapier/src/dynamics/solver/joint_constraint/joint_constraint_builder.rs`
- **JointSolverBody** (27 connections) — `natives/engine/rapier/src/dynamics/solver/joint_constraint/joint_velocity_constraint.rs`
- **WritebackId** (27 connections) — `natives/engine/rapier/src/dynamics/solver/joint_constraint/joint_velocity_constraint.rs`
- **generic_joint.rs** (25 connections) — `natives/engine/rapier/src/dynamics/joint/generic_joint.rs`
- **multibody_joint.rs** (24 connections) — `natives/engine/rapier/src/dynamics/joint/multibody_joint/multibody_joint.rs`
- **joint_velocity_constraint.rs** (23 connections) — `natives/engine/rapier/src/dynamics/solver/joint_constraint/joint_velocity_constraint.rs`
- **JointConstraint** (22 connections) — `natives/engine/rapier/src/dynamics/solver/joint_constraint/joint_velocity_constraint.rs`
- **dynamics/mod.rs** (18 connections) — `natives/engine/rapier/src/dynamics/mod.rs`
- **generic_joint_constraint.rs** (17 connections) — `natives/engine/rapier/src/dynamics/solver/joint_constraint/generic_joint_constraint.rs`
- **.lock_jacobians_generic()** (17 connections) — `natives/engine/rapier/src/dynamics/solver/joint_constraint/generic_joint_constraint_builder.rs`
- **AnyJointConstraintMut** (15 connections) — `natives/engine/rapier/src/dynamics/solver/joint_constraint/any_joint_constraint.rs`
- **LinkOrBodyRef** (15 connections) — `natives/engine/rapier/src/dynamics/solver/joint_constraint/generic_joint_constraint_builder.rs`
- **SPATIAL_DIM** (14 connections) — `natives/engine/rapier/src/lib.rs`
- **joint/mod.rs** (13 connections) — `natives/engine/rapier/src/dynamics/joint/mod.rs`
- **pin_slot_joint.rs** (13 connections) — `natives/engine/rapier/src/dynamics/joint/pin_slot_joint.rs`
- **MotorParameters** (12 connections) — `natives/engine/rapier/src/dynamics/solver/joint_constraint/joint_velocity_constraint.rs`
- **unit_multibody_joint.rs** (11 connections) — `natives/engine/rapier/src/dynamics/joint/multibody_joint/unit_multibody_joint.rs`
- **.limit_angular_generic()** (11 connections) — `natives/engine/rapier/src/dynamics/solver/joint_constraint/generic_joint_constraint_builder.rs`
- **.limit_linear_generic()** (11 connections) — `natives/engine/rapier/src/dynamics/solver/joint_constraint/generic_joint_constraint_builder.rs`
- *... and 96 more nodes in this community*

## Relationships

- [Островной солвер и ограничения контактов Rapier](Островной_солвер_и_ограничения_контактов_Rapier.md) (108 shared connections)
- [Математика вращений и трения контактов Rapier](Математика_вращений_и_трения_контактов_Rapier.md) (56 shared connections)
- [Шарниры, оси и моторы Rapier (GenericJoint)](Шарниры,_оси_и_моторы_Rapier_GenericJoint.md) (55 shared connections)
- [Многозвенные механизмы и инверсная кинематика Rapier (Multibody)](Многозвенные_механизмы_и_инверсная_кинематика_Rapier_Multibody.md) (53 shared connections)
- [Коллайдеры, верёвочные связи и транспорт Rapier](Коллайдеры,_верёвочные_связи_и_транспорт_Rapier.md) (52 shared connections)
- [Ядро геометрии и узкой фазы Rapier (ColliderSet, NarrowPhase)](Ядро_геометрии_и_узкой_фазы_Rapier_ColliderSet,_NarrowPhase.md) (32 shared connections)
- [Пайплайн пространственных запросов и контроллер персонажа Rapier](Пайплайн_пространственных_запросов_и_контроллер_персонажа_Rapier.md) (12 shared connections)
- [Жёсткое соединение тел в Rapier (FixedJoint)](Жёсткое_соединение_тел_в_Rapier_FixedJoint.md) (8 shared connections)
- [Штифтово-пазовый шарнир Rapier (PinSlotJoint)](Штифтово-пазовый_шарнир_Rapier_PinSlotJoint.md) (6 shared connections)
- [Твёрдые тела, плавучесть и CCD в Rapier (RigidBody)](Твёрдые_тела,_плавучесть_и_CCD_в_Rapier_RigidBody.md) (4 shared connections)
- [Скорости, массы тел и PID-регуляторы Rapier](Скорости,_массы_тел_и_PID-регуляторы_Rapier.md) (3 shared connections)
- [Модуль index_mut2 (IndexMut2)](Модуль_index_mut2_IndexMut2.md) (2 shared connections)

## Source Files

- `natives/engine/rapier/src/dynamics/integration_parameters.rs`
- `natives/engine/rapier/src/dynamics/joint/fixed_joint.rs`
- `natives/engine/rapier/src/dynamics/joint/generic_joint.rs`
- `natives/engine/rapier/src/dynamics/joint/impulse_joint/impulse_joint_set.rs`
- `natives/engine/rapier/src/dynamics/joint/mod.rs`
- `natives/engine/rapier/src/dynamics/joint/multibody_joint/multibody_joint.rs`
- `natives/engine/rapier/src/dynamics/joint/multibody_joint/unit_multibody_joint.rs`
- `natives/engine/rapier/src/dynamics/joint/pin_slot_joint.rs`
- `natives/engine/rapier/src/dynamics/mod.rs`
- `natives/engine/rapier/src/dynamics/solver/contact_constraint/contact_constraints_set.rs`
- `natives/engine/rapier/src/dynamics/solver/joint_constraint/any_joint_constraint.rs`
- `natives/engine/rapier/src/dynamics/solver/joint_constraint/generic_joint_constraint.rs`
- `natives/engine/rapier/src/dynamics/solver/joint_constraint/generic_joint_constraint_builder.rs`
- `natives/engine/rapier/src/dynamics/solver/joint_constraint/joint_constraint_builder.rs`
- `natives/engine/rapier/src/dynamics/solver/joint_constraint/joint_velocity_constraint.rs`
- `natives/engine/rapier/src/dynamics/solver/joint_constraint/mod.rs`
- `natives/engine/rapier/src/lib.rs`
- `natives/engine/rapier/src/utils/mod.rs`

## Audit Trail

- EXTRACTED: 758 (99%)
- INFERRED: 11 (1%)
- AMBIGUOUS: 0 (0%)

---

*Part of the graphify knowledge wiki. See [index](index.md) to navigate.*