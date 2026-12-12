# Нативные джойнты Sable и обновление якорей всех карт (joints.rs)

> 32 nodes · cohesion 0.20

## Key Concepts

- **joints.rs** (45 connections) — `natives/rapier/src/joints.rs`
- **JClass** (13 connections)
- **jlong** (13 connections)
- **JNIEnv** (13 connections)
- **Java_dev_ryanhcode_sable_physics_impl_rapier_Rapier3D_addFixedConstraint()** (8 connections) — `natives/rapier/src/joints.rs`
- **Java_dev_ryanhcode_sable_physics_impl_rapier_Rapier3D_addFreeConstraint()** (8 connections) — `natives/rapier/src/joints.rs`
- **Java_dev_ryanhcode_sable_physics_impl_rapier_Rapier3D_addGenericConstraint()** (8 connections) — `natives/rapier/src/joints.rs`
- **Java_dev_ryanhcode_sable_physics_impl_rapier_Rapier3D_addRotaryConstraint()** (8 connections) — `natives/rapier/src/joints.rs`
- **Java_dev_ryanhcode_sable_physics_impl_rapier_Rapier3D_setConstraintMotor()** (8 connections) — `natives/rapier/src/joints.rs`
- **jdouble** (8 connections)
- **jint** (8 connections)
- **Java_dev_ryanhcode_sable_physics_impl_rapier_Rapier3D_setConstraintFrame()** (7 connections) — `natives/rapier/src/joints.rs`
- **Java_dev_ryanhcode_sable_physics_impl_rapier_Rapier3D_setConstraintLimit()** (7 connections) — `natives/rapier/src/joints.rs`
- **SableJointSet** (7 connections) — `natives/rapier/src/joints.rs`
- **Java_dev_ryanhcode_sable_physics_impl_rapier_Rapier3D_getConstraintImpulses()** (6 connections) — `natives/rapier/src/joints.rs`
- **Java_dev_ryanhcode_sable_physics_impl_rapier_Rapier3D_isConstraintValid()** (6 connections) — `natives/rapier/src/joints.rs`
- **Java_dev_ryanhcode_sable_physics_impl_rapier_Rapier3D_lockConstraintAxes()** (6 connections) — `natives/rapier/src/joints.rs`
- **Java_dev_ryanhcode_sable_physics_impl_rapier_Rapier3D_setConstraintContactsEnabled()** (6 connections) — `natives/rapier/src/joints.rs`
- **SableJointHandle** (6 connections) — `natives/rapier/src/joints.rs`
- **SubLevelJoint** (6 connections) — `natives/rapier/src/joints.rs`
- **Java_dev_ryanhcode_sable_physics_impl_rapier_Rapier3D_removeConstraint()** (5 connections) — `natives/rapier/src/joints.rs`
- **refresh()** (5 connections) — `natives/rapier/src/joints.rs`
- **Quat** (5 connections)
- **jboolean** (4 connections)
- **tick()** (4 connections) — `natives/rapier/src/joints.rs`
- *... and 7 more nodes in this community*

## Relationships

- [Корневой JNI-интерфейс нативной библиотеки Rapier (lib.rs)](Корневой_JNI-интерфейс_нативной_библиотеки_Rapier_lib.rs.md) (17 shared connections)
- [Ядро геометрии и узкой фазы Rapier (ColliderSet, NarrowPhase)](Ядро_геометрии_и_узкой_фазы_Rapier_ColliderSet,_NarrowPhase.md) (6 shared connections)
- [Шарниры, оси и моторы Rapier (GenericJoint)](Шарниры,_оси_и_моторы_Rapier_GenericJoint.md) (5 shared connections)
- [Нативная фильтрация контактов по кускам в Rust (hooks.rs, LevelCollider)](Нативная_фильтрация_контактов_по_кускам_в_Rust_hooks.rs,_LevelCollider.md) (3 shared connections)
- [Настройка частоты солвера и воксельных коллайдеров (voxel_collider.rs)](Настройка_частоты_солвера_и_воксельных_коллайдеров_voxel_collider.rs.md) (2 shared connections)
- [Клиентский рендер порталов и телепортация IP](Клиентский_рендер_порталов_и_телепортация_IP.md) (1 shared connections)
- [Вспомогательные структуры и диагностика IPSable](Вспомогательные_структуры_и_диагностика_IPSable.md) (1 shared connections)
- [Жёсткое соединение тел в Rapier (FixedJoint)](Жёсткое_соединение_тел_в_Rapier_FixedJoint.md) (1 shared connections)
- [Коллайдеры, верёвочные связи и транспорт Rapier](Коллайдеры,_верёвочные_связи_и_транспорт_Rapier.md) (1 shared connections)
- [Построители ограничений джойнтов солвера Rapier](Построители_ограничений_джойнтов_солвера_Rapier.md) (1 shared connections)
- [Группы карт измерений Атласа в нативах (ChartId, groups.rs)](Группы_карт_измерений_Атласа_в_нативах_ChartId,_groups.rs.md) (1 shared connections)
- [Модуль boxes.rs](Модуль_boxes.rs.md) (1 shared connections)

## Source Files

- `natives/rapier/src/joints.rs`

## Audit Trail

- EXTRACTED: 123 (89%)
- INFERRED: 15 (11%)
- AMBIGUOUS: 0 (0%)

---

*Part of the graphify knowledge wiki. See [index](index.md) to navigate.*