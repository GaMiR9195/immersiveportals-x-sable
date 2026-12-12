# Команды управления порталами и кораблями (/portal, /ipxsable)

> 97 nodes · cohesion 0.06

## Key Concepts

- **PortalCommand** (59 connections) — `src/main/java/qouteall/imm_ptl/core/commands/PortalCommand.java`
- **net.minecraft.commands.CommandSourceStack** (48 connections)
- **net.minecraft.world.entity.EntityType** (48 connections)
- **PortalManipulation** (37 connections) — `src/main/java/qouteall/imm_ptl/core/portal/PortalManipulation.java`
- **com.mojang.brigadier.context.CommandContext** (36 connections)
- **.get()** (34 connections) — `src/main/java/qouteall/imm_ptl/core/portal/PortalExtension.java`
- **.registerPortalTargetedCommands()** (33 connections) — `src/main/java/qouteall/imm_ptl/core/commands/PortalCommand.java`
- **.registerUtilityCommands()** (31 connections) — `src/main/java/qouteall/imm_ptl/core/commands/PortalCommand.java`
- **.spawnServerEntity()** (24 connections) — `src/main/java/qouteall/imm_ptl/core/McHelper.java`
- **.registerGlobalPortalCommands()** (20 connections) — `src/main/java/qouteall/imm_ptl/core/commands/PortalCommand.java`
- **.sendMessage()** (18 connections) — `src/main/java/qouteall/imm_ptl/core/commands/PortalCommand.java`
- **.registerEulerCommands()** (16 connections) — `src/main/java/qouteall/imm_ptl/core/commands/PortalCommand.java`
- **com.mojang.brigadier.builder.LiteralArgumentBuilder** (15 connections)
- **.handleConfirmCopyCut()** (15 connections) — `src/main/java/qouteall/imm_ptl/peripheral/wand/PortalWandInteraction.java`
- **.reloadPortal()** (14 connections) — `src/main/java/qouteall/imm_ptl/core/commands/PortalCommand.java`
- **.createReversePortal()** (14 connections) — `src/main/java/qouteall/imm_ptl/core/portal/PortalManipulation.java`
- **.processPortalTargetedCommand()** (13 connections) — `src/main/java/qouteall/imm_ptl/core/commands/PortalCommand.java`
- **.register()** (13 connections) — `src/main/java/qouteall/imm_ptl/core/commands/PortalCommand.java`
- **.setMultidestEntry()** (13 connections) — `src/main/java/qouteall/imm_ptl/core/commands/PortalCommand.java`
- **.adjustPortalAreaToFitFrame()** (12 connections) — `src/main/java/qouteall/imm_ptl/core/commands/PortalCommand.java`
- **.createScaledBoxView()** (12 connections) — `src/main/java/qouteall/imm_ptl/core/portal/PortalManipulation.java`
- **.invokeCompleteBiWayPortal()** (11 connections) — `src/main/java/qouteall/imm_ptl/core/commands/PortalCommand.java`
- **.sendPortalInfo()** (11 connections) — `src/main/java/qouteall/imm_ptl/core/commands/PortalCommand.java`
- **.createFlippedPortal()** (11 connections) — `src/main/java/qouteall/imm_ptl/core/portal/PortalManipulation.java`
- **.doInvokeRotationCommandWithAngleArgument()** (10 connections) — `src/main/java/qouteall/imm_ptl/core/commands/PortalCommand.java`
- *... and 72 more nodes in this community*

## Relationships

- [Сущность портала, зеркала и флип корабля (Portal, IplShipFlip)](Сущность_портала,_зеркала_и_флип_корабля_Portal,_IplShipFlip.md) (58 shared connections)
- [Базовые утилиты и ядро Immersive Portals (Helper, McHelper)](Базовые_утилиты_и_ядро_Immersive_Portals_Helper,_McHelper.md) (52 shared connections)
- [Порталы мирового зацикливания (WorldWrappingPortal)](Порталы_мирового_зацикливания_WorldWrappingPortal.md) (24 shared connections)
- [Кватернионы и привязка порталов к кораблям (IplShipPortalAnchor)](Кватернионы_и_привязка_порталов_к_кораблям_IplShipPortalAnchor.md) (23 shared connections)
- [Управление измерениями и глобальные порталы IP](Управление_измерениями_и_глобальные_порталы_IP.md) (20 shared connections)
- [Состояние портала и динамическая телепортация](Состояние_портала_и_динамическая_телепортация.md) (19 shared connections)
- [Серверная телепортация игроков и сущностей](Серверная_телепортация_игроков_и_сущностей.md) (16 shared connections)
- [Портал Энда и разрушаемые зеркала (EndPortalEntity)](Портал_Энда_и_разрушаемые_зеркала_EndPortalEntity.md) (14 shared connections)
- [Драйверы анимации углов портала (PortalAnimation)](Драйверы_анимации_углов_портала_PortalAnimation.md) (14 shared connections)
- [Анимации движения и вращения порталов (NormalAnimation)](Анимации_движения_и_вращения_порталов_NormalAnimation.md) (13 shared connections)
- [Целочисленные коробки и поиск рамок Незер-портала (IntBox)](Целочисленные_коробки_и_поиск_рамок_Незер-портала_IntBox.md) (13 shared connections)
- [Серверный трекинг чанков через порталы и жезл порталов](Серверный_трекинг_чанков_через_порталы_и_жезл_порталов.md) (12 shared connections)

## Source Files

- `src/main/java/ipl/sable/transit/IplShipPortalAnchor.java`
- `src/main/java/ipl/sable/transit/IplShipPortalCommand.java`
- `src/main/java/qouteall/imm_ptl/core/IPMcHelper.java`
- `src/main/java/qouteall/imm_ptl/core/McHelper.java`
- `src/main/java/qouteall/imm_ptl/core/api/PortalAPI.java`
- `src/main/java/qouteall/imm_ptl/core/commands/PortalCommand.java`
- `src/main/java/qouteall/imm_ptl/core/commands/SubCommandArgumentType.java`
- `src/main/java/qouteall/imm_ptl/core/portal/PortalExtension.java`
- `src/main/java/qouteall/imm_ptl/core/portal/PortalManipulation.java`
- `src/main/java/qouteall/imm_ptl/core/portal/PortalState.java`
- `src/main/java/qouteall/imm_ptl/core/portal/global_portals/GlobalPortalStorage.java`
- `src/main/java/qouteall/imm_ptl/core/portal/global_portals/GlobalTrackedPortal.java`
- `src/main/java/qouteall/imm_ptl/core/portal/nether_portal/BreakablePortalEntity.java`
- `src/main/java/qouteall/imm_ptl/core/teleportation/ClientTeleportationManager.java`
- `src/main/java/qouteall/imm_ptl/peripheral/wand/PortalWandInteraction.java`
- `src/main/java/qouteall/q_misc_util/Helper.java`
- `src/main/java/qouteall/q_misc_util/my_util/IntBox.java`

## Audit Trail

- EXTRACTED: 658 (94%)
- INFERRED: 41 (6%)
- AMBIGUOUS: 0 (0%)

---

*Part of the graphify knowledge wiki. See [index](index.md) to navigate.*