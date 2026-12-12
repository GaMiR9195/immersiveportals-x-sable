# Форматирование NBT-информации о порталах в чат

> 33 nodes · cohesion 0.09

## Key Concepts

- **MyNbtTextFormatter** (26 connections) — `src/main/java/qouteall/imm_ptl/core/mc_utils/MyNbtTextFormatter.java`
- **Override** (13 connections)
- **.sendPortalInfo()** (6 connections) — `src/main/java/qouteall/imm_ptl/core/commands/PortalCommand.java`
- **.apply()** (6 connections) — `src/main/java/qouteall/imm_ptl/core/mc_utils/MyNbtTextFormatter.java`
- **.visitCompound()** (6 connections) — `src/main/java/qouteall/imm_ptl/core/mc_utils/MyNbtTextFormatter.java`
- **.visitList()** (6 connections) — `src/main/java/qouteall/imm_ptl/core/mc_utils/MyNbtTextFormatter.java`
- **.compoundTagToTextSorted()** (6 connections) — `src/main/java/qouteall/imm_ptl/core/McHelper.java`
- **.escapeName()** (3 connections) — `src/main/java/qouteall/imm_ptl/core/mc_utils/MyNbtTextFormatter.java`
- **.MyNbtTextFormatter()** (3 connections) — `src/main/java/qouteall/imm_ptl/core/mc_utils/MyNbtTextFormatter.java`
- **.visitByte()** (3 connections) — `src/main/java/qouteall/imm_ptl/core/mc_utils/MyNbtTextFormatter.java`
- **.visitByteArray()** (3 connections) — `src/main/java/qouteall/imm_ptl/core/mc_utils/MyNbtTextFormatter.java`
- **.visitDouble()** (3 connections) — `src/main/java/qouteall/imm_ptl/core/mc_utils/MyNbtTextFormatter.java`
- **.visitEnd()** (3 connections) — `src/main/java/qouteall/imm_ptl/core/mc_utils/MyNbtTextFormatter.java`
- **.visitFloat()** (3 connections) — `src/main/java/qouteall/imm_ptl/core/mc_utils/MyNbtTextFormatter.java`
- **.visitInt()** (3 connections) — `src/main/java/qouteall/imm_ptl/core/mc_utils/MyNbtTextFormatter.java`
- **.visitIntArray()** (3 connections) — `src/main/java/qouteall/imm_ptl/core/mc_utils/MyNbtTextFormatter.java`
- **.visitLong()** (3 connections) — `src/main/java/qouteall/imm_ptl/core/mc_utils/MyNbtTextFormatter.java`
- **.visitLongArray()** (3 connections) — `src/main/java/qouteall/imm_ptl/core/mc_utils/MyNbtTextFormatter.java`
- **.visitShort()** (3 connections) — `src/main/java/qouteall/imm_ptl/core/mc_utils/MyNbtTextFormatter.java`
- **.visitString()** (3 connections) — `src/main/java/qouteall/imm_ptl/core/mc_utils/MyNbtTextFormatter.java`
- **it.unimi.dsi.fastutil.bytes.ByteCollection** (2 connections)
- **ByteArrayTag** (1 connections)
- **ByteTag** (1 connections)
- **DoubleTag** (1 connections)
- **EndTag** (1 connections)
- *... and 8 more nodes in this community*

## Relationships

- [Предметы-инструменты IP и периферия (PortalWandItem)](Предметы-инструменты_IP_и_периферия_PortalWandItem.md) (8 shared connections)
- [NBT-сериализация меток кусков и сессий](NBT-сериализация_меток_кусков_и_сессий.md) (5 shared connections)
- [Базовые утилиты и ядро Immersive Portals (Helper, McHelper)](Базовые_утилиты_и_ядро_Immersive_Portals_Helper,_McHelper.md) (2 shared connections)
- [Кватернионы и привязка порталов к кораблям (IplShipPortalAnchor)](Кватернионы_и_привязка_порталов_к_кораблям_IplShipPortalAnchor.md) (1 shared connections)
- [Сущность портала, зеркала и флип корабля (Portal, IplShipFlip)](Сущность_портала,_зеркала_и_флип_корабля_Portal,_IplShipFlip.md) (1 shared connections)
- [Команды управления порталами и кораблями (/portal, /ipxsable)](Команды_управления_порталами_и_кораблями_-portal,_-ipxsable.md) (1 shared connections)
- [Хранилище секций сущностей для быстрого поиска](Хранилище_секций_сущностей_для_быстрого_поиска.md) (1 shared connections)
- [Инжектор плоскостей среза в GLSL-шейдеры и Veil (IplClipShaderInjector)](Инжектор_плоскостей_среза_в_GLSL-шейдеры_и_Veil_IplClipShaderInjector.md) (1 shared connections)
- [Чтение и декодирование NBT-данных порталов](Чтение_и_декодирование_NBT-данных_порталов.md) (1 shared connections)
- [Серверная телепортация игроков и сущностей](Серверная_телепортация_игроков_и_сущностей.md) (1 shared connections)

## Source Files

- `src/main/java/qouteall/imm_ptl/core/McHelper.java`
- `src/main/java/qouteall/imm_ptl/core/commands/PortalCommand.java`
- `src/main/java/qouteall/imm_ptl/core/mc_utils/MyNbtTextFormatter.java`

## Audit Trail

- EXTRACTED: 68 (94%)
- INFERRED: 4 (6%)
- AMBIGUOUS: 0 (0%)

---

*Part of the graphify knowledge wiki. See [index](index.md) to navigate.*