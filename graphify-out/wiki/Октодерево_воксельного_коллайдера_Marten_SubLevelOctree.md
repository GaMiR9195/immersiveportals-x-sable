# Октодерево воксельного коллайдера Marten (SubLevelOctree)

> 42 nodes · cohesion 0.07

## Key Concepts

- **level.rs** (19 connections) — `natives/marten/src/level.rs`
- **SubLevelOctree** (19 connections) — `natives/marten/src/octree.rs`
- **VoxelPhysicsState** (10 connections) — `natives/marten/src/level.rs`
- **VoxelColliderData** (9 connections) — `natives/marten/src/level.rs`
- **OctreeChunkSection** (6 connections) — `natives/marten/src/level.rs`
- **SableMethodID** (6 connections) — `natives/marten/src/level.rs`
- **.insert()** (5 connections) — `natives/marten/src/octree.rs`
- **.lookup()** (3 connections) — `natives/marten/src/level.rs`
- **octree.rs** (3 connections) — `natives/marten/src/octree.rs`
- **.get_octant_index()** (3 connections) — `natives/marten/src/octree.rs`
- **.merge()** (3 connections) — `natives/marten/src/octree.rs`
- **.query()** (3 connections) — `natives/marten/src/octree.rs`
- **.split()** (3 connections) — `natives/marten/src/octree.rs`
- **Desc** (2 connections)
- **GlobalRef** (2 connections)
- **JMethodID** (2 connections)
- **ALL_VOXEL_PHYSICS_STATES** (2 connections) — `natives/marten/src/level.rs`
- **JNIEnv** (2 connections)
- **.allocate_branch()** (2 connections) — `natives/marten/src/octree.rs`
- **.block_id_to_node()** (2 connections) — `natives/marten/src/octree.rs`
- **.delete_children()** (2 connections) — `natives/marten/src/octree.rs`
- **.node_to_block_id()** (2 connections) — `natives/marten/src/octree.rs`
- **CHUNK_MASK** (1 connections) — `natives/marten/src/level.rs`
- **CHUNK_SHIFT** (1 connections) — `natives/marten/src/level.rs`
- **CHUNK_SIZE** (1 connections) — `natives/marten/src/level.rs`
- *... and 17 more nodes in this community*

## Relationships

- [Сцены физики и активные воксельные коллайдеры (scene.rs)](Сцены_физики_и_активные_воксельные_коллайдеры_scene.rs.md) (6 shared connections)
- [Корневой JNI-интерфейс нативной библиотеки Rapier (lib.rs)](Корневой_JNI-интерфейс_нативной_библиотеки_Rapier_lib.rs.md) (4 shared connections)
- [Настройка частоты солвера и воксельных коллайдеров (voxel_collider.rs)](Настройка_частоты_солвера_и_воксельных_коллайдеров_voxel_collider.rs.md) (2 shared connections)
- [Диспетчер пар столкновений кораблей и террайна (dispatcher.rs)](Диспетчер_пар_столкновений_кораблей_и_террайна_dispatcher.rs.md) (2 shared connections)
- [Нативные кинематические коллайдеры контрапций (contraptions.rs)](Нативные_кинематические_коллайдеры_контрапций_contraptions.rs.md) (2 shared connections)
- [Ядро геометрии и узкой фазы Rapier (ColliderSet, NarrowPhase)](Ядро_геометрии_и_узкой_фазы_Rapier_ColliderSet,_NarrowPhase.md) (1 shared connections)
- [Нативная фильтрация контактов по кускам в Rust (hooks.rs, LevelCollider)](Нативная_фильтрация_контактов_по_кускам_в_Rust_hooks.rs,_LevelCollider.md) (1 shared connections)

## Source Files

- `natives/marten/src/level.rs`
- `natives/marten/src/octree.rs`

## Audit Trail

- EXTRACTED: 73 (99%)
- INFERRED: 1 (1%)
- AMBIGUOUS: 0 (0%)

---

*Part of the graphify knowledge wiki. See [index](index.md) to navigate.*