# Graph Report - ipsable-tests2  (2026-12-13)

## Corpus Check
- 1051 files · ~591,345 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 34 file(s) not represented in the graph (top: (none) 9, .toml 6, .fsh 6)

## Summary
- 13008 nodes · 46926 edges · 347 communities (194 shown, 153 thin omitted)
- Extraction: 94% EXTRACTED · 6% INFERRED · 0% AMBIGUOUS · INFERRED: 2701 edges (avg confidence: 0.82)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `23bcd849`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- Ядро геометрии и узкой фазы Rapier (ColliderSet, NarrowPhase)
- Helper
- RotationOps
- net.minecraft.client.multiplayer.ClientLevel
- org.spongepowered.asm.mixin.injection.Redirect
- utils/mod.rs
- minecraft
- Коллайдеры, верёвочные связи и транспорт Rapier
- ImplRemoteProcedureCall
- Шарниры, оси и моторы Rapier (GenericJoint)
- .switchAndRenderTheWorld
- .createMirror
- net.minecraft.world.phys.Vec3
- Многозвенные механизмы и инверсная кинематика Rapier (Multibody)
- org.spongepowered.asm.mixin.Unique
- Твёрдые тела, плавучесть и CCD в Rapier (RigidBody)
- Пайплайн пространственных запросов и контроллер персонажа Rapier
- Геометрические формы порталов (PortalShape, Box, Rectangular)
- net.minecraft.world.level.Level
- Построители ограничений джойнтов солвера Rapier
- net.minecraft.network.protocol.Packet
- net.minecraft.server.MinecraftServer
- Анимации движения и вращения порталов (NormalAnimation)
- ImmPtlChunkTracking
- net.minecraft.world.item.ItemStack
- org.spongepowered.asm.mixin.injection.Inject
- com.llamalad7.mixinextras.injector.wrapoperation.Operation
- CollisionHelper
- PortalCommand
- net.minecraft.world.phys.AABB
- net.minecraft.world.entity.EntityType
- Маршрутизация моделей блок-сущностей и перехват Flywheel
- EdgeIndex
- Целочисленные коробки и поиск рамок Незер-портала (IntBox)
- net.minecraft.server.level.ServerLevel
- IplPieceRender
- Трекеры сущностей и карты чанков сервера (MixinTrackedEntity)
- Парсеры аргументов команд порталов
- IplRouteFrame
- Кватернионы и привязка порталов к кораблям (IplShipPortalAnchor)
- Синхронизация клиентских миров и пакетов верёвок
- dev.ryanhcode.sable.sublevel.ClientSubLevel
- ClientSubLevel
- net.minecraft.world.entity.Entity
- VertexBufferMixin
- IplGrabLink
- NBT-сериализация меток кусков и сессий
- Повоксельная карта кусков и материал контрапций (IplPieceMap)
- net.minecraft.world.entity.Entity
- net.minecraft.world.phys.BlockHitResult
- Анимации порталов
- PortalScreenCulling
- IrisViewContexts
- UnilateralPortalState
- Portal
- org.spongepowered.asm.mixin.Shadow
- CI-пайплайны сборки и публикации Rapier
- net.minecraft.core.Direction
- FrameCameraInputs
- Сопоставление блочных рамок кастомных порталов (BlockPortalShape)
- ImmPtlChunkTickets
- PrismaticJoint
- Коллизии сущностей на границе портала (PortalCollisionHandler)
- IplRapierNatives
- dev.ryanhcode.sable.companion.math.BoundingBox3dc
- Трекер истории кусков и протяжка проёмов (IplPieceTracker)
- Архитектурные спецификации Атласа, рефакторинга и гайд моддеров
- ClientPortalWandPortalDrag.java
- Синхронный шаг физики Атласа и сплайс пересечений (IplFusedStep)
- Жизненный цикл сессий и пути порталов (IplSessionLifecycle)
- Корневой JNI-интерфейс нативной библиотеки Rapier (lib.rs)
- com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod
- FixedJoint
- Перенос частиц сквозь порталы (ParticleTeleportation)
- org.spongepowered.asm.mixin.gen.Invoker
- com.mojang.serialization.MapCodec
- Aperture
- Нативное расширение кусков и апертур ABI 10 (ipl_ext.rs)
- net.minecraft.network.chat.Component
- Генераторы чанков альтернативных измерений (DelegatedChunkGenerator)
- Чтение и декодирование NBT-данных порталов
- Диспетчер пар столкновений кораблей и террайна (dispatcher.rs)
- MyTaskList
- Сцены физики и активные воксельные коллайдеры (scene.rs)
- rapier3d-urdf/src/lib.rs
- FrustumCuller
- Октодерево воксельного коллайдера Marten (SubLevelOctree)
- .getClientWorlds
- Нативная симуляция верёвок Sable в Rapier (rope.rs)
- ImpulseJointSet
- Клиентское хранилище сессий и куски призрака (IplStraddleSessionStore)
- RevoluteJoint
- Доступ к хранилищу миров MinecraftServer
- ClientTeleportationManager
- Серверный трекинг чанков через порталы и жезл порталов
- org.joml.Vector3d
- Поддержка масштабирования сущностей Pehkui (ScaleUtils)
- Uniform
- arena.rs
- PortalAnimationDriver
- org.spongepowered.asm.mixin.gen.Accessor
- net.minecraft.world.level.block.state.BlockState
- Видимость порталов и аппаратные GL-запросы (PortalRenderInfo)
- net.minecraft.network.FriendlyByteBuf
- Настройка частоты солвера и воксельных коллайдеров (voxel_collider.rs)
- Документация архитектуры 0.6.0 и история релизов (README060NEW, changelog)
- Скрипты проверки шейдеров и таблицы импорта Windows DLL
- Основной рендерер порталов под шейдеры Iris (IrisPortalRenderer)
- graph.rs
- IplSubLevelBlockEntityPass
- net.minecraft.core.SectionPos
- Загрузчики и условия применения Mixin-плагинов
- IPOuterClientMisc
- Форматирование NBT-информации о порталах в чат
- .isRenderingShadowMap
- IEEndDragonFight.java
- Генератор парящих островов (NormalSkylandGenerator)
- Область видимых секций рендера миров IP (ImmPtlViewArea)
- Нативные джойнты Sable и обновление якорей всех карт (joints.rs)
- .newGetRandomTriCompositeExpression
- Управление уравнениями плоскостей среза (IplClipPlanes)
- Plane
- StraddleMapping
- Индикатор загрузки чанков в портале (LoadingIndicatorEntity)
- Менеджер дистанции загрузки чанков сервера (IEDistanceManager)
- Index
- IrisPortalBackdrop
- SpringJoint
- Документация и журнал изменений движка Rapier
- GuiHelper
- MyRenderHelper
- Инжектор плоскостей среза в GLSL-шейдеры и Veil (IplClipShaderInjector)
- BlockManipulationServer
- IrisCompatibilityPortalRenderer
- net.minecraft.world.level.chunk.LevelChunk
- Рендер порталов через отдельный фреймбуфер (RendererUsingFrameBuffer)
- Загрузчик 3D-мешей для коллайдеров Rapier (rapier3d-meshloader)
- IplRoutedModel
- Управление буферами трафарета в RenderTarget
- CI-бенчмарки производительности Rapier
- StaticFieldsSwappingManager
- Планировщик отложенных задач (MyTaskList)
- SectionPos
- net.minecraft.world.level.block.state.BlockState
- scene.rs
- Задачи MyTask
- IplPieces
- DimStackManagement
- MixinServerPlayer.java
- DimStackGuiController
- qouteall.imm_ptl.core.miscellaneous.IPVanillaCopy
- Итераторы арены объектов Rapier
- IrisHistoryTargets
- Якоря и меж-кадровая память маршрутов моделей (IplRouteMemory)
- Поиск сущностей и контакты с блоками на проекциях (IplProjectionEntities)
- .render
- Рендер порталов через трафарет буфера (RendererUsingStencil)
- Сериализация форм и колебательная анимация порталов
- Мост вызовов при активном моде Iris (IrisInterface)
- Мост вызовов при активном моде Sodium (SodiumInterface)
- Ориентация камеры внутри прохода портала (PortalPassView)
- RapierPipelineMixin.java
- Рендер вида сквозь портал во фреймбуфер (WorldRenderInfo)
- .drawPiece
- ErrorTerrainGenerator.java
- IEChunkAccess_AlternateDim.java
- Стек измерений и загрузчики чанков (Dimension Stack)
- SIMD-изометрии и векторная математика Rapier
- Быстрое хранение блочной формы портала (FastBlockPortalShape)
- DimStackInfo
- IplModelAnchor
- ProtoPortalSide
- Кэши регионов и списков чанков Sodium для порталов
- Нативные кинематические коллайдеры контрапций (contraptions.rs)
- RigidBodyActivation
- org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
- Экспериментальный рендерер порталов для Iris
- Быстрый обход блоков при поиске рамок порталов (FastBlockAccess)
- Rapier3DMixin.java
- ShadowCaster
- VerticalConnectingPortal
- IplSectionRanges
- Топология рёбер маршрутизируемых 3D-моделей (IplRouteTopology)
- net.minecraft.client.renderer.RenderType
- Счётчики профилирования физического шага Rapier
- Ленивые отображения списков и кортежи (Helper)
- Сброс накопленных импульсов джойнтов при флипе (joint_transit.rs)
- dev.ryanhcode.sable.companion.math.Pose3d
- Очередь подписок на внутренние события Rapier (PubSub)
- IrisHistoryTargets.java
- Источник биомов для альтернативных измерений (ChaosBiomeSource)
- InteractionGraph<N, E>
- FormulaGenerator
- Доступ к секциям рендера чанков (IERenderSection)
- DimEntryWidget
- Битовые маски групп столкновений Rapier (InteractionGroups)
- MixinIrisClearPass.java
- ClientPerformanceMonitor
- IplShipNetherPortal
- DisableFloatingPointExceptionsFlags
- SolverVel
- Группы карт измерений Атласа в нативах (ChartId, groups.rs)
- Декодирование пакетов позиции игрока на проекции
- org.joml.Matrix4f
- IplLevelRenderDispatcher
- EntityGetterBridgeMixin.java
- ActiveLevelColliderInfo
- .log
- Расширение телепортации для особых сущностей (Эндер-дракон)
- IplSharedClock
- net.minecraft.world.level.entity.PersistentEntitySectionManager
- Поколоночный поиск блоков в объёме (BlockTraverse)
- Coarena<T>
- DimListWidget
- ModifiedObjects<Handle, Object>
- PortalWandItem
- DimStackEntryEditScreen
- PortalExtension.java
- .record
- Модуль release (with)
- Модуль FUNDING.yml
- CloudGeometryCache
- Модуль StableClientTimer (.update())
- org.slf4j.Logger
- .actThrough
- Модуль IplClipUniformPatcher
- org.spongepowered.asm.mixin.Mixin
- DimensionalChunkPos
- Модуль release.yml
- Модуль NormalSkylandGenerator (net.minecraft.world.level.levelgen.)
- .foreignHolder
- Модуль integration_parameters (SpringCoefficients<N>)
- MixinClientboundCustomPayloadPacket.java
- Таймлайн сессий (IplSessionTimeline)
- ViewBobbing
- Модуль draft_release
- Модуль boxes.rs
- PortalCameraPath
- IPortalInitialScreen.java
- Модуль IplFrameKey
- NetherPortalMode
- SignalArged
- Модуль release (natives)
- Модуль Timer
- IPConfigGUI.java
- .next
- IntraClusterRelation
- MixinIrisShadowRenderTargets.java
- Модуль CloudContext
- ImplRemoteProcedureCallClient.java
- Модуль KeyedTaskList
- Модуль ObjectBuffer
- Модуль portal_wand (Immersive Portals Handheld Tool Ite)
- ClientLevel
- Модуль solver_counters (SolverCounters)
- Модуль release (steps)
- ServerTeleportationManager
- Модуль collision_detection_counters (CollisionDetectionCounters)
- .init
- EdgeReference<'a, E>
- IplApertureGrace
- Модуль opencode (graphify)
- IEServerPlayNetworkHandler
- Access
- Модуль ccd_counters (CCDCounters)
- Модуль stages_counters (StagesCounters)
- FrontClipping
- GL41
- PortalRendering
- Модуль IPGlobal (EndPortalMode)
- Модуль skyland (Immersive Portals Alternate Dimensi)
- Модуль FlywheelStorageAccessor.java
- Модуль run-ci-checks.sh
- IplStraddleSessionStore
- Модуль Cargo (rapier3d)
- IEChunkHolder.java
- IEClientPlayerInteractionManager.java
- Модуль IPGlobal (RenderMode)
- Mesh2D
- IECustomPayloadPacket.java
- Модуль IplClipEquationCache
- Модуль release (env)
- Модуль build-cross.sh
- Модуль counters/mod.rs
- Модуль interaction_groups (Group)
- IplEntityPortalModels
- Модуль ChangeAccumulator
- CustomPortalGenManager
- Модуль graph (EdgeReference<'_, E>)
- MixinCreateWorldScreen_CVB.java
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
- MixinItemStackComponentizationFix.java

## God Nodes (most connected - your core abstractions)
1. `Portal` - 779 edges
2. `Real` - 465 edges
3. `Helper` - 206 edges
4. `RigidBodySet` - 180 edges
5. `DQuaternion` - 164 edges
6. `McHelper` - 153 edges
7. `RigidBody` - 146 edges
8. `Portal` - 144 edges
9. `UnilateralPortalState` - 137 edges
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
- 1-file cycle: `natives/engine/rapier/src/geometry/collider_components.rs -> natives/engine/rapier/src/geometry/collider_components.rs`
- 1-file cycle: `natives/engine/rapier/src/control/character_controller.rs -> natives/engine/rapier/src/control/character_controller.rs`
- 1-file cycle: `natives/engine/rapier/src/dynamics/joint/multibody_joint/multibody.rs -> natives/engine/rapier/src/dynamics/joint/multibody_joint/multibody.rs`
- 1-file cycle: `natives/engine/rapier/src/geometry/mesh_converter.rs -> natives/engine/rapier/src/geometry/mesh_converter.rs`
- 1-file cycle: `natives/engine/rapier/src/utils/pos_ops.rs -> natives/engine/rapier/src/utils/pos_ops.rs`
- 1-file cycle: `natives/engine/rapier/src/utils/rotation_ops.rs -> natives/engine/rapier/src/utils/rotation_ops.rs`
- 1-file cycle: `natives/engine/rapier/src/utils/matrix_column.rs -> natives/engine/rapier/src/utils/matrix_column.rs`
- 2-file cycle: `natives/engine/rapier/src/dynamics/ccd/ccd_solver.rs -> natives/engine/rapier/src/geometry/narrow_phase.rs -> natives/engine/rapier/src/dynamics/ccd/ccd_solver.rs`
- 2-file cycle: `natives/engine/rapier/src/geometry/narrow_phase.rs -> natives/engine/rapier/src/pipeline/physics_pipeline.rs -> natives/engine/rapier/src/geometry/narrow_phase.rs`
- 2-file cycle: `natives/engine/rapier/src/dynamics/rigid_body_set.rs -> natives/engine/rapier/src/geometry/collider_set.rs -> natives/engine/rapier/src/dynamics/rigid_body_set.rs`
- 2-file cycle: `natives/engine/rapier/src/dynamics/rigid_body_set.rs -> natives/engine/rapier/src/pipeline/physics_pipeline.rs -> natives/engine/rapier/src/dynamics/rigid_body_set.rs`
- 2-file cycle: `natives/engine/rapier/src/geometry/broad_phase_bvh.rs -> natives/engine/rapier/src/geometry/mod.rs -> natives/engine/rapier/src/geometry/broad_phase_bvh.rs`
- 2-file cycle: `natives/engine/rapier/src/geometry/mod.rs -> natives/engine/rapier/src/geometry/narrow_phase.rs -> natives/engine/rapier/src/geometry/mod.rs`
- 2-file cycle: `natives/engine/rapier/src/geometry/collider_components.rs -> natives/engine/rapier/src/pipeline/physics_hooks.rs -> natives/engine/rapier/src/geometry/collider_components.rs`
- 2-file cycle: `natives/engine/rapier/src/dynamics/rigid_body_components.rs -> natives/engine/rapier/src/geometry/collider_components.rs -> natives/engine/rapier/src/dynamics/rigid_body_components.rs`
- 2-file cycle: `natives/engine/rapier/src/dynamics/rigid_body_components.rs -> natives/engine/rapier/src/geometry/collider_set.rs -> natives/engine/rapier/src/dynamics/rigid_body_components.rs`
- 2-file cycle: `natives/engine/rapier/src/geometry/contact_pair.rs -> natives/engine/rapier/src/geometry/mod.rs -> natives/engine/rapier/src/geometry/contact_pair.rs`
- 2-file cycle: `natives/engine/rapier/src/geometry/contact_pair.rs -> natives/engine/rapier/src/pipeline/event_handler.rs -> natives/engine/rapier/src/geometry/contact_pair.rs`
- 2-file cycle: `natives/engine/rapier/src/dynamics/island_manager/manager.rs -> natives/engine/rapier/src/geometry/collider_set.rs -> natives/engine/rapier/src/dynamics/island_manager/manager.rs`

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

## Communities (347 total, 153 thin omitted)

### Community 0 - "Ядро геометрии и узкой фазы Rapier (ColliderSet, NarrowPhase)"
Cohesion: 0.02
Nodes (96): Arena, HasModifiedFlag, ModifiedObjects, CCDSolver, pair_filtered_out_by_hooks(), PredictedImpacts, Impacts, ImpactsAfterEndTime (+88 more)

### Community 1 - "Helper"
Cohesion: 0.02
Nodes (9): IPFlywheelCompat, MixinBucketItem, AbstractDiligentForm, NetherPortalGeneration, PortalExtension, Helper, BoxEdgeConsumer, IntObjectConsumer (+1 more)

### Community 2 - "RotationOps"
Cohesion: 0.06
Nodes (9): CrossProductMatrix, Real, SimdReal, Vector, Vector2<N>, Vector3<N>, na::UnitComplex<SimdReal>, RotationOps (+1 more)

### Community 3 - "net.minecraft.client.multiplayer.ClientLevel"
Cohesion: 0.03
Nodes (8): IplScenes, IplProjectionLevelScope, IplStraddleRenderCache, Pass, IplStraddleRenderState, LevelRendererOutlineMixin, EntityShaderNames, Portal

### Community 4 - "org.spongepowered.asm.mixin.injection.Redirect"
Cohesion: 0.04
Nodes (12): FlywheelLightStorageMixin, MixinSodiumCloudRenderer, MixinSodiumWorldRenderer, MixinFogRenderer, MixinLevelRenderer_Optional, MixinHashMapPalette, MixinLinearPalette, MixinServerPlayerGameMode (+4 more)

### Community 5 - "utils/mod.rs"
Cohesion: 0.02
Nodes (75): ContactConstraintNormalPart, ContactConstraintTangentPart, ContactConstraintTwistPart, ContactWithTwistFriction, ContactWithTwistFrictionBuilder, ContactWithTwistFrictionBuilder<SimdReal>, TwistContactPointInfos, ContactConstraintNormalPart<Real> (+67 more)

### Community 6 - "minecraft"
Cohesion: 0.02
Nodes (23): ClientCleanupEvent, LevelRendererAccessor, LevelRendererContraptionMixin, CHelper, IPPortingLibCompat, IrisInterface, SodiumInterface, IECamera (+15 more)

### Community 7 - "Коллайдеры, верёвочные связи и транспорт Rapier"
Cohesion: 0.01
Nodes (54): CoefficientCombineRule, Average, ClampedSum, Max, Min, Multiply, BodyStatus, RigidBodyAdditionalMassProps (+46 more)

### Community 8 - "ImplRemoteProcedureCall"
Cohesion: 0.07
Nodes (7): ClientPayloadHandler, Payloads, ImplRemoteProcedureCall, C2SRPCPayload, S2CRPCPayload, DimIdSyncPacket, MiscUtilModEntry

### Community 9 - "Шарниры, оси и моторы Rapier (GenericJoint)"
Cohesion: 0.02
Nodes (30): GenericJoint, GenericJointBuilder, JointAxesMask, JointAxis, AngX, AngY, AngZ, LinX (+22 more)

### Community 10 - ".switchAndRenderTheWorld"
Cohesion: 0.13
Nodes (3): IEGameRenderer, IEMinecraftClient, IEWorldRenderer

### Community 11 - ".createMirror"
Cohesion: 0.12
Nodes (4): BreakableMirror, MixinAbstractFireBlock_CVB, MixinFlintAndSteelItem_CVB, IntrinsicPortalGeneration

### Community 12 - "net.minecraft.world.phys.Vec3"
Cohesion: 0.03
Nodes (15): BlockManipulationClient, RemoteCallables, RunningDefaultAnimation, Mirror, PortalState, PortalUtils, PortalAwareRaytraceResult, PortalLocalXY (+7 more)

### Community 13 - "Многозвенные механизмы и инверсная кинематика Rapier (Multibody)"
Cohesion: 0.02
Nodes (46): concat_rb_mass_matrix(), Force, InverseKinematicsOption, Multibody, index_sequence_rearrange_columns(), index_sequence_rearrange_rows(), index_sequence_with_rearranged_rows_mut(), IndexSequence (+38 more)

### Community 14 - "org.spongepowered.asm.mixin.Unique"
Cohesion: 0.08
Nodes (5): ClientSubLevelMixin, SubLevelContainerAccessor, SubLevelContainerMixin, TrackingSystemMixin, MixinEntityRenderDispatcher

### Community 15 - "Твёрдые тела, плавучесть и CCD в Rapier (RigidBody)"
Cohesion: 0.02
Nodes (9): PdController, PdErrors, PidController, MultibodyWorkspace, AxesMask, RigidBodyVelocity, RigidBody, RigidBodyBuilder (+1 more)

### Community 16 - "Пайплайн пространственных запросов и контроллер персонажа Rapier"
Cohesion: 0.04
Nodes (33): character_controller_climb_test(), character_controller_ground_detection(), CharacterAutostep, CharacterCollision, CharacterLength, Absolute, Relative, EffectiveCharacterMovement (+25 more)

### Community 17 - "Геометрические формы порталов (PortalShape, Box, Rectangular)"
Cohesion: 0.05
Nodes (6): BoxPortalShape, InnerSectionRange, PortalShape, RectangularPortalShape, SpecialFlatPortalShape, BoxPredicateF

### Community 18 - "net.minecraft.world.level.Level"
Cohesion: 0.02
Nodes (24): ClientExitEvent, DimensionEvents, CLIENT_DIMENSION_DYNAMIC_REMOVE_EVENT, CLIENT_DIMENSION_UPDATE_EVENT, IplClientProjections, StraddleProjection, IplPlotChunkRouting, SableBridge (+16 more)

### Community 19 - "Построители ограничений джойнтов солвера Rapier"
Cohesion: 0.02
Nodes (90): BLOCK_SOLVER_ENABLED, FrictionModel, Coulomb, Simplified, IntegrationParameters, SpringCoefficients, JointGraphEdge, JointIndex (+82 more)

### Community 20 - "net.minecraft.network.protocol.Packet"
Cohesion: 0.04
Nodes (15): LocalPlayerMixin, ServerEntityMixin, IplEntityFrames, MixinClientPacketListener_Debug, MixinMultiPlayerGameMode, MixinClientConnection, IEServerCommonPacketListenerImpl, MixinServerEntity (+7 more)

### Community 21 - "net.minecraft.server.MinecraftServer"
Cohesion: 0.09
Nodes (11): BeforeRemovingDimensionEvent, ServerDimensionsLoadEvent, ServerCleanupEvent, IplTimeline, ChunkLoader, ChunkPosConsumer, MixinMinecraftServer_P, DimensionStackAPI (+3 more)

### Community 22 - "Анимации движения и вращения порталов (NormalAnimation)"
Cohesion: 0.09
Nodes (10): PortalAnimationCommand, AnimationBuilderContext, Access<NormalAnimation>, Access<NormalAnimation>, Builder, NormalAnimation, Builder, Phase (+2 more)

### Community 23 - "ImmPtlChunkTracking"
Cohesion: 0.08
Nodes (4): ImmPtlChunkTracking, PlayerWatchRecord, RemoteCallables, PlayerChunkLoading

### Community 25 - "org.spongepowered.asm.mixin.injection.Inject"
Cohesion: 0.02
Nodes (22): FlywheelEmbeddedEnvironmentMixin, FlywheelEnvironmentStorageMixin, LevelRendererProjectionMixin, MinecraftMixin, ShaderInstanceClipMixin, ServerGamePacketListenerMixin, ServerPlayerMixin, ServerSubLevelContainerMixin (+14 more)

### Community 26 - "com.llamalad7.mixinextras.injector.wrapoperation.Operation"
Cohesion: 0.02
Nodes (25): CanFallHelperMixin, FinalizeSubLevelPacketMixin, LevelRendererOcclusionMixin, PocketScaleHandshakeMixin, SectionOcclusionGraphAccessor, SnapshotInfoPacketMixin, StaffClientHandlerMixin, StaffItemRendererMixin (+17 more)

### Community 27 - "CollisionHelper"
Cohesion: 0.07
Nodes (4): CollisionHelper, CollisionHelperClient, PortalCollisionEntry, IEEntity_Collision

### Community 28 - "PortalCommand"
Cohesion: 0.05
Nodes (10): IplClientCommand, ClientDebugCommand, RemoteCallables, PortalCommand, PortalConsumerThrowsCommandSyntaxException, PortalShadow, black, none (+2 more)

### Community 29 - "net.minecraft.world.phys.AABB"
Cohesion: 0.04
Nodes (18): State, EntityBlockContactMixin, EntityGetterProjectionMixin, EntityInBlockMixin, EntityOnPosMixin, PlayerMixin, SubLevelPoseMixin, Attachment (+10 more)

### Community 30 - "net.minecraft.world.entity.EntityType"
Cohesion: 0.10
Nodes (4): MixinClientLevel_Sound, GlobalTrackedPortal, GeneralBreakablePortal, CrossPortalSound

### Community 31 - "Маршрутизация моделей блок-сущностей и перехват Flywheel"
Cohesion: 0.05
Nodes (13): IplCreateKinetics, BlockEntityRenderDispatcherRoutingMixin, IplFlywheelFallback, IplModelCandidates, IplPortalModelDiagnostics, IplPortalModels, Flywheel, Pass (+5 more)

### Community 32 - "EdgeIndex"
Cohesion: 0.14
Nodes (6): Edge<E>, EdgeIndex, EdgeReference, EdgesWalkerMut<'_, E>, Graph<N, E>, NodeIndex

### Community 34 - "net.minecraft.server.level.ServerLevel"
Cohesion: 0.07
Nodes (5): SableImpl, BorderBarrierFiller, GlobalPortalStorage, WorldWrappingPortal, WrappingZone

### Community 35 - "IplPieceRender"
Cohesion: 0.09
Nodes (6): IplPieceRender, Draw, Frame, Plan, IplEntitySableBridge, Impl

### Community 36 - "Трекеры сущностей и карты чанков сервера (MixinTrackedEntity)"
Cohesion: 0.23
Nodes (3): EntitySync, IETrackedEntity, SectionPos

### Community 37 - "Парсеры аргументов команд порталов"
Cohesion: 0.08
Nodes (5): IplVeilCompat, AxisArgumentType, SubCommandArgumentType, TimingFunctionArgumentType, IPModEntry

### Community 38 - "IplRouteFrame"
Cohesion: 0.07
Nodes (9): IplOpening, IplOpenings, IplRouteCut, IplRouteFrame, IplRouteOpening, IplRouteRect, IplRouteSolver, Boundary (+1 more)

### Community 39 - "Кватернионы и привязка порталов к кораблям (IplShipPortalAnchor)"
Cohesion: 0.05
Nodes (7): IplShipPortalAnchor, Anchor, AnchorSavedData, IplShipPortalCommand, TransformationManager, RemoteCallables, DQuaternion

### Community 40 - "Синхронизация клиентских миров и пакетов верёвок"
Cohesion: 0.13
Nodes (4): MixinClientLevel, IEBlockStatePredictionHandler, MixinBlockStatePredictionHandler, MixinMapItemSavedData

### Community 41 - "dev.ryanhcode.sable.sublevel.ClientSubLevel"
Cohesion: 0.07
Nodes (7): IplParentDimSync, Ghost, PendingHandoff, RemoteCallables, PortalMapping, BodyPoint, IplBlockEntityRenderScope

### Community 42 - "ClientSubLevel"
Cohesion: 0.26
Nodes (4): IplProjectionRenderSequence, Cursor, ClientSubLevelAccessor, ClientSubLevel

### Community 43 - "net.minecraft.world.entity.Entity"
Cohesion: 0.06
Nodes (7): IplContraptionCollisionClient, IplCreateContraptions, Blocks, FlywheelVisuals, IplContraptionKind, IplContraptions, IplPlotEntityTransit

### Community 45 - "IplGrabLink"
Cohesion: 0.04
Nodes (15): IplBeamRouteSolver, Iso, IplGrabChainClient, ChainState, RemoteCallables, IplStaffBeamRoutes, Kept, Route (+7 more)

### Community 46 - "NBT-сериализация меток кусков и сессий"
Cohesion: 0.06
Nodes (4): ReadPortalDataEvent, WritePortalDataEvent, ListTag, Tag

### Community 47 - "Повоксельная карта кусков и материал контрапций (IplPieceMap)"
Cohesion: 0.06
Nodes (8): IplContraptionMaterial, Cached, Crossing, NativeEntry, IplPieceMap, Edge, PieceCut, PieceMapTest

### Community 49 - "net.minecraft.world.phys.BlockHitResult"
Cohesion: 0.06
Nodes (12): IplStraddleStaffPick, PortalTarget, ProjectionHit, VisibleHit, ClientLevelMixin, ClipContextAccessor, ServerLevelMixin, IplProjectionRaycast (+4 more)

### Community 50 - "Анимации порталов"
Cohesion: 0.09
Nodes (9): AnimationContext, AnimationResult, DeltaUnilateralPortalState, TimingFunction, circle, easeInOutCubic, linear, sine (+1 more)

### Community 52 - "IrisViewContexts"
Cohesion: 0.06
Nodes (10): IrisViewContexts, Binding, Context, Slot, Temporal, AccessorIrisRenderTargets, MixinIrisCameraPositionTracker, MixinIrisPipelineManager (+2 more)

### Community 53 - "UnilateralPortalState"
Cohesion: 0.04
Nodes (19): PortalAnimation, UnilateralPortalState, Builder, RectInvariant, FLIP_X, FLIP_X_ROTATE_180, FLIP_X_ROTATE_270, FLIP_X_ROTATE_90 (+11 more)

### Community 54 - "Portal"
Cohesion: 0.02
Nodes (9): EndPortalEntity, BreakablePortalEntity, OverlayInfo, NetherPortalEntity, Portal, ClientPortalAcceptSyncEvent, PortalLike, OverlayRendering (+1 more)

### Community 55 - "org.spongepowered.asm.mixin.Shadow"
Cohesion: 0.04
Nodes (8): PocketScaleStateMixin, StartTrackingPacketMixin, MixinMinecraft_B, MixinCamera, MixinClientPacketListener, MixinContainerOpenersCounter, MixinServerLevel, MixinItemEntity_P

### Community 56 - "CI-пайплайны сборки и публикации Rapier"
Cohesion: 0.05
Nodes (52): env, runs-on, steps, env, runs-on, steps, env, runs-on (+44 more)

### Community 57 - "net.minecraft.core.Direction"
Cohesion: 0.05
Nodes (27): Invoker, OnGravityChangerPresent, AARotation, DOWN_ROT0, DOWN_ROT180, DOWN_ROT270, DOWN_ROT90, EAST_ROT0 (+19 more)

### Community 58 - "FrameCameraInputs"
Cohesion: 0.16
Nodes (3): IplForeignPerspective, Veil, FrameCameraInputs

### Community 59 - "Сопоставление блочных рамок кастомных порталов (BlockPortalShape)"
Cohesion: 0.06
Nodes (4): DiligentMatcher, TransformedShape, BlockPortalShape, IntMatrix3

### Community 60 - "ImmPtlChunkTickets"
Cohesion: 0.12
Nodes (3): ImmPtlChunkTickets, ChunkTicketInfo, RateStat

### Community 61 - "PrismaticJoint"
Cohesion: 0.10
Nodes (3): GenericJoint, PrismaticJoint, PrismaticJointBuilder

### Community 63 - "IplRapierNatives"
Cohesion: 0.06
Nodes (9): IplRapierNatives, IplLinks, Group, IplRopeRouting, Anchor, IplTransitController, Candidate, Crossing (+1 more)

### Community 64 - "dev.ryanhcode.sable.companion.math.BoundingBox3dc"
Cohesion: 0.08
Nodes (8): IplContraptionRender, Flywheel, IplBoxCut, Sink, IplContraptionCollision, Frame, Split, LocalHalfSpace

### Community 65 - "Трекер истории кусков и протяжка проёмов (IplPieceTracker)"
Cohesion: 0.06
Nodes (13): IplAtlasStraddleSession, Promotion, Session, IplPieceTracker, AperturePlan, Body, ContraptionBlock, Crossing (+5 more)

### Community 66 - "Архитектурные спецификации Атласа, рефакторинга и гайд моддеров"
Cohesion: 0.07
Nodes (34): Atomic Rigid-Assembly Crossing & Cross-Portal Rope Routing (Атомарный переход жёстких связок кораблей и натяжение/разрыв верёвок через портал), Atlas Post-0.5.0 Hardening Changelog (Список доработок и стабилизации физики Atlas после слияния 0.5.0 / PR #15), Atlas vs. Dim-Agnostic v2 — Implementation Delta (Сводка реальных изменений при переходе с физики v2 на Atlas M1–M6), Ship-Anchored Moving Portals (Порталы, закреплённые на кораблях: IplShipPortalAnchor, /iplsable_portal и destLock), Vendored Rapier Frame-Mapped Solver Implementation (Реализация portal_prefix, сдвига/поворота манифолдов и преобразования скоростей в солвере), WorldCore Chart Views & Image Collider JNI (Представления карт поверх единого WorldCore и JNI-методы image-коллайдеров в sable_rapier), Atlas Portal Physics M0 Audit Results — Gap Matrix (Аудит M0 внутреннего устройства форка Rapier и нативного крейта), Atlas Unified Rapier World & Coordinate Charts (Единый мир Rapier с координатными картами измерений ChartId) (+26 more)

### Community 67 - "ClientPortalWandPortalDrag.java"
Cohesion: 0.03
Nodes (24): WireRenderingHelper, PortalLocalXYNormalized, ClippedQuadConsumer, Corner, ClientPortalWandPortalCopy, PlacementRequirement, Status, Status_PlacingPortal (+16 more)

### Community 68 - "Синхронный шаг физики Атласа и сплайс пересечений (IplFusedStep)"
Cohesion: 0.10
Nodes (5): IplFusedStep, Participant, IplPhysicsStepClock, PhysicsSystemAccessor, PhysicsSystemMixin

### Community 69 - "Жизненный цикл сессий и пути порталов (IplSessionLifecycle)"
Cohesion: 0.11
Nodes (6): IplMaterialSnapshot, IplSessionLifecycle, Frame, Settlement, IplTransitPath, Vote

### Community 70 - "Корневой JNI-интерфейс нативной библиотеки Rapier (lib.rs)"
Cohesion: 0.14
Nodes (31): update_collider_aabb(), get_physics_state(), get_rigid_body_mut(), insert_block_octree(), ipl_world_registry(), Java_dev_ryanhcode_sable_physics_impl_rapier_Rapier3D_addChunk(), Java_dev_ryanhcode_sable_physics_impl_rapier_Rapier3D_addLinearAngularVelocities(), Java_dev_ryanhcode_sable_physics_impl_rapier_Rapier3D_applyForce() (+23 more)

### Community 71 - "com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod"
Cohesion: 0.12
Nodes (5): ContraptionVisualLevelMixin, FlywheelStorageVetoMixin, SableContraptionPosesMixin, IplContraptionRenderPoses, CrossPortalRedstoneMediumBlockEntity

### Community 72 - "FixedJoint"
Cohesion: 0.15
Nodes (3): FixedJoint, FixedJointBuilder, GenericJoint

### Community 73 - "Перенос частиц сквозь порталы (ParticleTeleportation)"
Cohesion: 0.12
Nodes (3): IEParticle, ParticleTeleportation, Opening

### Community 74 - "org.spongepowered.asm.mixin.gen.Invoker"
Cohesion: 0.05
Nodes (7): ContraptionColliderInvoker, Rapier3DInvoker, IEChunkMap, IEChunkMap_Accessor, MixinChunkMap_C, IEChunkHolder_Debug, MixinChunkMap_E

### Community 75 - "com.mojang.serialization.MapCodec"
Cohesion: 0.04
Nodes (18): MyDecodeException, CustomPortalGeneration, InitializationOk, InitializationResult, NotLoadedBecauseNoSrcDimensionValid, NotLoadedBecauseOfDstDimensionInvalid, ConvertConventionalPortalForm, FlippingFloorSquareForm (+10 more)

### Community 76 - "Aperture"
Cohesion: 0.06
Nodes (7): LevelChunkSectionAccessor, IplApertureSweep, IplContraptionShape, Motion, Aperture, IplTransitSettlement, Bounds

### Community 77 - "Нативное расширение кусков и апертур ABI 10 (ipl_ext.rs)"
Cohesion: 0.15
Nodes (27): crossed_block_unpassed_back_corner_stays_parent_even_outside_lateral_aperture(), dispatcher_cull_keeps_every_voxel_classification_can_reach(), edge(), edge_does_not_cut_material_that_went_around_it(), exact(), invalidate_piece_contacts(), IPL_EDGE_STRIDE, IPL_NATIVE_ABI_LEVEL (+19 more)

### Community 78 - "net.minecraft.network.chat.Component"
Cohesion: 0.05
Nodes (9): TestRemoteCallable, IPMcHelper, IPModMain, ResourceProvider, MixinCreateWorldScreen_CVB, PeripheralModMain, PeripheralModEntry, PeripheralModEntryClient (+1 more)

### Community 81 - "Диспетчер пар столкновений кораблей и террайна (dispatcher.rs)"
Cohesion: 0.11
Nodes (7): Contact, get_block_pos(), INTERIOR_COLLISION_CHECK_DISTANCE, INTERIOR_COLLISION_SCALE_FACTOR, is_inside_voxel_collider(), is_interior_collision(), SableDispatcher

### Community 82 - "MyTaskList"
Cohesion: 0.05
Nodes (11): IPModInfoChecking, ImmPtlInfo, ModIncompatInfo, IPModMainClient, DubiousThings, GcMonitor, IPModEntryClient, IPModEntryDedicatedServer (+3 more)

### Community 83 - "Сцены физики и активные воксельные коллайдеры (scene.rs)"
Cohesion: 0.07
Nodes (13): MAX_SIZE, RESIZE_FRACTION, SubLevelOctree, benchmark_find_collision_pairs(), setup_dummy_sable_handle_a(), setup_dummy_sable_handle_b(), setup_sphere(), DEFAULT_COLLISION_PARALLEL_CUTOFF (+5 more)

### Community 84 - "rapier3d-urdf/src/lib.rs"
Cohesion: 0.14
Nodes (12): LinkId, urdf_to_colliders(), urdf_to_joint(), urdf_to_pose(), urdf_to_rigid_body(), UrdfJoint, UrdfJointHandle, UrdfLink (+4 more)

### Community 85 - "FrustumCuller"
Cohesion: 0.11
Nodes (6): FrustumCuller, BatchTestResult, all_false, all_true, both, Frustum4Planes

### Community 86 - "Октодерево воксельного коллайдера Marten (SubLevelOctree)"
Cohesion: 0.09
Nodes (17): ALL_VOXEL_PHYSICS_STATES, CHUNK_MASK, CHUNK_SHIFT, CHUNK_SIZE, NEEDS_HOOKS_USER_DATA, NO_HOOKS_USER_DATA, OCTREE_CHUNK_SHIFT, OCTREE_CHUNK_SIZE (+9 more)

### Community 87 - ".getClientWorlds"
Cohesion: 0.11
Nodes (6): IplClientShipPortalAnchor, ClientAnchor, RemoteCallables, ClientPortalAnimationManagement, ClientPortalDefaultAnimationFinishEvent, Signal

### Community 88 - "Нативная симуляция верёвок Sable в Rapier (rope.rs)"
Cohesion: 0.15
Nodes (29): add_rope_joint(), attachment(), attachment_anchor(), create_rope_body(), group_rope_points(), group_rope_preflight_preserves_attachments_and_chart(), Java_dev_ryanhcode_sable_physics_impl_rapier_Rapier3D_addRopePointAtStart(), Java_dev_ryanhcode_sable_physics_impl_rapier_Rapier3D_createRope() (+21 more)

### Community 89 - "ImpulseJointSet"
Cohesion: 0.04
Nodes (29): Coarena, PubSub, PubSubCursor, ImpulseJoint, ImpulseJointHandle, ImpulseJointSet, InteractionGraph, RigidBodyGraphIndex (+21 more)

### Community 90 - "Клиентское хранилище сессий и куски призрака (IplStraddleSessionStore)"
Cohesion: 0.08
Nodes (9): IplStraddleSessionStore, DeferredFrame, GhostView, RemoteCallables, RenderView, ResolvedSession, SessionPortal, SurrogateMiss (+1 more)

### Community 91 - "RevoluteJoint"
Cohesion: 0.10
Nodes (4): GenericJoint, RevoluteJoint, RevoluteJointBuilder, test_revolute_joint_angle()

### Community 92 - "Доступ к хранилищу миров MinecraftServer"
Cohesion: 0.12
Nodes (3): IEMinecraftServer_Misc, MiscGlobals, MixinMinecraftServer_Misc

### Community 93 - "ClientTeleportationManager"
Cohesion: 0.16
Nodes (3): ClientTeleportationManager, RemoteCallables, TeleportationRec

### Community 94 - "Серверный трекинг чанков через порталы и жезл порталов"
Cohesion: 0.10
Nodes (8): ExampleGuiPortalRendering, RemoteCallables, PortalWandInteraction, CopyingSession, DraggingInfo, DraggingSession, OneLockDraggingResult, RemoteCallables

### Community 95 - "org.joml.Vector3d"
Cohesion: 0.06
Nodes (7): IplRopeChartSync, IplStaffDragSessionControl, MergedMassTrackerAccessor, StaffDragSessionMixin, StaffServerHandlerMixin, SodiumRenderingContext, MixinRenderSystem_Fog

### Community 97 - "Uniform"
Cohesion: 0.20
Nodes (4): Uniform, ShaderInstance, IEShader, ProgramBindTest

### Community 98 - "arena.rs"
Cohesion: 0.10
Nodes (10): &'a Arena<T>, &'a mut Arena<T>, DEFAULT_CAPACITY, Drain, Entry, Free, Occupied, IntoIter (+2 more)

### Community 99 - "PortalAnimationDriver"
Cohesion: 0.15
Nodes (3): AnimationView, PortalAnimationDriver, RotationAnimation

### Community 100 - "org.spongepowered.asm.mixin.gen.Accessor"
Cohesion: 0.06
Nodes (10): InterpolationClockAccessor, SectionRenderDispatcherAccessor, SnapshotInterpolatorAccessor, IEClientLevel_Accessor, IEClientLevelData, IERenderSystem, IESectionRenderDispatcher, IEChunkCompileTask (+2 more)

### Community 101 - "net.minecraft.world.level.block.state.BlockState"
Cohesion: 0.06
Nodes (6): MixinBlockGetter, ClassicalForm, DiligentForm, HeterogeneousForm, PortalPlaceholderBlock, PortalHelperForm

### Community 102 - "Видимость порталов и аппаратные GL-запросы (PortalRenderInfo)"
Cohesion: 0.11
Nodes (3): PortalRenderInfo, Visibility, GlQueryObject

### Community 103 - "net.minecraft.network.FriendlyByteBuf"
Cohesion: 0.03
Nodes (25): ServerCommonPacketListenerMixin, IEPlayerMoveC2SPacket, IEPlayerPositionLookS2CPacket, MixinClientboundPlayerPositionPacket, MixinServerBoundMovePlayerPacket, MixinServerboundMovePlayerPacketPos, MixinServerBoundMovePlayerPacketPosRot, MixinServerboundMovePlayerPacketRot (+17 more)

### Community 104 - "Настройка частоты солвера и воксельных коллайдеров (voxel_collider.rs)"
Cohesion: 0.18
Nodes (9): Java_dev_ryanhcode_sable_physics_impl_rapier_Rapier3D_configFrequencyAndDamping(), Java_dev_ryanhcode_sable_physics_impl_rapier_Rapier3D_configMinIslandSize(), Java_dev_ryanhcode_sable_physics_impl_rapier_Rapier3D_configSolverIterations(), JOINT_SPRING_DAMPING_RATIO, JOINT_SPRING_FREQUENCY, get_physics_state_mut(), Java_dev_ryanhcode_sable_physics_impl_rapier_Rapier3D_addVoxelColliderBox(), Java_dev_ryanhcode_sable_physics_impl_rapier_Rapier3D_clearVoxelColliderBoxes() (+1 more)

### Community 105 - "Документация архитектуры 0.6.0 и история релизов (README060NEW, changelog)"
Cohesion: 0.11
Nodes (32): Работа камер от третьего лица и модов анимации игрока через порталы (PortalCameraClip, FrameCameraInputs, MixinOptions_SeenFromOutside), Расширяемый реестр контрапций и сохранность механизмов при смене измерения в v0.7.0 (IplContraptions, IplPlotEntityTransit), Удары, использование и мгновенный визуальный срез сущностей сквозь порталы в v0.6.2 (CrossPortalPresence, CrossPortalEntityRenderer), changelog.md — Хронология релизов и технических исправлений (v0.5.2 – v0.7.0), Разделение темпоральных буферов и состояния шейдеров Iris для каждого портала в v0.6.2 (IrisViewContexts, IrisHistoryTargets, IrisPortalSurface), Физический пролёт и геометрический разрез частиц сквозь порталы в v0.7.0 (ParticleTeleportation, ClippedQuadConsumer), Цепочка захвата физического посоха через порталы и свёртка петель луча (IplGrabChain, IplBeamRouteSolver), Экранное и пирамидальное отсечение порталов и интеграция cave/entity culling с Sodium в v0.6.2 (PortalScreenCulling, PortalApertureSections) (+24 more)

### Community 106 - "Скрипты проверки шейдеров и таблицы импорта Windows DLL"
Cohesion: 0.08
Nodes (9): expand(), getRandomColor(), analyze(), fix(), Pe, load(), main(), save() (+1 more)

### Community 108 - "graph.rs"
Cohesion: 0.15
Nodes (16): Direction, Incoming, Outgoing, DIRECTIONS, Edge, Edges, edges_walker_mut(), EdgesWalkerMut (+8 more)

### Community 109 - "IplSubLevelBlockEntityPass"
Cohesion: 0.17
Nodes (3): RenderSectionAccessor, IplSubLevelBlockEntityPass, Flywheel

### Community 111 - "Загрузчики и условия применения Mixin-плагинов"
Cohesion: 0.13
Nodes (3): IPCompatMixinPlugin, IPMixinPlugin, IPPeripheralMixinPlugin

### Community 114 - ".isRenderingShadowMap"
Cohesion: 0.13
Nodes (6): IplSubLevelRenderVisibility, Poses, SableFrameClock, IplClientProjections, StraddleProjection, RenderCacheTest

### Community 116 - "Генератор парящих островов (NormalSkylandGenerator)"
Cohesion: 0.14
Nodes (3): NormalSkylandGenerator, IENoiseGeneratorSettings, IENoiseRouterData

### Community 117 - "Область видимых секций рендера миров IP (ImmPtlViewArea)"
Cohesion: 0.11
Nodes (3): ImmPtlViewArea, Column, Preset

### Community 118 - "Нативные джойнты Sable и обновление якорей всех карт (joints.rs)"
Cohesion: 0.20
Nodes (20): AXES, Java_dev_ryanhcode_sable_physics_impl_rapier_Rapier3D_addFixedConstraint(), Java_dev_ryanhcode_sable_physics_impl_rapier_Rapier3D_addFreeConstraint(), Java_dev_ryanhcode_sable_physics_impl_rapier_Rapier3D_addGenericConstraint(), Java_dev_ryanhcode_sable_physics_impl_rapier_Rapier3D_addRotaryConstraint(), Java_dev_ryanhcode_sable_physics_impl_rapier_Rapier3D_getConstraintImpulses(), Java_dev_ryanhcode_sable_physics_impl_rapier_Rapier3D_isConstraintValid(), Java_dev_ryanhcode_sable_physics_impl_rapier_Rapier3D_lockConstraintAxes() (+12 more)

### Community 119 - ".newGetRandomTriCompositeExpression"
Cohesion: 0.17
Nodes (5): CacheLoader<ChunkPos, RegionErrorTerrainGenerator>, TriNumFunction, TriToTriFuncCPS, RegionErrorTerrainGenerator, Composition

### Community 120 - "Управление уравнениями плоскостей среза (IplClipPlanes)"
Cohesion: 0.08
Nodes (5): IplClipPlanes, Pass, IplClipDiagnostics, ProgramState, GL20

### Community 122 - "StraddleMapping"
Cohesion: 0.05
Nodes (5): ChunkTicketManagerMixin, IplStraddleCollisionClip, ClippedIterator, State, StraddleMapping

### Community 124 - "Менеджер дистанции загрузки чанков сервера (IEDistanceManager)"
Cohesion: 0.10
Nodes (6): IEDistanceManager, IEServerChunkCache, IEChunkTaskPriorityQueueSorter, IEDistanceManager, MixinDistanceManager_Debug, MixinServerChunkCache

### Community 126 - "IrisPortalBackdrop"
Cohesion: 0.13
Nodes (6): IrisForegroundMask, IrisPortalBackdrop, PortalTexture, LayerView, NameTagFootprints, Footprint

### Community 127 - "SpringJoint"
Cohesion: 0.19
Nodes (3): GenericJoint, SpringJoint, SpringJointBuilder

### Community 128 - "Документация и журнал изменений движка Rapier"
Cohesion: 0.13
Nodes (25): Rapier Core Physics Source Directory (src/), Rapier Repository Architecture Guide, Rapier Visual Testbed, Examples & Stress Benchmarks, Continuous Collision Detection (CCDSolver, Soft-CCD & Contact Skin), KinematicCharacterController, RaycastVehicle & PID Controllers, Backend-Agnostic DebugRenderPipeline, Rapier Engine Changelog (v0.2.0 – v0.31.0 & Unreleased), ImpulseJointSet, MultibodyJointSet & Inverse Kinematics (+17 more)

### Community 129 - "GuiHelper"
Cohesion: 0.27
Nodes (4): GuiHelper, LayoutElement, LayoutFunc, Rect

### Community 130 - "MyRenderHelper"
Cohesion: 0.08
Nodes (4): IplPieceClip, MyRenderHelper, DrawFbInAreaShader, SignalBiArged

### Community 131 - "Инжектор плоскостей среза в GLSL-шейдеры и Veil (IplClipShaderInjector)"
Cohesion: 0.11
Nodes (6): IplClipShaderInjector, Stage, GEOMETRY, TESSELLATION_EVALUATION, VERTEX, IplVeilShaderPreProcessor

### Community 132 - "BlockManipulationServer"
Cohesion: 0.17
Nodes (4): BlockManipulationServer, Context, CrossPortalInteractionEvent, RemoteCallables

### Community 135 - "Рендер порталов через отдельный фреймбуфер (RendererUsingFrameBuffer)"
Cohesion: 0.13
Nodes (4): PortalFogOverlay, Fog, QueryManager, RendererUsingFrameBuffer

### Community 136 - "Загрузчик 3D-мешей для коллайдеров Rapier (rapier3d-meshloader)"
Cohesion: 0.13
Nodes (16): load_from_path(), load_from_raw_mesh(), LoadedShape, MeshLoaderError, Io, MeshConverter, MeshConverter, Aabb (+8 more)

### Community 138 - "Управление буферами трафарета в RenderTarget"
Cohesion: 0.13
Nodes (3): IEFrameBuffer, MixinMainTarget, MixinRenderTarget

### Community 139 - "CI-бенчмарки производительности Rapier"
Cohesion: 0.08
Nodes (25): BENCHBOT_AMQP_HOST, BENCHBOT_AMQP_PASS, BENCHBOT_AMQP_USER, BENCHBOT_AMQP_VHOST, BENCHBOT_HEAD_REF, BENCHBOT_OTHER_BACKENDS, BENCHBOT_SHA, BENCHBOT_TARGET_COMMIT (+17 more)

### Community 140 - "StaticFieldsSwappingManager"
Cohesion: 0.20
Nodes (3): FogRendererContext, StaticFieldsSwappingManager, ContextRecord

### Community 143 - "net.minecraft.world.level.block.state.BlockState"
Cohesion: 0.10
Nodes (4): NetherPortalLikeForm, PortalGenInfo, DiligentNetherPortalForm, IntrinsicNetherPortalForm

### Community 144 - "scene.rs"
Cohesion: 0.04
Nodes (32): SolverContact, Aabb, DefaultBroadPhase, ContactModificationContext, compute_local_aabb_from_bounds(), LevelCollider, WORLD_SIZE, SableEventHandler (+24 more)

### Community 145 - "Задачи MyTask"
Cohesion: 0.07
Nodes (11): MyTaskList, MyTask, MyTask, MyTask, MyTask, MyTask, MyTask, MyTask (+3 more)

### Community 148 - "MixinServerPlayer.java"
Cohesion: 0.18
Nodes (3): IEServerPlayerEntity, MixinServerPlayer, IEServerConfigurationPacketListenerImpl

### Community 149 - "DimStackGuiController"
Cohesion: 0.12
Nodes (3): DimStackGuiController, DimStackGuiModel, DimStackScreen

### Community 150 - "qouteall.imm_ptl.core.miscellaneous.IPVanillaCopy"
Cohesion: 0.07
Nodes (8): IEEntityTrackingSection, IESectionedEntityCache, MixinFrustum_FixDeadLoop, MixinEntitySection, MixinEntitySectionStorage, O_OClient, MyGameRenderer, LimitedLogger

### Community 151 - "Итераторы арены объектов Rapier"
Cohesion: 0.12
Nodes (6): Drain<'_, T>, IntoIter<T>, Iter<'a, T>, Iter<'_, T>, IterMut<'a, T>, IterMut<'_, T>

### Community 152 - "IrisHistoryTargets"
Cohesion: 0.08
Nodes (7): IEIrisNewWorldRenderingPipeline, IrisHistoryTargets, Buffer, History, Texture, AccessorIrisCenterDepthSampler, AccessorIrisShaderStorageBufferHolder

### Community 155 - ".render"
Cohesion: 0.09
Nodes (7): IplOutlineBuffer, Run, IplStaffFocus, Sample, IplStaffPortalBeamRenderer, FrameRuns, StaffBeamAccessor

### Community 157 - "Сериализация форм и колебательная анимация порталов"
Cohesion: 0.10
Nodes (5): RemoteCallables, OscillationAnimation, PortalShapeSerialization, Serializer, IPFeatureControl

### Community 159 - "Мост вызовов при активном моде Sodium (SodiumInterface)"
Cohesion: 0.13
Nodes (4): IESodiumWorldRenderer, IESodiumRenderSectionManager, Invoker, OnSodiumPresent

### Community 160 - "Ориентация камеры внутри прохода портала (PortalPassView)"
Cohesion: 0.22
Nodes (3): IECameraOrientation, PortalPassView, Frame

### Community 161 - "RapierPipelineMixin.java"
Cohesion: 0.14
Nodes (3): RapierPipelineAccessor, RapierPipelineMixin, Joint

### Community 162 - "Рендер вида сквозь портал во фреймбуфер (WorldRenderInfo)"
Cohesion: 0.20
Nodes (3): GuiPortalScreen, Builder, IsometricParameters

### Community 166 - "Стек измерений и загрузчики чанков (Dimension Stack)"
Cohesion: 0.13
Nodes (6): ChunkVisibility, PerformanceLevel, bad, good, medium, ServerPerformanceMonitor

### Community 168 - "Быстрое хранение блочной формы портала (FastBlockPortalShape)"
Cohesion: 0.13
Nodes (3): ScalingSquareForm, FastBlockPortalShape, TriIntPredicate

### Community 169 - "DimStackInfo"
Cohesion: 0.22
Nodes (3): DimStackEntry, DimStackInfo, PortalInfo

### Community 170 - "IplModelAnchor"
Cohesion: 0.10
Nodes (7): IplDirectModel, IplModelAnchor, ModelBounds, IplModelCapture, IplModelRecorder, IplPortalModel, IplRouteMemory

### Community 171 - "ProtoPortalSide"
Cohesion: 0.08
Nodes (13): ClientPortalWandPortalCreation, ProtoPortal, Stage, Completed, PlacingFirstSideLeftBottom, PlacingFirstSideLeftTop, PlacingFirstSideRightBottom, PlacingSecondSideLeftBottom (+5 more)

### Community 172 - "Кэши регионов и списков чанков Sodium для порталов"
Cohesion: 0.10
Nodes (4): MixinSodiumChunkRenderList, MixinSodiumRenderRegion, IESodiumRenderRegion, MixinPlayerChunkSender

### Community 173 - "Нативные кинематические коллайдеры контрапций (contraptions.rs)"
Cohesion: 0.21
Nodes (7): get_kinematic_collider_info(), Java_dev_ryanhcode_sable_physics_impl_rapier_Rapier3D_addKinematicContraptionChunkSection(), Java_dev_ryanhcode_sable_physics_impl_rapier_Rapier3D_createKinematicContraption(), Java_dev_ryanhcode_sable_physics_impl_rapier_Rapier3D_removeKinematicContraption(), Java_dev_ryanhcode_sable_physics_impl_rapier_Rapier3D_setKinematicContraptionTransform(), extract_jdouble_array!, extract_jint_array!

### Community 174 - "RigidBodyActivation"
Cohesion: 0.15
Nodes (5): RigidBodyActivation, SleepRootState, TraversalPending, Traversed, Unknown

### Community 175 - "org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable"
Cohesion: 0.03
Nodes (14): AssemblyHelperMixin, FlywheelVisualizationManagerMixin, CompanionProjectOutMixin, LevelMixin, IplFlywheelPass, MixinIrisTransformPatcher, MixinSodiumFlawlessFrames, MixinDebugScreenOverlay (+6 more)

### Community 177 - "Быстрый обход блоков при поиске рамок порталов (FastBlockAccess)"
Cohesion: 0.15
Nodes (3): FastBlockAccess, FrameSearching, FrameSearchingFunc

### Community 178 - "Rapier3DMixin.java"
Cohesion: 0.08
Nodes (4): MixinSodiumShaderLoader, MixinEffectInstance, MixinProgram, ShaderCodeTransformation

### Community 179 - "ShadowCaster"
Cohesion: 0.11
Nodes (3): IrisPortalSurface, Backdrop, ShadowCaster

### Community 180 - "VerticalConnectingPortal"
Cohesion: 0.14
Nodes (4): VerticalConnectingPortal, ConnectorType, ceil, floor

### Community 181 - "IplSectionRanges"
Cohesion: 0.12
Nodes (5): BufferBuilderAccessor, SectionCompilerMixin, IplSectionRanges, Layer, Recorder

### Community 183 - "net.minecraft.client.renderer.RenderType"
Cohesion: 0.06
Nodes (5): ChunkedRenderDataMixin, SodiumWorldRendererMixin, MixinSodiumOcclusionCuller, MixinMultiBufferSourceBufferSource, MixinDistanceManager

### Community 185 - "Ленивые отображения списков и кортежи (Helper)"
Cohesion: 0.14
Nodes (5): Supplier<T>, Iterator<Tuple<A, B>>, Iterator<T>, AbstractList<B>, Iterator<S>

### Community 186 - "Сброс накопленных импульсов джойнтов при флипе (joint_transit.rs)"
Cohesion: 0.33
Nodes (6): chain_joint(), flexible_chain_resets_every_cache_and_preserves_configuration(), Java_ipl_sable_natives_IplRapierNatives_resetGroupJointImpulses(), missing_member_does_not_partially_mutate_the_chain(), reset_group(), rotated_ball_chain_stays_coherent_in_real_solver_steps()

### Community 187 - "dev.ryanhcode.sable.companion.math.Pose3d"
Cohesion: 0.08
Nodes (7): SubLevelAccessor, IplShipFlip, PendingHandoff, IplStraddleSessionSync, Advertised, FrameHop, IplTransitOps

### Community 192 - "FormulaGenerator"
Cohesion: 0.16
Nodes (6): ErrorTerrainComposition, FormulaGenerator, UniNumFunction, RandomSelector, Builder, SimpleBox

### Community 194 - "DimEntryWidget"
Cohesion: 0.17
Nodes (5): DimEntryWidget, ArrowType, conflicting, enabled, none

### Community 195 - "Битовые маски групп столкновений Rapier (InteractionGroups)"
Cohesion: 0.22
Nodes (4): InteractionGroups, InteractionTestMode, And, Or

### Community 196 - "MixinIrisClearPass.java"
Cohesion: 0.16
Nodes (3): MixinIrisClearPass, IEFrustum, MixinFrustum

### Community 200 - "DisableFloatingPointExceptionsFlags"
Cohesion: 0.27
Nodes (4): DisableFloatingPointExceptionsFlags, feholdexcept(), fesetenv(), FlushToZeroDenormalsAreZeroFlags

### Community 201 - "SolverVel"
Cohesion: 0.04
Nodes (18): ContactConstraintNormalPart<N>, ContactConstraintTangentPart<N>, ContactConstraintTwistPart<N>, ContactWithTwistFriction<SimdReal>, aos!, aos_unchecked!, scatter!, scatter_unchecked! (+10 more)

### Community 202 - "Группы карт измерений Атласа в нативах (ChartId, groups.rs)"
Cohesion: 0.33
Nodes (10): chart_bit(), image_group(), level_bit(), level_group(), MAX_CHART_BITS, rope_bit(), rope_group(), terrain_group() (+2 more)

### Community 204 - "org.joml.Matrix4f"
Cohesion: 0.08
Nodes (3): PortalRenderer, RendererDebug, RendererDummy

### Community 207 - "ActiveLevelColliderInfo"
Cohesion: 0.12
Nodes (8): BlockState, ChunkSection, ActiveLevelColliderInfo, ChartData, ChunkAccess, ChunkMap, pack_section_pos(), VoxelColliderMap

### Community 209 - "Расширение телепортации для особых сущностей (Эндер-дракон)"
Cohesion: 0.23
Nodes (3): ImmPtlEntityExtension, MixinEnderDragon, MixinFishingHook

### Community 210 - "IplSharedClock"
Cohesion: 0.21
Nodes (8): IplSharedClock, Info, LATE, RESTART, RESUME, RUNNING, STOPPED, LevelInfo

### Community 211 - "net.minecraft.world.level.entity.PersistentEntitySectionManager"
Cohesion: 0.27
Nodes (3): IEServerEntityManager, IEServerWorld, MixinPersistentEntitySectionManager

### Community 212 - "Поколоночный поиск блоков в объёме (BlockTraverse)"
Cohesion: 0.29
Nodes (4): BlockTraverse, BiIntFunc, IntFunc, TriIntFunc

### Community 214 - "DimListWidget"
Cohesion: 0.18
Nodes (3): DimListWidget, DraggingCallback, SelectDimensionScreen

### Community 216 - "PortalWandItem"
Cohesion: 0.14
Nodes (5): PortalWandItem, Mode, COPY_PORTAL, CREATE_PORTAL, DRAG_PORTAL

### Community 218 - "PortalExtension.java"
Cohesion: 0.31
Nodes (4): ClientPortalTickEvent, PortalDisposeEvent, PortalEvent, ServerPortalTickEvent

### Community 220 - "Модуль release (with)"
Cohesion: 0.18
Nodes (11): with, distribution, if-no-files-found, java-version, key, merge-multiple, name, path (+3 more)

### Community 221 - "Модуль FUNDING.yml"
Cohesion: 0.18
Nodes (10): community_bridge, custom, github, issuehunt, ko_fi, liberapay, open_collective, otechie (+2 more)

### Community 224 - "org.slf4j.Logger"
Cohesion: 0.02
Nodes (22): ClientPortalSpawnEvent, Payloads, PortalDebugCommands, GravityChangerInterface, DebugUtil, IEEntity, IPGlobal, ServerTaskList (+14 more)

### Community 227 - "org.spongepowered.asm.mixin.Mixin"
Cohesion: 0.02
Nodes (84): IplClusterOutlineAnchor, BlockClusterOutlineMixin, ClientLevelGhostEntityMixin, ClientSubLevelContainerMixin, ClientWorldLoaderMixin, ContraptionHandlerRemoteMixin, CreateActuatorSyncMixin, CreateBearingSyncMixin (+76 more)

### Community 229 - "Модуль release.yml"
Cohesion: 0.22
Nodes (9): needs, permissions, runs-on, timeout-minutes, jobs, jar, name, permissions (+1 more)

### Community 234 - "Таймлайн сессий (IplSessionTimeline)"
Cohesion: 0.33
Nodes (3): IplSessionTimeline, TimelineTest, Packet

### Community 236 - "Модуль draft_release"
Cohesion: 0.22
Nodes (9): default, description, type, draft_release, on, push, workflow_dispatch, tags (+1 more)

### Community 238 - "PortalCameraPath"
Cohesion: 0.12
Nodes (6): PehkuiInterfaceInitializerClient, CrossPortalViewRendering, CrossPortalCamera, PortalCameraClip, PortalCameraPath, Opening

### Community 241 - "NetherPortalMode"
Cohesion: 0.40
Nodes (5): NetherPortalMode, adaptive, disabled, normal, vanilla

### Community 243 - "Модуль release (natives)"
Cohesion: 0.25
Nodes (8): natives, arch, os, name, runs-on, strategy, timeout-minutes, matrix

### Community 247 - "IntraClusterRelation"
Cohesion: 0.29
Nodes (5): IntraClusterRelation, FLIPPED, PARALLEL, REVERSE, SAME

### Community 253 - "Модуль portal_wand (Immersive Portals Handheld Tool Ite)"
Cohesion: 0.32
Nodes (8): Command Stick Item Texture (command_stick.png), Portal Wand Item Texture (portal_wand.png), Immersive Portals Handheld Tool Item Textures, Overworld Dimension Stack Icon (overworld.png), Vanilla Dimension Stack Preview Icons, The End Dimension Stack Icon (the_end.png), The Nether Dimension Stack Icon (the_nether.png), Immersive Portals Mod Icon (icon.png)

### Community 254 - "ClientLevel"
Cohesion: 0.14
Nodes (7): CLIENT_WORLD_LOAD_EVENT, IplStaffPortalBeamStage, IEAbstractClientPlayer, IEClientPlayNetworkHandler, IEParticleManager, MixinAbstractClientPlayer, ClientLevel

### Community 256 - "Модуль release (steps)"
Cohesion: 0.38
Nodes (7): steps, steps, id, if, name, run, uses

### Community 262 - "Модуль opencode (graphify)"
Cohesion: 0.29
Nodes (6): command, enabled, type, mcp, graphify, $schema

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
Cohesion: 0.04
Nodes (9): GeometryPortalShape, SwappingFunc, GeometryUtil, BiDoublePredicate, Line2D, Mesh2D, Rect, QuadTree (+1 more)

### Community 285 - "Модуль release (env)"
Cohesion: 0.50
Nodes (4): GH_TOKEN, JAR, VERSION, env

### Community 287 - "Модуль build-cross.sh"
Cohesion: 0.67
Nodes (3): host_path(), MSYS_NO_PATHCONV, build-cross.sh script

### Community 292 - "IplEntityPortalModels"
Cohesion: 0.10
Nodes (6): IplEntityPortalModels, Candidate, Entry, Pass, IplRoutedModel, EntityCullingCompat

### Community 294 - "CustomPortalGenManager"
Cohesion: 0.20
Nodes (4): IEMinecraftServer, IPPerServerInfo, MixinMinecraftServer, CustomPortalGenManager

## Knowledge Gaps
- **224 isolated node(s):** `ParallelSolverConstraints<TwoBodyConstraint>`, `NoImpacts`, `IslandManager`, `None`, `SubtreeOptimizer` (+219 more)
  These have ≤1 connection - possible missing edges or undocumented components. (Counts symbols only; 1727 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **153 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Portal` connect `Portal` to `Helper`, `net.minecraft.client.multiplayer.ClientLevel`, `minecraft`, `net.minecraft.world.phys.Vec3`, `Геометрические формы порталов (PortalShape, Box, Rectangular)`, `net.minecraft.world.level.Level`, `net.minecraft.network.protocol.Packet`, `net.minecraft.server.MinecraftServer`, `Анимации движения и вращения порталов (NormalAnimation)`, `CollisionHelper`, `PortalCommand`, `net.minecraft.world.phys.AABB`, `net.minecraft.world.entity.EntityType`, `Целочисленные коробки и поиск рамок Незер-портала (IntBox)`, `net.minecraft.server.level.ServerLevel`, `IplPieceRender`, `IplRouteFrame`, `Кватернионы и привязка порталов к кораблям (IplShipPortalAnchor)`, `Синхронизация клиентских миров и пакетов верёвок`, `dev.ryanhcode.sable.sublevel.ClientSubLevel`, `IplGrabLink`, `NBT-сериализация меток кусков и сессий`, `net.minecraft.world.entity.Entity`, `net.minecraft.world.phys.BlockHitResult`, `PortalScreenCulling`, `IrisViewContexts`, `UnilateralPortalState`, `Коллизии сущностей на границе портала (PortalCollisionHandler)`, `IplRapierNatives`, `Трекер истории кусков и протяжка проёмов (IplPieceTracker)`, `ClientPortalWandPortalDrag.java`, `Жизненный цикл сессий и пути порталов (IplSessionLifecycle)`, `Перенос частиц сквозь порталы (ParticleTeleportation)`, `com.mojang.serialization.MapCodec`, `Aperture`, `net.minecraft.network.chat.Component`, `Чтение и декодирование NBT-данных порталов`, `FrustumCuller`, `.getClientWorlds`, `Клиентское хранилище сессий и куски призрака (IplStraddleSessionStore)`, `ClientTeleportationManager`, `Серверный трекинг чанков через порталы и жезл порталов`, `org.joml.Vector3d`, `Поддержка масштабирования сущностей Pehkui (ScaleUtils)`, `PortalAnimationDriver`, `Видимость порталов и аппаратные GL-запросы (PortalRenderInfo)`, `Основной рендерер порталов под шейдеры Iris (IrisPortalRenderer)`, `Управление уравнениями плоскостей среза (IplClipPlanes)`, `Plane`, `StraddleMapping`, `IrisPortalBackdrop`, `MyRenderHelper`, `BlockManipulationServer`, `IrisCompatibilityPortalRenderer`, `Рендер порталов через отдельный фреймбуфер (RendererUsingFrameBuffer)`, `SectionPos`, `net.minecraft.world.level.block.state.BlockState`, `qouteall.imm_ptl.core.miscellaneous.IPVanillaCopy`, `Рендер порталов через трафарет буфера (RendererUsingStencil)`, `Сериализация форм и колебательная анимация порталов`, `Рендер вида сквозь портал во фреймбуфер (WorldRenderInfo)`, `Стек измерений и загрузчики чанков (Dimension Stack)`, `DimStackInfo`, `Экспериментальный рендерер порталов для Iris`, `ShadowCaster`, `VerticalConnectingPortal`, `net.minecraft.client.renderer.RenderType`, `dev.ryanhcode.sable.companion.math.Pose3d`, `IplShipNetherPortal`, `org.joml.Matrix4f`, `PortalExtension.java`, `org.slf4j.Logger`, `.actThrough`, `org.spongepowered.asm.mixin.Mixin`, `PortalCameraPath`, `ServerTeleportationManager`, `Mesh2D`?**
  _High betweenness centrality (0.096) - this node is a cross-community bridge._
- **What connects `ParallelSolverConstraints<TwoBodyConstraint>`, `NoImpacts`, `IslandManager` to the rest of the system?**
  _224 weakly-connected nodes found - possible documentation gaps or missing edges._
- **Should `Ядро геометрии и узкой фазы Rapier (ColliderSet, NarrowPhase)` be split into smaller, more focused modules?**
  _Cohesion score 0.015888589966766894 - nodes in this community are weakly interconnected._
- **Why does `Real` connect `Коллайдеры, верёвочные связи и транспорт Rapier` to `Ядро геометрии и узкой фазы Rapier (ColliderSet, NarrowPhase)`, `RotationOps`, `utils/mod.rs`, `Шарниры, оси и моторы Rapier (GenericJoint)`, `Многозвенные механизмы и инверсная кинематика Rapier (Multibody)`, `Твёрдые тела, плавучесть и CCD в Rapier (RigidBody)`, `Пайплайн пространственных запросов и контроллер персонажа Rapier`, `scene.rs`, `Построители ограничений джойнтов солвера Rapier`, `RigidBodyActivation`, `Сброс накопленных импульсов джойнтов при флипе (joint_transit.rs)`, `PrismaticJoint`, `Корневой JNI-интерфейс нативной библиотеки Rapier (lib.rs)`, `SolverVel`, `Нативное расширение кусков и апертур ABI 10 (ipl_ext.rs)`, `ActiveLevelColliderInfo`, `Сцены физики и активные воксельные коллайдеры (scene.rs)`, `rapier3d-urdf/src/lib.rs`, `Нативная симуляция верёвок Sable в Rapier (rope.rs)`, `ImpulseJointSet`, `RevoluteJoint`, `Настройка частоты солвера и воксельных коллайдеров (voxel_collider.rs)`, `Модуль boxes.rs`, `Нативные джойнты Sable и обновление якорей всех карт (joints.rs)`, `SpringJoint`?**
  _High betweenness centrality (0.096) - this node is a cross-community bridge._
- **Should `Helper` be split into smaller, more focused modules?**
  _Cohesion score 0.024000702031503663 - nodes in this community are weakly interconnected._
- **Why does `Helper` connect `Helper` to `net.minecraft.client.multiplayer.ClientLevel`, `minecraft`, `net.minecraft.world.phys.Vec3`, `Геометрические формы порталов (PortalShape, Box, Rectangular)`, `net.minecraft.world.level.Level`, `Задачи MyTask`, `DimStackGuiController`, `qouteall.imm_ptl.core.miscellaneous.IPVanillaCopy`, `Анимации движения и вращения порталов (NormalAnimation)`, `org.spongepowered.asm.mixin.injection.Inject`, `Mesh2D`, `CollisionHelper`, `PortalCommand`, `net.minecraft.world.phys.AABB`, `Целочисленные коробки и поиск рамок Незер-портала (IntBox)`, `net.minecraft.server.level.ServerLevel`, `ErrorTerrainGenerator.java`, `Парсеры аргументов команд порталов`, `Кватернионы и привязка порталов к кораблям (IplShipPortalAnchor)`, `Кэши регионов и списков чанков Sodium для порталов`, `NBT-сериализация меток кусков и сессий`, `net.minecraft.world.phys.BlockHitResult`, `Анимации порталов`, `Ленивые отображения списков и кортежи (Helper)`, `net.minecraft.core.Direction`, `Сопоставление блочных рамок кастомных порталов (BlockPortalShape)`, `FormulaGenerator`, `ClientPortalWandPortalDrag.java`, `ClientPerformanceMonitor`, `com.mojang.serialization.MapCodec`, `net.minecraft.network.chat.Component`, `Чтение и декодирование NBT-данных порталов`, `.log`, `DimStackEntryEditScreen`, `org.slf4j.Logger`, `Модуль CloudContext`?**
  _High betweenness centrality (0.027) - this node is a cross-community bridge._
- **Should `RotationOps` be split into smaller, more focused modules?**
  _Cohesion score 0.059506531204644414 - nodes in this community are weakly interconnected._