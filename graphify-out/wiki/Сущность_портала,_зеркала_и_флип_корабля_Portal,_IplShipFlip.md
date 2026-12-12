# Сущность портала, зеркала и флип корабля (Portal, IplShipFlip)

> 197 nodes · cohesion 0.02

## Key Concepts

- **Portal** (783 connections) — `src/main/java/qouteall/imm_ptl/core/portal/Portal.java`
- **Override** (40 connections)
- **PortalLike** (33 connections) — `src/main/java/qouteall/imm_ptl/core/portal/PortalLike.java`
- **.getOriginPos()** (22 connections) — `src/main/java/qouteall/imm_ptl/core/portal/Portal.java`
- **IplShipFlip** (21 connections) — `src/main/java/ipl/sable/transit/IplShipFlip.java`
- **.moveAcross()** (20 connections) — `src/main/java/ipl/sable/transit/IplShipFlip.java`
- **Mirror** (20 connections) — `src/main/java/qouteall/imm_ptl/core/portal/Mirror.java`
- **.teleportWithin()** (16 connections) — `src/main/java/ipl/sable/transit/IplShipFlip.java`
- **.getDestPos()** (15 connections) — `src/main/java/qouteall/imm_ptl/core/portal/Portal.java`
- **.getNormal()** (15 connections) — `src/main/java/qouteall/imm_ptl/core/portal/Portal.java`
- **.sendMove()** (14 connections) — `src/main/java/ipl/sable/transit/IplShipFlip.java`
- **.getPortalState()** (12 connections) — `src/main/java/qouteall/imm_ptl/core/portal/Portal.java`
- **.tick()** (12 connections) — `src/main/java/qouteall/imm_ptl/core/portal/Portal.java`
- **.inverse()** (11 connections) — `src/main/java/ipl/sable/transit/IplGrabLink.java`
- **.flip()** (10 connections) — `src/main/java/ipl/sable/transit/IplShipFlip.java`
- **.drawPortalAreaWithFramebuffer()** (10 connections) — `src/main/java/qouteall/imm_ptl/core/render/MyRenderHelper.java`
- **.onPlayerTeleported()** (9 connections) — `src/main/java/ipl/sable/transit/IplGrabChain.java`
- **.getFullSpaceTransformation()** (9 connections) — `src/main/java/qouteall/imm_ptl/core/portal/Mirror.java`
- **.createSyncPacket()** (9 connections) — `src/main/java/qouteall/imm_ptl/core/portal/Portal.java`
- **.getRotationD()** (9 connections) — `src/main/java/qouteall/imm_ptl/core/portal/Portal.java`
- **.makeBoundingBox()** (9 connections) — `src/main/java/qouteall/imm_ptl/core/portal/Portal.java`
- **.shouldSkipRenderingPortal()** (9 connections) — `src/main/java/qouteall/imm_ptl/core/render/renderer/PortalRenderer.java`
- **.forward()** (8 connections) — `src/main/java/ipl/sable/transit/IplGrabLink.java`
- **.getFullSpaceTransformation()** (8 connections) — `src/main/java/qouteall/imm_ptl/core/portal/Portal.java`
- **.isPortalValid()** (8 connections) — `src/main/java/qouteall/imm_ptl/core/portal/Portal.java`
- *... and 172 more nodes in this community*

## Relationships

- [Состояние портала и динамическая телепортация](Состояние_портала_и_динамическая_телепортация.md) (107 shared connections)
- [Геометрические формы порталов (PortalShape, Box, Rectangular)](Геометрические_формы_порталов_PortalShape,_Box,_Rectangular.md) (59 shared connections)
- [Команды управления порталами и кораблями (/portal, /ipxsable)](Команды_управления_порталами_и_кораблями_-portal,_-ipxsable.md) (58 shared connections)
- [Вспомогательные структуры и диагностика IPSable](Вспомогательные_структуры_и_диагностика_IPSable.md) (56 shared connections)
- [Клиентский рендер порталов и телепортация IP](Клиентский_рендер_порталов_и_телепортация_IP.md) (55 shared connections)
- [Базовые утилиты и ядро Immersive Portals (Helper, McHelper)](Базовые_утилиты_и_ядро_Immersive_Portals_Helper,_McHelper.md) (50 shared connections)
- [Портал Энда и разрушаемые зеркала (EndPortalEntity)](Портал_Энда_и_разрушаемые_зеркала_EndPortalEntity.md) (46 shared connections)
- [Управление измерениями и глобальные порталы IP](Управление_измерениями_и_глобальные_порталы_IP.md) (38 shared connections)
- [Кватернионы и привязка порталов к кораблям (IplShipPortalAnchor)](Кватернионы_и_привязка_порталов_к_кораблям_IplShipPortalAnchor.md) (28 shared connections)
- [Драйверы анимации углов портала (PortalAnimation)](Драйверы_анимации_углов_портала_PortalAnimation.md) (27 shared connections)
- [Коллизии сущностей на границе портала (PortalCollisionHandler)](Коллизии_сущностей_на_границе_портала_PortalCollisionHandler.md) (21 shared connections)
- [Разрушаемые и Незер-порталы (BreakablePortalEntity)](Разрушаемые_и_Незер-порталы_BreakablePortalEntity.md) (21 shared connections)

## Source Files

- `src/main/java/de/nick1st/imm_ptl/events/ClientPortalSpawnEvent.java`
- `src/main/java/de/nick1st/imm_ptl/events/ClientPortalTickEvent.java`
- `src/main/java/de/nick1st/imm_ptl/events/PortalDisposeEvent.java`
- `src/main/java/de/nick1st/imm_ptl/events/PortalEvent.java`
- `src/main/java/de/nick1st/imm_ptl/events/ServerPortalTickEvent.java`
- `src/main/java/ipl/sable/client/IplGrabChainClient.java`
- `src/main/java/ipl/sable/duck/IplStaffDragSessionControl.java`
- `src/main/java/ipl/sable/mixin/StaffDragSessionMixin.java`
- `src/main/java/ipl/sable/transit/IplGrabChain.java`
- `src/main/java/ipl/sable/transit/IplGrabLink.java`
- `src/main/java/ipl/sable/transit/IplShipFlip.java`
- `src/main/java/ipl/sable/transit/IplShipPortalAnchor.java`
- `src/main/java/ipl/sable/transit/IplStraddleSessionSync.java`
- `src/main/java/ipl/sable/transit/IplTransitOps.java`
- `src/main/java/qouteall/imm_ptl/core/api/PortalAPI.java`
- `src/main/java/qouteall/imm_ptl/core/ducks/IEClientWorld.java`
- `src/main/java/qouteall/imm_ptl/core/mc_utils/IPEntityEventListenableEntity.java`
- `src/main/java/qouteall/imm_ptl/core/mixin/client/MixinClientLevel.java`
- `src/main/java/qouteall/imm_ptl/core/platform_specific/O_O.java`
- `src/main/java/qouteall/imm_ptl/core/portal/Mirror.java`

## Audit Trail

- EXTRACTED: 1292 (95%)
- INFERRED: 75 (5%)
- AMBIGUOUS: 0 (0%)

---

*Part of the graphify knowledge wiki. See [index](index.md) to navigate.*