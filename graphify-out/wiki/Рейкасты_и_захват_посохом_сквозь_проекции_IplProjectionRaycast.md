# Рейкасты и захват посохом сквозь проекции (IplProjectionRaycast)

> 63 nodes · cohesion 0.06

## Key Concepts

- **net.minecraft.world.phys.BlockHitResult** (37 connections)
- **IplStraddleStaffPick** (31 connections) — `src/main/java/ipl/sable/client/IplStraddleStaffPick.java`
- **net.minecraft.world.level.ClipContext** (26 connections)
- **net.minecraft.world.phys.HitResult** (22 connections)
- **PortalPlaceholderBlock.java** (22 connections) — `src/main/java/qouteall/imm_ptl/core/portal/PortalPlaceholderBlock.java`
- **IplProjectionRaycast** (16 connections) — `src/main/java/ipl/sable/transit/IplProjectionRaycast.java`
- **Plan** (16 connections) — `src/main/java/ipl/sable/transit/IplProjectionRaycast.java`
- **.ipl$portalPick()** (13 connections) — `src/main/java/ipl/sable/mixin/client/StaffClientHandlerMixin.java`
- **.pickThroughPortals()** (12 connections) — `src/main/java/ipl/sable/client/IplStraddleStaffPick.java`
- **.visibleHit()** (12 connections) — `src/main/java/ipl/sable/client/IplStraddleStaffPick.java`
- **PortalCameraClip** (12 connections) — `src/main/java/qouteall/imm_ptl/core/render/PortalCameraClip.java`
- **.mapStaffRenderPose()** (10 connections) — `src/main/java/ipl/sable/client/IplStraddleStaffPick.java`
- **PortalTarget** (10 connections) — `src/main/java/ipl/sable/client/IplStraddleStaffPick.java`
- **.clip()** (9 connections) — `src/main/java/qouteall/imm_ptl/core/render/PortalCameraClip.java`
- **.getHitSubLevel()** (8 connections) — `src/main/java/ipl/sable/client/IplStraddleStaffPick.java`
- **ClipContextAccessor** (8 connections) — `src/main/java/ipl/sable/mixin/ClipContextAccessor.java`
- **.clipProjections()** (7 connections) — `src/main/java/ipl/sable/client/IplStraddleStaffPick.java`
- **.rememberLocalProjection()** (7 connections) — `src/main/java/ipl/sable/client/IplStraddleStaffPick.java`
- **.clip()** (7 connections) — `src/main/java/ipl/sable/mixin/client/ClientLevelMixin.java`
- **ClipContextAccessor.java** (7 connections) — `src/main/java/ipl/sable/mixin/ClipContextAccessor.java`
- **.clip()** (7 connections) — `src/main/java/ipl/sable/mixin/ServerLevelMixin.java`
- **.clipBlock()** (7 connections) — `src/main/java/ipl/sable/transit/IplProjectionRaycast.java`
- **.rayPose()** (7 connections) — `src/main/java/ipl/sable/transit/IplProjectionRaycast.java`
- **.stockDistance()** (7 connections) — `src/main/java/ipl/sable/transit/IplProjectionRaycast.java`
- **.withRay()** (7 connections) — `src/main/java/qouteall/imm_ptl/core/render/PortalCameraClip.java`
- *... and 38 more nodes in this community*

## Relationships

- [Вспомогательные структуры и диагностика IPSable](Вспомогательные_структуры_и_диагностика_IPSable.md) (31 shared connections)
- [Дерево проекций корабля и запросы по кускам (IplProjectionTree)](Дерево_проекций_корабля_и_запросы_по_кускам_IplProjectionTree.md) (24 shared connections)
- [Управление измерениями и глобальные порталы IP](Управление_измерениями_и_глобальные_порталы_IP.md) (16 shared connections)
- [Состояние портала и динамическая телепортация](Состояние_портала_и_динамическая_телепортация.md) (15 shared connections)
- [Базовые утилиты и ядро Immersive Portals (Helper, McHelper)](Базовые_утилиты_и_ядро_Immersive_Portals_Helper,_McHelper.md) (11 shared connections)
- [Инъекции миксинов рендера, сборки и совместимости](Инъекции_миксинов_рендера,_сборки_и_совместимости.md) (10 shared connections)
- [Матрицы камеры и обёртки рендера (GameRenderer, Staff)](Матрицы_камеры_и_обёртки_рендера_GameRenderer,_Staff.md) (10 shared connections)
- [Миксины контейнеров, инвентарей и отправки чанков](Миксины_контейнеров,_инвентарей_и_отправки_чанков.md) (10 shared connections)
- [Переезд корабля между измерениями и призрак (IplParentDimSync)](Переезд_корабля_между_измерениями_и_призрак_IplParentDimSync.md) (10 shared connections)
- [Поворот и смещение камеры в портале (MixinCamera)](Поворот_и_смещение_камеры_в_портале_MixinCamera.md) (7 shared connections)
- [Хуки взаимодействия игрока с блоками и освещения Flywheel](Хуки_взаимодействия_игрока_с_блоками_и_освещения_Flywheel.md) (7 shared connections)
- [Аксессоры часов интерполяции, луча посоха и масс](Аксессоры_часов_интерполяции,_луча_посоха_и_масс.md) (6 shared connections)

## Source Files

- `src/main/java/ipl/sable/client/IplStraddleStaffPick.java`
- `src/main/java/ipl/sable/mixin/ClipContextAccessor.java`
- `src/main/java/ipl/sable/mixin/ServerLevelMixin.java`
- `src/main/java/ipl/sable/mixin/client/ClientLevelMixin.java`
- `src/main/java/ipl/sable/mixin/client/StaffClientHandlerMixin.java`
- `src/main/java/ipl/sable/transit/IplProjectionRaycast.java`
- `src/main/java/qouteall/imm_ptl/core/portal/PortalPlaceholderBlock.java`
- `src/main/java/qouteall/imm_ptl/core/render/PortalCameraClip.java`

## Audit Trail

- EXTRACTED: 316 (96%)
- INFERRED: 14 (4%)
- AMBIGUOUS: 0 (0%)

---

*Part of the graphify knowledge wiki. See [index](index.md) to navigate.*