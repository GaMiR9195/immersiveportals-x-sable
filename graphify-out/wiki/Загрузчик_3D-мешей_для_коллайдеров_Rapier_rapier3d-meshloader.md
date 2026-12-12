# Загрузчик 3D-мешей для коллайдеров Rapier (rapier3d-meshloader)

> 27 nodes · cohesion 0.13

## Key Concepts

- **MeshConverter** (17 connections) — `natives/engine/rapier/src/geometry/mesh_converter.rs`
- **rapier3d-meshloader/src/lib.rs** (11 connections) — `natives/engine/rapier/crates/rapier3d-meshloader/src/lib.rs`
- **mesh_converter.rs** (11 connections) — `natives/engine/rapier/src/geometry/mesh_converter.rs`
- **MeshConverterError** (11 connections) — `natives/engine/rapier/src/geometry/mesh_converter.rs`
- **load_from_raw_mesh()** (8 connections) — `natives/engine/rapier/crates/rapier3d-meshloader/src/lib.rs`
- **load_from_path()** (7 connections) — `natives/engine/rapier/crates/rapier3d-meshloader/src/lib.rs`
- **LoadedShape** (5 connections) — `natives/engine/rapier/crates/rapier3d-meshloader/src/lib.rs`
- **MeshLoaderError** (5 connections) — `natives/engine/rapier/crates/rapier3d-meshloader/src/lib.rs`
- **.convert()** (5 connections) — `natives/engine/rapier/src/geometry/mesh_converter.rs`
- **Mesh** (3 connections)
- **SharedShape** (3 connections)
- **Vector** (3 connections)
- **SharedShape** (2 connections)
- **TriMeshFlags** (2 connections)
- **Vector** (2 connections)
- **VHACDParameters** (2 connections)
- **bounding_volume** (1 connections)
- **Io** (1 connections) — `natives/engine/rapier/crates/rapier3d-meshloader/src/lib.rs`
- **MeshConverter** (1 connections) — `natives/engine/rapier/crates/rapier3d-meshloader/src/lib.rs`
- **Aabb** (1 connections) — `natives/engine/rapier/src/geometry/mesh_converter.rs`
- **ConvexDecomposition** (1 connections) — `natives/engine/rapier/src/geometry/mesh_converter.rs`
- **ConvexDecompositionWithParams** (1 connections) — `natives/engine/rapier/src/geometry/mesh_converter.rs`
- **ConvexHull** (1 connections) — `natives/engine/rapier/src/geometry/mesh_converter.rs`
- **Obb** (1 connections) — `natives/engine/rapier/src/geometry/mesh_converter.rs`
- **TriMesh** (1 connections) — `natives/engine/rapier/src/geometry/mesh_converter.rs`
- *... and 2 more nodes in this community*

## Relationships

- [Коллайдеры, верёвочные связи и транспорт Rapier](Коллайдеры,_верёвочные_связи_и_транспорт_Rapier.md) (6 shared connections)
- [Пайплайн пространственных запросов и контроллер персонажа Rapier](Пайплайн_пространственных_запросов_и_контроллер_персонажа_Rapier.md) (5 shared connections)
- [Ядро геометрии и узкой фазы Rapier (ColliderSet, NarrowPhase)](Ядро_геометрии_и_узкой_фазы_Rapier_ColliderSet,_NarrowPhase.md) (2 shared connections)
- [Базовые утилиты и ядро Immersive Portals (Helper, McHelper)](Базовые_утилиты_и_ядро_Immersive_Portals_Helper,_McHelper.md) (1 shared connections)
- [Островной солвер и ограничения контактов Rapier](Островной_солвер_и_ограничения_контактов_Rapier.md) (1 shared connections)
- [Отладочный рендер физической сцены Rapier](Отладочный_рендер_физической_сцены_Rapier.md) (1 shared connections)

## Source Files

- `natives/engine/rapier/crates/rapier3d-meshloader/src/lib.rs`
- `natives/engine/rapier/src/geometry/mesh_converter.rs`

## Audit Trail

- EXTRACTED: 49 (79%)
- INFERRED: 13 (21%)
- AMBIGUOUS: 0 (0%)

---

*Part of the graphify knowledge wiki. See [index](index.md) to navigate.*