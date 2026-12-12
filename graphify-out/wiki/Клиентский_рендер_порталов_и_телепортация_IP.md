# Клиентский рендер порталов и телепортация IP

> 254 nodes · cohesion 0.03

## Key Concepts

- **minecraft** (97 connections)
- **ClientTeleportationManager.java** (94 connections) — `src/main/java/qouteall/imm_ptl/core/teleportation/ClientTeleportationManager.java`
- **MixinLevelRenderer.java** (92 connections) — `src/main/java/qouteall/imm_ptl/core/mixin/client/render/MixinLevelRenderer.java`
- **RenderStates.java** (80 connections) — `src/main/java/qouteall/imm_ptl/core/render/context_management/RenderStates.java`
- **MyGameRenderer.java** (80 connections) — `src/main/java/qouteall/imm_ptl/core/render/MyGameRenderer.java`
- **CHelper.java** (78 connections) — `src/main/java/qouteall/imm_ptl/core/CHelper.java`
- **MyRenderHelper.java** (72 connections) — `src/main/java/qouteall/imm_ptl/core/render/MyRenderHelper.java`
- **MixinGameRenderer.java** (69 connections) — `src/main/java/qouteall/imm_ptl/core/mixin/client/render/MixinGameRenderer.java`
- **net.minecraft.client.Minecraft** (67 connections)
- **PortalRenderer.java** (67 connections) — `src/main/java/qouteall/imm_ptl/core/render/renderer/PortalRenderer.java`
- **CrossPortalEntityRenderer.java** (65 connections) — `src/main/java/qouteall/imm_ptl/core/render/CrossPortalEntityRenderer.java`
- **PortalRendering** (61 connections) — `src/main/java/qouteall/imm_ptl/core/render/context_management/PortalRendering.java`
- **IrisPortalRenderer.java** (60 connections) — `src/main/java/qouteall/imm_ptl/core/compat/iris_compatibility/IrisPortalRenderer.java`
- **vec3** (60 connections)
- **ClientWorldLoader.java** (59 connections) — `src/main/java/qouteall/imm_ptl/core/ClientWorldLoader.java`
- **WorldRenderInfo** (59 connections) — `src/main/java/qouteall/imm_ptl/core/render/context_management/WorldRenderInfo.java`
- **IPModMainClient.java** (58 connections) — `src/main/java/qouteall/imm_ptl/core/IPModMainClient.java`
- **CHelper** (56 connections) — `src/main/java/qouteall/imm_ptl/core/CHelper.java`
- **RenderStates** (55 connections) — `src/main/java/qouteall/imm_ptl/core/render/context_management/RenderStates.java`
- **MixinMinecraft.java** (52 connections) — `src/main/java/qouteall/imm_ptl/core/mixin/client/MixinMinecraft.java`
- **PortalRenderer** (48 connections) — `src/main/java/qouteall/imm_ptl/core/render/renderer/PortalRenderer.java`
- **neoforge** (47 connections)
- **com.mojang.blaze3d.pipeline.RenderTarget** (46 connections)
- **ExperimentalIrisPortalRenderer.java** (44 connections) — `src/main/java/qouteall/imm_ptl/core/compat/iris_compatibility/ExperimentalIrisPortalRenderer.java`
- **WorldRenderInfo.java** (44 connections) — `src/main/java/qouteall/imm_ptl/core/render/context_management/WorldRenderInfo.java`
- *... and 229 more nodes in this community*

## Relationships

- [Вспомогательные структуры и диагностика IPSable](Вспомогательные_структуры_и_диагностика_IPSable.md) (341 shared connections)
- [Базовые утилиты и ядро Immersive Portals (Helper, McHelper)](Базовые_утилиты_и_ядро_Immersive_Portals_Helper,_McHelper.md) (332 shared connections)
- [Матрицы камеры и обёртки рендера (GameRenderer, Staff)](Матрицы_камеры_и_обёртки_рендера_GameRenderer,_Staff.md) (102 shared connections)
- [Загрузчик клиентских миров и звук через порталы (ClientWorldLoader)](Загрузчик_клиентских_миров_и_звук_через_порталы_ClientWorldLoader.md) (88 shared connections)
- [Инъекции миксинов рендера, сборки и совместимости](Инъекции_миксинов_рендера,_сборки_и_совместимости.md) (76 shared connections)
- [Состояние портала и динамическая телепортация](Состояние_портала_и_динамическая_телепортация.md) (57 shared connections)
- [Переключение миров при рендере и буферы (MixinLevelRenderer)](Переключение_миров_при_рендере_и_буферы_MixinLevelRenderer.md) (56 shared connections)
- [Клиентские хуки Minecraft, сети и частиц](Клиентские_хуки_Minecraft,_сети_и_частиц.md) (55 shared connections)
- [Сущность портала, зеркала и флип корабля (Portal, IplShipFlip)](Сущность_портала,_зеркала_и_флип_корабля_Portal,_IplShipFlip.md) (55 shared connections)
- [Управление измерениями и глобальные порталы IP](Управление_измерениями_и_глобальные_порталы_IP.md) (48 shared connections)
- [Предметы-инструменты IP и периферия (PortalWandItem)](Предметы-инструменты_IP_и_периферия_PortalWandItem.md) (46 shared connections)
- [Хуки привязки GL-шейдеров и диагностика клипа (IplProgramBindHook)](Хуки_привязки_GL-шейдеров_и_диагностика_клипа_IplProgramBindHook.md) (31 shared connections)

## Source Files

- `src/main/java/de/nick1st/imm_ptl/events/ClientCleanupEvent.java`
- `src/main/java/de/nick1st/imm_ptl/events/ClientExitEvent.java`
- `src/main/java/de/nick1st/imm_ptl/events/DimensionEvents.java`
- `src/main/java/ipl/sable/client/IplStaffFocus.java`
- `src/main/java/ipl/sable/render/IplForeignPerspective.java`
- `src/main/java/ipl/sable/render/IplSubLevelRenderVisibility.java`
- `src/main/java/ipl/sable/render/clip/IplClipPlanes.java`
- `src/main/java/qouteall/imm_ptl/core/CHelper.java`
- `src/main/java/qouteall/imm_ptl/core/ClientWorldLoader.java`
- `src/main/java/qouteall/imm_ptl/core/IPCGlobal.java`
- `src/main/java/qouteall/imm_ptl/core/IPGlobal.java`
- `src/main/java/qouteall/imm_ptl/core/IPModMainClient.java`
- `src/main/java/qouteall/imm_ptl/core/ScaleUtilsClient.java`
- `src/main/java/qouteall/imm_ptl/core/api/example/ExampleGuiPortalRendering.java`
- `src/main/java/qouteall/imm_ptl/core/block_manipulation/BlockManipulationClient.java`
- `src/main/java/qouteall/imm_ptl/core/compat/IPFlywheelCompat.java`
- `src/main/java/qouteall/imm_ptl/core/compat/IPPortingLibCompat.java`
- `src/main/java/qouteall/imm_ptl/core/compat/iris_compatibility/ExperimentalIrisPortalRenderer.java`
- `src/main/java/qouteall/imm_ptl/core/compat/iris_compatibility/IrisCompatibilityPortalRenderer.java`
- `src/main/java/qouteall/imm_ptl/core/compat/iris_compatibility/IrisForegroundMask.java`

## Audit Trail

- EXTRACTED: 2883 (100%)
- INFERRED: 12 (0%)
- AMBIGUOUS: 0 (0%)

---

*Part of the graphify knowledge wiki. See [index](index.md) to navigate.*