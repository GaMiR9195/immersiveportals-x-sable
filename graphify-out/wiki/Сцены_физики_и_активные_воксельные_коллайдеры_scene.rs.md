# Сцены физики и активные воксельные коллайдеры (scene.rs)

> 43 nodes · cohesion 0.08

## Key Concepts

- **ActiveLevelColliderInfo** (38 connections) — `natives/rapier/src/lib.rs`
- **algo.rs** (17 connections) — `natives/rapier/src/algo.rs`
- **ChunkSection** (15 connections) — `natives/marten/src/level.rs`
- **pack_section_pos()** (13 connections) — `natives/rapier/src/scene.rs`
- **VoxelColliderMap** (11 connections) — `natives/rapier/src/voxel_collider.rs`
- **get_overlapping_nodes()** (10 connections) — `natives/rapier/src/algo.rs`
- **ChunkAccess** (10 connections) — `natives/rapier/src/scene.rs`
- **ChartData** (9 connections) — `natives/rapier/src/scene.rs`
- **BlockState** (8 connections) — `natives/marten/src/level.rs`
- **.set_local_bounds()** (8 connections) — `natives/rapier/src/lib.rs`
- **.insert_block()** (6 connections) — `natives/rapier/src/lib.rs`
- **.insert_chunk()** (5 connections) — `natives/rapier/src/lib.rs`
- **ChunkMap** (5 connections) — `natives/rapier/src/scene.rs`
- **.new()** (4 connections) — `natives/rapier/src/lib.rs`
- **.get_block()** (3 connections) — `natives/marten/src/level.rs`
- **.get_index()** (3 connections) — `natives/marten/src/level.rs`
- **.set_block()** (3 connections) — `natives/marten/src/level.rs`
- **IVec3** (3 connections)
- **.get_chunk()** (3 connections) — `natives/rapier/src/lib.rs`
- **.get_chunk_mut()** (3 connections) — `natives/rapier/src/lib.rs`
- **.has_own_chunks()** (3 connections) — `natives/rapier/src/lib.rs`
- **DVec3** (3 connections)
- **IVec3** (3 connections)
- **.get_chunk()** (3 connections) — `natives/rapier/src/scene.rs`
- **.get_chunk_mut()** (3 connections) — `natives/rapier/src/scene.rs`
- *... and 18 more nodes in this community*

## Relationships

- [Корневой JNI-интерфейс нативной библиотеки Rapier (lib.rs)](Корневой_JNI-интерфейс_нативной_библиотеки_Rapier_lib.rs.md) (24 shared connections)
- [Ядро геометрии и узкой фазы Rapier (ColliderSet, NarrowPhase)](Ядро_геометрии_и_узкой_фазы_Rapier_ColliderSet,_NarrowPhase.md) (10 shared connections)
- [Нативная фильтрация контактов по кускам в Rust (hooks.rs, LevelCollider)](Нативная_фильтрация_контактов_по_кускам_в_Rust_hooks.rs,_LevelCollider.md) (10 shared connections)
- [Нативные кинематические коллайдеры контрапций (contraptions.rs)](Нативные_кинематические_коллайдеры_контрапций_contraptions.rs.md) (7 shared connections)
- [Октодерево воксельного коллайдера Marten (SubLevelOctree)](Октодерево_воксельного_коллайдера_Marten_SubLevelOctree.md) (6 shared connections)
- [Твёрдые тела, плавучесть и CCD в Rapier (RigidBody)](Твёрдые_тела,_плавучесть_и_CCD_в_Rapier_RigidBody.md) (6 shared connections)
- [Диспетчер пар столкновений кораблей и террайна (dispatcher.rs)](Диспетчер_пар_столкновений_кораблей_и_террайна_dispatcher.rs.md) (6 shared connections)
- [Группы карт измерений Атласа в нативах (ChartId, groups.rs)](Группы_карт_измерений_Атласа_в_нативах_ChartId,_groups.rs.md) (5 shared connections)
- [Коллайдеры, верёвочные связи и транспорт Rapier](Коллайдеры,_верёвочные_связи_и_транспорт_Rapier.md) (3 shared connections)
- [Настройка частоты солвера и воксельных коллайдеров (voxel_collider.rs)](Настройка_частоты_солвера_и_воксельных_коллайдеров_voxel_collider.rs.md) (2 shared connections)
- [Скорости, массы тел и PID-регуляторы Rapier](Скорости,_массы_тел_и_PID-регуляторы_Rapier.md) (1 shared connections)
- [Нативное расширение кусков и апертур ABI 10 (ipl_ext.rs)](Нативное_расширение_кусков_и_апертур_ABI_10_ipl_ext.rs.md) (1 shared connections)

## Source Files

- `natives/marten/src/level.rs`
- `natives/rapier/src/algo.rs`
- `natives/rapier/src/lib.rs`
- `natives/rapier/src/scene.rs`
- `natives/rapier/src/voxel_collider.rs`

## Audit Trail

- EXTRACTED: 137 (89%)
- INFERRED: 17 (11%)
- AMBIGUOUS: 0 (0%)

---

*Part of the graphify knowledge wiki. See [index](index.md) to navigate.*