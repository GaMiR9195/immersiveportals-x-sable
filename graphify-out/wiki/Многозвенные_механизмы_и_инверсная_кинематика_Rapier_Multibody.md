# Многозвенные механизмы и инверсная кинематика Rapier (Multibody)

> 189 nodes · cohesion 0.02

## Key Concepts

- **MultibodyJointSet** (103 connections) — `natives/engine/rapier/src/dynamics/joint/multibody_joint/multibody_joint_set.rs`
- **Multibody** (79 connections) — `natives/engine/rapier/src/dynamics/joint/multibody_joint/multibody.rs`
- **multibody.rs** (57 connections) — `natives/engine/rapier/src/dynamics/joint/multibody_joint/multibody.rs`
- **MultibodyLink** (41 connections) — `natives/engine/rapier/src/dynamics/joint/multibody_joint/multibody_link.rs`
- **engine/rapier/src/lib.rs** (40 connections) — `natives/engine/rapier/src/lib.rs`
- **MultibodyJoint** (27 connections) — `natives/engine/rapier/src/dynamics/joint/multibody_joint/multibody_joint.rs`
- **MultibodyJointHandle** (25 connections) — `natives/engine/rapier/src/dynamics/joint/multibody_joint/multibody_joint_set.rs`
- **multibody_ik.rs** (23 connections) — `natives/engine/rapier/src/dynamics/joint/multibody_joint/multibody_ik.rs`
- **multibody_joint_set.rs** (16 connections) — `natives/engine/rapier/src/dynamics/joint/multibody_joint/multibody_joint_set.rs`
- **.get()** (15 connections) — `natives/engine/rapier/src/dynamics/joint/multibody_joint/multibody_joint_set.rs`
- **MultibodyLinkId** (15 connections) — `natives/engine/rapier/src/dynamics/joint/multibody_joint/multibody_joint_set.rs`
- **MultibodyIndex** (14 connections) — `natives/engine/rapier/src/dynamics/joint/multibody_joint/multibody_joint_set.rs`
- **.update_inertias()** (14 connections) — `natives/engine/rapier/src/dynamics/joint/multibody_joint/multibody.rs`
- **.with_rearranged_rows_mut()** (13 connections) — `natives/engine/rapier/src/dynamics/joint/multibody_joint/multibody.rs`
- **IndexSequence** (12 connections) — `natives/engine/rapier/src/dynamics/joint/multibody_joint/multibody.rs`
- **multibody_joint/mod.rs** (11 connections) — `natives/engine/rapier/src/dynamics/joint/multibody_joint/mod.rs`
- **multibody_link.rs** (11 connections) — `natives/engine/rapier/src/dynamics/joint/multibody_joint/multibody_link.rs`
- **.do_insert()** (10 connections) — `natives/engine/rapier/src/dynamics/joint/multibody_joint/multibody_joint_set.rs`
- **.get_mut()** (10 connections) — `natives/engine/rapier/src/dynamics/joint/multibody_joint/multibody_joint_set.rs`
- **.remove()** (10 connections) — `natives/engine/rapier/src/dynamics/joint/multibody_joint/multibody_joint_set.rs`
- **vect_to_na()** (10 connections) — `natives/engine/rapier/src/utils/mod.rs`
- **.inverse_kinematics()** (9 connections) — `natives/engine/rapier/src/dynamics/joint/multibody_joint/multibody_ik.rs`
- **.forward_kinematics_single_branch()** (9 connections) — `natives/engine/rapier/src/dynamics/joint/multibody_joint/multibody.rs`
- **.ndofs()** (9 connections) — `natives/engine/rapier/src/dynamics/joint/multibody_joint/multibody.rs`
- **Coarena** (8 connections) — `natives/engine/rapier/src/data/coarena.rs`
- *... and 164 more nodes in this community*

## Relationships

- [Ядро геометрии и узкой фазы Rapier (ColliderSet, NarrowPhase)](Ядро_геометрии_и_узкой_фазы_Rapier_ColliderSet,_NarrowPhase.md) (77 shared connections)
- [Построители ограничений джойнтов солвера Rapier](Построители_ограничений_джойнтов_солвера_Rapier.md) (53 shared connections)
- [Островной солвер и ограничения контактов Rapier](Островной_солвер_и_ограничения_контактов_Rapier.md) (42 shared connections)
- [Коллайдеры, верёвочные связи и транспорт Rapier](Коллайдеры,_верёвочные_связи_и_транспорт_Rapier.md) (36 shared connections)
- [Математика вращений и трения контактов Rapier](Математика_вращений_и_трения_контактов_Rapier.md) (22 shared connections)
- [Пайплайн пространственных запросов и контроллер персонажа Rapier](Пайплайн_пространственных_запросов_и_контроллер_персонажа_Rapier.md) (21 shared connections)
- [Шарниры, оси и моторы Rapier (GenericJoint)](Шарниры,_оси_и_моторы_Rapier_GenericJoint.md) (11 shared connections)
- [Скорости, массы тел и PID-регуляторы Rapier](Скорости,_массы_тел_и_PID-регуляторы_Rapier.md) (6 shared connections)
- [Отладочный рендер физической сцены Rapier](Отладочный_рендер_физической_сцены_Rapier.md) (6 shared connections)
- [Сопутствующая арена данных Rapier (Coarena)](Сопутствующая_арена_данных_Rapier_Coarena.md) (5 shared connections)
- [Твёрдые тела, плавучесть и CCD в Rapier (RigidBody)](Твёрдые_тела,_плавучесть_и_CCD_в_Rapier_RigidBody.md) (4 shared connections)
- [Кососимметричные матрицы векторного произведения Rapier](Кососимметричные_матрицы_векторного_произведения_Rapier.md) (1 shared connections)

## Source Files

- `natives/engine/rapier/crates/rapier3d-urdf/src/lib.rs`
- `natives/engine/rapier/src/data/coarena.rs`
- `natives/engine/rapier/src/dynamics/joint/multibody_joint/mod.rs`
- `natives/engine/rapier/src/dynamics/joint/multibody_joint/multibody.rs`
- `natives/engine/rapier/src/dynamics/joint/multibody_joint/multibody_ik.rs`
- `natives/engine/rapier/src/dynamics/joint/multibody_joint/multibody_joint.rs`
- `natives/engine/rapier/src/dynamics/joint/multibody_joint/multibody_joint_set.rs`
- `natives/engine/rapier/src/dynamics/joint/multibody_joint/multibody_link.rs`
- `natives/engine/rapier/src/dynamics/solver/joint_constraint/generic_joint_constraint_builder.rs`
- `natives/engine/rapier/src/geometry/interaction_graph.rs`
- `natives/engine/rapier/src/lib.rs`
- `natives/engine/rapier/src/utils/mod.rs`

## Audit Trail

- EXTRACTED: 673 (97%)
- INFERRED: 19 (3%)
- AMBIGUOUS: 0 (0%)

---

*Part of the graphify knowledge wiki. See [index](index.md) to navigate.*