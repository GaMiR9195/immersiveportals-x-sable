# Анимации движения и вращения порталов (NormalAnimation)

> 112 nodes · cohesion 0.04

## Key Concepts

- **.registerPortalAnimationCommands()** (36 connections) — `src/main/java/qouteall/imm_ptl/core/commands/PortalAnimationCommand.java`
- **DeltaUnilateralPortalState** (28 connections) — `src/main/java/qouteall/imm_ptl/core/portal/animation/DeltaUnilateralPortalState.java`
- **TimingFunction** (27 connections) — `src/main/java/qouteall/imm_ptl/core/portal/animation/TimingFunction.java`
- **NormalAnimation** (24 connections) — `src/main/java/qouteall/imm_ptl/core/portal/animation/NormalAnimation.java`
- **.executeAppendPhase()** (22 connections) — `src/main/java/qouteall/imm_ptl/core/commands/PortalAnimationCommand.java`
- **PortalAnimationDriver** (22 connections) — `src/main/java/qouteall/imm_ptl/core/portal/animation/PortalAnimationDriver.java`
- **.finishBuildingNormalAnimation()** (20 connections) — `src/main/java/qouteall/imm_ptl/core/commands/PortalAnimationCommand.java`
- **Builder** (17 connections) — `src/main/java/qouteall/imm_ptl/core/portal/animation/DeltaUnilateralPortalState.java`
- **RotationAnimation** (16 connections) — `src/main/java/qouteall/imm_ptl/core/portal/animation/RotationAnimation.java`
- **.createSizeAnimation()** (15 connections) — `src/main/java/qouteall/imm_ptl/core/portal/animation/NormalAnimation.java`
- **.createOscillationAnimation()** (13 connections) — `src/main/java/qouteall/imm_ptl/core/portal/animation/NormalAnimation.java`
- **Phase** (12 connections) — `src/main/java/qouteall/imm_ptl/core/portal/animation/NormalAnimation.java`
- **AnimationView** (11 connections) — `src/main/java/qouteall/imm_ptl/core/portal/animation/AnimationView.java`
- **.giveRotationAnimation()** (10 connections) — `src/main/java/qouteall/imm_ptl/core/commands/PortalAnimationCommand.java`
- **AnimationContext** (10 connections) — `src/main/java/qouteall/imm_ptl/core/portal/animation/AnimationContext.java`
- **Builder** (10 connections) — `src/main/java/qouteall/imm_ptl/core/portal/animation/NormalAnimation.java`
- **Builder** (10 connections) — `src/main/java/qouteall/imm_ptl/core/portal/animation/RotationAnimation.java`
- **.getAnimationResult()** (10 connections) — `src/main/java/qouteall/imm_ptl/core/portal/animation/RotationAnimation.java`
- **PortalAnimationCommand** (9 connections) — `src/main/java/qouteall/imm_ptl/core/commands/PortalAnimationCommand.java`
- **.getAnimationBuilderContext()** (9 connections) — `src/main/java/qouteall/imm_ptl/core/commands/PortalAnimationCommand.java`
- **.getAnimationResult()** (9 connections) — `src/main/java/qouteall/imm_ptl/core/portal/animation/NormalAnimation.java`
- **.build()** (8 connections) — `src/main/java/qouteall/imm_ptl/core/portal/animation/NormalAnimation.java`
- **.phases()** (8 connections) — `src/main/java/qouteall/imm_ptl/core/portal/animation/NormalAnimation.java`
- **.sendAnimationHolderFailure()** (7 connections) — `src/main/java/qouteall/imm_ptl/core/commands/PortalAnimationCommand.java`
- **.startingGameTime()** (7 connections) — `src/main/java/qouteall/imm_ptl/core/portal/animation/NormalAnimation.java`
- *... and 87 more nodes in this community*

## Relationships

- [Состояние портала и динамическая телепортация](Состояние_портала_и_динамическая_телепортация.md) (24 shared connections)
- [Драйверы анимации углов портала (PortalAnimation)](Драйверы_анимации_углов_портала_PortalAnimation.md) (20 shared connections)
- [Базовые утилиты и ядро Immersive Portals (Helper, McHelper)](Базовые_утилиты_и_ядро_Immersive_Portals_Helper,_McHelper.md) (14 shared connections)
- [Сущность портала, зеркала и флип корабля (Portal, IplShipFlip)](Сущность_портала,_зеркала_и_флип_корабля_Portal,_IplShipFlip.md) (14 shared connections)
- [Команды управления порталами и кораблями (/portal, /ipxsable)](Команды_управления_порталами_и_кораблями_-portal,_-ipxsable.md) (13 shared connections)
- [Вспомогательные структуры и диагностика IPSable](Вспомогательные_структуры_и_диагностика_IPSable.md) (11 shared connections)
- [NBT-сериализация меток кусков и сессий](NBT-сериализация_меток_кусков_и_сессий.md) (8 shared connections)
- [Портал Энда и разрушаемые зеркала (EndPortalEntity)](Портал_Энда_и_разрушаемые_зеркала_EndPortalEntity.md) (8 shared connections)
- [Предметы-инструменты IP и периферия (PortalWandItem)](Предметы-инструменты_IP_и_периферия_PortalWandItem.md) (7 shared connections)
- [Кватернионы и привязка порталов к кораблям (IplShipPortalAnchor)](Кватернионы_и_привязка_порталов_к_кораблям_IplShipPortalAnchor.md) (7 shared connections)
- [Чтение и декодирование NBT-данных порталов](Чтение_и_декодирование_NBT-данных_порталов.md) (7 shared connections)
- [Сериализация форм и колебательная анимация порталов](Сериализация_форм_и_колебательная_анимация_порталов.md) (7 shared connections)

## Source Files

- `src/main/java/qouteall/imm_ptl/core/commands/PortalAnimationCommand.java`
- `src/main/java/qouteall/imm_ptl/core/portal/Portal.java`
- `src/main/java/qouteall/imm_ptl/core/portal/animation/AnimationContext.java`
- `src/main/java/qouteall/imm_ptl/core/portal/animation/AnimationResult.java`
- `src/main/java/qouteall/imm_ptl/core/portal/animation/AnimationView.java`
- `src/main/java/qouteall/imm_ptl/core/portal/animation/DeltaUnilateralPortalState.java`
- `src/main/java/qouteall/imm_ptl/core/portal/animation/NormalAnimation.java`
- `src/main/java/qouteall/imm_ptl/core/portal/animation/OscillationAnimation.java`
- `src/main/java/qouteall/imm_ptl/core/portal/animation/PortalAnimation.java`
- `src/main/java/qouteall/imm_ptl/core/portal/animation/PortalAnimationDriver.java`
- `src/main/java/qouteall/imm_ptl/core/portal/animation/RotationAnimation.java`
- `src/main/java/qouteall/imm_ptl/core/portal/animation/TimingFunction.java`
- `src/main/java/qouteall/imm_ptl/core/portal/animation/UnilateralPortalState.java`
- `src/main/java/qouteall/q_misc_util/my_util/Access.java`

## Audit Trail

- EXTRACTED: 335 (78%)
- INFERRED: 92 (22%)
- AMBIGUOUS: 0 (0%)

---

*Part of the graphify knowledge wiki. See [index](index.md) to navigate.*