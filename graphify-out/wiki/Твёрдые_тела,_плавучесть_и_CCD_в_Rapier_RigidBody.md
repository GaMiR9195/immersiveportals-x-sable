# Твёрдые тела, плавучесть и CCD в Rapier (RigidBody)

> 174 nodes · cohesion 0.02

## Key Concepts

- **RigidBody** (146 connections) — `natives/engine/rapier/src/dynamics/rigid_body.rs`
- **RigidBodyBuilder** (58 connections) — `natives/engine/rapier/src/dynamics/rigid_body.rs`
- **RigidBodyType** (29 connections) — `natives/engine/rapier/src/dynamics/rigid_body_components.rs`
- **.wake_up()** (23 connections) — `natives/engine/rapier/src/dynamics/rigid_body.rs`
- **RigidBodyActivation** (20 connections) — `natives/engine/rapier/src/dynamics/rigid_body_components.rs`
- **Vector** (20 connections)
- **find_collision_pairs()** (14 connections) — `natives/rapier/src/algo.rs`
- **buoyancy.rs** (14 connections) — `natives/rapier/src/buoyancy.rs`
- **TOIEntry** (12 connections) — `natives/engine/rapier/src/dynamics/ccd/toi_entry.rs`
- **.is_dynamic_or_kinematic()** (12 connections) — `natives/engine/rapier/src/dynamics/rigid_body.rs`
- **toi_entry.rs** (9 connections) — `natives/engine/rapier/src/dynamics/ccd/toi_entry.rs`
- **.update_world_mass_properties()** (9 connections) — `natives/engine/rapier/src/dynamics/rigid_body.rs`
- **.recompute_mass_properties_from_colliders()** (8 connections) — `natives/engine/rapier/src/dynamics/rigid_body_components.rs`
- **.build()** (8 connections) — `natives/engine/rapier/src/dynamics/rigid_body.rs`
- **AngVector** (8 connections)
- **SleepRootState** (7 connections) — `natives/engine/rapier/src/dynamics/rigid_body_components.rs`
- **compute_buoyancy()** (7 connections) — `natives/rapier/src/buoyancy.rs`
- **do_drag()** (7 connections) — `natives/rapier/src/buoyancy.rs`
- **.try_from_colliders()** (6 connections) — `natives/engine/rapier/src/dynamics/ccd/toi_entry.rs`
- **.active()** (6 connections) — `natives/engine/rapier/src/dynamics/rigid_body_components.rs`
- **.update_world_mass_properties()** (6 connections) — `natives/engine/rapier/src/dynamics/rigid_body_components.rs`
- **.do_set_additional_mass_properties()** (6 connections) — `natives/engine/rapier/src/dynamics/rigid_body.rs`
- **.new()** (6 connections) — `natives/engine/rapier/src/dynamics/rigid_body.rs`
- **do_float()** (6 connections) — `natives/rapier/src/buoyancy.rs`
- **.new()** (5 connections) — `natives/engine/rapier/src/dynamics/ccd/toi_entry.rs`
- *... and 149 more nodes in this community*

## Relationships

- [Коллайдеры, верёвочные связи и транспорт Rapier](Коллайдеры,_верёвочные_связи_и_транспорт_Rapier.md) (53 shared connections)
- [Математика вращений и трения контактов Rapier](Математика_вращений_и_трения_контактов_Rapier.md) (28 shared connections)
- [Ядро геометрии и узкой фазы Rapier (ColliderSet, NarrowPhase)](Ядро_геометрии_и_узкой_фазы_Rapier_ColliderSet,_NarrowPhase.md) (27 shared connections)
- [Скорости, массы тел и PID-регуляторы Rapier](Скорости,_массы_тел_и_PID-регуляторы_Rapier.md) (20 shared connections)
- [Пайплайн пространственных запросов и контроллер персонажа Rapier](Пайплайн_пространственных_запросов_и_контроллер_персонажа_Rapier.md) (19 shared connections)
- [Сцены физики и активные воксельные коллайдеры (scene.rs)](Сцены_физики_и_активные_воксельные_коллайдеры_scene.rs.md) (6 shared connections)
- [Островной солвер и ограничения контактов Rapier](Островной_солвер_и_ограничения_контактов_Rapier.md) (5 shared connections)
- [Нативные кинематические коллайдеры контрапций (contraptions.rs)](Нативные_кинематические_коллайдеры_контрапций_contraptions.rs.md) (5 shared connections)
- [Построители ограничений джойнтов солвера Rapier](Построители_ограничений_джойнтов_солвера_Rapier.md) (4 shared connections)
- [Многозвенные механизмы и инверсная кинематика Rapier (Multibody)](Многозвенные_механизмы_и_инверсная_кинематика_Rapier_Multibody.md) (4 shared connections)
- [Корневой JNI-интерфейс нативной библиотеки Rapier (lib.rs)](Корневой_JNI-интерфейс_нативной_библиотеки_Rapier_lib.rs.md) (3 shared connections)
- [Отладочный рендер физической сцены Rapier](Отладочный_рендер_физической_сцены_Rapier.md) (2 shared connections)

## Source Files

- `natives/engine/rapier/src/dynamics/ccd/mod.rs`
- `natives/engine/rapier/src/dynamics/ccd/toi_entry.rs`
- `natives/engine/rapier/src/dynamics/rigid_body.rs`
- `natives/engine/rapier/src/dynamics/rigid_body_components.rs`
- `natives/engine/rapier/src/dynamics/solver/solver_body.rs`
- `natives/rapier/src/algo.rs`
- `natives/rapier/src/buoyancy.rs`

## Audit Trail

- EXTRACTED: 474 (97%)
- INFERRED: 16 (3%)
- AMBIGUOUS: 0 (0%)

---

*Part of the graphify knowledge wiki. See [index](index.md) to navigate.*