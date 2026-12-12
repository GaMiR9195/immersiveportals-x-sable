# Математика вращений и трения контактов Rapier

> 273 nodes · cohesion 0.01

## Key Concepts

- **utils/mod.rs** (48 connections) — `natives/engine/rapier/src/utils/mod.rs`
- **Rotation** (47 connections) — `natives/engine/rapier/src/utils/rotation_ops.rs`
- **rigid_body_components.rs** (45 connections) — `natives/engine/rapier/src/dynamics/rigid_body_components.rs`
- **rigid_body.rs** (34 connections) — `natives/engine/rapier/src/dynamics/rigid_body.rs`
- **contact_with_coulomb_friction.rs** (30 connections) — `natives/engine/rapier/src/dynamics/solver/contact_constraint/contact_with_coulomb_friction.rs`
- **scalar_type.rs** (30 connections) — `natives/engine/rapier/src/utils/scalar_type.rs`
- **contact_with_twist_friction.rs** (29 connections) — `natives/engine/rapier/src/dynamics/solver/contact_constraint/contact_with_twist_friction.rs`
- **generic_contact_constraint.rs** (23 connections) — `natives/engine/rapier/src/dynamics/solver/contact_constraint/generic_contact_constraint.rs`
- **DotProduct** (23 connections) — `natives/engine/rapier/src/utils/dot_product.rs`
- **ScalarType** (22 connections) — `natives/engine/rapier/src/utils/scalar_type.rs`
- **Matrix** (21 connections) — `natives/engine/rapier/src/utils/matrix_column.rs`
- **generic_contact_constraint_element.rs** (20 connections) — `natives/engine/rapier/src/dynamics/solver/contact_constraint/generic_contact_constraint_element.rs`
- **RotationOps** (20 connections) — `natives/engine/rapier/src/utils/rotation_ops.rs`
- **MassProperties** (17 connections) — `natives/engine/rapier/src/geometry/collider_components.rs`
- **CrossProduct** (17 connections) — `natives/engine/rapier/src/utils/cross_product.rs`
- **ColliderMassProps** (16 connections) — `natives/engine/rapier/src/geometry/collider_components.rs`
- **AngularInertiaOps** (16 connections) — `natives/engine/rapier/src/utils/angular_inertia_ops.rs`
- **OrthonormalBasis** (16 connections) — `natives/engine/rapier/src/utils/orthonormal_basis.rs`
- **GenericRhs** (15 connections) — `natives/engine/rapier/src/dynamics/solver/contact_constraint/generic_contact_constraint_element.rs`
- **contact_constraint/mod.rs** (15 connections) — `natives/engine/rapier/src/dynamics/solver/contact_constraint/mod.rs`
- **Dim** (14 connections)
- **ComponentMul** (14 connections) — `natives/engine/rapier/src/utils/component_mul.rs`
- **SimdRealCopy** (14 connections) — `natives/engine/rapier/src/utils/simd_real_copy.rs`
- **ContactConstraintTangentPart** (13 connections) — `natives/engine/rapier/src/dynamics/solver/contact_constraint/contact_constraint_element.rs`
- **rotation_ops.rs** (13 connections) — `natives/engine/rapier/src/utils/rotation_ops.rs`
- *... and 248 more nodes in this community*

## Relationships

- [Коллайдеры, верёвочные связи и транспорт Rapier](Коллайдеры,_верёвочные_связи_и_транспорт_Rapier.md) (66 shared connections)
- [Построители ограничений джойнтов солвера Rapier](Построители_ограничений_джойнтов_солвера_Rapier.md) (56 shared connections)
- [Островной солвер и ограничения контактов Rapier](Островной_солвер_и_ограничения_контактов_Rapier.md) (53 shared connections)
- [Ядро геометрии и узкой фазы Rapier (ColliderSet, NarrowPhase)](Ядро_геометрии_и_узкой_фазы_Rapier_ColliderSet,_NarrowPhase.md) (39 shared connections)
- [Скорости, массы тел и PID-регуляторы Rapier](Скорости,_массы_тел_и_PID-регуляторы_Rapier.md) (30 shared connections)
- [Твёрдые тела, плавучесть и CCD в Rapier (RigidBody)](Твёрдые_тела,_плавучесть_и_CCD_в_Rapier_RigidBody.md) (28 shared connections)
- [Многозвенные механизмы и инверсная кинематика Rapier (Multibody)](Многозвенные_механизмы_и_инверсная_кинематика_Rapier_Multibody.md) (22 shared connections)
- [Пайплайн пространственных запросов и контроллер персонажа Rapier](Пайплайн_пространственных_запросов_и_контроллер_персонажа_Rapier.md) (21 shared connections)
- [SIMD-кватернионы вращения в солвере Rapier](SIMD-кватернионы_вращения_в_солвере_Rapier.md) (6 shared connections)
- [Кососимметричные матрицы векторного произведения Rapier](Кососимметричные_матрицы_векторного_произведения_Rapier.md) (5 shared connections)
- [Отладочный рендер физической сцены Rapier](Отладочный_рендер_физической_сцены_Rapier.md) (4 shared connections)
- [Шарниры, оси и моторы Rapier (GenericJoint)](Шарниры,_оси_и_моторы_Rapier_GenericJoint.md) (4 shared connections)

## Source Files

- `natives/engine/rapier/src/dynamics/integration_parameters.rs`
- `natives/engine/rapier/src/dynamics/rigid_body.rs`
- `natives/engine/rapier/src/dynamics/rigid_body_components.rs`
- `natives/engine/rapier/src/dynamics/solver/contact_constraint/contact_constraint_element.rs`
- `natives/engine/rapier/src/dynamics/solver/contact_constraint/contact_with_coulomb_friction.rs`
- `natives/engine/rapier/src/dynamics/solver/contact_constraint/contact_with_twist_friction.rs`
- `natives/engine/rapier/src/dynamics/solver/contact_constraint/generic_contact_constraint.rs`
- `natives/engine/rapier/src/dynamics/solver/contact_constraint/generic_contact_constraint_element.rs`
- `natives/engine/rapier/src/dynamics/solver/contact_constraint/mod.rs`
- `natives/engine/rapier/src/geometry/collider.rs`
- `natives/engine/rapier/src/geometry/collider_components.rs`
- `natives/engine/rapier/src/geometry/contact_pair.rs`
- `natives/engine/rapier/src/lib.rs`
- `natives/engine/rapier/src/utils/angular_inertia_ops.rs`
- `natives/engine/rapier/src/utils/component_mul.rs`
- `natives/engine/rapier/src/utils/copysign.rs`
- `natives/engine/rapier/src/utils/cross_product.rs`
- `natives/engine/rapier/src/utils/cross_product_matrix.rs`
- `natives/engine/rapier/src/utils/dot_product.rs`
- `natives/engine/rapier/src/utils/matrix_column.rs`

## Audit Trail

- EXTRACTED: 826 (97%)
- INFERRED: 23 (3%)
- AMBIGUOUS: 0 (0%)

---

*Part of the graphify knowledge wiki. See [index](index.md) to navigate.*