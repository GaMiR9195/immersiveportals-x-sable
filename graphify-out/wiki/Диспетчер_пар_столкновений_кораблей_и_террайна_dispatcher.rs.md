# Диспетчер пар столкновений кораблей и террайна (dispatcher.rs)

> 44 nodes · cohesion 0.11

## Key Concepts

- **dispatcher.rs** (46 connections) — `natives/rapier/src/dispatcher.rs`
- **SableDispatcher** (22 connections) — `natives/rapier/src/dispatcher.rs`
- **Real** (13 connections)
- **Pose3** (10 connections)
- **Shape** (10 connections)
- **.static_world_vs_collider()** (10 connections) — `natives/rapier/src/dispatcher.rs`
- **is_interior_collision()** (9 connections) — `natives/rapier/src/dispatcher.rs`
- **.contact_manifold_convex_convex()** (9 connections) — `natives/rapier/src/dispatcher.rs`
- **.world_vs_world()** (9 connections) — `natives/rapier/src/dispatcher.rs`
- **Unsupported** (9 connections)
- **.contact_manifolds()** (8 connections) — `natives/rapier/src/dispatcher.rs`
- **is_inside_voxel_collider()** (7 connections) — `natives/rapier/src/dispatcher.rs`
- **.cast_shapes()** (7 connections) — `natives/rapier/src/dispatcher.rs`
- **DVec3** (6 connections)
- **IVec3** (6 connections)
- **.adjust_aabb_for_body()** (6 connections) — `natives/rapier/src/dispatcher.rs`
- **.calculate_local_bounds()** (6 connections) — `natives/rapier/src/dispatcher.rs`
- **.cast_shapes_nonlinear()** (6 connections) — `natives/rapier/src/dispatcher.rs`
- **.closest_points()** (6 connections) — `natives/rapier/src/dispatcher.rs`
- **.contact()** (6 connections) — `natives/rapier/src/dispatcher.rs`
- **.distance()** (5 connections) — `natives/rapier/src/dispatcher.rs`
- **defaultquerydispatcher** (4 connections)
- **get_block_pos()** (4 connections) — `natives/rapier/src/dispatcher.rs`
- **.get_local_block_bounds()** (4 connections) — `natives/rapier/src/dispatcher.rs`
- **.intersection_test()** (4 connections) — `natives/rapier/src/dispatcher.rs`
- *... and 19 more nodes in this community*

## Relationships

- [Ядро геометрии и узкой фазы Rapier (ColliderSet, NarrowPhase)](Ядро_геометрии_и_узкой_фазы_Rapier_ColliderSet,_NarrowPhase.md) (13 shared connections)
- [Островной солвер и ограничения контактов Rapier](Островной_солвер_и_ограничения_контактов_Rapier.md) (7 shared connections)
- [Корневой JNI-интерфейс нативной библиотеки Rapier (lib.rs)](Корневой_JNI-интерфейс_нативной_библиотеки_Rapier_lib.rs.md) (6 shared connections)
- [Нативная фильтрация контактов по кускам в Rust (hooks.rs, LevelCollider)](Нативная_фильтрация_контактов_по_кускам_в_Rust_hooks.rs,_LevelCollider.md) (6 shared connections)
- [Сцены физики и активные воксельные коллайдеры (scene.rs)](Сцены_физики_и_активные_воксельные_коллайдеры_scene.rs.md) (6 shared connections)
- [Пайплайн пространственных запросов и контроллер персонажа Rapier](Пайплайн_пространственных_запросов_и_контроллер_персонажа_Rapier.md) (4 shared connections)
- [Коллайдеры, верёвочные связи и транспорт Rapier](Коллайдеры,_верёвочные_связи_и_транспорт_Rapier.md) (4 shared connections)
- [Твёрдые тела, плавучесть и CCD в Rapier (RigidBody)](Твёрдые_тела,_плавучесть_и_CCD_в_Rapier_RigidBody.md) (2 shared connections)
- [Октодерево воксельного коллайдера Marten (SubLevelOctree)](Октодерево_воксельного_коллайдера_Marten_SubLevelOctree.md) (2 shared connections)

## Source Files

- `natives/rapier/src/dispatcher.rs`

## Audit Trail

- EXTRACTED: 136 (86%)
- INFERRED: 22 (14%)
- AMBIGUOUS: 0 (0%)

---

*Part of the graphify knowledge wiki. See [index](index.md) to navigate.*