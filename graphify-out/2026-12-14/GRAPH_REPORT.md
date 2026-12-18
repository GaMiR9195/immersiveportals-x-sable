# Graph Report - ipsable-tests2  (2026-12-14)

## Corpus Check
- 1055 files · ~595,232 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 34 file(s) not represented in the graph (top: (none) 9, .toml 6, .fsh 6)

## Summary
- 13084 nodes · 47013 edges · 366 communities (183 shown, 183 thin omitted)
- Extraction: 94% EXTRACTED · 6% INFERRED · 0% AMBIGUOUS · INFERRED: 2700 edges (avg confidence: 0.82)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `48a3ea27`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- Ядро геометрии и узкой фазы Rapier (ColliderSet, NarrowPhase)
- parallel_solver_constraints.rs
- CopySign
- list
- LevelRendererProjectionMixin.java
- IntegrationParameters
- Helper
- Pose
- AARotation
- Шарниры, оси и моторы Rapier (GenericJoint)
- com.mojang.blaze3d.vertex.PoseStack
- Real
- net.minecraft.world.phys.Vec3
- Многозвенные механизмы и инверсная кинематика Rapier (Multibody)
- Маршрутизация плотов между измерениями и масштаб Pocket Sized
- Твёрдые тела, плавучесть и CCD в Rapier (RigidBody)
- Пайплайн пространственных запросов и контроллер персонажа Rapier
- Геометрические формы порталов (PortalShape, Box, Rectangular)
- StraddleMapping
- PrismaticJoint
- org.spongepowered.asm.mixin.injection.Redirect
- net.minecraft.server.MinecraftServer
- .registerPortalAnimationCommands
- net.minecraft.world.level.Level
- SolverVel
- org.spongepowered.asm.mixin.Mixin
- PinSlotJoint
- Якоря и меж-кадровая память маршрутов моделей (IplRouteMemory)
- Команды управления порталами и кораблями (/portal, /ipxsable)
- dev.ryanhcode.sable.sublevel.SubLevel
- dev.ryanhcode.sable.sublevel.ServerSubLevel
- Маршрутизация моделей блок-сущностей и перехват Flywheel
- EdgeIndex
- Целочисленные коробки и поиск рамок Незер-портала (IntBox)
- WorldWrappingPortal
- IplParentDimSync.java
- Сессии проекций в Атласе и выбор флипа (IplAtlasStraddleSession)
- net.minecraft.network.FriendlyByteBuf
- IplRouteFrame
- Кватернионы и привязка порталов к кораблям (IplShipPortalAnchor)
- net.minecraft.client.multiplayer.ClientLevel
- dev.ryanhcode.sable.sublevel.ClientSubLevel
- Pose
- net.minecraft.world.entity.Entity
- VertexBufferMixin
- IplStaffBeamRoutes
- NBT-сериализация меток кусков и сессий
- Повоксельная карта кусков и материал контрапций (IplPieceMap)
- Отрисовка сущностей на границе портала (CrossPortalEntityRenderer)
- ClientSubLevel
- SectionPos
- IplGrabLink
- org.spongepowered.asm.mixin.injection.ModifyVariable
- UnilateralPortalState
- Portal
- SubLevelContainerMixin.java
- CI-пайплайны сборки и публикации Rapier
- net.minecraft.core.Direction
- Разрезание и маршрутизация 3D-моделей через проёмы (IplRouteSolver)
- Сопоставление блочных рамок кастомных порталов (BlockPortalShape)
- ImmPtlChunkTickets.java
- IplGrabChain
- IplOpening
- IplRapierNatives
- CrossProductMatrix
- Трекер истории кусков и протяжка проёмов (IplPieceTracker)
- Архитектурные спецификации Атласа, рефакторинга и гайд моддеров
- com.mojang.blaze3d.vertex.VertexConsumer
- net.minecraft.world.entity.Entity
- Жизненный цикл сессий и пути порталов (IplSessionLifecycle)
- Корневой JNI-интерфейс нативной библиотеки Rapier (lib.rs)
- RigidBodyActivation
- arena.rs
- Перенос частиц сквозь порталы (ParticleTeleportation)
- dev.ryanhcode.sable.companion.math.BoundingBox3dc
- net.minecraft.server.level.ServerLevel
- PortalCollisionHandler
- Нативное расширение кусков и апертур ABI 10 (ipl_ext.rs)
- CommandStickItem
- Генераторы чанков альтернативных измерений (DelegatedChunkGenerator)
- net.minecraft.nbt.CompoundTag
- Диспетчер пар столкновений кораблей и террайна (dispatcher.rs)
- .initClient
- SpringJoint
- Миксины загрузки чанков (ChunkMap)
- PortalRenderer
- Октодерево воксельного коллайдера Marten (SubLevelOctree)
- Index
- Нативная симуляция верёвок Sable в Rapier (rope.rs)
- Отладочный рендер физической сцены Rapier
- IplStraddleSessionStore
- IrisHistoryTargets
- SimdReal
- ClippedQuadConsumer
- IplModelRecorder
- StaffDragSessionMixin.java
- net.minecraft.core.SectionPos
- Uniform
- .render
- IplPieceRender
- org.spongepowered.asm.mixin.gen.Accessor
- Helper
- Видимость порталов и аппаратные GL-запросы (PortalRenderInfo)
- .decodeIncomingPosition
- Настройка частоты солвера и воксельных коллайдеров (voxel_collider.rs)
- Документация архитектуры 0.6.0 и история релизов (README060NEW, changelog)
- Скрипты проверки шейдеров и таблицы импорта Windows DLL
- Основной рендерер порталов под шейдеры Iris (IrisPortalRenderer)
- Геометрия апертур и разбиение формы контрапции (IplContraptionShape)
- Отсечение невидимых зон за порталом (FrustumCuller)
- net.minecraft.core.SectionPos
- Загрузчики и условия применения Mixin-плагинов
- Клиентские отладочные команды и стартовые уведомления
- Форматирование NBT-информации о порталах в чат
- StaffDragSessionMixin
- Контексты рендера шейдеров Iris в порталах (IrisViewContexts)
- Генератор парящих островов (NormalSkylandGenerator)
- ImmPtlViewArea
- Нативные джойнты Sable и обновление якорей всех карт (joints.rs)
- .newGetRandomTriCompositeExpression
- ChunkedRenderDataMixin.java
- GcMonitor
- MixinRenderSection
- Индикатор загрузки чанков в портале (LoadingIndicatorEntity)
- Менеджер дистанции загрузки чанков сервера (IEDistanceManager)
- Arena<T>
- .redirectCreateAreaHelper
- Модуль GeometryUtil
- Документация и журнал изменений движка Rapier
- Вспомогательная вёрстка экранов GUI (GuiHelper)
- ScalingSquareForm
- IplClipShaderInjector
- net.minecraft.world.entity.player.Player
- BlockTraverse
- Клиентская карта загруженных чанков IP (ImmPtlClientChunkMap)
- IrisCompatibilityPortalRenderer
- InteractionGraph<N, E>
- com.mojang.blaze3d.pipeline.RenderTarget
- CI-бенчмарки производительности Rapier
- Context
- .init
- Управление уравнениями плоскостей среза (IplClipPlanes)
- dev.ryanhcode.sable.network.client.ClientSableInterpolationState
- Нативная фильтрация контактов по кускам в Rust (hooks.rs, LevelCollider)
- Задачи MyTask
- IplPieces
- DimStackInfo
- net.minecraft.world.entity.EntityType
- Контроллер интерфейса настройки Dimension Stack
- QueryFilter<'a>
- Итераторы арены объектов Rapier
- IrisHistoryTargets.java
- Группы карт измерений Атласа в нативах (ChartId, groups.rs)
- ClientPortalAnimationManagement
- IplOutlineBuffer
- Рендер порталов через трафарет буфера (RendererUsingStencil)
- PortalShapeSerialization
- Мост вызовов при активном моде Iris (IrisInterface)
- Мост вызовов при активном моде Sodium (SodiumInterface)
- Ориентация камеры внутри прохода портала (PortalPassView)
- DimListWidget
- Рендер вида сквозь портал во фреймбуфер (WorldRenderInfo)
- Прикрепление диапазонов квадов к MeshData
- org.joml.Quaterniond
- com.mojang.blaze3d.vertex.BufferBuilder
- PerformanceLevel
- SIMD-изометрии и векторная математика Rapier
- Быстрое хранение блочной формы портала (FastBlockPortalShape)
- com.llamalad7.mixinextras.injector.wrapoperation.Operation
- ContactManifold
- Граф связанных кораблей и якорей к миру (IplLinks)
- final
- Нативные кинематические коллайдеры контрапций (contraptions.rs)
- RotationOps
- net.minecraft.world.level.BlockGetter
- Экспериментальный рендерер порталов для Iris
- Быстрый обход блоков при поиске рамок порталов (FastBlockAccess)
- Rapier3DMixin.java
- ShadowCaster
- Context
- IplSectionRanges
- Топология рёбер маршрутизируемых 3D-моделей (IplRouteTopology)
- RendererDebug
- Счётчики профилирования физического шага Rapier
- Ленивые отображения списков и кортежи (Helper)
- Сохранение буферов истории кадра Iris (IrisHistoryTargets)
- IplStraddleSessionSync
- Очередь подписок на внутренние события Rapier (PubSub)
- DimStackEntryEditScreen
- net.minecraft.core.Holder
- .foreignHolder
- Сброс накопленных импульсов джойнтов при флипе (joint_transit.rs)
- org.jetbrains.annotations.Nullable
- Invoker
- Битовые маски групп столкновений Rapier (InteractionGroups)
- .renderPortalArea
- Модуль IplFrameKey
- Модуль StableClientTimer (.update())
- IrisViewContexts
- Модуль fp_flags (DisableFloatingPointExceptionsFlags)
- Поиск сущностей и контакты с блоками на проекциях (IplProjectionEntities)
- ActiveLevelColliderInfo
- ModifiedObjects<Handle, Object>
- .aimThrough
- MergedMassTrackerAccessor.java
- EntityGetterBridgeMixin.java
- Компиляция секций чанков и диспетчеры уровней (SectionCompilerMixin)
- StaffBeamMixin
- Автопривязка Незер-порталов на борту кораблей (IplShipNetherPortal)
- .drainTimed
- net.minecraft.world.level.entity.PersistentEntitySectionManager
- Модуль QuadTree
- GL41.java
- DimEntryWidget
- IplStaffFocus
- PortalWandItem
- RapierPipelineAccessor.java
- Backdrop
- CloudContext
- Модуль release (with)
- Модуль FUNDING.yml
- .ipl$skipWithoutGraph
- net.minecraft.nbt.ListTag
- NormalSkylandGenerator.java
- Модуль boxes.rs
- Модуль IplClipUniformPatcher
- org.spongepowered.asm.mixin.gen.Invoker
- MixinChunkStatusTasks_BedrockReplacement.java
- Модуль release.yml
- Модуль NormalSkylandGenerator (net.minecraft.world.level.levelgen.)
- pubsub.rs
- Модуль integration_parameters (SpringCoefficients<N>)
- Расширение телепортации для особых сущностей (Эндер-дракон)
- DefaultPortalAnimation
- Модуль IplClientCommand
- Модуль draft_release
- net.minecraft.world.phys.BlockHitResult
- PortalCameraPath
- IPortalInitialScreen.java
- .into_iter
- Info
- Модуль release (natives)
- Модуль Timer
- MixinIrisShadowRenderTargets.java
- qouteall.imm_ptl.core.miscellaneous.IPVanillaCopy
- IntraClusterRelation
- IndexMut2
- IEServerConfigurationPacketListenerImpl.java
- Модуль KeyedTaskList
- Модуль ObjectBuffer
- Модуль portal_wand (Immersive Portals Handheld Tool Ite)
- VisibleSectionDiscovery
- Модуль solver_counters (SolverCounters)
- Модуль release (steps)
- org.spongepowered.asm.mixin.Shadow
- Модуль collision_detection_counters (CollisionDetectionCounters)
- SelectDimensionScreen
- Модуль RendererDummy
- Модуль IPOuterClientMisc
- Модуль opencode (graphify)
- Серверный трекинг чанков через порталы и жезл порталов
- Access
- Модуль ccd_counters (CCDCounters)
- Модуль stages_counters (StagesCounters)
- FrontClipping
- SignalArged
- PortalRendering
- Модуль IPGlobal (EndPortalMode)
- IPConfigGUI.java
- Модуль skyland (Immersive Portals Alternate Dimensi)
- FlywheelStorageAccessor.java
- Модуль run-ci-checks.sh
- IplStraddleSessionStore
- Модуль Cargo (rapier3d)
- IEChunkHolder.java
- RapierConstraintHandleAccessor.java
- IEClientPlayerInteractionManager.java
- Модуль IPGlobal (RenderMode)
- Mesh2D
- IECustomPayloadPacket.java
- Модуль IplClipEquationCache
- Модуль release (env)
- Модуль build-cross.sh
- Модуль counters/mod.rs
- Модуль interaction_groups (Group)
- .record
- IEChunkAccess_AlternateDim.java
- IplEntityPortalModels
- Модуль ChangeAccumulator
- CloudGeometryCache.java
- Модуль graph (EdgeReference<'_, E>)
- Модуль CrossPortalPresence.java
- gl/fixtures/org/jetbrains/annotations/Nullable.java
- fixtures/qouteall/imm_ptl/core/IPGlobal.java
- Модуль BoxPredicate
- Модуль AGENTS.md — Правила навигации по графу знаний проекта (
- Модуль jitpack.yml
- Модуль build-linux.sh
- Модуль graph (Edges<'_, E>)
- Модуль rigid_body_components (RigidBodyDamping<T>)
- Модуль contact_with_coulomb_friction (CoulombContactPointInfos<N>)
- Модуль contact_with_twist_friction (TwistContactPointInfos<N>)
- Модуль joint_velocity_constraint (JointSolverBody<N, LANES>)
- Модуль joint_velocity_constraint (MotorParameters<N>)
- Модуль parallel_solver_constraints (ParallelSolverConstraints<TwoBodyCo)
- Модуль ShadowMapSwapper.java
- Модуль IEPlayerEntity.java
- Модуль IEPlayerListEntry.java
- Модуль IESimpleRegistry.java
- Модуль IEWorldChunk.java
- Модуль IEClientWorld_MA.java
- Модуль gl/run.sh
- Модуль pieces/run.sh
- Модуль render/run.sh
- Модуль timeline/run.sh
- Модуль Cargo (rapier2d)
- Модуль Cargo (rapier2d-f64)
- Модуль Cargo (rapier3d-f64)
- Модуль Cargo (rapier_testbed2d)
- Модуль Cargo (rapier_testbed2d-f64)
- Модуль Cargo (rapier_testbed3d)
- Модуль Cargo (rapier_testbed3d-f64)
- Модуль Portal Helper Block Texture (portal_helper.png)
- render/fixtures/org/jetbrains/annotations/Nullable.java
- MixinIrisIris.java
- MixinReceivingLevelScreen.java
- NetherPortalMode
- IplPortalParticlePaths
- IPEntityEventListenableEntity
- MixinClientboundSectionBlocksUpdatePacket_Debug.java
- net.minecraft.client.gui.screens.Screen
- IERegistryDataLoader.java
- IESodiumRenderRegion
- MixinDedicatedServer.java
- MixinChunkTaskPriorityQueue.java
- MixinLeashable.java
- MixinAbstractArrow.java
- MixinThrowableProjectile.java
- IEChunkCompileTask
- IEServerPlayNetworkHandler

## God Nodes (most connected - your core abstractions)
1. `Portal` - 738 edges
2. `Real` - 465 edges
3. `Helper` - 204 edges
4. `RigidBodySet` - 180 edges
5. `DQuaternion` - 164 edges
6. `McHelper` - 151 edges
7. `RigidBody` - 146 edges
8. `UnilateralPortalState` - 137 edges
9. `Portal` - 134 edges
10. `Pose` - 132 edges

## Surprising Connections (you probably didn't know these)
- `IEClientLevel_Accessor` --references--> `ClientLevel`  [EXTRACTED]
  src/main/java/qouteall/imm_ptl/core/mixin/client/accessor/IEClientLevel_Accessor.java → tests/render/fixtures/net/minecraft/client/multiplayer/ClientLevel.java
- `AXES` --references--> `JointAxis`  [INFERRED]
  natives/rapier/src/joints.rs → natives/engine/rapier/src/dynamics/joint/generic_joint.rs
- `HOWEVERYTHINGWORKS.md — Обзор устройства механик IPSable для моддеров` --conceptually_related_to--> `README060NEW.md — Полная спецификация архитектуры IP × Sable (0.6.0+)`  [INFERRED]
  docs/HOWEVERYTHINGWORKS.md → README060NEW.md
- `IplProjectionRenderSequence` --references--> `ClientSubLevel`  [EXTRACTED]
  src/main/java/ipl/sable/client/IplProjectionRenderSequence.java → tests/render/fixtures/dev/ryanhcode/sable/sublevel/ClientSubLevel.java
- `Cursor` --references--> `ClientSubLevel`  [EXTRACTED]
  src/main/java/ipl/sable/client/IplProjectionRenderSequence.java → tests/render/fixtures/dev/ryanhcode/sable/sublevel/ClientSubLevel.java

## Import Cycles
- 1-file cycle: `natives/engine/rapier/src/pipeline/physics_pipeline.rs -> natives/engine/rapier/src/pipeline/physics_pipeline.rs`
- 1-file cycle: `natives/engine/rapier/src/dynamics/joint/multibody_joint/multibody.rs -> natives/engine/rapier/src/dynamics/joint/multibody_joint/multibody.rs`
- 1-file cycle: `natives/engine/rapier/src/geometry/collider_components.rs -> natives/engine/rapier/src/geometry/collider_components.rs`
- 1-file cycle: `natives/engine/rapier/src/control/character_controller.rs -> natives/engine/rapier/src/control/character_controller.rs`
- 1-file cycle: `natives/engine/rapier/src/utils/pos_ops.rs -> natives/engine/rapier/src/utils/pos_ops.rs`
- 1-file cycle: `natives/engine/rapier/src/utils/rotation_ops.rs -> natives/engine/rapier/src/utils/rotation_ops.rs`
- 1-file cycle: `natives/engine/rapier/src/utils/matrix_column.rs -> natives/engine/rapier/src/utils/matrix_column.rs`
- 1-file cycle: `natives/engine/rapier/src/geometry/mesh_converter.rs -> natives/engine/rapier/src/geometry/mesh_converter.rs`
- 2-file cycle: `natives/engine/rapier/src/dynamics/ccd/ccd_solver.rs -> natives/engine/rapier/src/geometry/narrow_phase.rs -> natives/engine/rapier/src/dynamics/ccd/ccd_solver.rs`
- 2-file cycle: `natives/engine/rapier/src/geometry/narrow_phase.rs -> natives/engine/rapier/src/pipeline/physics_pipeline.rs -> natives/engine/rapier/src/geometry/narrow_phase.rs`
- 2-file cycle: `natives/engine/rapier/src/dynamics/island_manager/manager.rs -> natives/engine/rapier/src/dynamics/island_manager/optimizer.rs -> natives/engine/rapier/src/dynamics/island_manager/manager.rs`
- 2-file cycle: `natives/engine/rapier/src/dynamics/island_manager/manager.rs -> natives/engine/rapier/src/dynamics/rigid_body_set.rs -> natives/engine/rapier/src/dynamics/island_manager/manager.rs`
- 2-file cycle: `natives/engine/rapier/src/dynamics/island_manager/manager.rs -> natives/engine/rapier/src/geometry/collider_set.rs -> natives/engine/rapier/src/dynamics/island_manager/manager.rs`
- 2-file cycle: `natives/engine/rapier/src/dynamics/island_manager/manager.rs -> natives/engine/rapier/src/geometry/narrow_phase.rs -> natives/engine/rapier/src/dynamics/island_manager/manager.rs`
- 2-file cycle: `natives/engine/rapier/src/dynamics/island_manager/manager.rs -> natives/engine/rapier/src/dynamics/joint/impulse_joint/impulse_joint_set.rs -> natives/engine/rapier/src/dynamics/island_manager/manager.rs`
- 2-file cycle: `natives/engine/rapier/src/dynamics/island_manager/island.rs -> natives/engine/rapier/src/dynamics/island_manager/manager.rs -> natives/engine/rapier/src/dynamics/island_manager/island.rs`
- 2-file cycle: `natives/engine/rapier/src/dynamics/joint/impulse_joint/impulse_joint_set.rs -> natives/engine/rapier/src/dynamics/rigid_body_set.rs -> natives/engine/rapier/src/dynamics/joint/impulse_joint/impulse_joint_set.rs`
- 2-file cycle: `natives/engine/rapier/src/dynamics/joint/multibody_joint/multibody.rs -> natives/engine/rapier/src/dynamics/joint/multibody_joint/multibody_joint.rs -> natives/engine/rapier/src/dynamics/joint/multibody_joint/multibody.rs`
- 2-file cycle: `natives/engine/rapier/src/dynamics/joint/multibody_joint/multibody.rs -> natives/engine/rapier/src/dynamics/joint/multibody_joint/multibody_joint_set.rs -> natives/engine/rapier/src/dynamics/joint/multibody_joint/multibody.rs`
- 2-file cycle: `natives/engine/rapier/src/dynamics/rigid_body_set.rs -> natives/engine/rapier/src/geometry/collider_set.rs -> natives/engine/rapier/src/dynamics/rigid_body_set.rs`

## Hyperedges (group relationships)
- **Клиентский конвейер рендеринга сквозь порталы (Секции кусков + Маршрутизатор моделей + Clip-Space + Iris + Culling)** — readme060new_piece_section_rendering, readme060new_portal_model_router_and_flywheel, changelog_universal_clip_space_shader_system, changelog_iris_per_view_shader_pipeline, changelog_portal_culling_and_sodium_perf [EXTRACTED 1.00]
- **Конвейер точного решения портальных контактов внутри форка Rapier (префикс позы, SoA-солвер, нейтрализация контактов без сжатия массива)** — docs_atlas_portal_physics_spec_tier1_tier2_solver_constraints, docs_atlas_portal_physics_spec_neutralize_dont_retain_rule, docs_atlas_portal_physics_audit_results_soa_solver_discovery, docs_atlas_changes_from_dim_agnostic_vendored_rapier_frame_mapping [EXTRACTED 1.00]
- **Единый конвейер портальной физики IPSable (Атлас, Проекции, Sweep Detect, Контрапции)** — docs_howeverythingworks_atlas_single_body_principle, docs_howeverythingworks_piece_projections, docs_howeverythingworks_finite_aperture_sweep, docs_howeverythingworks_mounted_contraptions [EXTRACTED 1.00]
- **Rapier 3D Physics Step Pipeline (Broad-Phase BVH, CCD, Velocity Solver, Bodies & Hooks)** — natives_engine_rapier_changelog_physics_pipeline_and_hooks, natives_engine_rapier_changelog_bvh_broad_phase_and_query_pipeline, natives_engine_rapier_changelog_ccd_and_soft_ccd, natives_engine_rapier_changelog_velocity_constraints_solver, natives_engine_rapier_changelog_rigid_bodies_and_colliders [EXTRACTED 1.00]
- **Пайплайн физики пересечения портала кораблём (Atlas + Образы + Куски + Rapier ABI 10)** — readme060new_atlas_rapier_world, readme060new_image_projection_sessions, readme060new_piece_labels_and_tracker, readme060new_session_lifecycle_and_flip, readme060new_rapier_rust_natives_abi [EXTRACTED 1.00]
- **Бесшовный переезд корабля и его контрапций в другое измерение (Флип + Общие часы + Призрак + Сеть)** — readme060new_session_lifecycle_and_flip, readme060new_shared_clock_and_ghost, readme060new_network_tracking_and_sync, readme060new_ship_create_contraptions, changelog_contraption_registry_and_transit [EXTRACTED 1.00]
- **Эволюция портальной физики кораблей: от хост-измерения и серво-клонов (v2) к единому миру Atlas с image-коллайдерами и модели кусков (0.6.0)** — docs_refactor_spec_sable_sublevels_dimension, docs_dim_agnostic_portal_physics_spec_dynamic_clone_servo, docs_atlas_portal_physics_spec_atlas_charts_world, docs_atlas_portal_physics_spec_image_colliders, docs_renames_0_6_0_piece_model_replaces_sweep_detector [INFERRED 0.95]
- **Бесшовная клиентская синхронизация и интерполяция при проходе через портал (преобразование буфера снимков, счётчик кадров, единые часы 0.6.0)** — docs_refactor_spec_hosted_transit_flip, docs_portal_fix_0_5_2_in_place_snapshot_interpolation_remap, docs_portal_fix_0_5_2_first_destination_tick_and_frame_counter, docs_renames_0_6_0_shared_timeline_and_ghost_continuation [INFERRED 0.95]
- **Immersive Portals Alternate Dimension Stack Preview Icons** — src_main_resources_assets_immersive_portals_textures_dimension_bright_skyland_texture, src_main_resources_assets_immersive_portals_textures_dimension_bright_void_texture, src_main_resources_assets_immersive_portals_textures_dimension_chaos_texture, src_main_resources_assets_immersive_portals_textures_dimension_skyland_texture, src_main_resources_assets_immersive_portals_textures_dimension_void_texture [INFERRED 0.95]
- **Rapier3D External Mesh & URDF Robot Loading Ecosystem** — natives_engine_rapier_crates_rapier3d_meshloader_readme_crate, natives_engine_rapier_crates_rapier3d_urdf_readme_crate, natives_engine_rapier_crates_rapier3d_urdf_changelog_urdf_robot_api, natives_engine_rapier_changelog_voxels_and_mesh_converter, natives_engine_rapier_changelog_joints_and_multibody_ik [INFERRED 0.95]
- **Rapier Unified 2D/3D Rust Codebase, SIMD Build & Verification Architecture** — natives_engine_rapier_readme_rapier_crates, natives_engine_rapier_architecture_shared_2d_3d_build, natives_engine_rapier_architecture_core_src, natives_engine_rapier_architecture_testbed_and_benchmarks, natives_engine_rapier_contributing_parallel_simd_features [INFERRED 0.95]
- **Vanilla Dimension Preview Icons for Dimension Stack UI** — src_main_resources_assets_minecraft_textures_dimension_overworld_dimension_icon, src_main_resources_assets_minecraft_textures_dimension_the_nether_dimension_icon, src_main_resources_assets_minecraft_textures_dimension_the_end_dimension_icon [INFERRED 0.95]

## Communities (366 total, 183 thin omitted)

### Community 0 - "Ядро геометрии и узкой фазы Rapier (ColliderSet, NarrowPhase)"
Cohesion: 0.02
Nodes (106): Arena, Coarena, HasModifiedFlag, ModifiedObjects, CCDSolver, pair_filtered_out_by_hooks(), PredictedImpacts, Impacts (+98 more)

### Community 1 - "parallel_solver_constraints.rs"
Cohesion: 0.07
Nodes (18): ParallelInteractionGroups, concurrent_loop!, ParallelIslandSolver, ThreadContext, ConstraintDesc, GenericMultibodyInternal, GenericOneBodyNongrouped, GenericTwoBodyNongrouped (+10 more)

### Community 2 - "CopySign"
Cohesion: 0.13
Nodes (8): CopySign, N, Real, SimdReal, Vector2<N>, Vector3<N>, Vector2<N>, Vector3<N>

### Community 3 - "list"
Cohesion: 0.03
Nodes (7): IplApertureGrace, MixinBucketItem, McRemoteProcedureCall, McRemoteProcedureCallClient, RayTraceResult, EntityShaderNames, Portal

### Community 4 - "LevelRendererProjectionMixin.java"
Cohesion: 0.07
Nodes (5): LevelRendererProjectionMixin, SodiumWorldRendererMixin, MixinSodiumRenderSectionManager, MixinSodiumViewport, MixinMultiBufferSourceBufferSource

### Community 5 - "IntegrationParameters"
Cohesion: 0.04
Nodes (47): IntegrationParameters, JointIndex, unit_joint_limit_constraint(), unit_joint_motor_constraint(), categorize_joints(), AnyJointConstraintMut, Generic, Rigid (+39 more)

### Community 6 - "Helper"
Cohesion: 0.02
Nodes (24): ClientCleanupEvent, CHelper, IPPortingLibCompat, IrisInterface, LayerView, MixinIrisFinalPassRenderer, MixinIrisShadowRenderer, MixinSodiumWorldRenderer (+16 more)

### Community 7 - "Pose"
Cohesion: 0.03
Nodes (24): PdController, PdErrors, PidController, MultibodyWorkspace, AxesMask, BodyStatus, RigidBodyAdditionalMassProps, Mass (+16 more)

### Community 8 - "AARotation"
Cohesion: 0.06
Nodes (26): AARotation, DOWN_ROT0, DOWN_ROT180, DOWN_ROT270, DOWN_ROT90, EAST_ROT0, EAST_ROT180, EAST_ROT270 (+18 more)

### Community 9 - "Шарниры, оси и моторы Rapier (GenericJoint)"
Cohesion: 0.02
Nodes (32): SpringCoefficients, FixedJoint, FixedJointBuilder, GenericJoint, GenericJoint, GenericJointBuilder, JointAxesMask, JointAxis (+24 more)

### Community 10 - "com.mojang.blaze3d.vertex.PoseStack"
Cohesion: 0.02
Nodes (24): BlockEntityRenderDispatcherRoutingMixin, LevelRendererAccessor, LevelRendererContraptionMixin, LevelRendererOcclusionMixin, LevelRendererOutlineMixin, EntityCullingCompat, MixinEntityCullingLevelRenderer, MixinIrisClearPass (+16 more)

### Community 11 - "Real"
Cohesion: 0.02
Nodes (32): TOIEntry, CoefficientCombineRule, Average, ClampedSum, Max, Min, Multiply, GenericJoint (+24 more)

### Community 12 - "net.minecraft.world.phys.Vec3"
Cohesion: 0.03
Nodes (17): RemoteCallables, IERayTraceContext, MixinClipContext, PortalLocalXY, ViewAreaRenderer, PortalCorner, DraggingConstraint, LEFT_BOTTOM (+9 more)

### Community 13 - "Многозвенные механизмы и инверсная кинематика Rapier (Multibody)"
Cohesion: 0.02
Nodes (42): concat_rb_mass_matrix(), Force, InverseKinematicsOption, Multibody, index_sequence_rearrange_columns(), index_sequence_rearrange_rows(), index_sequence_with_rearranged_rows_mut(), IndexSequence (+34 more)

### Community 15 - "Твёрдые тела, плавучесть и CCD в Rapier (RigidBody)"
Cohesion: 0.02
Nodes (15): DynamicRayCastVehicleController, RayCastInfo, resolve_single_bilateral(), resolve_single_unilateral(), Wheel, WheelContactPoint, WheelContactPoint<'a>, WheelDesc (+7 more)

### Community 16 - "Пайплайн пространственных запросов и контроллер персонажа Rapier"
Cohesion: 0.03
Nodes (29): character_controller_climb_test(), character_controller_ground_detection(), CharacterAutostep, CharacterCollision, CharacterLength, Absolute, Relative, EffectiveCharacterMovement (+21 more)

### Community 17 - "Геометрические формы порталов (PortalShape, Box, Rectangular)"
Cohesion: 0.04
Nodes (7): UnilateralPortalState, BoxPortalShape, InnerSectionRange, PortalShape, RectangularPortalShape, SpecialFlatPortalShape, BoxPredicateF

### Community 18 - "StraddleMapping"
Cohesion: 0.09
Nodes (3): IplRopeRouting, Anchor, StraddleMapping

### Community 19 - "PrismaticJoint"
Cohesion: 0.09
Nodes (3): GenericJoint, PrismaticJoint, PrismaticJointBuilder

### Community 20 - "org.spongepowered.asm.mixin.injection.Redirect"
Cohesion: 0.03
Nodes (20): CLIENT_WORLD_LOAD_EVENT, FlywheelLightStorageMixin, LocalPlayerMixin, OptionsCameraTypeAccessor, StaffClientHandlerMixin, MixinIrisProgramUniforms, IEAbstractClientPlayer, IEClientPlayNetworkHandler (+12 more)

### Community 21 - "net.minecraft.server.MinecraftServer"
Cohesion: 0.03
Nodes (16): BeforeRemovingDimensionEvent, ServerDimensionsLoadEvent, PortalEvent, ServerCleanupEvent, ExampleGuiPortalRendering, RemoteCallables, PortalAPI, ChunkLoader (+8 more)

### Community 22 - ".registerPortalAnimationCommands"
Cohesion: 0.05
Nodes (17): PortalAnimationCommand, AnimationBuilderContext, Access<NormalAnimation>, Access<NormalAnimation>, AnimationContext, AnimationResult, AnimationView, DeltaUnilateralPortalState (+9 more)

### Community 23 - "net.minecraft.world.level.Level"
Cohesion: 0.02
Nodes (32): DimensionEvents, CLIENT_DIMENSION_DYNAMIC_REMOVE_EVENT, CLIENT_DIMENSION_UPDATE_EVENT, ServerCommonPacketListenerMixin, SableBridge, DimensionalChunkPos, ImmPtlChunkTracking, PlayerWatchRecord (+24 more)

### Community 24 - "SolverVel"
Cohesion: 0.04
Nodes (18): ContactConstraintNormalPart<N>, ContactConstraintTangentPart<N>, ContactConstraintTwistPart<N>, ContactWithCoulombFriction<SimdReal>, ContactWithTwistFriction<SimdReal>, aos!, aos_unchecked!, scatter! (+10 more)

### Community 25 - "org.spongepowered.asm.mixin.Mixin"
Cohesion: 0.01
Nodes (105): IplClusterOutlineAnchor, AssemblyHelperMixin, BlockClusterOutlineMixin, ClientLevelGhostEntityMixin, ClientWorldLoaderMixin, ContraptionHandlerRemoteMixin, CreateActuatorSyncMixin, CreateBearingSyncMixin (+97 more)

### Community 26 - "PinSlotJoint"
Cohesion: 0.12
Nodes (3): GenericJoint, PinSlotJoint, PinSlotJointBuilder

### Community 27 - "Якоря и меж-кадровая память маршрутов моделей (IplRouteMemory)"
Cohesion: 0.09
Nodes (4): Placement, Recording, IplRoutedModel, Seam

### Community 28 - "Команды управления порталами и кораблями (/portal, /ipxsable)"
Cohesion: 0.07
Nodes (4): IplShipPortalCommand, PortalCommand, PortalConsumerThrowsCommandSyntaxException, PortalManipulation

### Community 29 - "dev.ryanhcode.sable.sublevel.SubLevel"
Cohesion: 0.04
Nodes (23): CanFallHelperMixin, EntityGetterProjectionMixin, EntityInBlockMixin, EntityOnPosMixin, PlayerMixin, SubLevelAccessor, SubLevelEntityCollisionMixin, SubLevelPoseMixin (+15 more)

### Community 30 - "dev.ryanhcode.sable.sublevel.ServerSubLevel"
Cohesion: 0.15
Nodes (5): RapierPipelineMixin, IplContraptionMaterial, Cached, Crossing, NativeEntry

### Community 31 - "Маршрутизация моделей блок-сущностей и перехват Flywheel"
Cohesion: 0.04
Nodes (16): RenderSectionAccessor, IplFlywheelFallback, IplSubLevelBlockEntityPass, Flywheel, IplDirectModel, IplModelAnchor, ModelBounds, IplPortalModel (+8 more)

### Community 32 - "EdgeIndex"
Cohesion: 0.08
Nodes (24): Direction, Incoming, Outgoing, DIRECTIONS, Edge, Edge<E>, EdgeIndex, EdgeReference (+16 more)

### Community 33 - "Целочисленные коробки и поиск рамок Незер-портала (IntBox)"
Cohesion: 0.06
Nodes (3): MixinBlockGetter, NetherPortalMatcher, IntBox

### Community 34 - "WorldWrappingPortal"
Cohesion: 0.18
Nodes (3): BorderBarrierFiller, WorldWrappingPortal, WrappingZone

### Community 35 - "IplParentDimSync.java"
Cohesion: 0.04
Nodes (6): IplProjectionLevelScope, IplStraddleRenderState, State, Pass, Impl, IplModelCapture

### Community 36 - "Сессии проекций в Атласе и выбор флипа (IplAtlasStraddleSession)"
Cohesion: 0.12
Nodes (4): IplAtlasStraddleSession, Promotion, Session, StraddleKey

### Community 37 - "net.minecraft.network.FriendlyByteBuf"
Cohesion: 0.04
Nodes (24): ClientPortalSpawnEvent, Payloads, ClientPayloadHandler, Payloads, ImmPtlNetworkConfig, C2SConfigCompletePacket, ImmPtlConfigurationTask, ModVersion (+16 more)

### Community 38 - "IplRouteFrame"
Cohesion: 0.21
Nodes (4): IplRouteFrame, IplRouteSolver, Boundary, Result

### Community 39 - "Кватернионы и привязка порталов к кораблям (IplShipPortalAnchor)"
Cohesion: 0.04
Nodes (17): IplClientShipPortalAnchor, ClientAnchor, RemoteCallables, IplShipPortalAnchor, Anchor, AnchorSavedData, RectInvariant, FLIP_X (+9 more)

### Community 40 - "net.minecraft.client.multiplayer.ClientLevel"
Cohesion: 0.02
Nodes (25): ClientExitEvent, SectionRenderDispatcherAccessor, IplLevelRenderDispatcher, Pipeline, ClientWorldLoader, RemoteCallables, CollisionHelperClient, IEClientWorld (+17 more)

### Community 41 - "dev.ryanhcode.sable.sublevel.ClientSubLevel"
Cohesion: 0.04
Nodes (18): IplParentDimSync, Ghost, PendingHandoff, RemoteCallables, PortalMapping, IplRopeChartSync, BodyPoint, IplStraddleRenderCache (+10 more)

### Community 42 - "Pose"
Cohesion: 0.03
Nodes (32): load_from_path(), load_from_raw_mesh(), LoadedShape, MeshLoaderError, Io, MeshConverter, LinkId, urdf_to_colliders() (+24 more)

### Community 43 - "net.minecraft.world.entity.Entity"
Cohesion: 0.05
Nodes (9): IplContraptionCollisionClient, IplCreateContraptions, Blocks, IplContraptionRender, Flywheel, FlywheelVisuals, IplContraptionKind, IplContraptions (+1 more)

### Community 45 - "IplStaffBeamRoutes"
Cohesion: 0.16
Nodes (5): IplStaffBeamRoutes, Kept, Route, Segment, Vertex

### Community 46 - "NBT-сериализация меток кусков и сессий"
Cohesion: 0.08
Nodes (4): OscillationAnimation, CompoundTag, ListTag, Tag

### Community 47 - "Повоксельная карта кусков и материал контрапций (IplPieceMap)"
Cohesion: 0.09
Nodes (3): IplPieceMap, Edge, PieceMapTest

### Community 49 - "ClientSubLevel"
Cohesion: 0.12
Nodes (4): IplProjectionRenderSequence, Cursor, ClientSubLevelAccessor, ClientSubLevel

### Community 51 - "IplGrabLink"
Cohesion: 0.14
Nodes (4): IplGrabChainClient, ChainState, RemoteCallables, IplGrabLink

### Community 52 - "org.spongepowered.asm.mixin.injection.ModifyVariable"
Cohesion: 0.13
Nodes (4): StaffServerHandlerMixin, MixinLevelRenderer_ForceMainThreadRebuild, MixinRenderSystem_Fog, ForceMainThreadRebuild

### Community 53 - "UnilateralPortalState"
Cohesion: 0.06
Nodes (8): PortalAnimation, Builder, PortalState, TeleportationUtil, CollisionInfo, PortalPointOffset, PortalPointVelocity, Teleportation

### Community 54 - "Portal"
Cohesion: 0.02
Nodes (9): PortalDisposeEvent, EndPortalEntity, Mirror, BreakablePortalEntity, OverlayInfo, Portal, ClientPortalAcceptSyncEvent, TransformationDesc (+1 more)

### Community 56 - "CI-пайплайны сборки и публикации Rapier"
Cohesion: 0.05
Nodes (52): env, runs-on, steps, env, runs-on, steps, env, runs-on (+44 more)

### Community 57 - "net.minecraft.core.Direction"
Cohesion: 0.05
Nodes (4): Invoker, OnGravityChangerPresent, TransformationManager, RemoteCallables

### Community 59 - "Сопоставление блочных рамок кастомных порталов (BlockPortalShape)"
Cohesion: 0.08
Nodes (4): DiligentMatcher, TransformedShape, NetherPortalLikeForm, BlockPortalShape

### Community 60 - "ImmPtlChunkTickets.java"
Cohesion: 0.04
Nodes (8): EntitySync, ImmPtlChunkTickets, ChunkTicketInfo, PortalDebugCommands, IEChunkMap, ChunkAccessor, MixinChunkMap_E, RateStat

### Community 61 - "IplGrabChain"
Cohesion: 0.13
Nodes (4): IplGrabChain, Frame, PendingRotation, RemoteCallables

### Community 62 - "IplOpening"
Cohesion: 0.15
Nodes (3): IplOpening, IplOpenings, SableFrameClock

### Community 63 - "IplRapierNatives"
Cohesion: 0.09
Nodes (5): IplRapierNatives, IplTransitController, Candidate, Crossing, Step

### Community 64 - "CrossProductMatrix"
Cohesion: 0.14
Nodes (6): CrossProductMatrix, Real, SimdReal, Vector, Vector2<N>, Vector3<N>

### Community 65 - "Трекер истории кусков и протяжка проёмов (IplPieceTracker)"
Cohesion: 0.10
Nodes (9): IplPieceTracker, AperturePlan, Body, ContraptionBlock, Crossing, FlipChoice, Sweep, Watch (+1 more)

### Community 66 - "Архитектурные спецификации Атласа, рефакторинга и гайд моддеров"
Cohesion: 0.07
Nodes (34): Atomic Rigid-Assembly Crossing & Cross-Portal Rope Routing (Атомарный переход жёстких связок кораблей и натяжение/разрыв верёвок через портал), Atlas Post-0.5.0 Hardening Changelog (Список доработок и стабилизации физики Atlas после слияния 0.5.0 / PR #15), Atlas vs. Dim-Agnostic v2 — Implementation Delta (Сводка реальных изменений при переходе с физики v2 на Atlas M1–M6), Ship-Anchored Moving Portals (Порталы, закреплённые на кораблях: IplShipPortalAnchor, /iplsable_portal и destLock), Vendored Rapier Frame-Mapped Solver Implementation (Реализация portal_prefix, сдвига/поворота манифолдов и преобразования скоростей в солвере), WorldCore Chart Views & Image Collider JNI (Представления карт поверх единого WorldCore и JNI-методы image-коллайдеров в sable_rapier), Atlas Portal Physics M0 Audit Results — Gap Matrix (Аудит M0 внутреннего устройства форка Rapier и нативного крейта), Atlas Unified Rapier World & Coordinate Charts (Единый мир Rapier с координатными картами измерений ChartId) (+26 more)

### Community 67 - "com.mojang.blaze3d.vertex.VertexConsumer"
Cohesion: 0.03
Nodes (29): WireRenderingHelper, PortalLocalXYNormalized, ClientPortalWandPortalCopy, PlacementRequirement, Status, Status_PlacingPortal, Status_SelectPortal, ClientPortalWandPortalCreation (+21 more)

### Community 68 - "net.minecraft.world.entity.Entity"
Cohesion: 0.03
Nodes (9): EntityBlockContactMixin, IEServerPlayerEntity, IEEntity_Collision, MixinServerPlayer, RequiemCompat, RequiemCompatClient, PortalUtils, PortalAwareRaytraceResult (+1 more)

### Community 69 - "Жизненный цикл сессий и пути порталов (IplSessionLifecycle)"
Cohesion: 0.11
Nodes (5): IplMaterialSnapshot, IplSessionLifecycle, Frame, Settlement, IplTransitPath

### Community 70 - "Корневой JNI-интерфейс нативной библиотеки Rapier (lib.rs)"
Cohesion: 0.14
Nodes (31): update_collider_aabb(), get_physics_state(), get_rigid_body_mut(), insert_block_octree(), ipl_world_registry(), Java_dev_ryanhcode_sable_physics_impl_rapier_Rapier3D_addChunk(), Java_dev_ryanhcode_sable_physics_impl_rapier_Rapier3D_addLinearAngularVelocities(), Java_dev_ryanhcode_sable_physics_impl_rapier_Rapier3D_applyForce() (+23 more)

### Community 71 - "RigidBodyActivation"
Cohesion: 0.13
Nodes (6): BLOCK_SOLVER_ENABLED, RigidBodyActivation, SleepRootState, TraversalPending, Traversed, Unknown

### Community 72 - "arena.rs"
Cohesion: 0.13
Nodes (7): DEFAULT_CAPACITY, Drain, Entry, Free, Occupied, Iter, IterMut

### Community 73 - "Перенос частиц сквозь порталы (ParticleTeleportation)"
Cohesion: 0.09
Nodes (4): MixinParticle, MixinParticleEngine, ParticleTeleportation, Opening

### Community 74 - "dev.ryanhcode.sable.companion.math.BoundingBox3dc"
Cohesion: 0.09
Nodes (7): CompanionIntersectMixin, IplBoxCut, Sink, IplStraddleCollisionClip, ClippedIterator, State, LocalHalfSpace

### Community 75 - "net.minecraft.server.level.ServerLevel"
Cohesion: 0.02
Nodes (38): IplScenes, SableImpl, TestRemoteCallable, MyDecodeException, CustomPortalGeneration, InitializationOk, InitializationResult, NotLoadedBecauseNoSrcDimensionValid (+30 more)

### Community 76 - "PortalCollisionHandler"
Cohesion: 0.05
Nodes (6): CollisionHelper, PortalCollisionEntry, PortalCollisionHandler, PortalExtension, ClientTeleportationManager, RemoteCallables

### Community 77 - "Нативное расширение кусков и апертур ABI 10 (ipl_ext.rs)"
Cohesion: 0.15
Nodes (27): crossed_block_unpassed_back_corner_stays_parent_even_outside_lateral_aperture(), dispatcher_cull_keeps_every_voxel_classification_can_reach(), edge(), edge_does_not_cut_material_that_went_around_it(), exact(), invalidate_piece_contacts(), IPL_EDGE_STRIDE, IPL_NATIVE_ABI_LEVEL (+19 more)

### Community 78 - "CommandStickItem"
Cohesion: 0.12
Nodes (3): CommandStickItem, Data, SignalBiArged

### Community 80 - "net.minecraft.nbt.CompoundTag"
Cohesion: 0.09
Nodes (4): ReadPortalDataEvent, WritePortalDataEvent, RemoteCallables, Timed

### Community 81 - "Диспетчер пар столкновений кораблей и террайна (dispatcher.rs)"
Cohesion: 0.08
Nodes (10): ContactManifoldData, Aabb, Contact, default_persistent_query_dispatcher(), get_block_pos(), INTERIOR_COLLISION_CHECK_DISTANCE, INTERIOR_COLLISION_SCALE_FACTOR, is_inside_voxel_collider() (+2 more)

### Community 82 - ".initClient"
Cohesion: 0.08
Nodes (5): IPModInfoChecking, ImmPtlInfo, ModIncompatInfo, IPModEntryClient, IPModEntryDedicatedServer

### Community 83 - "SpringJoint"
Cohesion: 0.19
Nodes (3): GenericJoint, SpringJoint, SpringJointBuilder

### Community 85 - "PortalRenderer"
Cohesion: 0.12
Nodes (3): PortalApertureSections, PortalScreenCulling, PortalRenderingPredicateEvent

### Community 86 - "Октодерево воксельного коллайдера Marten (SubLevelOctree)"
Cohesion: 0.07
Nodes (20): ALL_VOXEL_PHYSICS_STATES, CHUNK_MASK, CHUNK_SHIFT, CHUNK_SIZE, NEEDS_HOOKS_USER_DATA, NO_HOOKS_USER_DATA, OCTREE_CHUNK_SHIFT, OCTREE_CHUNK_SIZE (+12 more)

### Community 88 - "Нативная симуляция верёвок Sable в Rapier (rope.rs)"
Cohesion: 0.15
Nodes (29): add_rope_joint(), attachment(), attachment_anchor(), create_rope_body(), group_rope_points(), group_rope_preflight_preserves_attachments_and_chart(), Java_dev_ryanhcode_sable_physics_impl_rapier_Rapier3D_addRopePointAtStart(), Java_dev_ryanhcode_sable_physics_impl_rapier_Rapier3D_createRope() (+21 more)

### Community 89 - "Отладочный рендер физической сцены Rapier"
Cohesion: 0.10
Nodes (18): Ball, Cone, Cuboid, Cylinder, DebugRenderBackend, DebugRenderObject, Collider, ColliderAabb (+10 more)

### Community 90 - "IplStraddleSessionStore"
Cohesion: 0.10
Nodes (7): IplStraddleSessionStore, DeferredFrame, GhostView, RenderView, ResolvedSession, SessionPortal, SurrogateMiss

### Community 91 - "IrisHistoryTargets"
Cohesion: 0.19
Nodes (3): IrisHistoryTargets, Buffer, History

### Community 94 - "IplModelRecorder"
Cohesion: 0.24
Nodes (4): IplModelRecorder, IplRouteCut, IplRouteMemory, IplRouteOpening

### Community 95 - "StaffDragSessionMixin.java"
Cohesion: 0.10
Nodes (5): IplFusedStep, Participant, IplPhysicsStepClock, ChunkTicketManagerMixin, PhysicsSystemAccessor

### Community 97 - "Uniform"
Cohesion: 0.22
Nodes (4): Uniform, ShaderInstance, IEShader, ProgramBindTest

### Community 98 - ".render"
Cohesion: 0.13
Nodes (4): Run, IplStaffPortalBeamRenderer, FrameRuns, IplStaffPortalBeamStage

### Community 99 - "IplPieceRender"
Cohesion: 0.14
Nodes (4): IplPieceRender, Draw, Frame, Plan

### Community 100 - "org.spongepowered.asm.mixin.gen.Accessor"
Cohesion: 0.10
Nodes (4): InterpolationClockAccessor, StaffBeamAccessor, IEParticle, IEClipContext

### Community 101 - "Helper"
Cohesion: 0.02
Nodes (20): ClientPortalTickEvent, ServerPortalTickEvent, GravityChangerInterface, IPFlywheelCompat, DebugUtil, IEMinecraftServer, IPPerServerInfo, ServerTaskList (+12 more)

### Community 102 - "Видимость порталов и аппаратные GL-запросы (PortalRenderInfo)"
Cohesion: 0.10
Nodes (4): PortalRenderInfo, Visibility, GlQueryObject, QueryManager

### Community 104 - "Настройка частоты солвера и воксельных коллайдеров (voxel_collider.rs)"
Cohesion: 0.18
Nodes (9): Java_dev_ryanhcode_sable_physics_impl_rapier_Rapier3D_configFrequencyAndDamping(), Java_dev_ryanhcode_sable_physics_impl_rapier_Rapier3D_configMinIslandSize(), Java_dev_ryanhcode_sable_physics_impl_rapier_Rapier3D_configSolverIterations(), JOINT_SPRING_DAMPING_RATIO, JOINT_SPRING_FREQUENCY, get_physics_state_mut(), Java_dev_ryanhcode_sable_physics_impl_rapier_Rapier3D_addVoxelColliderBox(), Java_dev_ryanhcode_sable_physics_impl_rapier_Rapier3D_clearVoxelColliderBoxes() (+1 more)

### Community 105 - "Документация архитектуры 0.6.0 и история релизов (README060NEW, changelog)"
Cohesion: 0.11
Nodes (32): Работа камер от третьего лица и модов анимации игрока через порталы (PortalCameraClip, FrameCameraInputs, MixinOptions_SeenFromOutside), Расширяемый реестр контрапций и сохранность механизмов при смене измерения в v0.7.0 (IplContraptions, IplPlotEntityTransit), Удары, использование и мгновенный визуальный срез сущностей сквозь порталы в v0.6.2 (CrossPortalPresence, CrossPortalEntityRenderer), changelog.md — Хронология релизов и технических исправлений (v0.5.2 – v0.7.0), Разделение темпоральных буферов и состояния шейдеров Iris для каждого портала в v0.6.2 (IrisViewContexts, IrisHistoryTargets, IrisPortalSurface), Физический пролёт и геометрический разрез частиц сквозь порталы в v0.7.0 (ParticleTeleportation, ClippedQuadConsumer), Цепочка захвата физического посоха через порталы и свёртка петель луча (IplGrabChain, IplBeamRouteSolver), Экранное и пирамидальное отсечение порталов и интеграция cave/entity culling с Sodium в v0.6.2 (PortalScreenCulling, PortalApertureSections) (+24 more)

### Community 106 - "Скрипты проверки шейдеров и таблицы импорта Windows DLL"
Cohesion: 0.08
Nodes (9): expand(), getRandomColor(), analyze(), fix(), Pe, load(), main(), save() (+1 more)

### Community 107 - "Основной рендерер порталов под шейдеры Iris (IrisPortalRenderer)"
Cohesion: 0.11
Nodes (3): IrisPortalRenderer, IrisPreTranslucentDepth, GL11

### Community 108 - "Геометрия апертур и разбиение формы контрапции (IplContraptionShape)"
Cohesion: 0.07
Nodes (7): IplApertureSweep, IplContraptionShape, Motion, Aperture, IplTransitSettlement, Bounds, Vote

### Community 109 - "Отсечение невидимых зон за порталом (FrustumCuller)"
Cohesion: 0.12
Nodes (6): FrustumCuller, BatchTestResult, all_false, all_true, both, Frustum4Planes

### Community 111 - "Загрузчики и условия применения Mixin-плагинов"
Cohesion: 0.13
Nodes (3): IPCompatMixinPlugin, IPMixinPlugin, IPPeripheralMixinPlugin

### Community 113 - "Форматирование NBT-информации о порталах в чат"
Cohesion: 0.08
Nodes (3): MyNbtTextFormatter, IPVanillaCopy, ImplRemoteProcedureCallClient

### Community 115 - "Контексты рендера шейдеров Iris в порталах (IrisViewContexts)"
Cohesion: 0.19
Nodes (3): Binding, Temporal, MixinIrisSmoothing

### Community 116 - "Генератор парящих островов (NormalSkylandGenerator)"
Cohesion: 0.16
Nodes (3): NormalSkylandGenerator, IENoiseGeneratorSettings, IENoiseRouterData

### Community 117 - "ImmPtlViewArea"
Cohesion: 0.13
Nodes (3): ImmPtlViewArea, Column, Preset

### Community 118 - "Нативные джойнты Sable и обновление якорей всех карт (joints.rs)"
Cohesion: 0.20
Nodes (20): AXES, Java_dev_ryanhcode_sable_physics_impl_rapier_Rapier3D_addFixedConstraint(), Java_dev_ryanhcode_sable_physics_impl_rapier_Rapier3D_addFreeConstraint(), Java_dev_ryanhcode_sable_physics_impl_rapier_Rapier3D_addGenericConstraint(), Java_dev_ryanhcode_sable_physics_impl_rapier_Rapier3D_addRotaryConstraint(), Java_dev_ryanhcode_sable_physics_impl_rapier_Rapier3D_getConstraintImpulses(), Java_dev_ryanhcode_sable_physics_impl_rapier_Rapier3D_isConstraintValid(), Java_dev_ryanhcode_sable_physics_impl_rapier_Rapier3D_lockConstraintAxes() (+12 more)

### Community 119 - ".newGetRandomTriCompositeExpression"
Cohesion: 0.10
Nodes (10): CacheLoader<ChunkPos, RegionErrorTerrainGenerator>, FormulaGenerator, TriNumFunction, TriToTriFuncCPS, UniNumFunction, RandomSelector, Builder, RegionErrorTerrainGenerator (+2 more)

### Community 120 - "ChunkedRenderDataMixin.java"
Cohesion: 0.06
Nodes (9): ChunkedRenderDataMixin, ShaderInstanceClipMixin, IplClipPlanes, IplClipDiagnostics, IplProgramBindHook, ProgramState, MixinIrisMatrixPrevious, MixinShaderInstanceForIris (+1 more)

### Community 123 - "Индикатор загрузки чанков в портале (LoadingIndicatorEntity)"
Cohesion: 0.09
Nodes (4): LoadingIndicatorEntity, LoadingIndicatorRenderer, CustomTextOverlay, Entry

### Community 124 - "Менеджер дистанции загрузки чанков сервера (IEDistanceManager)"
Cohesion: 0.14
Nodes (3): IEDistanceManager, IEChunkTaskPriorityQueueSorter, IEDistanceManager

### Community 127 - "Модуль GeometryUtil"
Cohesion: 0.14
Nodes (3): GeometryUtil, BiDoublePredicate, Line2D

### Community 128 - "Документация и журнал изменений движка Rapier"
Cohesion: 0.13
Nodes (25): Rapier Core Physics Source Directory (src/), Rapier Repository Architecture Guide, Rapier Visual Testbed, Examples & Stress Benchmarks, Continuous Collision Detection (CCDSolver, Soft-CCD & Contact Skin), KinematicCharacterController, RaycastVehicle & PID Controllers, Backend-Agnostic DebugRenderPipeline, Rapier Engine Changelog (v0.2.0 – v0.31.0 & Unreleased), ImpulseJointSet, MultibodyJointSet & Inverse Kinematics (+17 more)

### Community 129 - "Вспомогательная вёрстка экранов GUI (GuiHelper)"
Cohesion: 0.27
Nodes (4): GuiHelper, LayoutElement, LayoutFunc, Rect

### Community 131 - "IplClipShaderInjector"
Cohesion: 0.11
Nodes (6): IplClipShaderInjector, Stage, GEOMETRY, TESSELLATION_EVALUATION, VERTEX, IplVeilShaderPreProcessor

### Community 132 - "net.minecraft.world.entity.player.Player"
Cohesion: 0.05
Nodes (8): ServerGamePacketListenerMixin, BlockManipulationServer, Context, CrossPortalInteractionEvent, RemoteCallables, CrossPortalPresence, IPMcHelper, MixinContainerOpenersCounter

### Community 133 - "BlockTraverse"
Cohesion: 0.26
Nodes (4): BlockTraverse, BiIntFunc, IntFunc, TriIntFunc

### Community 138 - "com.mojang.blaze3d.pipeline.RenderTarget"
Cohesion: 0.05
Nodes (7): IrisForegroundMask, MixinMainTarget, MixinRenderTarget, GuiPortalRendering, MyRenderHelper, DrawFbInAreaShader, ResourceProvider

### Community 139 - "CI-бенчмарки производительности Rapier"
Cohesion: 0.08
Nodes (25): BENCHBOT_AMQP_HOST, BENCHBOT_AMQP_PASS, BENCHBOT_AMQP_USER, BENCHBOT_AMQP_VHOST, BENCHBOT_HEAD_REF, BENCHBOT_OTHER_BACKENDS, BENCHBOT_SHA, BENCHBOT_TARGET_COMMIT (+17 more)

### Community 141 - ".init"
Cohesion: 0.11
Nodes (4): IPModMainClient, DubiousThings, GLResourceCache, SharedBlockMeshBuffers

### Community 143 - "dev.ryanhcode.sable.network.client.ClientSableInterpolationState"
Cohesion: 0.24
Nodes (3): IplSharedClock, LevelInfo, ClientSubLevelContainerMixin

### Community 144 - "Нативная фильтрация контактов по кускам в Rust (hooks.rs, LevelCollider)"
Cohesion: 0.06
Nodes (28): SolverContact, DefaultBroadPhase, ContactModificationContext, SableEventHandler, deep_ground_manifold_is_removed_only_from_source_not_image(), ipl_clip_disabled(), IPL_CLIP_DISABLED, IPL_CLIP_FIRST_DROP (+20 more)

### Community 145 - "Задачи MyTask"
Cohesion: 0.08
Nodes (10): MyTask, MyTask, MyTask, MyTask, MyTask, MyTask, MyTask, MyTask (+2 more)

### Community 147 - "DimStackInfo"
Cohesion: 0.19
Nodes (4): DimensionStackPreUpdateCallback, DimStackEntry, DimStackInfo, PortalInfo

### Community 148 - "net.minecraft.world.entity.EntityType"
Cohesion: 0.11
Nodes (7): BreakableMirror, GlobalTrackedPortal, VerticalConnectingPortal, ConnectorType, ceil, floor, GeneralBreakablePortal

### Community 149 - "Контроллер интерфейса настройки Dimension Stack"
Cohesion: 0.11
Nodes (3): DimStackGuiController, DimStackGuiModel, DimStackScreen

### Community 151 - "Итераторы арены объектов Rapier"
Cohesion: 0.12
Nodes (6): Drain<'_, T>, IntoIter<T>, Iter<'a, T>, Iter<'_, T>, IterMut<'a, T>, IterMut<'_, T>

### Community 152 - "IrisHistoryTargets.java"
Cohesion: 0.08
Nodes (6): IEIrisNewWorldRenderingPipeline, AccessorIrisCenterDepthSampler, AccessorIrisRenderTargets, AccessorIrisShaderStorageBufferHolder, MixinIrisRenderingPipeline, GL30

### Community 153 - "Группы карт измерений Атласа в нативах (ChartId, groups.rs)"
Cohesion: 0.33
Nodes (10): chart_bit(), image_group(), level_bit(), level_group(), MAX_CHART_BITS, rope_bit(), rope_group(), terrain_group() (+2 more)

### Community 154 - "ClientPortalAnimationManagement"
Cohesion: 0.11
Nodes (10): ClientPortalAnimationManagement, ClientPortalDefaultAnimationFinishEvent, RunningDefaultAnimation, TimingFunction, circle, easeInOutCubic, linear, sine (+2 more)

### Community 159 - "Мост вызовов при активном моде Sodium (SodiumInterface)"
Cohesion: 0.20
Nodes (3): IESodiumWorldRenderer, IESodiumRenderSectionManager, OnSodiumPresent

### Community 162 - "Рендер вида сквозь портал во фреймбуфер (WorldRenderInfo)"
Cohesion: 0.21
Nodes (3): GuiPortalScreen, Builder, IsometricParameters

### Community 166 - "PerformanceLevel"
Cohesion: 0.09
Nodes (7): ChunkVisibility, PerformanceLevel, bad, good, medium, ServerPerformanceMonitor, LimitedLogger

### Community 169 - "com.llamalad7.mixinextras.injector.wrapoperation.Operation"
Cohesion: 0.02
Nodes (23): ContraptionVisualLevelMixin, FinalizeSubLevelPacketMixin, SnapshotInfoPacketMixin, StaffItemRendererMixin, StaffRenderPoseMixin, SubLevelRendererMixin, VeilPostProcessingMixin, ContraptionColliderInvoker (+15 more)

### Community 170 - "ContactManifold"
Cohesion: 0.02
Nodes (88): categorize_contacts(), AnyContactConstraintMut, Generic, WithCoulombFriction, WithTwistFriction, ContactConstraintNormalPart, ContactConstraintTangentPart, ContactConstraintTwistPart (+80 more)

### Community 171 - "Граф связанных кораблей и якорей к миру (IplLinks)"
Cohesion: 0.11
Nodes (4): IplTimeline, IplLinks, Group, Joint

### Community 172 - "final"
Cohesion: 0.10
Nodes (3): MixinSodiumRenderRegion, MixinPlayerChunkSender, MixinPlayer_Collision

### Community 173 - "Нативные кинематические коллайдеры контрапций (contraptions.rs)"
Cohesion: 0.21
Nodes (7): get_kinematic_collider_info(), Java_dev_ryanhcode_sable_physics_impl_rapier_Rapier3D_addKinematicContraptionChunkSection(), Java_dev_ryanhcode_sable_physics_impl_rapier_Rapier3D_createKinematicContraption(), Java_dev_ryanhcode_sable_physics_impl_rapier_Rapier3D_removeKinematicContraption(), Java_dev_ryanhcode_sable_physics_impl_rapier_Rapier3D_setKinematicContraptionTransform(), extract_jdouble_array!, extract_jint_array!

### Community 175 - "net.minecraft.world.level.BlockGetter"
Cohesion: 0.10
Nodes (3): MixinCamera, PehkuiInterfaceInitializerClient, ScaleUtilsClient

### Community 177 - "Быстрый обход блоков при поиске рамок порталов (FastBlockAccess)"
Cohesion: 0.13
Nodes (4): LevelChunkSectionAccessor, FastBlockAccess, FrameSearching, FrameSearchingFunc

### Community 178 - "Rapier3DMixin.java"
Cohesion: 0.07
Nodes (5): MixinIrisTransformPatcher, MixinSodiumShaderLoader, MixinEffectInstance, MixinProgram, ShaderCodeTransformation

### Community 181 - "IplSectionRanges"
Cohesion: 0.23
Nodes (3): IplSectionRanges, Ranges, Recorder

### Community 185 - "Ленивые отображения списков и кортежи (Helper)"
Cohesion: 0.15
Nodes (5): Supplier<T>, Iterator<Tuple<A, B>>, Iterator<T>, AbstractList<B>, Iterator<S>

### Community 187 - "IplStraddleSessionSync"
Cohesion: 0.07
Nodes (8): IplCreateKinetics, IplPlotEntityTransit, IplShipFlip, PendingHandoff, IplStraddleSessionSync, Advertised, FrameHop, IplTransitOps

### Community 192 - "Сброс накопленных импульсов джойнтов при флипе (joint_transit.rs)"
Cohesion: 0.33
Nodes (6): chain_joint(), flexible_chain_resets_every_cache_and_preserves_configuration(), Java_ipl_sable_natives_IplRapierNatives_resetGroupJointImpulses(), missing_member_does_not_partially_mutate_the_chain(), reset_group(), rotated_ball_chain_stays_coherent_in_real_solver_steps()

### Community 193 - "org.jetbrains.annotations.Nullable"
Cohesion: 0.07
Nodes (4): IplClientProjections, StraddleProjection, IEEntityTrackingSection, MixinEntitySection

### Community 195 - "Битовые маски групп столкновений Rapier (InteractionGroups)"
Cohesion: 0.22
Nodes (4): InteractionGroups, InteractionTestMode, And, Or

### Community 196 - ".renderPortalArea"
Cohesion: 0.14
Nodes (3): PortalFogOverlay, Fog, RendererUsingFrameBuffer

### Community 198 - "Модуль StableClientTimer (.update())"
Cohesion: 0.06
Nodes (6): BlockManipulationClient, ClientPerformanceMonitor, Record, MixinMultiPlayerGameMode, StableClientTimer, Time

### Community 200 - "Модуль fp_flags (DisableFloatingPointExceptionsFlags)"
Cohesion: 0.27
Nodes (4): DisableFloatingPointExceptionsFlags, feholdexcept(), fesetenv(), FlushToZeroDenormalsAreZeroFlags

### Community 202 - "ActiveLevelColliderInfo"
Cohesion: 0.06
Nodes (15): BlockState, ChunkSection, benchmark_find_collision_pairs(), setup_dummy_sable_handle_a(), setup_dummy_sable_handle_b(), setup_sphere(), DEFAULT_COLLISION_PARALLEL_CUTOFF, find_collision_pairs() (+7 more)

### Community 210 - ".drainTimed"
Cohesion: 0.23
Nodes (3): IplSessionTimeline, TimelineTest, Packet

### Community 211 - "net.minecraft.world.level.entity.PersistentEntitySectionManager"
Cohesion: 0.27
Nodes (3): IEServerEntityManager, IEServerWorld, MixinPersistentEntitySectionManager

### Community 214 - "DimEntryWidget"
Cohesion: 0.19
Nodes (5): DimEntryWidget, ArrowType, conflicting, enabled, none

### Community 216 - "PortalWandItem"
Cohesion: 0.13
Nodes (5): PortalWandItem, Mode, COPY_PORTAL, CREATE_PORTAL, DRAG_PORTAL

### Community 220 - "Модуль release (with)"
Cohesion: 0.18
Nodes (11): with, distribution, if-no-files-found, java-version, key, merge-multiple, name, path (+3 more)

### Community 221 - "Модуль FUNDING.yml"
Cohesion: 0.18
Nodes (10): community_bridge, custom, github, issuehunt, ko_fi, liberapay, open_collective, otechie (+2 more)

### Community 224 - "NormalSkylandGenerator.java"
Cohesion: 0.03
Nodes (15): IplVeilCompat, WorldInfoSender, AxisArgumentType, SubCommandArgumentType, TimingFunctionArgumentType, IPModMain, IPModEntry, ErrorTerrainGenerator (+7 more)

### Community 227 - "org.spongepowered.asm.mixin.gen.Invoker"
Cohesion: 0.12
Nodes (4): Rapier3DInvoker, IEChunkMap_Accessor, IEChunkHolder_Debug, IEEndDragonFight

### Community 229 - "Модуль release.yml"
Cohesion: 0.22
Nodes (9): needs, permissions, runs-on, timeout-minutes, jobs, jar, name, permissions (+1 more)

### Community 233 - "Расширение телепортации для особых сущностей (Эндер-дракон)"
Cohesion: 0.23
Nodes (3): ImmPtlEntityExtension, MixinEnderDragon, MixinFishingHook

### Community 235 - "Модуль IplClientCommand"
Cohesion: 0.31
Nodes (5): IplClientCommand, PortalShadow, black, none, purple_glass

### Community 236 - "Модуль draft_release"
Cohesion: 0.22
Nodes (9): default, description, type, draft_release, on, push, workflow_dispatch, tags (+1 more)

### Community 237 - "net.minecraft.world.phys.BlockHitResult"
Cohesion: 0.06
Nodes (12): IplStraddleStaffPick, PortalTarget, ProjectionHit, VisibleHit, ClientLevelMixin, ClipContextAccessor, ServerLevelMixin, IplProjectionRaycast (+4 more)

### Community 238 - "PortalCameraPath"
Cohesion: 0.13
Nodes (5): IrisViewSpace, CrossPortalViewRendering, CrossPortalCamera, PortalCameraPath, Opening

### Community 241 - ".into_iter"
Cohesion: 0.40
Nodes (3): &'a Arena<T>, &'a mut Arena<T>, IntoIter

### Community 242 - "Info"
Cohesion: 0.33
Nodes (6): Info, LATE, RESTART, RESUME, RUNNING, STOPPED

### Community 243 - "Модуль release (natives)"
Cohesion: 0.25
Nodes (8): natives, arch, os, name, runs-on, strategy, timeout-minutes, matrix

### Community 246 - "qouteall.imm_ptl.core.miscellaneous.IPVanillaCopy"
Cohesion: 0.09
Nodes (6): SableContraptionPosesMixin, IplContraptionRenderPoses, IESectionedEntityCache, MixinClientLevel_Sound, MixinEntitySectionStorage, CrossPortalSound

### Community 247 - "IntraClusterRelation"
Cohesion: 0.29
Nodes (5): IntraClusterRelation, FLIPPED, PARALLEL, REVERSE, SAME

### Community 248 - "IndexMut2"
Cohesion: 0.27
Nodes (3): IndexMut2, [T], Vec<T>

### Community 253 - "Модуль portal_wand (Immersive Portals Handheld Tool Ite)"
Cohesion: 0.32
Nodes (8): Command Stick Item Texture (command_stick.png), Portal Wand Item Texture (portal_wand.png), Immersive Portals Handheld Tool Item Textures, Overworld Dimension Stack Icon (overworld.png), Vanilla Dimension Stack Preview Icons, The End Dimension Stack Icon (the_end.png), The Nether Dimension Stack Icon (the_nether.png), Immersive Portals Mod Icon (icon.png)

### Community 256 - "Модуль release (steps)"
Cohesion: 0.38
Nodes (7): steps, steps, id, if, name, run, uses

### Community 257 - "org.spongepowered.asm.mixin.Shadow"
Cohesion: 0.03
Nodes (11): PocketScaleStateMixin, IEEntity, IEServerChunkCache, MixinMinecraft_B, MixinEntity, MixinServerChunkCache, MixinServerLevel, MixinItemEntity_P (+3 more)

### Community 262 - "Модуль opencode (graphify)"
Cohesion: 0.29
Nodes (6): command, enabled, type, mcp, graphify, $schema

### Community 263 - "Серверный трекинг чанков через порталы и жезл порталов"
Cohesion: 0.11
Nodes (7): PortalWandInteraction, CopyingSession, DraggingInfo, DraggingSession, OneLockDraggingResult, RemoteCallables, Range

### Community 271 - "Модуль IPGlobal (EndPortalMode)"
Cohesion: 0.33
Nodes (6): EndPortalMode, normal, scaledView, scaledViewRotating, toObsidianPlatform, vanilla

### Community 273 - "Модуль skyland (Immersive Portals Alternate Dimensi)"
Cohesion: 0.47
Nodes (6): Bright Skyland Dimension Icon (bright_skyland.png), Bright Void Dimension Icon (bright_void.png), Chaos Dimension Icon (chaos.png), Immersive Portals Alternate Dimension GUI Icons, Skyland Dimension Icon (skyland.png), Void Dimension Icon (void.png)

### Community 275 - "Модуль run-ci-checks.sh"
Cohesion: 0.70
Nodes (4): print_error(), print_step(), print_success(), run-ci-checks.sh script

### Community 277 - "Модуль Cargo (rapier3d)"
Cohesion: 0.50
Nodes (5): marten, rapier3d, rapier3d-meshloader, rapier3d-urdf, sable_rapier

### Community 281 - "Модуль IPGlobal (RenderMode)"
Cohesion: 0.40
Nodes (5): RenderMode, compatibility, debug, none, normal

### Community 282 - "Mesh2D"
Cohesion: 0.07
Nodes (4): SwappingFunc, Mesh2D, Rect, Vec2d

### Community 285 - "Модуль release (env)"
Cohesion: 0.50
Nodes (4): GH_TOKEN, JAR, VERSION, env

### Community 287 - "Модуль build-cross.sh"
Cohesion: 0.67
Nodes (3): host_path(), MSYS_NO_PATHCONV, build-cross.sh script

### Community 292 - "IplEntityPortalModels"
Cohesion: 0.09
Nodes (11): IplEntityPortalModels, Candidate, Drawn, EntityDraw, Entry, Pass, SelfView, EYES (+3 more)

### Community 351 - "NetherPortalMode"
Cohesion: 0.40
Nodes (5): NetherPortalMode, adaptive, disabled, normal, vanilla

### Community 355 - "net.minecraft.client.gui.screens.Screen"
Cohesion: 0.07
Nodes (6): PostClientTickEvent, MixinMinecraft, IECreateWorldScreen, MixinCreateWorldScreen_CVB, MixinCreateWorldScreenMoreTab_CVB, MixinGui_Overlay

## Knowledge Gaps
- **227 isolated node(s):** `ParallelSolverConstraints<TwoBodyConstraint>`, `NoImpacts`, `IslandManager`, `TraversalPending`, `Traversed` (+222 more)
  These have ≤1 connection - possible missing edges or undocumented components. (Counts symbols only; 1734 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **183 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Portal` connect `Portal` to `org.spongepowered.asm.mixin.Shadow`, `list`, `net.minecraft.world.entity.player.Player`, `Модуль RendererDummy`, `Helper`, `IrisCompatibilityPortalRenderer`, `Серверный трекинг чанков через порталы и жезл порталов`, `com.mojang.blaze3d.pipeline.RenderTarget`, `com.mojang.blaze3d.vertex.PoseStack`, `net.minecraft.world.phys.Vec3`, `Управление уравнениями плоскостей среза (IplClipPlanes)`, `Геометрические формы порталов (PortalShape, Box, Rectangular)`, `StraddleMapping`, `DimStackInfo`, `net.minecraft.world.entity.EntityType`, `net.minecraft.server.MinecraftServer`, `.registerPortalAnimationCommands`, `net.minecraft.world.level.Level`, `org.spongepowered.asm.mixin.Mixin`, `Mesh2D`, `ClientPortalAnimationManagement`, `Команды управления порталами и кораблями (/portal, /ipxsable)`, `dev.ryanhcode.sable.sublevel.SubLevel`, `Рендер порталов через трафарет буфера (RendererUsingStencil)`, `Рендер вида сквозь портал во фреймбуфер (WorldRenderInfo)`, `IplParentDimSync.java`, `Сессии проекций в Атласе и выбор флипа (IplAtlasStraddleSession)`, `net.minecraft.network.FriendlyByteBuf`, `PerformanceLevel`, `Кватернионы и привязка порталов к кораблям (IplShipPortalAnchor)`, `net.minecraft.client.multiplayer.ClientLevel`, `dev.ryanhcode.sable.sublevel.ClientSubLevel`, `IplStaffBeamRoutes`, `NBT-сериализация меток кусков и сессий`, `net.minecraft.world.level.BlockGetter`, `Экспериментальный рендерер порталов для Iris`, `Отрисовка сущностей на границе портала (CrossPortalEntityRenderer)`, `IplGrabLink`, `Context`, `UnilateralPortalState`, `ShadowCaster`, `RendererDebug`, `net.minecraft.core.Direction`, `IplStraddleSessionSync`, `Сопоставление блочных рамок кастомных порталов (BlockPortalShape)`, `IplGrabChain`, `IplOpening`, `IplRapierNatives`, `org.jetbrains.annotations.Nullable`, `com.mojang.blaze3d.vertex.VertexConsumer`, `.renderPortalArea`, `Жизненный цикл сессий и пути порталов (IplSessionLifecycle)`, `Модуль StableClientTimer (.update())`, `IrisViewContexts`, `net.minecraft.world.entity.Entity`, `net.minecraft.server.level.ServerLevel`, `PortalCollisionHandler`, `net.minecraft.nbt.CompoundTag`, `Автопривязка Незер-порталов на борту кораблей (IplShipNetherPortal)`, `PortalRenderer`, `IplStraddleSessionStore`, `Helper`, `Видимость порталов и аппаратные GL-запросы (PortalRenderInfo)`, `DefaultPortalAnimation`, `Геометрия апертур и разбиение формы контрапции (IplContraptionShape)`, `net.minecraft.world.phys.BlockHitResult`, `Отсечение невидимых зон за порталом (FrustumCuller)`, `StaffDragSessionMixin`, `qouteall.imm_ptl.core.miscellaneous.IPVanillaCopy`?**
  _High betweenness centrality (0.125) - this node is a cross-community bridge._
- **What connects `ParallelSolverConstraints<TwoBodyConstraint>`, `NoImpacts`, `IslandManager` to the rest of the system?**
  _227 weakly-connected nodes found - possible documentation gaps or missing edges._
- **Should `Ядро геометрии и узкой фазы Rapier (ColliderSet, NarrowPhase)` be split into smaller, more focused modules?**
  _Cohesion score 0.015304083752896987 - nodes in this community are weakly interconnected._
- **Why does `Real` connect `Real` to `Ядро геометрии и узкой фазы Rapier (ColliderSet, NarrowPhase)`, `parallel_solver_constraints.rs`, `CopySign`, `IntegrationParameters`, `Pose`, `Шарниры, оси и моторы Rapier (GenericJoint)`, `Многозвенные механизмы и инверсная кинематика Rapier (Multibody)`, `Твёрдые тела, плавучесть и CCD в Rapier (RigidBody)`, `Пайплайн пространственных запросов и контроллер персонажа Rapier`, `Нативная фильтрация контактов по кускам в Rust (hooks.rs, LevelCollider)`, `PrismaticJoint`, `SolverVel`, `PinSlotJoint`, `Pose`, `ContactManifold`, `RotationOps`, `Сброс накопленных импульсов джойнтов при флипе (joint_transit.rs)`, `Корневой JNI-интерфейс нативной библиотеки Rapier (lib.rs)`, `RigidBodyActivation`, `ActiveLevelColliderInfo`, `Нативное расширение кусков и апертур ABI 10 (ipl_ext.rs)`, `SpringJoint`, `Нативная симуляция верёвок Sable в Rapier (rope.rs)`, `Отладочный рендер физической сцены Rapier`, `Модуль boxes.rs`, `Настройка частоты солвера и воксельных коллайдеров (voxel_collider.rs)`, `Нативные джойнты Sable и обновление якорей всех карт (joints.rs)`?**
  _High betweenness centrality (0.110) - this node is a cross-community bridge._
- **Should `parallel_solver_constraints.rs` be split into smaller, more focused modules?**
  _Cohesion score 0.06560283687943262 - nodes in this community are weakly interconnected._
- **Why does `Helper` connect `Helper` to `list`, `net.minecraft.world.entity.player.Player`, `Helper`, `AARotation`, `com.mojang.blaze3d.vertex.PoseStack`, `net.minecraft.world.phys.Vec3`, `Геометрические формы порталов (PortalShape, Box, Rectangular)`, `net.minecraft.server.MinecraftServer`, `.registerPortalAnimationCommands`, `net.minecraft.world.level.Level`, `Контроллер интерфейса настройки Dimension Stack`, `org.spongepowered.asm.mixin.Mixin`, `Mesh2D`, `Команды управления порталами и кораблями (/portal, /ipxsable)`, `Мост вызовов при активном моде Iris (IrisInterface)`, `DimListWidget`, `Целочисленные коробки и поиск рамок Незер-портала (IntBox)`, `WorldWrappingPortal`, `Кватернионы и привязка порталов к кораблям (IplShipPortalAnchor)`, `net.minecraft.client.multiplayer.ClientLevel`, `final`, `NBT-сериализация меток кусков и сессий`, `UnilateralPortalState`, `Portal`, `Ленивые отображения списков и кортежи (Helper)`, `net.minecraft.core.Direction`, `Сопоставление блочных рамок кастомных порталов (BlockPortalShape)`, `ImmPtlChunkTickets.java`, `DimStackEntryEditScreen`, `org.jetbrains.annotations.Nullable`, `com.mojang.blaze3d.vertex.VertexConsumer`, `net.minecraft.world.entity.Entity`, `Модуль StableClientTimer (.update())`, `net.minecraft.server.level.ServerLevel`, `PortalCollisionHandler`, `net.minecraft.nbt.CompoundTag`, `net.minecraft.nbt.ListTag`, `NormalSkylandGenerator.java`, `net.minecraft.client.gui.screens.Screen`, `.newGetRandomTriCompositeExpression`?**
  _High betweenness centrality (0.029) - this node is a cross-community bridge._
- **Should `CopySign` be split into smaller, more focused modules?**
  _Cohesion score 0.12648221343873517 - nodes in this community are weakly interconnected._