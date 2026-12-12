# Корневой JNI-интерфейс нативной библиотеки Rapier (lib.rs)

> 49 nodes · cohesion 0.16

## Key Concepts

- **natives/rapier/src/lib.rs** (88 connections) — `natives/rapier/src/lib.rs`
- **with_handle()** (52 connections) — `natives/rapier/src/lib.rs`
- **jlong** (23 connections)
- **JNIEnv** (23 connections)
- **JClass** (22 connections)
- **jint** (17 connections)
- **Java_dev_ryanhcode_sable_physics_impl_rapier_Rapier3D_addChunk()** (13 connections) — `natives/rapier/src/lib.rs`
- **Java_dev_ryanhcode_sable_physics_impl_rapier_Rapier3D_changeBlock()** (11 connections) — `natives/rapier/src/lib.rs`
- **Java_dev_ryanhcode_sable_physics_impl_rapier_Rapier3D_step()** (11 connections) — `natives/rapier/src/lib.rs`
- **Java_dev_ryanhcode_sable_physics_impl_rapier_Rapier3D_removeChunk()** (10 connections) — `natives/rapier/src/lib.rs`
- **Java_dev_ryanhcode_sable_physics_impl_rapier_Rapier3D_tick()** (10 connections) — `natives/rapier/src/lib.rs`
- **jdouble** (10 connections)
- **insert_block_octree()** (9 connections) — `natives/rapier/src/lib.rs`
- **Java_dev_ryanhcode_sable_physics_impl_rapier_Rapier3D_addLinearAngularVelocities()** (9 connections) — `natives/rapier/src/lib.rs`
- **Java_dev_ryanhcode_sable_physics_impl_rapier_Rapier3D_createSubLevel()** (9 connections) — `natives/rapier/src/lib.rs`
- **Java_dev_ryanhcode_sable_physics_impl_rapier_Rapier3D_setLocalBounds()** (9 connections) — `natives/rapier/src/lib.rs`
- **get_physics_state()** (8 connections) — `natives/rapier/src/lib.rs`
- **Java_dev_ryanhcode_sable_physics_impl_rapier_Rapier3D_applyForce()** (8 connections) — `natives/rapier/src/lib.rs`
- **Java_dev_ryanhcode_sable_physics_impl_rapier_Rapier3D_applyForceAndTorque()** (8 connections) — `natives/rapier/src/lib.rs`
- **Java_dev_ryanhcode_sable_physics_impl_rapier_Rapier3D_setCenterOfMass()** (8 connections) — `natives/rapier/src/lib.rs`
- **Java_dev_ryanhcode_sable_physics_impl_rapier_Rapier3D_setMassProperties()** (8 connections) — `natives/rapier/src/lib.rs`
- **PhysicsState** (8 connections) — `natives/rapier/src/lib.rs`
- **Java_dev_ryanhcode_sable_physics_impl_rapier_Rapier3D_getAngularVelocity()** (7 connections) — `natives/rapier/src/lib.rs`
- **Java_dev_ryanhcode_sable_physics_impl_rapier_Rapier3D_getLinearVelocity()** (7 connections) — `natives/rapier/src/lib.rs`
- **Java_dev_ryanhcode_sable_physics_impl_rapier_Rapier3D_getPose()** (7 connections) — `natives/rapier/src/lib.rs`
- *... and 24 more nodes in this community*

## Relationships

- [Сцены физики и активные воксельные коллайдеры (scene.rs)](Сцены_физики_и_активные_воксельные_коллайдеры_scene.rs.md) (24 shared connections)
- [Нативные джойнты Sable и обновление якорей всех карт (joints.rs)](Нативные_джойнты_Sable_и_обновление_якорей_всех_карт_joints.rs.md) (17 shared connections)
- [Нативная симуляция верёвок Sable в Rapier (rope.rs)](Нативная_симуляция_верёвок_Sable_в_Rapier_rope.rs.md) (14 shared connections)
- [Нативная фильтрация контактов по кускам в Rust (hooks.rs, LevelCollider)](Нативная_фильтрация_контактов_по_кускам_в_Rust_hooks.rs,_LevelCollider.md) (10 shared connections)
- [Ядро геометрии и узкой фазы Rapier (ColliderSet, NarrowPhase)](Ядро_геометрии_и_узкой_фазы_Rapier_ColliderSet,_NarrowPhase.md) (8 shared connections)
- [Диспетчер пар столкновений кораблей и террайна (dispatcher.rs)](Диспетчер_пар_столкновений_кораблей_и_террайна_dispatcher.rs.md) (6 shared connections)
- [Нативные кинематические коллайдеры контрапций (contraptions.rs)](Нативные_кинематические_коллайдеры_контрапций_contraptions.rs.md) (5 shared connections)
- [Октодерево воксельного коллайдера Marten (SubLevelOctree)](Октодерево_воксельного_коллайдера_Marten_SubLevelOctree.md) (4 shared connections)
- [Твёрдые тела, плавучесть и CCD в Rapier (RigidBody)](Твёрдые_тела,_плавучесть_и_CCD_в_Rapier_RigidBody.md) (3 shared connections)
- [Настройка частоты солвера и воксельных коллайдеров (voxel_collider.rs)](Настройка_частоты_солвера_и_воксельных_коллайдеров_voxel_collider.rs.md) (3 shared connections)
- [Модуль boxes.rs](Модуль_boxes.rs.md) (3 shared connections)
- [Сброс накопленных импульсов джойнтов при флипе (joint_transit.rs)](Сброс_накопленных_импульсов_джойнтов_при_флипе_joint_transit.rs.md) (2 shared connections)

## Source Files

- `natives/rapier/src/lib.rs`

## Audit Trail

- EXTRACTED: 264 (91%)
- INFERRED: 27 (9%)
- AMBIGUOUS: 0 (0%)

---

*Part of the graphify knowledge wiki. See [index](index.md) to navigate.*