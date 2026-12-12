# Клиентские хуки Minecraft, сети и частиц

> 244 nodes · cohesion 0.02

## Key Concepts

- **org.spongepowered.asm.mixin.injection.Inject** (457 connections)
- **org.spongepowered.asm.mixin.injection.callback.CallbackInfo** (352 connections)
- **net.minecraft.network.FriendlyByteBuf** (54 connections)
- **level** (42 connections)
- **MixinMinecraft** (23 connections) — `src/main/java/qouteall/imm_ptl/core/mixin/client/MixinMinecraft.java`
- **ImmPtlNetworkConfig** (21 connections) — `src/main/java/qouteall/imm_ptl/core/network/ImmPtlNetworkConfig.java`
- **MixinParticleEngine.java** (19 connections) — `src/main/java/qouteall/imm_ptl/core/mixin/client/particle/MixinParticleEngine.java`
- **MixinIrisRenderingPipeline** (17 connections) — `src/main/java/qouteall/imm_ptl/core/compat/mixin/iris/MixinIrisRenderingPipeline.java`
- **MixinScreenEffectRenderer.java** (16 connections) — `src/main/java/qouteall/imm_ptl/core/mixin/client/render/MixinScreenEffectRenderer.java`
- **FlywheelEmbeddedEnvironmentMixin.java** (15 connections) — `src/main/java/ipl/sable/mixin/client/FlywheelEmbeddedEnvironmentMixin.java`
- **ServerCommonPacketListenerMixin.java** (15 connections) — `src/main/java/ipl/sable/mixin/ServerCommonPacketListenerMixin.java`
- **IEPlayerMoveC2SPacket** (15 connections) — `src/main/java/qouteall/imm_ptl/core/ducks/IEPlayerMoveC2SPacket.java`
- **MixinClientboundPlayerPositionPacket.java** (13 connections) — `src/main/java/qouteall/imm_ptl/core/mixin/client/sync/MixinClientboundPlayerPositionPacket.java`
- **sync/MixinServerboundMovePlayerPacketPos.java** (13 connections) — `src/main/java/qouteall/imm_ptl/core/mixin/client/sync/MixinServerboundMovePlayerPacketPos.java`
- **MixinServerBoundMovePlayerPacketPosRot.java** (13 connections) — `src/main/java/qouteall/imm_ptl/core/mixin/client/sync/MixinServerBoundMovePlayerPacketPosRot.java`
- **sync/MixinServerboundMovePlayerPacketRot.java** (13 connections) — `src/main/java/qouteall/imm_ptl/core/mixin/client/sync/MixinServerboundMovePlayerPacketRot.java`
- **sync/MixinServerboundMovePlayerPacketStatusOnly.java** (13 connections) — `src/main/java/qouteall/imm_ptl/core/mixin/client/sync/MixinServerboundMovePlayerPacketStatusOnly.java`
- **MixinThrownEnderPearl.java** (13 connections) — `src/main/java/qouteall/imm_ptl/core/mixin/common/collision/MixinThrownEnderPearl.java`
- **StopTrackingPacketMixin.java** (12 connections) — `src/main/java/ipl/sable/mixin/client/StopTrackingPacketMixin.java`
- **MixinParticleEngine** (12 connections) — `src/main/java/qouteall/imm_ptl/core/mixin/client/particle/MixinParticleEngine.java`
- **MixinFrustum** (12 connections) — `src/main/java/qouteall/imm_ptl/core/mixin/client/render/optimization/MixinFrustum.java`
- **MixinItemStackComponentizationFix.java** (12 connections) — `src/main/java/qouteall/imm_ptl/peripheral/mixin/common/dfu/MixinItemStackComponentizationFix.java`
- **MixinIrisFinalPassRenderer.java** (11 connections) — `src/main/java/qouteall/imm_ptl/core/compat/mixin/iris/MixinIrisFinalPassRenderer.java`
- **MixinGameRenderer_B.java** (11 connections) — `src/main/java/qouteall/imm_ptl/core/mixin/client/interaction/MixinGameRenderer_B.java`
- **MixinServerGamePacketListenerImpl_ChunkSync.java** (11 connections) — `src/main/java/qouteall/imm_ptl/core/mixin/common/chunk_sync/MixinServerGamePacketListenerImpl_ChunkSync.java`
- *... and 219 more nodes in this community*

## Relationships

- [Инъекции миксинов рендера, сборки и совместимости](Инъекции_миксинов_рендера,_сборки_и_совместимости.md) (281 shared connections)
- [Матрицы камеры и обёртки рендера (GameRenderer, Staff)](Матрицы_камеры_и_обёртки_рендера_GameRenderer,_Staff.md) (74 shared connections)
- [Клиентский рендер порталов и телепортация IP](Клиентский_рендер_порталов_и_телепортация_IP.md) (55 shared connections)
- [Базовые утилиты и ядро Immersive Portals (Helper, McHelper)](Базовые_утилиты_и_ядро_Immersive_Portals_Helper,_McHelper.md) (38 shared connections)
- [Проходы отрисовки проекций и трекинг кораблей (LevelRendererProjection)](Проходы_отрисовки_проекций_и_трекинг_кораблей_LevelRendererProjection.md) (37 shared connections)
- [Переключение миров при рендере и буферы (MixinLevelRenderer)](Переключение_миров_при_рендере_и_буферы_MixinLevelRenderer.md) (35 shared connections)
- [Хуки взаимодействия игрока с блоками и освещения Flywheel](Хуки_взаимодействия_игрока_с_блоками_и_освещения_Flywheel.md) (33 shared connections)
- [Управление измерениями и глобальные порталы IP](Управление_измерениями_и_глобальные_порталы_IP.md) (33 shared connections)
- [Синхронизация клиентских миров и пакетов верёвок](Синхронизация_клиентских_миров_и_пакетов_верёвок.md) (30 shared connections)
- [Загрузчик клиентских миров и звук через порталы (ClientWorldLoader)](Загрузчик_клиентских_миров_и_звук_через_порталы_ClientWorldLoader.md) (23 shared connections)
- [Маршрутизация плотов между измерениями и масштаб Pocket Sized](Маршрутизация_плотов_между_измерениями_и_масштаб_Pocket_Sized.md) (22 shared connections)
- [Удалённые вызовы RPC и события жизненного цикла порталов](Удалённые_вызовы_RPC_и_события_жизненного_цикла_порталов.md) (22 shared connections)

## Source Files

- `src/main/java/ipl/sable/client/IplSharedClock.java`
- `src/main/java/ipl/sable/mixin/ControlledContraptionLoadMixin.java`
- `src/main/java/ipl/sable/mixin/EntitySubLevelUtilMixin.java`
- `src/main/java/ipl/sable/mixin/LevelPlotMixin.java`
- `src/main/java/ipl/sable/mixin/MinecraftServerMixin.java`
- `src/main/java/ipl/sable/mixin/PlungerEntityMixin.java`
- `src/main/java/ipl/sable/mixin/Rapier3DMixin.java`
- `src/main/java/ipl/sable/mixin/ServerCommonPacketListenerMixin.java`
- `src/main/java/ipl/sable/mixin/ServerPlayerMixin.java`
- `src/main/java/ipl/sable/mixin/ServerSubLevelContainerMixin.java`
- `src/main/java/ipl/sable/mixin/SimAssemblyHelperMixin.java`
- `src/main/java/ipl/sable/mixin/client/ClientLevelGhostEntityMixin.java`
- `src/main/java/ipl/sable/mixin/client/ClientSubLevelContainerMixin.java`
- `src/main/java/ipl/sable/mixin/client/ClientSubLevelMixin.java`
- `src/main/java/ipl/sable/mixin/client/ContraptionHandlerRemoteMixin.java`
- `src/main/java/ipl/sable/mixin/client/CreateActuatorSyncMixin.java`
- `src/main/java/ipl/sable/mixin/client/CreateBearingSyncMixin.java`
- `src/main/java/ipl/sable/mixin/client/CreateClockworkSyncMixin.java`
- `src/main/java/ipl/sable/mixin/client/FlywheelEmbeddedEnvironmentMixin.java`
- `src/main/java/ipl/sable/mixin/client/FlywheelEnvironmentStorageMixin.java`

## Audit Trail

- EXTRACTED: 1598 (98%)
- INFERRED: 35 (2%)
- AMBIGUOUS: 0 (0%)

---

*Part of the graphify knowledge wiki. See [index](index.md) to navigate.*