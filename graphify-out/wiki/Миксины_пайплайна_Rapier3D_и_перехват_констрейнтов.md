# Миксины пайплайна Rapier3D и перехват констрейнтов

> 42 nodes · cohesion 0.08

## Key Concepts

- **org.spongepowered.asm.mixin.gen.Invoker** (32 connections)
- **Rapier3DMixin.java** (21 connections) — `src/main/java/ipl/sable/mixin/Rapier3DMixin.java`
- **RapierPipelineMixin.java** (21 connections) — `src/main/java/ipl/sable/mixin/RapierPipelineMixin.java`
- **dev.ryanhcode.sable.api.sublevel.KinematicContraption** (11 connections)
- **Rapier3DInvoker** (9 connections) — `src/main/java/ipl/sable/mixin/Rapier3DInvoker.java`
- **RapierPipelineAccessor.java** (9 connections) — `src/main/java/ipl/sable/mixin/RapierPipelineAccessor.java`
- **RapierPipelineMixin** (9 connections) — `src/main/java/ipl/sable/mixin/RapierPipelineMixin.java`
- **RapierPipelineAccessor** (8 connections) — `src/main/java/ipl/sable/mixin/RapierPipelineAccessor.java`
- **dev.ryanhcode.sable.api.physics.constraint.PhysicsConstraintHandle** (7 connections)
- **.ipl$linkConstraint()** (7 connections) — `src/main/java/ipl/sable/mixin/RapierPipelineMixin.java`
- **dev.ryanhcode.sable.physics.impl.rapier.RapierPhysicsPipeline** (6 connections)
- **.onConstraint()** (6 connections) — `src/main/java/ipl/sable/transit/IplLinks.java`
- **Rapier3DInvoker.java** (5 connections) — `src/main/java/ipl/sable/mixin/Rapier3DInvoker.java`
- **.ipl$contraptionPose()** (5 connections) — `src/main/java/ipl/sable/mixin/RapierPipelineMixin.java`
- **.ipl$forgetContraption()** (5 connections) — `src/main/java/ipl/sable/mixin/RapierPipelineMixin.java`
- **.ipl$trackContraption()** (5 connections) — `src/main/java/ipl/sable/mixin/RapierPipelineMixin.java`
- **dev.ryanhcode.sable.api.physics.constraint.PhysicsConstraintConfiguration** (4 connections)
- **dev.ryanhcode.sable.api.physics.PhysicsPipelineBody** (4 connections)
- **dev.ryanhcode.sable.physics.impl.rapier.Rapier3D** (4 connections)
- **.ipl$scene()** (4 connections) — `src/main/java/ipl/sable/mixin/RapierPipelineAccessor.java`
- **.ipl$sceneHandle()** (4 connections) — `src/main/java/ipl/sable/mixin/RapierPipelineAccessor.java`
- **.onNativeAdded()** (4 connections) — `src/main/java/ipl/sable/transit/IplContraptionMaterial.java`
- **Joint** (4 connections) — `src/main/java/ipl/sable/transit/IplLinks.java`
- **.ipl$colliderBakery()** (3 connections) — `src/main/java/ipl/sable/mixin/RapierPipelineAccessor.java`
- **.onNativePose()** (3 connections) — `src/main/java/ipl/sable/transit/IplContraptionMaterial.java`
- *... and 17 more nodes in this community*

## Relationships

- [Инъекции миксинов рендера, сборки и совместимости](Инъекции_миксинов_рендера,_сборки_и_совместимости.md) (22 shared connections)
- [Вспомогательные структуры и диагностика IPSable](Вспомогательные_структуры_и_диагностика_IPSable.md) (14 shared connections)
- [Клиентские хуки Minecraft, сети и частиц](Клиентские_хуки_Minecraft,_сети_и_частиц.md) (9 shared connections)
- [Повоксельная карта кусков и материал контрапций (IplPieceMap)](Повоксельная_карта_кусков_и_материал_контрапций_IplPieceMap.md) (8 shared connections)
- [Матрицы камеры и обёртки рендера (GameRenderer, Staff)](Матрицы_камеры_и_обёртки_рендера_GameRenderer,_Staff.md) (6 shared connections)
- [Генератор парящих островов (NormalSkylandGenerator)](Генератор_парящих_островов_NormalSkylandGenerator.md) (5 shared connections)
- [Контроллер перехода, сцены Атласа и JNI-мост (IplTransitController)](Контроллер_перехода,_сцены_Атласа_и_JNI-мост_IplTransitController.md) (4 shared connections)
- [Синхронный шаг физики Атласа и сплайс пересечений (IplFusedStep)](Синхронный_шаг_физики_Атласа_и_сплайс_пересечений_IplFusedStep.md) (4 shared connections)
- [Трекеры сущностей и карты чанков сервера (MixinTrackedEntity)](Трекеры_сущностей_и_карты_чанков_сервера_MixinTrackedEntity.md) (4 shared connections)
- [Аксессоры часов интерполяции, луча посоха и масс](Аксессоры_часов_интерполяции,_луча_посоха_и_масс.md) (4 shared connections)
- [Перетаскивание корабля посохом через портал (StaffDragSession)](Перетаскивание_корабля_посохом_через_портал_StaffDragSession.md) (3 shared connections)
- [Переключение миров при рендере и буферы (MixinLevelRenderer)](Переключение_миров_при_рендере_и_буферы_MixinLevelRenderer.md) (3 shared connections)

## Source Files

- `src/main/java/ipl/sable/mixin/Rapier3DInvoker.java`
- `src/main/java/ipl/sable/mixin/Rapier3DMixin.java`
- `src/main/java/ipl/sable/mixin/RapierPipelineAccessor.java`
- `src/main/java/ipl/sable/mixin/RapierPipelineMixin.java`
- `src/main/java/ipl/sable/transit/IplContraptionMaterial.java`
- `src/main/java/ipl/sable/transit/IplLinks.java`

## Audit Trail

- EXTRACTED: 161 (98%)
- INFERRED: 3 (2%)
- AMBIGUOUS: 0 (0%)

---

*Part of the graphify knowledge wiki. See [index](index.md) to navigate.*