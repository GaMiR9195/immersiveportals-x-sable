# Поворот и смещение камеры в портале (MixinCamera)

> 39 nodes · cohesion 0.10

## Key Concepts

- **net.minecraft.world.level.BlockGetter** (26 connections)
- **MixinCamera** (23 connections) — `src/main/java/qouteall/imm_ptl/core/mixin/client/render/MixinCamera.java`
- **IECamera** (18 connections) — `src/main/java/qouteall/imm_ptl/core/ducks/IECamera.java`
- **CrossPortalViewRendering** (15 connections) — `src/main/java/qouteall/imm_ptl/core/render/CrossPortalViewRendering.java`
- **.ip_mirror()** (12 connections) — `src/main/java/qouteall/imm_ptl/core/mixin/client/render/MixinCamera.java`
- **.ip_portalAwareSetup()** (10 connections) — `src/main/java/qouteall/imm_ptl/core/mixin/client/render/MixinCamera.java`
- **.setupLocalCamera()** (10 connections) — `src/main/java/qouteall/imm_ptl/core/render/CrossPortalViewRendering.java`
- **ServerLevelMixin.java** (8 connections) — `src/main/java/ipl/sable/mixin/ServerLevelMixin.java`
- **Override** (8 connections)
- **.portal_setPos()** (7 connections) — `src/main/java/qouteall/imm_ptl/core/ducks/IECamera.java`
- **.updateViewBobbingFactor()** (7 connections) — `src/main/java/qouteall/imm_ptl/core/render/context_management/RenderStates.java`
- **.onClientPlayerTeleported()** (7 connections) — `src/main/java/qouteall/imm_ptl/core/ScaleUtilsClient.java`
- **IECamera.java** (6 connections) — `src/main/java/qouteall/imm_ptl/core/ducks/IECamera.java`
- **.ip_getCameraY()** (6 connections) — `src/main/java/qouteall/imm_ptl/core/ducks/IECamera.java`
- **.ip_getLastCameraY()** (6 connections) — `src/main/java/qouteall/imm_ptl/core/ducks/IECamera.java`
- **.ip_resetState()** (6 connections) — `src/main/java/qouteall/imm_ptl/core/mixin/client/render/MixinCamera.java`
- **.setPosition()** (6 connections) — `src/main/java/qouteall/imm_ptl/core/mixin/client/render/MixinCamera.java`
- **.onPlayerTeleportedClient()** (6 connections) — `src/main/java/qouteall/imm_ptl/core/platform_specific/PehkuiInterfaceInitializerClient.java`
- **ServerLevelMixin** (5 connections) — `src/main/java/ipl/sable/mixin/ServerLevelMixin.java`
- **.ip_mirror()** (5 connections) — `src/main/java/qouteall/imm_ptl/core/ducks/IECamera.java`
- **.ip_resetState()** (5 connections) — `src/main/java/qouteall/imm_ptl/core/ducks/IECamera.java`
- **.ip_setCameraY()** (5 connections) — `src/main/java/qouteall/imm_ptl/core/ducks/IECamera.java`
- **.portal_setPos()** (5 connections) — `src/main/java/qouteall/imm_ptl/core/mixin/client/render/MixinCamera.java`
- **.getLocalCameraPos()** (5 connections) — `src/main/java/qouteall/imm_ptl/core/render/CrossPortalViewRendering.java`
- **.portal_setFocusedEntity()** (4 connections) — `src/main/java/qouteall/imm_ptl/core/ducks/IECamera.java`
- *... and 14 more nodes in this community*

## Relationships

- [Клиентский рендер порталов и телепортация IP](Клиентский_рендер_порталов_и_телепортация_IP.md) (19 shared connections)
- [Реестр и рендер контрапций Create на кораблях (IplContraptions)](Реестр_и_рендер_контрапций_Create_на_кораблях_IplContraptions.md) (12 shared connections)
- [Состояние портала и динамическая телепортация](Состояние_портала_и_динамическая_телепортация.md) (11 shared connections)
- [Матрицы камеры и обёртки рендера (GameRenderer, Staff)](Матрицы_камеры_и_обёртки_рендера_GameRenderer,_Staff.md) (8 shared connections)
- [Рейкасты и захват посохом сквозь проекции (IplProjectionRaycast)](Рейкасты_и_захват_посохом_сквозь_проекции_IplProjectionRaycast.md) (7 shared connections)
- [Инъекции миксинов рендера, сборки и совместимости](Инъекции_миксинов_рендера,_сборки_и_совместимости.md) (6 shared connections)
- [Клиентские хуки Minecraft, сети и частиц](Клиентские_хуки_Minecraft,_сети_и_частиц.md) (6 shared connections)
- [Загрузчик клиентских миров и звук через порталы (ClientWorldLoader)](Загрузчик_клиентских_миров_и_звук_через_порталы_ClientWorldLoader.md) (5 shared connections)
- [Базовые утилиты и ядро Immersive Portals (Helper, McHelper)](Базовые_утилиты_и_ядро_Immersive_Portals_Helper,_McHelper.md) (4 shared connections)
- [Рендер вида сквозь портал во фреймбуфер (WorldRenderInfo)](Рендер_вида_сквозь_портал_во_фреймбуфер_WorldRenderInfo.md) (4 shared connections)
- [Вспомогательные структуры и диагностика IPSable](Вспомогательные_структуры_и_диагностика_IPSable.md) (3 shared connections)
- [Маршрутизация плотов между измерениями и масштаб Pocket Sized](Маршрутизация_плотов_между_измерениями_и_масштаб_Pocket_Sized.md) (3 shared connections)

## Source Files

- `src/main/java/ipl/sable/mixin/ServerLevelMixin.java`
- `src/main/java/qouteall/imm_ptl/core/ScaleUtilsClient.java`
- `src/main/java/qouteall/imm_ptl/core/ducks/IECamera.java`
- `src/main/java/qouteall/imm_ptl/core/mixin/client/render/MixinCamera.java`
- `src/main/java/qouteall/imm_ptl/core/platform_specific/PehkuiInterfaceInitializerClient.java`
- `src/main/java/qouteall/imm_ptl/core/render/CrossPortalViewRendering.java`
- `src/main/java/qouteall/imm_ptl/core/render/PortalCameraClip.java`
- `src/main/java/qouteall/imm_ptl/core/render/context_management/RenderStates.java`

## Audit Trail

- EXTRACTED: 156 (85%)
- INFERRED: 28 (15%)
- AMBIGUOUS: 0 (0%)

---

*Part of the graphify knowledge wiki. See [index](index.md) to navigate.*