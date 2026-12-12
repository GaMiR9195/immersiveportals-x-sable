# Настройка частоты солвера и воксельных коллайдеров (voxel_collider.rs)

> 24 nodes · cohesion 0.18

## Key Concepts

- **voxel_collider.rs** (17 connections) — `natives/rapier/src/voxel_collider.rs`
- **get_physics_state_mut()** (12 connections) — `natives/rapier/src/lib.rs`
- **config.rs** (11 connections) — `natives/rapier/src/config.rs`
- **Java_dev_ryanhcode_sable_physics_impl_rapier_Rapier3D_newVoxelCollider()** (9 connections) — `natives/rapier/src/voxel_collider.rs`
- **Java_dev_ryanhcode_sable_physics_impl_rapier_Rapier3D_addVoxelColliderBox()** (6 connections) — `natives/rapier/src/voxel_collider.rs`
- **Java_dev_ryanhcode_sable_physics_impl_rapier_Rapier3D_configFrequencyAndDamping()** (5 connections) — `natives/rapier/src/config.rs`
- **Java_dev_ryanhcode_sable_physics_impl_rapier_Rapier3D_configMinIslandSize()** (5 connections) — `natives/rapier/src/config.rs`
- **Java_dev_ryanhcode_sable_physics_impl_rapier_Rapier3D_configSolverIterations()** (5 connections) — `natives/rapier/src/config.rs`
- **Java_dev_ryanhcode_sable_physics_impl_rapier_Rapier3D_clearVoxelColliderBoxes()** (5 connections) — `natives/rapier/src/voxel_collider.rs`
- **JOINT_SPRING_DAMPING_RATIO** (4 connections) — `natives/rapier/src/config.rs`
- **JOINT_SPRING_FREQUENCY** (4 connections) — `natives/rapier/src/config.rs`
- **JClass** (4 connections)
- **JNIEnv** (4 connections)
- **JClass** (4 connections)
- **jint** (4 connections)
- **JNIEnv** (4 connections)
- **JObject** (3 connections)
- **jint** (3 connections)
- **jdouble** (2 connections)
- **jboolean** (2 connections)
- **jdouble** (2 connections)
- **JDoubleArray** (2 connections)
- **RwLockWriteGuard** (1 connections)
- **sablemethodid** (1 connections)

## Relationships

- [Коллайдеры, верёвочные связи и транспорт Rapier](Коллайдеры,_верёвочные_связи_и_транспорт_Rapier.md) (4 shared connections)
- [Корневой JNI-интерфейс нативной библиотеки Rapier (lib.rs)](Корневой_JNI-интерфейс_нативной_библиотеки_Rapier_lib.rs.md) (3 shared connections)
- [Нативные джойнты Sable и обновление якорей всех карт (joints.rs)](Нативные_джойнты_Sable_и_обновление_якорей_всех_карт_joints.rs.md) (2 shared connections)
- [Нативная симуляция верёвок Sable в Rapier (rope.rs)](Нативная_симуляция_верёвок_Sable_в_Rapier_rope.rs.md) (2 shared connections)
- [Сцены физики и активные воксельные коллайдеры (scene.rs)](Сцены_физики_и_активные_воксельные_коллайдеры_scene.rs.md) (2 shared connections)
- [Октодерево воксельного коллайдера Marten (SubLevelOctree)](Октодерево_воксельного_коллайдера_Marten_SubLevelOctree.md) (2 shared connections)
- [Нативная фильтрация контактов по кускам в Rust (hooks.rs, LevelCollider)](Нативная_фильтрация_контактов_по_кускам_в_Rust_hooks.rs,_LevelCollider.md) (1 shared connections)
- [Вспомогательные структуры и диагностика IPSable](Вспомогательные_структуры_и_диагностика_IPSable.md) (1 shared connections)

## Source Files

- `natives/rapier/src/config.rs`
- `natives/rapier/src/lib.rs`
- `natives/rapier/src/voxel_collider.rs`

## Audit Trail

- EXTRACTED: 61 (90%)
- INFERRED: 7 (10%)
- AMBIGUOUS: 0 (0%)

---

*Part of the graphify knowledge wiki. See [index](index.md) to navigate.*