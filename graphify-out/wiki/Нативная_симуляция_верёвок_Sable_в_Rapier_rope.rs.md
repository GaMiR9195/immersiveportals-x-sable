# Нативная симуляция верёвок Sable в Rapier (rope.rs)

> 42 nodes · cohesion 0.15

## Key Concepts

- **rope.rs** (61 connections) — `natives/rapier/src/rope.rs`
- **JNIEnv** (16 connections)
- **JClass** (15 connections)
- **jlong** (15 connections)
- **Java_dev_ryanhcode_sable_physics_impl_rapier_Rapier3D_createRope()** (10 connections) — `natives/rapier/src/rope.rs`
- **Java_ipl_sable_natives_IplRapierNatives_moveGroupRopes()** (10 connections) — `natives/rapier/src/rope.rs`
- **create_rope_body()** (9 connections) — `natives/rapier/src/rope.rs`
- **group_rope_points()** (8 connections) — `natives/rapier/src/rope.rs`
- **Java_dev_ryanhcode_sable_physics_impl_rapier_Rapier3D_addRopePointAtStart()** (8 connections) — `natives/rapier/src/rope.rs`
- **Java_dev_ryanhcode_sable_physics_impl_rapier_Rapier3D_setRopeAttachment()** (8 connections) — `natives/rapier/src/rope.rs`
- **Java_ipl_sable_natives_IplRapierNatives_canMoveGroupRopes()** (8 connections) — `natives/rapier/src/rope.rs`
- **Java_ipl_sable_natives_IplRapierNatives_routeRopePoint()** (8 connections) — `natives/rapier/src/rope.rs`
- **RopeStrand** (8 connections) — `natives/rapier/src/rope.rs`
- **add_rope_joint()** (7 connections) — `natives/rapier/src/rope.rs`
- **Java_ipl_sable_natives_IplRapierNatives_ropesAttachedToSableBody()** (7 connections) — `natives/rapier/src/rope.rs`
- **RopeAttachment** (7 connections) — `natives/rapier/src/rope.rs`
- **jdouble** (7 connections)
- **Java_dev_ryanhcode_sable_physics_impl_rapier_Rapier3D_queryRope()** (6 connections) — `natives/rapier/src/rope.rs`
- **Java_dev_ryanhcode_sable_physics_impl_rapier_Rapier3D_setRopeFirstSegmentLength()** (6 connections) — `natives/rapier/src/rope.rs`
- **read_group()** (6 connections) — `natives/rapier/src/rope.rs`
- **RopeMap** (6 connections) — `natives/rapier/src/rope.rs`
- **attachment_anchor()** (5 connections) — `natives/rapier/src/rope.rs`
- **Java_dev_ryanhcode_sable_physics_impl_rapier_Rapier3D_removeRope()** (5 connections) — `natives/rapier/src/rope.rs`
- **Java_dev_ryanhcode_sable_physics_impl_rapier_Rapier3D_removeRopePointAtStart()** (5 connections) — `natives/rapier/src/rope.rs`
- **Java_dev_ryanhcode_sable_physics_impl_rapier_Rapier3D_wakeUpRope()** (5 connections) — `natives/rapier/src/rope.rs`
- *... and 17 more nodes in this community*

## Relationships

- [Ядро геометрии и узкой фазы Rapier (ColliderSet, NarrowPhase)](Ядро_геометрии_и_узкой_фазы_Rapier_ColliderSet,_NarrowPhase.md) (16 shared connections)
- [Корневой JNI-интерфейс нативной библиотеки Rapier (lib.rs)](Корневой_JNI-интерфейс_нативной_библиотеки_Rapier_lib.rs.md) (14 shared connections)
- [Нативная фильтрация контактов по кускам в Rust (hooks.rs, LevelCollider)](Нативная_фильтрация_контактов_по_кускам_в_Rust_hooks.rs,_LevelCollider.md) (10 shared connections)
- [Коллайдеры, верёвочные связи и транспорт Rapier](Коллайдеры,_верёвочные_связи_и_транспорт_Rapier.md) (7 shared connections)
- [Группы карт измерений Атласа в нативах (ChartId, groups.rs)](Группы_карт_измерений_Атласа_в_нативах_ChartId,_groups.rs.md) (5 shared connections)
- [Шарниры, оси и моторы Rapier (GenericJoint)](Шарниры,_оси_и_моторы_Rapier_GenericJoint.md) (3 shared connections)
- [Вспомогательные структуры и диагностика IPSable](Вспомогательные_структуры_и_диагностика_IPSable.md) (2 shared connections)
- [Настройка частоты солвера и воксельных коллайдеров (voxel_collider.rs)](Настройка_частоты_солвера_и_воксельных_коллайдеров_voxel_collider.rs.md) (2 shared connections)
- [Построители ограничений джойнтов солвера Rapier](Построители_ограничений_джойнтов_солвера_Rapier.md) (1 shared connections)
- [Твёрдые тела, плавучесть и CCD в Rapier (RigidBody)](Твёрдые_тела,_плавучесть_и_CCD_в_Rapier_RigidBody.md) (1 shared connections)
- [Сброс накопленных импульсов джойнтов при флипе (joint_transit.rs)](Сброс_накопленных_импульсов_джойнтов_при_флипе_joint_transit.rs.md) (1 shared connections)

## Source Files

- `natives/rapier/src/rope.rs`

## Audit Trail

- EXTRACTED: 172 (92%)
- INFERRED: 15 (8%)
- AMBIGUOUS: 0 (0%)

---

*Part of the graphify knowledge wiki. See [index](index.md) to navigate.*