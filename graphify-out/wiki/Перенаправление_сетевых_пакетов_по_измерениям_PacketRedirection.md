# Перенаправление сетевых пакетов по измерениям (PacketRedirection)

> 117 nodes · cohesion 0.04

## Key Concepts

- **PacketRedirection.java** (57 connections) — `src/main/java/qouteall/imm_ptl/core/network/PacketRedirection.java`
- **ImmPtlChunkTracking.java** (51 connections) — `src/main/java/qouteall/imm_ptl/core/chunk_loading/ImmPtlChunkTracking.java`
- **PortalAPI.java** (46 connections) — `src/main/java/qouteall/imm_ptl/core/api/PortalAPI.java`
- **net.minecraft.network.protocol.Packet** (45 connections)
- **MixinPlayerList.java** (45 connections) — `src/main/java/qouteall/imm_ptl/core/mixin/common/other_sync/MixinPlayerList.java`
- **PacketRedirection** (35 connections) — `src/main/java/qouteall/imm_ptl/core/network/PacketRedirection.java`
- **MixinTrackedEntity.java** (31 connections) — `src/main/java/qouteall/imm_ptl/core/mixin/common/entity_sync/MixinTrackedEntity.java`
- **PlayerChunkLoading.java** (30 connections) — `src/main/java/qouteall/imm_ptl/core/chunk_loading/PlayerChunkLoading.java`
- **MixinChunkHolder.java** (22 connections) — `src/main/java/qouteall/imm_ptl/core/mixin/common/chunk_sync/MixinChunkHolder.java`
- **.createRedirectedMessage()** (22 connections) — `src/main/java/qouteall/imm_ptl/core/network/PacketRedirection.java`
- **MixinServerGamePacketListenerImpl_Redirect.java** (19 connections) — `src/main/java/qouteall/imm_ptl/core/mixin/common/entity_sync/MixinServerGamePacketListenerImpl_Redirect.java`
- **net.minecraft.server.network.ServerGamePacketListenerImpl** (18 connections)
- **PacketRedirectionClient.java** (18 connections) — `src/main/java/qouteall/imm_ptl/core/network/PacketRedirectionClient.java`
- **WorldInfoSender.java** (17 connections) — `src/main/java/qouteall/imm_ptl/core/chunk_loading/WorldInfoSender.java`
- **MixinMultiPlayerGameMode** (17 connections) — `src/main/java/qouteall/imm_ptl/core/mixin/client/interaction/MixinMultiPlayerGameMode.java`
- **EntitySync.java** (15 connections) — `src/main/java/qouteall/imm_ptl/core/chunk_loading/EntitySync.java`
- **net.minecraft.network.protocol.game.ClientGamePacketListener** (13 connections)
- **.ip_broadcastMerged()** (13 connections) — `src/main/java/qouteall/imm_ptl/core/mixin/common/other_sync/MixinPlayerList.java`
- **Payload** (12 connections) — `src/main/java/qouteall/imm_ptl/core/network/PacketRedirection.java`
- **.sendRedirectedPacket()** (12 connections) — `src/main/java/qouteall/imm_ptl/core/network/PacketRedirection.java`
- **org.spongepowered.asm.mixin.injection.ModifyArg** (11 connections)
- **MixinPlayerList** (11 connections) — `src/main/java/qouteall/imm_ptl/core/mixin/common/other_sync/MixinPlayerList.java`
- **.sendRedirectedMessage()** (11 connections) — `src/main/java/qouteall/imm_ptl/core/network/PacketRedirection.java`
- **PacketRedirectionClient** (10 connections) — `src/main/java/qouteall/imm_ptl/core/network/PacketRedirectionClient.java`
- **.ip_redirectPacket()** (9 connections) — `src/main/java/qouteall/imm_ptl/core/mixin/client/interaction/MixinMultiPlayerGameMode.java`
- *... and 92 more nodes in this community*

## Relationships

- [Базовые утилиты и ядро Immersive Portals (Helper, McHelper)](Базовые_утилиты_и_ядро_Immersive_Portals_Helper,_McHelper.md) (54 shared connections)
- [Управление измерениями и глобальные порталы IP](Управление_измерениями_и_глобальные_порталы_IP.md) (49 shared connections)
- [Вспомогательные структуры и диагностика IPSable](Вспомогательные_структуры_и_диагностика_IPSable.md) (48 shared connections)
- [Инъекции миксинов рендера, сборки и совместимости](Инъекции_миксинов_рендера,_сборки_и_совместимости.md) (39 shared connections)
- [Серверный трекинг чанков через порталы и жезл порталов](Серверный_трекинг_чанков_через_порталы_и_жезл_порталов.md) (37 shared connections)
- [Клиентский рендер порталов и телепортация IP](Клиентский_рендер_порталов_и_телепортация_IP.md) (20 shared connections)
- [Клиентские хуки Minecraft, сети и частиц](Клиентские_хуки_Minecraft,_сети_и_частиц.md) (19 shared connections)
- [Хуки взаимодействия игрока с блоками и освещения Flywheel](Хуки_взаимодействия_игрока_с_блоками_и_освещения_Flywheel.md) (16 shared connections)
- [Трекеры сущностей и карты чанков сервера (MixinTrackedEntity)](Трекеры_сущностей_и_карты_чанков_сервера_MixinTrackedEntity.md) (16 shared connections)
- [Порталы мирового зацикливания (WorldWrappingPortal)](Порталы_мирового_зацикливания_WorldWrappingPortal.md) (13 shared connections)
- [Сетевые кадры координат игроков на проекциях (IplEntityFrames)](Сетевые_кадры_координат_игроков_на_проекциях_IplEntityFrames.md) (11 shared connections)
- [Стек измерений и загрузчики чанков (Dimension Stack)](Стек_измерений_и_загрузчики_чанков_Dimension_Stack.md) (10 shared connections)

## Source Files

- `src/main/java/ipl/sable/mixin/client/VeilPacketContextMixin.java`
- `src/main/java/qouteall/imm_ptl/core/ClientWorldLoader.java`
- `src/main/java/qouteall/imm_ptl/core/IPMcHelper.java`
- `src/main/java/qouteall/imm_ptl/core/api/PortalAPI.java`
- `src/main/java/qouteall/imm_ptl/core/block_manipulation/BlockManipulationClient.java`
- `src/main/java/qouteall/imm_ptl/core/chunk_loading/EntitySync.java`
- `src/main/java/qouteall/imm_ptl/core/chunk_loading/ImmPtlChunkTracking.java`
- `src/main/java/qouteall/imm_ptl/core/chunk_loading/PlayerChunkLoading.java`
- `src/main/java/qouteall/imm_ptl/core/chunk_loading/WorldInfoSender.java`
- `src/main/java/qouteall/imm_ptl/core/compat/mixin/cardinal_comp/MixinCardinalCompComponentKey.java`
- `src/main/java/qouteall/imm_ptl/core/ducks/IEChunkHolder.java`
- `src/main/java/qouteall/imm_ptl/core/ducks/IEClientPlayerInteractionManager.java`
- `src/main/java/qouteall/imm_ptl/core/ducks/IEWorld.java`
- `src/main/java/qouteall/imm_ptl/core/mixin/client/interaction/MixinMultiPlayerGameMode.java`
- `src/main/java/qouteall/imm_ptl/core/mixin/client/render/MixinGameRenderer.java`
- `src/main/java/qouteall/imm_ptl/core/mixin/client/sync/MixinMinecraft_RedirectedPacket.java`
- `src/main/java/qouteall/imm_ptl/core/mixin/common/chunk_sync/IEServerCommonPacketListenerImpl.java`
- `src/main/java/qouteall/imm_ptl/core/mixin/common/chunk_sync/MixinChunkHolder.java`
- `src/main/java/qouteall/imm_ptl/core/mixin/common/entity_sync/MixinServerEntity.java`
- `src/main/java/qouteall/imm_ptl/core/mixin/common/entity_sync/MixinServerGamePacketListenerImpl_Redirect.java`

## Audit Trail

- EXTRACTED: 684 (99%)
- INFERRED: 7 (1%)
- AMBIGUOUS: 0 (0%)

---

*Part of the graphify knowledge wiki. See [index](index.md) to navigate.*