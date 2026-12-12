# Командные палочки отладки и управления (CommandStickItem)

> 24 nodes · cohesion 0.15

## Key Concepts

- **net.minecraft.world.item.ItemStack** (27 connections)
- **CommandStickItem** (22 connections) — `src/main/java/qouteall/imm_ptl/peripheral/CommandStickItem.java`
- **.init()** (9 connections) — `src/main/java/qouteall/imm_ptl/peripheral/PeripheralModMain.java`
- **.use()** (8 connections) — `src/main/java/qouteall/imm_ptl/peripheral/CommandStickItem.java`
- **Data** (7 connections) — `src/main/java/qouteall/imm_ptl/peripheral/CommandStickItem.java`
- **.appendHoverText()** (6 connections) — `src/main/java/qouteall/imm_ptl/peripheral/CommandStickItem.java`
- **.doUse()** (6 connections) — `src/main/java/qouteall/imm_ptl/peripheral/CommandStickItem.java`
- **.registerCommandStickTypes()** (5 connections) — `src/main/java/qouteall/imm_ptl/peripheral/CommandStickItem.java`
- **.registerPortalSubCommandStick()** (5 connections) — `src/main/java/qouteall/imm_ptl/peripheral/CommandStickItem.java`
- **.getDescriptionId()** (4 connections) — `src/main/java/qouteall/imm_ptl/peripheral/CommandStickItem.java`
- **.registerBuiltInCommandStick()** (4 connections) — `src/main/java/qouteall/imm_ptl/peripheral/CommandStickItem.java`
- **.registerPortalSubCommandStick()** (4 connections) — `src/main/java/qouteall/imm_ptl/peripheral/CommandStickItem.java`
- **.sendMessage()** (4 connections) — `src/main/java/qouteall/imm_ptl/peripheral/CommandStickItem.java`
- **Override** (4 connections)
- **.getItem()** (3 connections) — `src/main/java/qouteall/imm_ptl/core/mixin/common/portal_generation/MixinItemEntity_P.java`
- **.canUseCommand()** (3 connections) — `src/main/java/qouteall/imm_ptl/peripheral/CommandStickItem.java`
- **.init()** (3 connections) — `src/main/java/qouteall/imm_ptl/peripheral/CommandStickItem.java`
- **.isFoil()** (3 connections) — `src/main/java/qouteall/imm_ptl/peripheral/CommandStickItem.java`
- **.init()** (3 connections) — `src/main/java/qouteall/imm_ptl/peripheral/portal_generation/IntrinsicPortalGeneration.java`
- **.addIntoCreativeTag()** (2 connections) — `src/main/java/qouteall/imm_ptl/peripheral/CommandStickItem.java`
- **.init()** (2 connections) — `src/main/java/qouteall/imm_ptl/peripheral/wand/PortalWandItem.java`
- **.CommandStickItem()** (1 connections) — `src/main/java/qouteall/imm_ptl/peripheral/CommandStickItem.java`
- **Output** (1 connections)
- **TooltipContext** (1 connections)

## Relationships

- [Предметы-инструменты IP и периферия (PortalWandItem)](Предметы-инструменты_IP_и_периферия_PortalWandItem.md) (18 shared connections)
- [Хуки взаимодействия игрока с блоками и освещения Flywheel](Хуки_взаимодействия_игрока_с_блоками_и_освещения_Flywheel.md) (5 shared connections)
- [Базовые утилиты и ядро Immersive Portals (Helper, McHelper)](Базовые_утилиты_и_ядро_Immersive_Portals_Helper,_McHelper.md) (4 shared connections)
- [Миксины контейнеров, инвентарей и отправки чанков](Миксины_контейнеров,_инвентарей_и_отправки_чанков.md) (4 shared connections)
- [Модуль IplStaffFocus](Модуль_IplStaffFocus.md) (2 shared connections)
- [Матрицы камеры и обёртки рендера (GameRenderer, Staff)](Матрицы_камеры_и_обёртки_рендера_GameRenderer,_Staff.md) (2 shared connections)
- [Вспомогательные структуры и диагностика IPSable](Вспомогательные_структуры_и_диагностика_IPSable.md) (2 shared connections)
- [NBT-сериализация меток кусков и сессий](NBT-сериализация_меток_кусков_и_сессий.md) (2 shared connections)
- [Клиентский рендер порталов и телепортация IP](Клиентский_рендер_порталов_и_телепортация_IP.md) (1 shared connections)
- [Переключение миров при рендере и буферы (MixinLevelRenderer)](Переключение_миров_при_рендере_и_буферы_MixinLevelRenderer.md) (1 shared connections)
- [Клиентское перетаскивание порталов жезлом (PortalWandDrag)](Клиентское_перетаскивание_порталов_жезлом_PortalWandDrag.md) (1 shared connections)
- [Маршрутизация плотов между измерениями и масштаб Pocket Sized](Маршрутизация_плотов_между_измерениями_и_масштаб_Pocket_Sized.md) (1 shared connections)

## Source Files

- `src/main/java/qouteall/imm_ptl/core/mixin/common/portal_generation/MixinItemEntity_P.java`
- `src/main/java/qouteall/imm_ptl/peripheral/CommandStickItem.java`
- `src/main/java/qouteall/imm_ptl/peripheral/PeripheralModMain.java`
- `src/main/java/qouteall/imm_ptl/peripheral/portal_generation/IntrinsicPortalGeneration.java`
- `src/main/java/qouteall/imm_ptl/peripheral/wand/PortalWandItem.java`

## Audit Trail

- EXTRACTED: 94 (99%)
- INFERRED: 1 (1%)
- AMBIGUOUS: 0 (0%)

---

*Part of the graphify knowledge wiki. See [index](index.md) to navigate.*