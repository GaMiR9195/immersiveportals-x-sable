# Скорости, массы тел и PID-регуляторы Rapier

> 91 nodes · cohesion 0.04

## Key Concepts

- **RigidBodyVelocity** (32 connections) — `natives/engine/rapier/src/dynamics/rigid_body_components.rs`
- **RigidBodyVelocity<Real>** (29 connections) — `natives/engine/rapier/src/dynamics/rigid_body_components.rs`
- **RigidBodyMassProps** (24 connections) — `natives/engine/rapier/src/dynamics/rigid_body_components.rs`
- **Vector** (16 connections)
- **PidController** (15 connections) — `natives/engine/rapier/src/control/pid_controller.rs`
- **PdController** (14 connections) — `natives/engine/rapier/src/control/pid_controller.rs`
- **pid_controller.rs** (12 connections) — `natives/engine/rapier/src/control/pid_controller.rs`
- **RigidBodyForces** (12 connections) — `natives/engine/rapier/src/dynamics/rigid_body_components.rs`
- **PdErrors** (11 connections) — `natives/engine/rapier/src/control/pid_controller.rs`
- **RigidBodyPosition** (11 connections) — `natives/engine/rapier/src/dynamics/rigid_body_components.rs`
- **.rigid_body_correction()** (8 connections) — `natives/engine/rapier/src/control/pid_controller.rs`
- **.rigid_body_correction()** (8 connections) — `natives/engine/rapier/src/control/pid_controller.rs`
- **MultibodyWorkspace** (8 connections) — `natives/engine/rapier/src/dynamics/joint/multibody_joint/multibody_workspace.rs`
- **RigidBodyCcd** (8 connections) — `natives/engine/rapier/src/dynamics/rigid_body_components.rs`
- **.correction()** (7 connections) — `natives/engine/rapier/src/control/pid_controller.rs`
- **.correction()** (7 connections) — `natives/engine/rapier/src/control/pid_controller.rs`
- **AngVector** (7 connections)
- **Vector** (7 connections)
- **AxesMask** (7 connections) — `natives/engine/rapier/src/dynamics/rigid_body_components.rs`
- **.integrate_forces_and_velocities()** (7 connections) — `natives/engine/rapier/src/dynamics/rigid_body_components.rs`
- **.angular_rigid_body_correction()** (6 connections) — `natives/engine/rapier/src/control/pid_controller.rs`
- **.integrate()** (6 connections) — `natives/engine/rapier/src/dynamics/rigid_body_components.rs`
- **.interpolate_velocity()** (6 connections) — `natives/engine/rapier/src/dynamics/rigid_body_components.rs`
- **.angular_rigid_body_correction()** (5 connections) — `natives/engine/rapier/src/control/pid_controller.rs`
- **.new()** (5 connections) — `natives/engine/rapier/src/control/pid_controller.rs`
- *... and 66 more nodes in this community*

## Relationships

- [Коллайдеры, верёвочные связи и транспорт Rapier](Коллайдеры,_верёвочные_связи_и_транспорт_Rapier.md) (34 shared connections)
- [Математика вращений и трения контактов Rapier](Математика_вращений_и_трения_контактов_Rapier.md) (30 shared connections)
- [Твёрдые тела, плавучесть и CCD в Rapier (RigidBody)](Твёрдые_тела,_плавучесть_и_CCD_в_Rapier_RigidBody.md) (20 shared connections)
- [Пайплайн пространственных запросов и контроллер персонажа Rapier](Пайплайн_пространственных_запросов_и_контроллер_персонажа_Rapier.md) (9 shared connections)
- [Многозвенные механизмы и инверсная кинематика Rapier (Multibody)](Многозвенные_механизмы_и_инверсная_кинематика_Rapier_Multibody.md) (6 shared connections)
- [Построители ограничений джойнтов солвера Rapier](Построители_ограничений_джойнтов_солвера_Rapier.md) (3 shared connections)
- [Островной солвер и ограничения контактов Rapier](Островной_солвер_и_ограничения_контактов_Rapier.md) (2 shared connections)
- [Нативные кинематические коллайдеры контрапций (contraptions.rs)](Нативные_кинематические_коллайдеры_контрапций_contraptions.rs.md) (1 shared connections)
- [Сцены физики и активные воксельные коллайдеры (scene.rs)](Сцены_физики_и_активные_воксельные_коллайдеры_scene.rs.md) (1 shared connections)

## Source Files

- `natives/engine/rapier/src/control/pid_controller.rs`
- `natives/engine/rapier/src/dynamics/joint/multibody_joint/multibody_workspace.rs`
- `natives/engine/rapier/src/dynamics/rigid_body.rs`
- `natives/engine/rapier/src/dynamics/rigid_body_components.rs`

## Audit Trail

- EXTRACTED: 276 (99%)
- INFERRED: 3 (1%)
- AMBIGUOUS: 0 (0%)

---

*Part of the graphify knowledge wiki. See [index](index.md) to navigate.*