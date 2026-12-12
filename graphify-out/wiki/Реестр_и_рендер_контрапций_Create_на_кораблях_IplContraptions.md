# Реестр и рендер контрапций Create на кораблях (IplContraptions)

> 84 nodes · cohesion 0.05

## Key Concepts

- **net.minecraft.world.entity.Entity** (433 connections)
- **IplContraptionRender** (27 connections) — `src/main/java/ipl/sable/render/IplContraptionRender.java`
- **IplContraptions** (17 connections) — `src/main/java/ipl/sable/transit/IplContraptions.java`
- **IplCreateContraptions** (16 connections) — `src/main/java/ipl/sable/compat/IplCreateContraptions.java`
- **IplContraptionKind** (13 connections) — `src/main/java/ipl/sable/transit/IplContraptionKind.java`
- **EntityBlockContactMixin.java** (12 connections) — `src/main/java/ipl/sable/mixin/EntityBlockContactMixin.java`
- **.drawInOwnPass()** (12 connections) — `src/main/java/ipl/sable/render/IplContraptionRender.java`
- **.split()** (12 connections) — `src/main/java/ipl/sable/render/IplContraptionRender.java`
- **.move()** (12 connections) — `src/main/java/ipl/sable/transit/IplPlotEntityTransit.java`
- **.drawPiece()** (11 connections) — `src/main/java/ipl/sable/render/IplContraptionRender.java`
- **.kindOf()** (11 connections) — `src/main/java/ipl/sable/transit/IplContraptions.java`
- **.shape()** (10 connections) — `src/main/java/ipl/sable/compat/IplCreateContraptions.java`
- **.wantedByRenderer()** (10 connections) — `src/main/java/ipl/sable/render/IplContraptionRender.java`
- **Split** (10 connections) — `src/main/java/ipl/sable/transit/IplContraptionShape.java`
- **.ipl$fallOnInOwnerLevel()** (9 connections) — `src/main/java/ipl/sable/mixin/EntityBlockContactMixin.java`
- **.ipl$stepOnInOwnerLevel()** (9 connections) — `src/main/java/ipl/sable/mixin/EntityBlockContactMixin.java`
- **.isContraption()** (9 connections) — `src/main/java/ipl/sable/transit/IplContraptions.java`
- **.shape()** (9 connections) — `src/main/java/ipl/sable/transit/IplContraptions.java`
- **.ipl$entityInsideInOwnerLevel()** (8 connections) — `src/main/java/ipl/sable/mixin/EntityBlockContactMixin.java`
- **.contraptionsIn()** (8 connections) — `src/main/java/ipl/sable/render/IplContraptionRender.java`
- **.inView()** (8 connections) — `src/main/java/ipl/sable/render/IplContraptionRender.java`
- **.nearOpening()** (8 connections) — `src/main/java/ipl/sable/render/IplContraptionRender.java`
- **.shape()** (8 connections) — `src/main/java/ipl/sable/render/IplContraptionRender.java`
- **.owningLevel()** (8 connections) — `src/main/java/ipl/sable/transit/IplProjectionEntities.java`
- **Override** (7 connections)
- *... and 59 more nodes in this community*

## Relationships

- [Вспомогательные структуры и диагностика IPSable](Вспомогательные_структуры_и_диагностика_IPSable.md) (41 shared connections)
- [Базовые утилиты и ядро Immersive Portals (Helper, McHelper)](Базовые_утилиты_и_ядро_Immersive_Portals_Helper,_McHelper.md) (39 shared connections)
- [Коллизии сущностей на границе портала (PortalCollisionHandler)](Коллизии_сущностей_на_границе_портала_PortalCollisionHandler.md) (35 shared connections)
- [Серверная телепортация игроков и сущностей](Серверная_телепортация_игроков_и_сущностей.md) (34 shared connections)
- [Матрицы камеры и обёртки рендера (GameRenderer, Staff)](Матрицы_камеры_и_обёртки_рендера_GameRenderer,_Staff.md) (26 shared connections)
- [Дерево проекций корабля и запросы по кускам (IplProjectionTree)](Дерево_проекций_корабля_и_запросы_по_кускам_IplProjectionTree.md) (21 shared connections)
- [Переключение миров при рендере и буферы (MixinLevelRenderer)](Переключение_миров_при_рендере_и_буферы_MixinLevelRenderer.md) (21 shared connections)
- [Инъекции миксинов рендера, сборки и совместимости](Инъекции_миксинов_рендера,_сборки_и_совместимости.md) (20 shared connections)
- [Состояние портала и динамическая телепортация](Состояние_портала_и_динамическая_телепортация.md) (20 shared connections)
- [Геометрия апертур и разбиение формы контрапции (IplContraptionShape)](Геометрия_апертур_и_разбиение_формы_контрапции_IplContraptionShape.md) (14 shared connections)
- [Управление измерениями и глобальные порталы IP](Управление_измерениями_и_глобальные_порталы_IP.md) (14 shared connections)
- [Порталы мирового зацикливания (WorldWrappingPortal)](Порталы_мирового_зацикливания_WorldWrappingPortal.md) (13 shared connections)

## Source Files

- `src/main/java/ipl/sable/SableBridge.java`
- `src/main/java/ipl/sable/SableImpl.java`
- `src/main/java/ipl/sable/client/IplContraptionCollisionClient.java`
- `src/main/java/ipl/sable/compat/IplCreateContraptions.java`
- `src/main/java/ipl/sable/mixin/ControlledContraptionEntityAccessor.java`
- `src/main/java/ipl/sable/mixin/EntityBlockContactMixin.java`
- `src/main/java/ipl/sable/render/IplContraptionRender.java`
- `src/main/java/ipl/sable/transit/IplContraptionKind.java`
- `src/main/java/ipl/sable/transit/IplContraptionShape.java`
- `src/main/java/ipl/sable/transit/IplContraptions.java`
- `src/main/java/ipl/sable/transit/IplPlotEntityTransit.java`
- `src/main/java/ipl/sable/transit/IplProjectionEntities.java`
- `src/main/java/ipl/sable/transit/IplStraddlePoseMap.java`
- `src/main/java/qouteall/imm_ptl/core/IPMcHelper.java`
- `src/main/java/qouteall/imm_ptl/core/McHelper.java`
- `src/main/java/qouteall/imm_ptl/core/api/PortalAPI.java`

## Audit Trail

- EXTRACTED: 724 (97%)
- INFERRED: 21 (3%)
- AMBIGUOUS: 0 (0%)

---

*Part of the graphify knowledge wiki. See [index](index.md) to navigate.*