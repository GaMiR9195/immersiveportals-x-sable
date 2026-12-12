# Нативная фильтрация контактов по кускам в Rust (hooks.rs, LevelCollider)

> 60 nodes · cohesion 0.06

## Key Concepts

- **hooks.rs** (31 connections) — `natives/rapier/src/hooks.rs`
- **LevelCollider** (30 connections) — `natives/rapier/src/collider.rs`
- **SableSceneData** (29 connections) — `natives/rapier/src/scene.rs`
- **LevelColliderID** (26 connections) — `natives/rapier/src/scene.rs`
- **src/collider.rs** (18 connections) — `natives/rapier/src/collider.rs`
- **SablePhysicsHooks** (15 connections) — `natives/rapier/src/hooks.rs`
- **.ipl_clip_mounted()** (11 connections) — `natives/rapier/src/hooks.rs`
- **.ipl_clip_contacts()** (8 connections) — `natives/rapier/src/hooks.rs`
- **update_collider_aabb()** (7 connections) — `natives/rapier/src/collider.rs`
- **.handle_block_params()** (7 connections) — `natives/rapier/src/hooks.rs`
- **.modify_solver_contacts()** (7 connections) — `natives/rapier/src/hooks.rs`
- **sync_contraption_images()** (7 connections) — `natives/rapier/src/ipl_ext.rs`
- **sharedshape** (7 connections)
- **.get_fake_velocity()** (6 connections) — `natives/rapier/src/hooks.rs`
- **.manifold_voxel()** (6 connections) — `natives/rapier/src/hooks.rs`
- **get_rigid_body_mut()** (6 connections) — `natives/rapier/src/lib.rs`
- **compute_local_aabb_from_bounds()** (5 connections) — `natives/rapier/src/collider.rs`
- **Real** (5 connections)
- **neutralize_contact()** (5 connections) — `natives/rapier/src/hooks.rs`
- **ipl_contact_neutralized()** (5 connections) — `natives/rapier/src/ipl_ext.rs`
- **.project_local_point_and_get_feature()** (4 connections) — `natives/rapier/src/collider.rs`
- **.scale_dyn()** (4 connections) — `natives/rapier/src/collider.rs`
- **Shape** (4 connections)
- **Vector** (4 connections)
- **.mass_properties()** (3 connections) — `natives/rapier/src/collider.rs`
- *... and 35 more nodes in this community*

## Relationships

- [Ядро геометрии и узкой фазы Rapier (ColliderSet, NarrowPhase)](Ядро_геометрии_и_узкой_фазы_Rapier_ColliderSet,_NarrowPhase.md) (34 shared connections)
- [Сцены физики и активные воксельные коллайдеры (scene.rs)](Сцены_физики_и_активные_воксельные_коллайдеры_scene.rs.md) (10 shared connections)
- [Коллайдеры, верёвочные связи и транспорт Rapier](Коллайдеры,_верёвочные_связи_и_транспорт_Rapier.md) (10 shared connections)
- [Корневой JNI-интерфейс нативной библиотеки Rapier (lib.rs)](Корневой_JNI-интерфейс_нативной_библиотеки_Rapier_lib.rs.md) (10 shared connections)
- [Нативная симуляция верёвок Sable в Rapier (rope.rs)](Нативная_симуляция_верёвок_Sable_в_Rapier_rope.rs.md) (10 shared connections)
- [Нативные кинематические коллайдеры контрапций (contraptions.rs)](Нативные_кинематические_коллайдеры_контрапций_contraptions.rs.md) (7 shared connections)
- [Пайплайн пространственных запросов и контроллер персонажа Rapier](Пайплайн_пространственных_запросов_и_контроллер_персонажа_Rapier.md) (7 shared connections)
- [Диспетчер пар столкновений кораблей и террайна (dispatcher.rs)](Диспетчер_пар_столкновений_кораблей_и_террайна_dispatcher.rs.md) (6 shared connections)
- [Нативное расширение кусков и апертур ABI 10 (ipl_ext.rs)](Нативное_расширение_кусков_и_апертур_ABI_10_ipl_ext.rs.md) (6 shared connections)
- [Группы карт измерений Атласа в нативах (ChartId, groups.rs)](Группы_карт_измерений_Атласа_в_нативах_ChartId,_groups.rs.md) (3 shared connections)
- [Нативные джойнты Sable и обновление якорей всех карт (joints.rs)](Нативные_джойнты_Sable_и_обновление_якорей_всех_карт_joints.rs.md) (3 shared connections)
- [Сброс накопленных импульсов джойнтов при флипе (joint_transit.rs)](Сброс_накопленных_импульсов_джойнтов_при_флипе_joint_transit.rs.md) (2 shared connections)

## Source Files

- `natives/rapier/src/collider.rs`
- `natives/rapier/src/hooks.rs`
- `natives/rapier/src/ipl_ext.rs`
- `natives/rapier/src/lib.rs`
- `natives/rapier/src/scene.rs`

## Audit Trail

- EXTRACTED: 192 (87%)
- INFERRED: 29 (13%)
- AMBIGUOUS: 0 (0%)

---

*Part of the graphify knowledge wiki. See [index](index.md) to navigate.*