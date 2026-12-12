# Загрузчик клиентских миров и звук через порталы (ClientWorldLoader)

> 101 nodes · cohesion 0.03

## Key Concepts

- **ClientLevel** (205 connections) — `tests/render/fixtures/net/minecraft/client/multiplayer/ClientLevel.java`
- **ClientWorldLoader** (89 connections) — `src/main/java/qouteall/imm_ptl/core/ClientWorldLoader.java`
- **IrisPortalSurface.java** (45 connections) — `src/main/java/qouteall/imm_ptl/core/compat/iris_compatibility/IrisPortalSurface.java`
- **MixinClientLevel.java** (38 connections) — `src/main/java/qouteall/imm_ptl/core/mixin/client/MixinClientLevel.java`
- **ImmPtlClientChunkMap.java** (37 connections) — `src/main/java/qouteall/imm_ptl/core/chunk_loading/ImmPtlClientChunkMap.java`
- **ImmPtlNetworking.java** (36 connections) — `src/main/java/qouteall/imm_ptl/core/network/ImmPtlNetworking.java`
- **ClientLevel.java** (27 connections) — `tests/render/fixtures/net/minecraft/client/multiplayer/ClientLevel.java`
- **CrossPortalSound.java** (24 connections) — `src/main/java/qouteall/imm_ptl/core/teleportation/CrossPortalSound.java`
- **MixinClientLevel_Sound.java** (20 connections) — `src/main/java/qouteall/imm_ptl/core/mixin/client/sound/MixinClientLevel_Sound.java`
- **GlobalPortalStorageClient.java** (19 connections) — `src/main/java/qouteall/imm_ptl/core/portal/global_portals/GlobalPortalStorageClient.java`
- **IEClientWorld** (17 connections) — `src/main/java/qouteall/imm_ptl/core/ducks/IEClientWorld.java`
- **CountDownInt** (17 connections) — `src/main/java/qouteall/q_misc_util/my_util/CountDownInt.java`
- **.withSwitchedWorld()** (14 connections) — `src/main/java/qouteall/imm_ptl/core/ClientWorldLoader.java`
- **RequiemCompatClient.java** (13 connections) — `src/main/java/qouteall/imm_ptl/core/platform_specific/RequiemCompatClient.java`
- **.createCrossPortalSound()** (12 connections) — `src/main/java/qouteall/imm_ptl/core/teleportation/CrossPortalSound.java`
- **.onPlaySound()** (11 connections) — `src/main/java/qouteall/imm_ptl/core/mixin/client/sound/MixinClientLevel_Sound.java`
- **IplMaterialSnapshot.java** (10 connections) — `src/main/java/ipl/sable/transit/IplMaterialSnapshot.java`
- **IplContraptionCollisionClient.java** (9 connections) — `src/main/java/ipl/sable/client/IplContraptionCollisionClient.java`
- **IEClientLevel_Accessor.java** (8 connections) — `src/main/java/qouteall/imm_ptl/core/mixin/client/accessor/IEClientLevel_Accessor.java`
- **levelchunk** (7 connections)
- **net.minecraft.client.multiplayer.ClientChunkCache** (7 connections)
- **.tryReplaceWithPacketData()** (7 connections) — `src/main/java/ipl/sable/client/IplPlotChunkRouting.java`
- **.disposeDimensionDynamically()** (7 connections) — `src/main/java/qouteall/imm_ptl/core/ClientWorldLoader.java`
- **.tickRemoteWorld()** (7 connections) — `src/main/java/qouteall/imm_ptl/core/ClientWorldLoader.java`
- **MixinClientLevel_Sound** (7 connections) — `src/main/java/qouteall/imm_ptl/core/mixin/client/sound/MixinClientLevel_Sound.java`
- *... and 76 more nodes in this community*

## Relationships

- [Клиентский рендер порталов и телепортация IP](Клиентский_рендер_порталов_и_телепортация_IP.md) (88 shared connections)
- [Базовые утилиты и ядро Immersive Portals (Helper, McHelper)](Базовые_утилиты_и_ядро_Immersive_Portals_Helper,_McHelper.md) (73 shared connections)
- [Вспомогательные структуры и диагностика IPSable](Вспомогательные_структуры_и_диагностика_IPSable.md) (73 shared connections)
- [Инъекции миксинов рендера, сборки и совместимости](Инъекции_миксинов_рендера,_сборки_и_совместимости.md) (35 shared connections)
- [Управление измерениями и глобальные порталы IP](Управление_измерениями_и_глобальные_порталы_IP.md) (33 shared connections)
- [Синхронизация клиентских миров и пакетов верёвок](Синхронизация_клиентских_миров_и_пакетов_верёвок.md) (31 shared connections)
- [Клиентские хуки Minecraft, сети и частиц](Клиентские_хуки_Minecraft,_сети_и_частиц.md) (23 shared connections)
- [Переключение миров при рендере и буферы (MixinLevelRenderer)](Переключение_миров_при_рендере_и_буферы_MixinLevelRenderer.md) (17 shared connections)
- [Предметы-инструменты IP и периферия (PortalWandItem)](Предметы-инструменты_IP_и_периферия_PortalWandItem.md) (12 shared connections)
- [Клиентская карта загруженных чанков IP (ImmPtlClientChunkMap)](Клиентская_карта_загруженных_чанков_IP_ImmPtlClientChunkMap.md) (11 shared connections)
- [Сущность портала, зеркала и флип корабля (Portal, IplShipFlip)](Сущность_портала,_зеркала_и_флип_корабля_Portal,_IplShipFlip.md) (11 shared connections)
- [Серверная телепортация игроков и сущностей](Серверная_телепортация_игроков_и_сущностей.md) (11 shared connections)

## Source Files

- `src/main/java/de/nick1st/imm_ptl/events/DimensionEvents.java`
- `src/main/java/ipl/sable/client/IplContraptionCollisionClient.java`
- `src/main/java/ipl/sable/client/IplPlotChunkRouting.java`
- `src/main/java/ipl/sable/transit/IplMaterialSnapshot.java`
- `src/main/java/qouteall/imm_ptl/core/CHelper.java`
- `src/main/java/qouteall/imm_ptl/core/ClientWorldLoader.java`
- `src/main/java/qouteall/imm_ptl/core/chunk_loading/ImmPtlClientChunkMap.java`
- `src/main/java/qouteall/imm_ptl/core/collision/CollisionHelperClient.java`
- `src/main/java/qouteall/imm_ptl/core/compat/EntityCullingCompat.java`
- `src/main/java/qouteall/imm_ptl/core/compat/iris_compatibility/IrisPortalSurface.java`
- `src/main/java/qouteall/imm_ptl/core/compat/mixin/entityculling/MixinEntityCullingBlockProvider.java`
- `src/main/java/qouteall/imm_ptl/core/compat/mixin/entityculling/MixinEntityCullingModBase.java`
- `src/main/java/qouteall/imm_ptl/core/ducks/IEClientPlayNetworkHandler.java`
- `src/main/java/qouteall/imm_ptl/core/ducks/IEClientWorld.java`
- `src/main/java/qouteall/imm_ptl/core/ducks/IEParticleManager.java`
- `src/main/java/qouteall/imm_ptl/core/mixin/client/MixinClientLevel.java`
- `src/main/java/qouteall/imm_ptl/core/mixin/client/accessor/IEClientLevelData.java`
- `src/main/java/qouteall/imm_ptl/core/mixin/client/accessor/IEClientLevel_Accessor.java`
- `src/main/java/qouteall/imm_ptl/core/mixin/client/particle/MixinParticleEngine.java`
- `src/main/java/qouteall/imm_ptl/core/mixin/client/sound/MixinClientLevel_Sound.java`

## Audit Trail

- EXTRACTED: 755 (97%)
- INFERRED: 22 (3%)
- AMBIGUOUS: 0 (0%)

---

*Part of the graphify knowledge wiki. See [index](index.md) to navigate.*