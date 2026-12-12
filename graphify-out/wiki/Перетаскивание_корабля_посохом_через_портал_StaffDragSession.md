# Перетаскивание корабля посохом через портал (StaffDragSession)

> 56 nodes · cohesion 0.06

## Key Concepts

- **StaffDragSessionMixin.java** (36 connections) — `src/main/java/ipl/sable/mixin/StaffDragSessionMixin.java`
- **org.spongepowered.asm.mixin.injection.ModifyVariable** (24 connections)
- **StaffServerHandlerMixin.java** (24 connections) — `src/main/java/ipl/sable/mixin/StaffServerHandlerMixin.java`
- **org.joml.Vector3dc** (20 connections)
- **CompanionProjectOutMixin.java** (20 connections) — `src/main/java/ipl/sable/mixin/CompanionProjectOutMixin.java`
- **StaffDragSessionMixin** (18 connections) — `src/main/java/ipl/sable/mixin/StaffDragSessionMixin.java`
- **IplStaffDragSessionControl** (13 connections) — `src/main/java/ipl/sable/duck/IplStaffDragSessionControl.java`
- **EntityCollisionInfoMixin.java** (10 connections) — `src/main/java/ipl/sable/mixin/EntityCollisionInfoMixin.java`
- **StaffServerHandlerMixin** (10 connections) — `src/main/java/ipl/sable/mixin/StaffServerHandlerMixin.java`
- **CompanionProjectOutMixin** (8 connections) — `src/main/java/ipl/sable/mixin/CompanionProjectOutMixin.java`
- **.ipl$remapToPiece()** (8 connections) — `src/main/java/ipl/sable/mixin/CompanionProjectOutMixin.java`
- **.physicsTick()** (8 connections) — `src/main/java/ipl/sable/mixin/StaffDragSessionMixin.java`
- **.ipl$remapToPieceVec()** (7 connections) — `src/main/java/ipl/sable/mixin/CompanionProjectOutMixin.java`
- **.ipl$session()** (7 connections) — `src/main/java/ipl/sable/mixin/StaffServerHandlerMixin.java`
- **MixinRenderSystem_Fog.java** (7 connections) — `src/main/java/qouteall/imm_ptl/core/mixin/client/render/MixinRenderSystem_Fog.java`
- **org.joml.Quaterniondc** (6 connections)
- **.ipl$frameAwareDistance()** (6 connections) — `src/main/java/ipl/sable/mixin/CompanionProjectOutMixin.java`
- **Override** (6 connections)
- **.ipl$rebindBody()** (6 connections) — `src/main/java/ipl/sable/mixin/StaffDragSessionMixin.java`
- **.ipl$reframeAfterTransit()** (6 connections) — `src/main/java/ipl/sable/mixin/StaffDragSessionMixin.java`
- **.ipl$removeConstraint()** (6 connections) — `src/main/java/ipl/sable/mixin/StaffDragSessionMixin.java`
- **.ipl$setMotorFrame()** (6 connections) — `src/main/java/ipl/sable/mixin/StaffDragSessionMixin.java`
- **.ipl$beginFrame()** (6 connections) — `src/main/java/ipl/sable/mixin/StaffServerHandlerMixin.java`
- **.ipl$compensateMovedPlot()** (6 connections) — `src/main/java/ipl/sable/mixin/StaffServerHandlerMixin.java`
- **.ipl$endFrame()** (6 connections) — `src/main/java/ipl/sable/mixin/StaffServerHandlerMixin.java`
- *... and 31 more nodes in this community*

## Relationships

- [Инъекции миксинов рендера, сборки и совместимости](Инъекции_миксинов_рендера,_сборки_и_совместимости.md) (39 shared connections)
- [Вспомогательные структуры и диагностика IPSable](Вспомогательные_структуры_и_диагностика_IPSable.md) (22 shared connections)
- [Цепочка захвата посоха при флипе корабля (IplGrabChain)](Цепочка_захвата_посоха_при_флипе_корабля_IplGrabChain.md) (14 shared connections)
- [Клиентские хуки Minecraft, сети и частиц](Клиентские_хуки_Minecraft,_сети_и_частиц.md) (14 shared connections)
- [Состояние портала и динамическая телепортация](Состояние_портала_и_динамическая_телепортация.md) (10 shared connections)
- [Матрицы камеры и обёртки рендера (GameRenderer, Staff)](Матрицы_камеры_и_обёртки_рендера_GameRenderer,_Staff.md) (9 shared connections)
- [Сущность портала, зеркала и флип корабля (Portal, IplShipFlip)](Сущность_портала,_зеркала_и_флип_корабля_Portal,_IplShipFlip.md) (6 shared connections)
- [Трекер истории кусков и протяжка проёмов (IplPieceTracker)](Трекер_истории_кусков_и_протяжка_проёмов_IplPieceTracker.md) (6 shared connections)
- [Проходы отрисовки проекций и трекинг кораблей (LevelRendererProjection)](Проходы_отрисовки_проекций_и_трекинг_кораблей_LevelRendererProjection.md) (5 shared connections)
- [Управление измерениями и глобальные порталы IP](Управление_измерениями_и_глобальные_порталы_IP.md) (5 shared connections)
- [Синхронный шаг физики Атласа и сплайс пересечений (IplFusedStep)](Синхронный_шаг_физики_Атласа_и_сплайс_пересечений_IplFusedStep.md) (5 shared connections)
- [Перенаправление сетевых пакетов по измерениям (PacketRedirection)](Перенаправление_сетевых_пакетов_по_измерениям_PacketRedirection.md) (4 shared connections)

## Source Files

- `src/main/java/ipl/sable/duck/IplStaffDragSessionControl.java`
- `src/main/java/ipl/sable/mixin/CompanionProjectOutMixin.java`
- `src/main/java/ipl/sable/mixin/EntityCollisionInfoMixin.java`
- `src/main/java/ipl/sable/mixin/RapierConstraintHandleAccessor.java`
- `src/main/java/ipl/sable/mixin/StaffDragSessionMixin.java`
- `src/main/java/ipl/sable/mixin/StaffServerHandlerAccessor.java`
- `src/main/java/ipl/sable/mixin/StaffServerHandlerMixin.java`
- `src/main/java/qouteall/imm_ptl/core/mixin/client/render/MixinLevelRenderer.java`
- `src/main/java/qouteall/imm_ptl/core/mixin/client/render/MixinLevelRenderer_ForceMainThreadRebuild.java`
- `src/main/java/qouteall/imm_ptl/core/mixin/client/render/MixinRenderSystem_Fog.java`
- `src/main/java/qouteall/imm_ptl/core/render/ForceMainThreadRebuild.java`
- `src/main/java/qouteall/imm_ptl/core/render/MyRenderHelper.java`

## Audit Trail

- EXTRACTED: 278 (96%)
- INFERRED: 12 (4%)
- AMBIGUOUS: 0 (0%)

---

*Part of the graphify knowledge wiki. See [index](index.md) to navigate.*