# Синхронный шаг физики Атласа и сплайс пересечений (IplFusedStep)

> 51 nodes · cohesion 0.08

## Key Concepts

- **CompanionIntersectMixin.java** (35 connections) — `src/main/java/ipl/sable/mixin/CompanionIntersectMixin.java`
- **IplFusedStep.java** (26 connections) — `src/main/java/ipl/sable/atlas/IplFusedStep.java`
- **dev.ryanhcode.sable.api.sublevel.ServerSubLevelContainer** (22 connections)
- **IplFusedStep** (20 connections) — `src/main/java/ipl/sable/atlas/IplFusedStep.java`
- **ChunkTicketManagerMixin.java** (20 connections) — `src/main/java/ipl/sable/mixin/ChunkTicketManagerMixin.java`
- **PhysicsSystemMixin.java** (17 connections) — `src/main/java/ipl/sable/mixin/PhysicsSystemMixin.java`
- **dev.ryanhcode.sable.sublevel.system.SubLevelPhysicsSystem** (15 connections)
- **ClientSubLevel.java** (12 connections) — `tests/render/fixtures/dev/ryanhcode/sable/sublevel/ClientSubLevel.java`
- **.driveFused()** (11 connections) — `src/main/java/ipl/sable/atlas/IplFusedStep.java`
- **.ipl$ticketProjectionTerrain()** (11 connections) — `src/main/java/ipl/sable/mixin/ChunkTicketManagerMixin.java`
- **PhysicsSystemAccessor.java** (10 connections) — `src/main/java/ipl/sable/mixin/PhysicsSystemAccessor.java`
- **PhysicsSystemMixin** (10 connections) — `src/main/java/ipl/sable/mixin/PhysicsSystemMixin.java`
- **Participant** (9 connections) — `src/main/java/ipl/sable/atlas/IplFusedStep.java`
- **CompanionIntersectMixin** (8 connections) — `src/main/java/ipl/sable/mixin/CompanionIntersectMixin.java`
- **PhysicsSystemAccessor** (8 connections) — `src/main/java/ipl/sable/mixin/PhysicsSystemAccessor.java`
- **.onTickPipelinePhysics()** (7 connections) — `src/main/java/ipl/sable/atlas/IplFusedStep.java`
- **.sampleTransit()** (7 connections) — `src/main/java/ipl/sable/atlas/IplFusedStep.java`
- **.addTicket()** (7 connections) — `src/main/java/ipl/sable/mixin/ChunkTicketManagerMixin.java`
- **IplPhysicsStepClock** (6 connections) — `src/main/java/ipl/sable/duck/IplPhysicsStepClock.java`
- **.ipl$velocityFromOwningContainer()** (6 connections) — `src/main/java/ipl/sable/mixin/CompanionIntersectMixin.java`
- **dev.ryanhcode.sable.api.physics.PhysicsPipeline** (5 connections)
- **.postSubstepPhases()** (5 connections) — `src/main/java/ipl/sable/atlas/IplFusedStep.java`
- **.steppedThisTick()** (5 connections) — `src/main/java/ipl/sable/atlas/IplFusedStep.java`
- **ChunkTicketManagerMixin** (5 connections) — `src/main/java/ipl/sable/mixin/ChunkTicketManagerMixin.java`
- **.ipl$afterStockStep()** (5 connections) — `src/main/java/ipl/sable/mixin/PhysicsSystemMixin.java`
- *... and 26 more nodes in this community*

## Relationships

- [Вспомогательные структуры и диагностика IPSable](Вспомогательные_структуры_и_диагностика_IPSable.md) (28 shared connections)
- [Инъекции миксинов рендера, сборки и совместимости](Инъекции_миксинов_рендера,_сборки_и_совместимости.md) (21 shared connections)
- [Клиентские хуки Minecraft, сети и частиц](Клиентские_хуки_Minecraft,_сети_и_частиц.md) (11 shared connections)
- [Матрицы камеры и обёртки рендера (GameRenderer, Staff)](Матрицы_камеры_и_обёртки_рендера_GameRenderer,_Staff.md) (10 shared connections)
- [Отображение поз проекций корабля (IplStraddlePoseMap)](Отображение_поз_проекций_корабля_IplStraddlePoseMap.md) (9 shared connections)
- [Контроллер перехода, сцены Атласа и JNI-мост (IplTransitController)](Контроллер_перехода,_сцены_Атласа_и_JNI-мост_IplTransitController.md) (8 shared connections)
- [Порталы мирового зацикливания (WorldWrappingPortal)](Порталы_мирового_зацикливания_WorldWrappingPortal.md) (7 shared connections)
- [Перетаскивание корабля посохом через портал (StaffDragSession)](Перетаскивание_корабля_посохом_через_портал_StaffDragSession.md) (5 shared connections)
- [Кватернионы и привязка порталов к кораблям (IplShipPortalAnchor)](Кватернионы_и_привязка_порталов_к_кораблям_IplShipPortalAnchor.md) (5 shared connections)
- [Базовые утилиты и ядро Immersive Portals (Helper, McHelper)](Базовые_утилиты_и_ядро_Immersive_Portals_Helper,_McHelper.md) (4 shared connections)
- [Миксины пайплайна Rapier3D и перехват констрейнтов](Миксины_пайплайна_Rapier3D_и_перехват_констрейнтов.md) (4 shared connections)
- [Обрезка коллизий сущностей и контрапций по плоскости проёма](Обрезка_коллизий_сущностей_и_контрапций_по_плоскости_проёма.md) (4 shared connections)

## Source Files

- `src/main/java/ipl/sable/atlas/IplFusedStep.java`
- `src/main/java/ipl/sable/duck/IplPhysicsStepClock.java`
- `src/main/java/ipl/sable/mixin/ChunkTicketManagerMixin.java`
- `src/main/java/ipl/sable/mixin/CompanionIntersectMixin.java`
- `src/main/java/ipl/sable/mixin/PhysicsSystemAccessor.java`
- `src/main/java/ipl/sable/mixin/PhysicsSystemMixin.java`
- `src/main/java/ipl/sable/transit/IplAtlasStraddleSession.java`
- `tests/render/fixtures/dev/ryanhcode/sable/sublevel/ClientSubLevel.java`

## Audit Trail

- EXTRACTED: 251 (97%)
- INFERRED: 8 (3%)
- AMBIGUOUS: 0 (0%)

---

*Part of the graphify knowledge wiki. See [index](index.md) to navigate.*