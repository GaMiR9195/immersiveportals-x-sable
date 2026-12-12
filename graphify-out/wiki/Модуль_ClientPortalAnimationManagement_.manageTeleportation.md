# Модуль ClientPortalAnimationManagement (.manageTeleportation())

> 9 nodes · cohesion 0.28

## Key Concepts

- **.manageTeleportation()** (14 connections) — `src/main/java/qouteall/imm_ptl/core/teleportation/ClientTeleportationManager.java`
- **.onAfterClientTick()** (12 connections) — `src/main/java/qouteall/imm_ptl/core/mixin/client/MixinMinecraft.java`
- **.updateCustomAnimations()** (5 connections) — `src/main/java/qouteall/imm_ptl/core/portal/animation/ClientPortalAnimationManagement.java`
- **.getStablePartialTicks()** (5 connections) — `src/main/java/qouteall/imm_ptl/core/portal/animation/StableClientTimer.java`
- **.getStableTickTime()** (5 connections) — `src/main/java/qouteall/imm_ptl/core/portal/animation/StableClientTimer.java`
- **.foreachCustomAnimatedPortals()** (3 connections) — `src/main/java/qouteall/imm_ptl/core/portal/animation/ClientPortalAnimationManagement.java`
- **.tick()** (3 connections) — `src/main/java/qouteall/imm_ptl/core/portal/animation/ClientPortalAnimationManagement.java`
- **.tick()** (2 connections) — `src/main/java/qouteall/imm_ptl/core/portal/animation/StableClientTimer.java`
- **.setPartialTick()** (2 connections) — `src/main/java/qouteall/imm_ptl/core/render/context_management/RenderStates.java`

## Relationships

- [Клиентский рендер порталов и телепортация IP](Клиентский_рендер_порталов_и_телепортация_IP.md) (9 shared connections)
- [Клиентские хуки Minecraft, сети и частиц](Клиентские_хуки_Minecraft,_сети_и_частиц.md) (4 shared connections)
- [Состояние портала и динамическая телепортация](Состояние_портала_и_динамическая_телепортация.md) (4 shared connections)
- [Отрисовка каркасных линий и рамок жезла (WireRenderingHelper)](Отрисовка_каркасных_линий_и_рамок_жезла_WireRenderingHelper.md) (4 shared connections)
- [Клиентское перетаскивание порталов жезлом (PortalWandDrag)](Клиентское_перетаскивание_порталов_жезлом_PortalWandDrag.md) (2 shared connections)
- [Серверная телепортация игроков и сущностей](Серверная_телепортация_игроков_и_сущностей.md) (2 shared connections)
- [Загрузчик клиентских миров и звук через порталы (ClientWorldLoader)](Загрузчик_клиентских_миров_и_звук_через_порталы_ClientWorldLoader.md) (1 shared connections)
- [Модуль StableClientTimer (.update())](Модуль_StableClientTimer_.update.md) (1 shared connections)
- [Сущность портала, зеркала и флип корабля (Portal, IplShipFlip)](Сущность_портала,_зеркала_и_флип_корабля_Portal,_IplShipFlip.md) (1 shared connections)
- [Синхронизация клиентских миров и пакетов верёвок](Синхронизация_клиентских_миров_и_пакетов_верёвок.md) (1 shared connections)
- [Драйверы анимации углов портала (PortalAnimation)](Драйверы_анимации_углов_портала_PortalAnimation.md) (1 shared connections)
- [Команды управления порталами и кораблями (/portal, /ipxsable)](Команды_управления_порталами_и_кораблями_-portal,_-ipxsable.md) (1 shared connections)

## Source Files

- `src/main/java/qouteall/imm_ptl/core/mixin/client/MixinMinecraft.java`
- `src/main/java/qouteall/imm_ptl/core/portal/animation/ClientPortalAnimationManagement.java`
- `src/main/java/qouteall/imm_ptl/core/portal/animation/StableClientTimer.java`
- `src/main/java/qouteall/imm_ptl/core/render/context_management/RenderStates.java`
- `src/main/java/qouteall/imm_ptl/core/teleportation/ClientTeleportationManager.java`

## Audit Trail

- EXTRACTED: 40 (98%)
- INFERRED: 1 (2%)
- AMBIGUOUS: 0 (0%)

---

*Part of the graphify knowledge wiki. See [index](index.md) to navigate.*