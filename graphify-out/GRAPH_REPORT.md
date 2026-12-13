# Graph Report - ipsable-tests2  (2026-12-13)

## Corpus Check
- cluster-only mode — file stats not available

## Summary
- 12987 nodes · 46914 edges · 353 communities (189 shown, 164 thin omitted)
- Extraction: 94% EXTRACTED · 6% INFERRED · 0% AMBIGUOUS · INFERRED: 2705 edges (avg confidence: 0.82)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `6947617d`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- Ядро геометрии и узкой фазы Rapier (ColliderSet, NarrowPhase)
- Базовые утилиты и ядро Immersive Portals (Helper, McHelper)
- Математика вращений и трения контактов Rapier
- org.jetbrains.annotations.Nullable
- org.spongepowered.asm.mixin.Mixin
- utils/mod.rs
- Клиентский рендер порталов и телепортация IP
- Коллайдеры, верёвочные связи и транспорт Rapier
- org.spongepowered.asm.mixin.Pseudo
- Шарниры, оси и моторы Rapier (GenericJoint)
- org.spongepowered.asm.mixin.injection.Redirect
- Сущность портала, зеркала и флип корабля (Portal, IplShipFlip)
- net.minecraft.world.phys.Vec3
- Многозвенные механизмы и инверсная кинематика Rapier (Multibody)
- Управление измерениями и глобальные порталы IP
- Твёрдые тела, плавучесть и CCD в Rapier (RigidBody)
- Пайплайн пространственных запросов и контроллер персонажа Rapier
- Геометрические формы порталов (PortalShape, Box, Rectangular)
- ImmPtlChunkTracking
- Построители ограничений джойнтов солвера Rapier
- Перенаправление сетевых пакетов по измерениям (PacketRedirection)
- DimStackInfo
- Анимации движения и вращения порталов (NormalAnimation)
- ServerTeleportationManager
- net.minecraft.world.entity.player.Player
- Клиентские хуки Minecraft, сети и частиц
- at
- net.minecraft.world.entity.Entity
- Команды управления порталами и кораблями (/portal, /ipxsable)
- dev.ryanhcode.sable.sublevel.SubLevel
- .of
- Маршрутизация моделей блок-сущностей и перехват Flywheel
- Граф взаимодействий коллайдеров Rapier (InteractionGraph)
- Целочисленные коробки и поиск рамок Незер-портала (IntBox)
- Порталы мирового зацикливания (WorldWrappingPortal)
- IplContraptionRender
- Трекеры сущностей и карты чанков сервера (MixinTrackedEntity)
- Парсеры аргументов команд порталов
- org.joml.Vector3d
- Кватернионы и привязка порталов к кораблям (IplShipPortalAnchor)
- MixinClientLevel
- IplParentDimSync
- Отображение поз проекций корабля (IplStraddlePoseMap)
- Проходы отрисовки проекций и трекинг кораблей (LevelRendererProjection)
- Отрисовка секций корабля по кускам (IplPieceRender)
- Луч посоха Sable через цепочки порталов (IplStaffBeamRoutes)
- NBT-сериализация меток кусков и сессий
- Повоксельная карта кусков и материал контрапций (IplPieceMap)
- BlockManipulationClient
- Рейкасты и захват посохом сквозь проекции (IplProjectionRaycast)
- Анимации порталов
- Коллайдер мира в Rust (LevelCollider)
- Контексты рендера шейдеров Iris в порталах (IrisViewContexts)
- Ортогональные повороты сетки блоков (AARotation, IntMatrix3)
- Portal
- org.spongepowered.asm.mixin.Shadow
- CI-пайплайны сборки и публикации Rapier
- AARotation
- net.minecraft.world.level.BlockGetter
- Сопоставление блочных рамок кастомных порталов (BlockPortalShape)
- Билеты загрузки чанков и отладочные команды IP (ImmPtlChunkTickets)
- PrismaticJoint
- Планировщик отложенных задач (MyTaskList)
- Сессии проекций в Атласе и выбор флипа (IplAtlasStraddleSession)
- dev.ryanhcode.sable.companion.math.BoundingBox3dc
- Трекер истории кусков и протяжка проёмов (IplPieceTracker)
- Архитектурные спецификации Атласа, рефакторинга и гайд моддеров
- Черновое построение портала жезлом (ProtoPortal)
- Синхронный шаг физики Атласа и сплайс пересечений (IplFusedStep)
- Жизненный цикл сессий и пути порталов (IplSessionLifecycle)
- Корневой JNI-интерфейс нативной библиотеки Rapier (lib.rs)
- Позы рендера контрапций на проекциях (IplContraptionRenderPoses)
- Цепочка захвата посоха при флипе корабля (IplGrabChain)
- Перенос частиц сквозь порталы (ParticleTeleportation)
- Миксины загрузки чанков (ChunkMap)
- Формы и триггеры генерации кастомных порталов (PortalGenForm)
- Геометрия апертур и разбиение формы контрапции (IplContraptionShape)
- Нативное расширение кусков и апертур ABI 10 (ipl_ext.rs)
- PacketRedirection.java
- Генераторы чанков альтернативных измерений (DelegatedChunkGenerator)
- Чтение и декодирование NBT-данных порталов
- Диспетчер пар столкновений кораблей и террайна (dispatcher.rs)
- .initClient
- Сцены физики и активные воксельные коллайдеры (scene.rs)
- dev.ryanhcode.sable.companion.math.Pose3dc
- Отсечение невидимых зон за порталом (FrustumCuller)
- Октодерево воксельного коллайдера Marten (SubLevelOctree)
- PortalAnimationDriver
- Нативная симуляция верёвок Sable в Rapier (rope.rs)
- ImpulseJointSet
- Клиентское хранилище сессий и куски призрака (IplStraddleSessionStore)
- IplSectionRanges
- GlobalPortalStorage
- Интеграция смены гравитации (GravityChangerInterface)
- Серверный трекинг чанков через порталы и жезл порталов
- Перетаскивание корабля посохом через портал (StaffDragSession)
- org.joml.Quaterniond
- Uniform
- ClientLevel.java
- net.minecraft.nbt.CompoundTag
- Аксессоры часов интерполяции, луча посоха и масс
- net.minecraft.world.level.block.state.BlockState
- Видимость порталов и аппаратные GL-запросы (PortalRenderInfo)
- Сетевой транспорт RPC-пакетов Immersive Portals
- Синхронизация реестра измерений по сети (DimIdSyncPacket)
- Документация архитектуры 0.6.0 и история релизов (README060NEW, changelog)
- Скрипты проверки шейдеров и таблицы импорта Windows DLL
- Основной рендерер порталов под шейдеры Iris (IrisPortalRenderer)
- com.mojang.blaze3d.vertex.VertexConsumer
- net.minecraft.core.SectionPos
- Загрузчики и условия применения Mixin-плагинов
- Клиентские отладочные команды и стартовые уведомления
- Форматирование NBT-информации о порталах в чат
- IplGrabLink
- CrossProductMatrix
- Генератор парящих островов (NormalSkylandGenerator)
- Область видимых секций рендера миров IP (ImmPtlViewArea)
- Нативные джойнты Sable и обновление якорей всех карт (joints.rs)
- Интеграция с конвейером рендера Iris (IEIrisNewWorldRenderingPipeline)
- Управление уравнениями плоскостей среза (IplClipPlanes)
- minecraft
- Лучевой поиск порталов (PortalUtils.raytracePortals)
- Индикатор загрузки чанков в портале (LoadingIndicatorEntity)
- Менеджер дистанции загрузки чанков сервера (IEDistanceManager)
- Index
- IrisPortalBackdrop
- Нативные кинематические коллайдеры контрапций (contraptions.rs)
- Документация и журнал изменений движка Rapier
- Формы зажигания порталов и блок-помощник (NetherPortalLikeForm)
- Доступ к хранилищу миров MinecraftServer
- Инжектор плоскостей среза в GLSL-шейдеры и Veil (IplClipShaderInjector)
- SableBridge
- IrisCompatibilityPortalRenderer
- O_O
- Рендер порталов через трафарет буфера (RendererUsingStencil)
- IrisViewContexts
- Pose
- Управление буферами трафарета в RenderTarget
- CI-бенчмарки производительности Rapier
- StaticFieldsSwappingManager
- Хуки привязки GL-шейдеров и диагностика клипа (IplProgramBindHook)
- Адаптация окклюзии чанков Sodium к порталам
- net.minecraft.world.level.block.state.BlockState
- Нативная фильтрация контактов по кускам в Rust (hooks.rs, LevelCollider)
- Задачи MyTask
- IplPieces
- Настройка частоты солвера и воксельных коллайдеров (voxel_collider.rs)
- Отрисовка каркасных линий и рамок жезла (WireRenderingHelper)
- Контроллер интерфейса настройки Dimension Stack
- qouteall.imm_ptl.core.miscellaneous.IPVanillaCopy
- Итераторы арены объектов Rapier
- IrisHistoryTargets
- Якоря и меж-кадровая память маршрутов моделей (IplRouteMemory)
- Поиск сущностей и контакты с блоками на проекциях (IplProjectionEntities)
- .render
- Адаптер поиска сущностей в мире
- Сериализация форм и колебательная анимация порталов
- Мост вызовов при активном моде Iris (IrisInterface)
- Мост вызовов при активном моде Sodium (SodiumInterface)
- Ориентация камеры внутри прохода портала (PortalPassView)
- Ближняя плоскость отсечения перед порталом (FrontClipping, IplPieceClip)
- Рендер вида сквозь портал во фреймбуфер (WorldRenderInfo)
- PortalGenForm
- .newGetRandomTriCompositeExpression
- IEChunkAccess_AlternateDim.java
- net.minecraft.server.MinecraftServer
- SIMD-изометрии и векторная математика Rapier
- Быстрое хранение блочной формы портала (FastBlockPortalShape)
- SubLevelOctree
- IplRouteFrame
- ProtoPortalSide
- Кэши регионов и списков чанков Sodium для порталов
- Вспомогательная вёрстка экранов GUI (GuiHelper)
- Расширение телепортации для особых сущностей (Эндер-дракон)
- dev.ryanhcode.sable.sublevel.ClientSubLevel
- Экспериментальный рендерер порталов для Iris
- Быстрый обход блоков при поиске рамок порталов (FastBlockAccess)
- net.minecraft.network.FriendlyByteBuf
- Тени и поверхности порталов в Iris (IrisPortalSurface)
- Сохранение буферов истории кадра Iris (IrisHistoryTargets)
- Запись диапазонов квадов при сборке чанка (IplSectionRanges)
- Топология рёбер маршрутизируемых 3D-моделей (IplRouteTopology)
- SectionPos
- Счётчики профилирования физического шага Rapier
- Ленивые отображения списков и кортежи (Helper)
- Сброс накопленных импульсов джойнтов при флипе (joint_transit.rs)
- net.minecraft.server.MinecraftServer
- Очередь подписок на внутренние события Rapier (PubSub)
- InteractionGraph<N, E>
- Источник биомов для альтернативных измерений (ChaosBiomeSource)
- Плавное движение привязанных порталов на клиенте (IplClientShipPortalAnchor)
- Случайный выбор функций генератора мира хаоса
- Доступ к секциям рендера чанков (IERenderSection)
- Виджет строки измерения в меню Dimension Stack
- Битовые маски групп столкновений Rapier (InteractionGroups)
- Режим совместимости рендера порталов с Iris
- Прикрепление диапазонов квадов к MeshData
- Модуль IplOutlineBuffer
- Автопривязка Незер-порталов на борту кораблей (IplShipNetherPortal)
- IndexMut2
- SolverVel
- Группы карт измерений Атласа в нативах (ChartId, groups.rs)
- Декодирование пакетов позиции игрока на проекции
- Отладочный режим отрисовки порталов (RendererDebug)
- Разбиение треугольников 2D-геометрии порталов
- Backdrop
- scene.rs
- .tellServerToInvoke
- Кэш планов отрисовки кусков в VertexBuffer
- Единые клиентские часы интерполяции всех измерений (IplSharedClock)
- net.minecraft.server.level.DistanceManager
- Поколоночный поиск блоков в объёме (BlockTraverse)
- IplBeamRouteSolver.java
- Список измерений в GUI-виджете (DimListWidget)
- .onPlayerTeleportedServer
- Модуль PortalWandItem (Mode)
- MixinProgram.java
- Модуль GeometryUtil
- Модуль IplLevelRenderDispatcher
- Модуль release (with)
- Модуль FUNDING.yml
- Модуль IplClientCommand
- Модуль StableClientTimer (.update())
- Модуль SelectDimensionScreen (DimStackEntry)
- Модуль QuadTree
- Модуль IplClipUniformPatcher
- org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
- Модуль RendererDummy
- Модуль release.yml
- Модуль NormalSkylandGenerator (net.minecraft.world.level.levelgen.)
- Модуль modified_objects (ModifiedObjects<Handle, Object>)
- Модуль integration_parameters (SpringCoefficients<N>)
- DimensionalChunkPos
- PortalRenderer
- .onFinish
- Модуль draft_release
- Модуль boxes.rs
- MixinCamera
- IPortalInitialScreen.java
- Модуль IplFrameKey
- CustomTextOverlay
- ClientPerformanceMonitor
- Модуль release (natives)
- Модуль Timer
- Модуль CloudGeometryCache
- MixinCreateWorldScreen_CVB
- IntraClusterRelation
- Sphere
- Модуль CloudContext
- Модуль IPOuterClientMisc
- Модуль KeyedTaskList
- Модуль ObjectBuffer
- Модуль portal_wand (Immersive Portals Handheld Tool Ite)
- Модуль IplStaffPortalBeamStage.java
- Модуль solver_counters (SolverCounters)
- Модуль release (steps)
- MixinServerPlayer.java
- Модуль collision_detection_counters (CollisionDetectionCounters)
- net.minecraft.client.gui.screens.Screen
- Модуль ExampleGuiPortalRendering (GuiPortalScreen)
- Модуль opencode (graphify)
- LineSegment
- Access
- Модуль ccd_counters (CCDCounters)
- Модуль stages_counters (StagesCounters)
- FrontClipping
- GL41
- PortalRendering
- Модуль IPGlobal (EndPortalMode)
- .deserialize
- Модуль skyland (Immersive Portals Alternate Dimensi)
- Модуль FlywheelStorageAccessor.java
- Модуль run-ci-checks.sh
- IplStraddleSessionStore
- Модуль Cargo (rapier3d)
- IEChunkHolder.java
- Stage
- IEClientPlayerInteractionManager.java
- Модуль IPGlobal (RenderMode)
- Mesh2D
- IECustomPayloadPacket.java
- Модуль IplClipEquationCache
- Модуль release (env)
- Модуль build-cross.sh
- Модуль counters/mod.rs
- Модуль interaction_groups (Group)
- MixinChunkStatusTasks_BedrockReplacement.java
- BufferAccess
- IplEntityPortalModels
- Модуль ChangeAccumulator
- net.minecraft.world.item.ItemStack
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
- IEServerConfigurationPacketListenerImpl.java
- .record
- 2D-геометрия и срезы (Mesh2D)

## God Nodes (most connected - your core abstractions)
1. `Portal` - 787 edges
2. `Real` - 465 edges
3. `Helper` - 208 edges
4. `RigidBodySet` - 180 edges
5. `DQuaternion` - 164 edges
6. `McHelper` - 154 edges
7. `Portal` - 147 edges
8. `RigidBody` - 146 edges
9. `UnilateralPortalState` - 137 edges
10. `Pose` - 132 edges

## Surprising Connections (you probably didn't know these)
- `AXES` --references--> `JointAxis`  [INFERRED]
  natives/rapier/src/joints.rs → natives/engine/rapier/src/dynamics/joint/generic_joint.rs
- `HOWEVERYTHINGWORKS.md — Обзор устройства механик IPSable для моддеров` --conceptually_related_to--> `README060NEW.md — Полная спецификация архитектуры IP × Sable (0.6.0+)`  [INFERRED]
  docs/HOWEVERYTHINGWORKS.md → README060NEW.md
- `IplProjectionRenderSequence` --references--> `ClientSubLevel`  [EXTRACTED]
  src/main/java/ipl/sable/client/IplProjectionRenderSequence.java → tests/render/fixtures/dev/ryanhcode/sable/sublevel/ClientSubLevel.java
- `Cursor` --references--> `ClientSubLevel`  [EXTRACTED]
  src/main/java/ipl/sable/client/IplProjectionRenderSequence.java → tests/render/fixtures/dev/ryanhcode/sable/sublevel/ClientSubLevel.java
- `ClientSubLevelAccessor` --references--> `ClientSubLevel`  [EXTRACTED]
  src/main/java/ipl/sable/mixin/client/ClientSubLevelAccessor.java → tests/render/fixtures/dev/ryanhcode/sable/sublevel/ClientSubLevel.java

## Import Cycles
- 1-file cycle: `natives/engine/rapier/src/pipeline/physics_pipeline.rs -> natives/engine/rapier/src/pipeline/physics_pipeline.rs`
- 1-file cycle: `natives/engine/rapier/src/dynamics/joint/multibody_joint/multibody.rs -> natives/engine/rapier/src/dynamics/joint/multibody_joint/multibody.rs`
- 1-file cycle: `natives/engine/rapier/src/geometry/collider_components.rs -> natives/engine/rapier/src/geometry/collider_components.rs`
- 1-file cycle: `natives/engine/rapier/src/control/character_controller.rs -> natives/engine/rapier/src/control/character_controller.rs`
- 1-file cycle: `natives/engine/rapier/src/utils/rotation_ops.rs -> natives/engine/rapier/src/utils/rotation_ops.rs`
- 1-file cycle: `natives/engine/rapier/src/geometry/mesh_converter.rs -> natives/engine/rapier/src/geometry/mesh_converter.rs`
- 1-file cycle: `natives/engine/rapier/src/utils/pos_ops.rs -> natives/engine/rapier/src/utils/pos_ops.rs`
- 1-file cycle: `natives/engine/rapier/src/utils/matrix_column.rs -> natives/engine/rapier/src/utils/matrix_column.rs`
- 2-file cycle: `natives/engine/rapier/src/dynamics/joint/impulse_joint/impulse_joint_set.rs -> natives/engine/rapier/src/dynamics/rigid_body_set.rs -> natives/engine/rapier/src/dynamics/joint/impulse_joint/impulse_joint_set.rs`
- 2-file cycle: `natives/engine/rapier/src/dynamics/rigid_body_set.rs -> natives/engine/rapier/src/geometry/collider_set.rs -> natives/engine/rapier/src/dynamics/rigid_body_set.rs`
- 2-file cycle: `natives/engine/rapier/src/dynamics/rigid_body_set.rs -> natives/engine/rapier/src/pipeline/physics_pipeline.rs -> natives/engine/rapier/src/dynamics/rigid_body_set.rs`
- 2-file cycle: `natives/engine/rapier/src/dynamics/ccd/ccd_solver.rs -> natives/engine/rapier/src/geometry/narrow_phase.rs -> natives/engine/rapier/src/dynamics/ccd/ccd_solver.rs`
- 2-file cycle: `natives/engine/rapier/src/geometry/narrow_phase.rs -> natives/engine/rapier/src/pipeline/physics_pipeline.rs -> natives/engine/rapier/src/geometry/narrow_phase.rs`
- 2-file cycle: `natives/engine/rapier/src/dynamics/island_manager/manager.rs -> natives/engine/rapier/src/dynamics/island_manager/optimizer.rs -> natives/engine/rapier/src/dynamics/island_manager/manager.rs`
- 2-file cycle: `natives/engine/rapier/src/dynamics/island_manager/manager.rs -> natives/engine/rapier/src/dynamics/rigid_body_set.rs -> natives/engine/rapier/src/dynamics/island_manager/manager.rs`
- 2-file cycle: `natives/engine/rapier/src/dynamics/island_manager/manager.rs -> natives/engine/rapier/src/geometry/collider_set.rs -> natives/engine/rapier/src/dynamics/island_manager/manager.rs`
- 2-file cycle: `natives/engine/rapier/src/dynamics/island_manager/manager.rs -> natives/engine/rapier/src/geometry/narrow_phase.rs -> natives/engine/rapier/src/dynamics/island_manager/manager.rs`
- 2-file cycle: `natives/engine/rapier/src/dynamics/island_manager/manager.rs -> natives/engine/rapier/src/dynamics/joint/impulse_joint/impulse_joint_set.rs -> natives/engine/rapier/src/dynamics/island_manager/manager.rs`
- 2-file cycle: `natives/engine/rapier/src/dynamics/island_manager/island.rs -> natives/engine/rapier/src/dynamics/island_manager/manager.rs -> natives/engine/rapier/src/dynamics/island_manager/island.rs`
- 2-file cycle: `natives/engine/rapier/src/dynamics/joint/multibody_joint/multibody.rs -> natives/engine/rapier/src/dynamics/joint/multibody_joint/multibody_joint.rs -> natives/engine/rapier/src/dynamics/joint/multibody_joint/multibody.rs`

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

## Communities (353 total, 164 thin omitted)

### Community 0 - "Ядро геометрии и узкой фазы Rapier (ColliderSet, NarrowPhase)"
Cohesion: 0.02
Nodes (98): Arena, HasModifiedFlag, ModifiedObjects, CCDSolver, pair_filtered_out_by_hooks(), PredictedImpacts, Impacts, ImpactsAfterEndTime (+90 more)

### Community 1 - "Базовые утилиты и ядро Immersive Portals (Helper, McHelper)"
Cohesion: 0.02
Nodes (14): GravityChangerInterface, DebugUtil, IPMcHelper, ServerTaskList, McHelper, Placeholder, NetherPortalGeneration, PortalShapeSerialization (+6 more)

### Community 2 - "Математика вращений и трения контактов Rapier"
Cohesion: 0.05
Nodes (7): parry::utils::SdpMatrix3<SimdReal>, SdpMatrix3<Real>, Matrix, na::UnitComplex<SimdReal>, Rotation, RotationOps, UnitQuaternion<SimdReal>

### Community 3 - "org.jetbrains.annotations.Nullable"
Cohesion: 0.03
Nodes (4): IplScenes, IplPlotChunkRouting, EntityShaderNames, Portal

### Community 4 - "org.spongepowered.asm.mixin.Mixin"
Cohesion: 0.03
Nodes (42): MeshDataMixin, SectionOcclusionGraphAccessor, ProjectileMixin, ServerCommonPacketListenerMixin, IEIrisShadowRenderTargets, MixinIrisIris, MixinIrisShadowRenderTargets, MixinSodiumGlProgram (+34 more)

### Community 5 - "utils/mod.rs"
Cohesion: 0.02
Nodes (80): BLOCK_SOLVER_ENABLED, ContactConstraintNormalPart, ContactConstraintTangentPart, ContactConstraintTwistPart, ContactWithTwistFriction, ContactWithTwistFrictionBuilder, ContactWithTwistFrictionBuilder<SimdReal>, TwistContactPointInfos (+72 more)

### Community 6 - "Клиентский рендер порталов и телепортация IP"
Cohesion: 0.02
Nodes (27): ClientCleanupEvent, ClientExitEvent, CHelper, ClientWorldLoader, IPFlywheelCompat, IPPortingLibCompat, IrisInterface, SodiumInterface (+19 more)

### Community 7 - "Коллайдеры, верёвочные связи и транспорт Rapier"
Cohesion: 0.02
Nodes (32): CoefficientCombineRule, Average, ClampedSum, Max, Min, Multiply, GenericJoint, RopeJoint (+24 more)

### Community 8 - "org.spongepowered.asm.mixin.Pseudo"
Cohesion: 0.03
Nodes (25): IplRopePacketRouting, AssemblyHelperMixin, PocketRenderFrameMixin, RenderDispatcherBlockEntityClipMixin, RenderDispatcherSingleBlockMixin, RopePacketsMixin, RopeStrandChartMixin, StaffBeamNodeAccessor (+17 more)

### Community 9 - "Шарниры, оси и моторы Rapier (GenericJoint)"
Cohesion: 0.02
Nodes (34): GenericJoint, GenericJointBuilder, JointAxesMask, JointAxis, AngX, AngY, AngZ, LinX (+26 more)

### Community 10 - "org.spongepowered.asm.mixin.injection.Redirect"
Cohesion: 0.03
Nodes (17): SectionRenderDispatcherAccessor, Pipeline, MixinIrisProgramUniforms, IEGameRenderer, IEMinecraftClient, IEWorldRenderer, MixinLocalPlayer, MixinBiomeAmbientSoundPlayer (+9 more)

### Community 11 - "Сущность портала, зеркала и флип корабля (Portal, IplShipFlip)"
Cohesion: 0.06
Nodes (3): BreakableMirror, EndPortalEntity, Mirror

### Community 12 - "net.minecraft.world.phys.Vec3"
Cohesion: 0.03
Nodes (13): RunningDefaultAnimation, PortalState, PortalUtils, PortalAwareRaytraceResult, PortalLocalXY, PortalLocalXYNormalized, CrossPortalCamera, TeleportationUtil (+5 more)

### Community 13 - "Многозвенные механизмы и инверсная кинематика Rapier (Multibody)"
Cohesion: 0.02
Nodes (37): concat_rb_mass_matrix(), Force, InverseKinematicsOption, Multibody, index_sequence_rearrange_columns(), index_sequence_rearrange_rows(), index_sequence_with_rearranged_rows_mut(), IndexSequence (+29 more)

### Community 14 - "Управление измерениями и глобальные порталы IP"
Cohesion: 0.03
Nodes (15): CLIENT_DIMENSION_DYNAMIC_REMOVE_EVENT, CLIENT_DIMENSION_UPDATE_EVENT, IEPlayerMoveC2SPacket, IEPlayerPositionLookS2CPacket, MixinPlayerPositionLookS2CPacket, MixinServerboundMovePlayerPacket_S, TransformationDesc, SodiumContextKey (+7 more)

### Community 15 - "Твёрдые тела, плавучесть и CCD в Rapier (RigidBody)"
Cohesion: 0.02
Nodes (30): PdController, PdErrors, PidController, MultibodyWorkspace, AxesMask, BodyStatus, RigidBodyActivation, RigidBodyAdditionalMassProps (+22 more)

### Community 16 - "Пайплайн пространственных запросов и контроллер персонажа Rapier"
Cohesion: 0.04
Nodes (32): character_controller_climb_test(), character_controller_ground_detection(), CharacterAutostep, CharacterCollision, CharacterLength, Absolute, Relative, EffectiveCharacterMovement (+24 more)

### Community 17 - "Геометрические формы порталов (PortalShape, Box, Rectangular)"
Cohesion: 0.03
Nodes (25): IplApertureGrace, UnilateralPortalState, RectInvariant, FLIP_X, FLIP_X_ROTATE_180, FLIP_X_ROTATE_270, FLIP_X_ROTATE_90, IDENTITY (+17 more)

### Community 18 - "ImmPtlChunkTracking"
Cohesion: 0.06
Nodes (8): ExampleGuiPortalRendering, RemoteCallables, PortalAPI, ImmPtlChunkTracking, PlayerWatchRecord, RemoteCallables, PlayerChunkLoading, PortalDebugCommands

### Community 19 - "Построители ограничений джойнтов солвера Rapier"
Cohesion: 0.02
Nodes (97): FrictionModel, Coulomb, Simplified, IntegrationParameters, SpringCoefficients, JointGraphEdge, JointIndex, unit_joint_limit_constraint() (+89 more)

### Community 20 - "Перенаправление сетевых пакетов по измерениям (PacketRedirection)"
Cohesion: 0.07
Nodes (3): MixinMultiPlayerGameMode, MixinPlayerList, PacketRedirectionClient

### Community 21 - "DimStackInfo"
Cohesion: 0.07
Nodes (11): ConnectorType, ceil, floor, DimensionStackAPI, DimensionCollectionCallback, DimensionStackPreUpdateCallback, DimensionStackPreUpdateEvent, DimStackInfo (+3 more)

### Community 22 - "Анимации движения и вращения порталов (NormalAnimation)"
Cohesion: 0.12
Nodes (9): PortalAnimationCommand, AnimationBuilderContext, Access<NormalAnimation>, Access<NormalAnimation>, Builder, NormalAnimation, Builder, Phase (+1 more)

### Community 23 - "ServerTeleportationManager"
Cohesion: 0.07
Nodes (3): WorldInfoSender, IEServerPlayNetworkHandler, ServerTeleportationManager

### Community 24 - "net.minecraft.world.entity.player.Player"
Cohesion: 0.03
Nodes (12): RemoteCallables, MixinPlayer_Collision, MixinBucketItem, OscillationAnimation, ResourceProvider, CommandStickItem, Data, PeripheralModMain (+4 more)

### Community 25 - "Клиентские хуки Minecraft, сети и частиц"
Cohesion: 0.02
Nodes (45): IplClusterOutlineAnchor, BlockClusterOutlineMixin, ClientLevelGhostEntityMixin, ClientWorldLoaderMixin, ContraptionHandlerRemoteMixin, CreateActuatorSyncMixin, CreateBearingSyncMixin, CreateClockworkSyncMixin (+37 more)

### Community 26 - "at"
Cohesion: 0.02
Nodes (34): CanFallHelperMixin, BlockEntityRenderDispatcherRoutingMixin, ClientLevelMixin, FinalizeSubLevelPacketMixin, LevelRendererAccessor, LevelRendererContraptionMixin, LevelRendererOcclusionMixin, LevelRendererOutlineMixin (+26 more)

### Community 27 - "net.minecraft.world.entity.Entity"
Cohesion: 0.02
Nodes (10): CollisionHelper, PortalCollisionEntry, PortalCollisionHandler, RemoteCallables, IEEntity, MixinEntity, CrossPortalEntityRenderer, ScaleUtils (+2 more)

### Community 28 - "Команды управления порталами и кораблями (/portal, /ipxsable)"
Cohesion: 0.05
Nodes (4): PortalCommand, PortalConsumerThrowsCommandSyntaxException, Builder, PortalManipulation

### Community 29 - "dev.ryanhcode.sable.sublevel.SubLevel"
Cohesion: 0.05
Nodes (14): EntityGetterProjectionMixin, EntityOnPosMixin, PlayerMixin, Attachment, IplProjectionEntities, FrameMemo, IplProjectionTree, Cache (+6 more)

### Community 30 - ".of"
Cohesion: 0.09
Nodes (7): MixinServerGamePacketListenerImpl, MixinServerPlayerEntity_MA, InitializationOk, InitializationResult, NotLoadedBecauseNoSrcDimensionValid, NotLoadedBecauseOfDstDimensionInvalid, CustomPortalGenManager

### Community 31 - "Маршрутизация моделей блок-сущностей и перехват Flywheel"
Cohesion: 0.05
Nodes (14): IplCreateKinetics, FlywheelVisuals, IplFlywheelFallback, IplDirectModel, IplModelCandidates, IplPortalModel, IplPortalModelDiagnostics, IplPortalModels (+6 more)

### Community 32 - "Граф взаимодействий коллайдеров Rapier (InteractionGraph)"
Cohesion: 0.08
Nodes (24): Direction, Incoming, Outgoing, DIRECTIONS, Edge, Edge<E>, EdgeIndex, EdgeReference (+16 more)

### Community 34 - "Порталы мирового зацикливания (WorldWrappingPortal)"
Cohesion: 0.17
Nodes (3): BorderBarrierFiller, WorldWrappingPortal, WrappingZone

### Community 35 - "IplContraptionRender"
Cohesion: 0.06
Nodes (8): IplContraptionCollisionClient, IplCreateContraptions, Blocks, IplContraptionRender, Flywheel, IplContraptionKind, IplContraptions, IplPlotEntityTransit

### Community 36 - "Трекеры сущностей и карты чанков сервера (MixinTrackedEntity)"
Cohesion: 0.06
Nodes (8): EntitySync, IEChunkMap, IETrackedEntity, IEChunkMap_Accessor, MixinChunkHolder, IEChunkHolder_Debug, MixinChunkMap_E, SectionPos

### Community 37 - "Парсеры аргументов команд порталов"
Cohesion: 0.10
Nodes (3): AxisArgumentType, SubCommandArgumentType, TimingFunctionArgumentType

### Community 38 - "org.joml.Vector3d"
Cohesion: 0.06
Nodes (10): IplProjectionLevelScope, IplRopeChartSync, IplModelCapture, IplOpening, IplOpenings, IplRouteCut, IplRouteFrame, IplRouteOpening (+2 more)

### Community 39 - "Кватернионы и привязка порталов к кораблям (IplShipPortalAnchor)"
Cohesion: 0.04
Nodes (7): IplShipPortalAnchor, Anchor, AnchorSavedData, IplShipPortalCommand, TransformationManager, RemoteCallables, DQuaternion

### Community 40 - "MixinClientLevel"
Cohesion: 0.06
Nodes (12): CLIENT_WORLD_LOAD_EVENT, IEAbstractClientPlayer, IEClientPlayNetworkHandler, IEParticleManager, IEClientLevel_Accessor, MixinClientPacketListener_Debug, MixinAbstractClientPlayer, MixinClientLevel (+4 more)

### Community 41 - "IplParentDimSync"
Cohesion: 0.08
Nodes (6): IplParentDimSync, Ghost, PendingHandoff, RemoteCallables, PortalMapping, BodyPoint

### Community 42 - "Отображение поз проекций корабля (IplStraddlePoseMap)"
Cohesion: 0.07
Nodes (9): IplClientProjections, StraddleProjection, IplStraddleRenderCache, Pass, Poses, SableFrameClock, IplClientProjections, StraddleProjection (+1 more)

### Community 43 - "Проходы отрисовки проекций и трекинг кораблей (LevelRendererProjection)"
Cohesion: 0.05
Nodes (9): IplProjectionRenderSequence, Cursor, ClientSubLevelAccessor, FlywheelLightStorageMixin, LevelRendererProjectionMixin, SodiumWorldRendererMixin, MixinSodiumViewport, MixinMultiBufferSourceBufferSource (+1 more)

### Community 44 - "Отрисовка секций корабля по кускам (IplPieceRender)"
Cohesion: 0.09
Nodes (6): IplPieceRender, Draw, Frame, Plan, IplEntitySableBridge, Impl

### Community 45 - "Луч посоха Sable через цепочки порталов (IplStaffBeamRoutes)"
Cohesion: 0.16
Nodes (4): IplStaffBeamRoutes, Kept, Route, Segment

### Community 47 - "Повоксельная карта кусков и материал контрапций (IplPieceMap)"
Cohesion: 0.05
Nodes (7): IplContraptionMaterial, Cached, Crossing, NativeEntry, IplPieceMap, Edge, PieceMapTest

### Community 49 - "Рейкасты и захват посохом сквозь проекции (IplProjectionRaycast)"
Cohesion: 0.07
Nodes (10): IplStraddleStaffPick, PortalTarget, ProjectionHit, VisibleHit, ClipContextAccessor, ServerLevelMixin, IplProjectionRaycast, FrameHit (+2 more)

### Community 50 - "Анимации порталов"
Cohesion: 0.08
Nodes (9): AnimationContext, AnimationResult, DeltaUnilateralPortalState, TimingFunction, circle, easeInOutCubic, linear, sine (+1 more)

### Community 51 - "Коллайдер мира в Rust (LevelCollider)"
Cohesion: 0.11
Nodes (4): compute_local_aabb_from_bounds(), LevelCollider, update_collider_aabb(), WORLD_SIZE

### Community 52 - "Контексты рендера шейдеров Iris в порталах (IrisViewContexts)"
Cohesion: 0.18
Nodes (3): Binding, Temporal, MixinIrisSmoothing

### Community 54 - "Portal"
Cohesion: 0.02
Nodes (7): PortalAnimation, BreakablePortalEntity, OverlayInfo, Portal, ClientPortalAcceptSyncEvent, PortalLike, OverlayRendering

### Community 55 - "org.spongepowered.asm.mixin.Shadow"
Cohesion: 0.03
Nodes (15): ClientSubLevelMixin, PocketScaleStateMixin, StopTrackingPacketMixin, VeilPacketContextMixin, StartTrackingPacketMixin, SubLevelContainerAccessor, SubLevelContainerMixin, TrackingSystemMixin (+7 more)

### Community 56 - "CI-пайплайны сборки и публикации Rapier"
Cohesion: 0.05
Nodes (52): env, runs-on, steps, env, runs-on, steps, env, runs-on (+44 more)

### Community 57 - "AARotation"
Cohesion: 0.06
Nodes (25): AARotation, DOWN_ROT0, DOWN_ROT180, DOWN_ROT270, DOWN_ROT90, EAST_ROT0, EAST_ROT180, EAST_ROT270 (+17 more)

### Community 58 - "net.minecraft.world.level.BlockGetter"
Cohesion: 0.09
Nodes (5): IplForeignPerspective, Veil, MixinBlockGetter_CameraClip, MixinBlockGetter, FrameCameraInputs

### Community 59 - "Сопоставление блочных рамок кастомных порталов (BlockPortalShape)"
Cohesion: 0.09
Nodes (3): DiligentMatcher, TransformedShape, BlockPortalShape

### Community 60 - "Билеты загрузки чанков и отладочные команды IP (ImmPtlChunkTickets)"
Cohesion: 0.12
Nodes (3): ImmPtlChunkTickets, ChunkTicketInfo, RateStat

### Community 61 - "PrismaticJoint"
Cohesion: 0.10
Nodes (3): GenericJoint, PrismaticJoint, PrismaticJointBuilder

### Community 62 - "Планировщик отложенных задач (MyTaskList)"
Cohesion: 0.11
Nodes (4): DubiousThings, ForceMainThreadRebuild, GLResourceCache, SharedBlockMeshBuffers

### Community 63 - "Сессии проекций в Атласе и выбор флипа (IplAtlasStraddleSession)"
Cohesion: 0.06
Nodes (7): IplRapierNatives, IplAtlasStraddleSession, Promotion, Session, IplRopeRouting, Anchor, StraddleKey

### Community 64 - "dev.ryanhcode.sable.companion.math.BoundingBox3dc"
Cohesion: 0.07
Nodes (10): IplBoxCut, Sink, IplContraptionCollision, Frame, Split, IplStraddleCollisionClip, ClippedIterator, State (+2 more)

### Community 65 - "Трекер истории кусков и протяжка проёмов (IplPieceTracker)"
Cohesion: 0.10
Nodes (9): IplPieceTracker, AperturePlan, Body, ContraptionBlock, Crossing, FlipChoice, Sweep, Watch (+1 more)

### Community 66 - "Архитектурные спецификации Атласа, рефакторинга и гайд моддеров"
Cohesion: 0.07
Nodes (34): Atomic Rigid-Assembly Crossing & Cross-Portal Rope Routing (Атомарный переход жёстких связок кораблей и натяжение/разрыв верёвок через портал), Atlas Post-0.5.0 Hardening Changelog (Список доработок и стабилизации физики Atlas после слияния 0.5.0 / PR #15), Atlas vs. Dim-Agnostic v2 — Implementation Delta (Сводка реальных изменений при переходе с физики v2 на Atlas M1–M6), Ship-Anchored Moving Portals (Порталы, закреплённые на кораблях: IplShipPortalAnchor, /iplsable_portal и destLock), Vendored Rapier Frame-Mapped Solver Implementation (Реализация portal_prefix, сдвига/поворота манифолдов и преобразования скоростей в солвере), WorldCore Chart Views & Image Collider JNI (Представления карт поверх единого WorldCore и JNI-методы image-коллайдеров в sable_rapier), Atlas Portal Physics M0 Audit Results — Gap Matrix (Аудит M0 внутреннего устройства форка Rapier и нативного крейта), Atlas Unified Rapier World & Coordinate Charts (Единый мир Rapier с координатными картами измерений ChartId) (+26 more)

### Community 67 - "Черновое построение портала жезлом (ProtoPortal)"
Cohesion: 0.09
Nodes (9): ClientPortalWandPortalDrag, DraggingContext, SelectionStatus, Animated, TimeSupplier, TimingFunction, TypeInfo, RenderedPoint (+1 more)

### Community 68 - "Синхронный шаг физики Атласа и сплайс пересечений (IplFusedStep)"
Cohesion: 0.09
Nodes (6): IplFusedStep, Participant, IplPhysicsStepClock, ChunkTicketManagerMixin, PhysicsSystemAccessor, PhysicsSystemMixin

### Community 69 - "Жизненный цикл сессий и пути порталов (IplSessionLifecycle)"
Cohesion: 0.12
Nodes (5): IplSessionLifecycle, Frame, Settlement, IplTransitPath, Vote

### Community 70 - "Корневой JNI-интерфейс нативной библиотеки Rapier (lib.rs)"
Cohesion: 0.16
Nodes (30): get_physics_state(), insert_block_octree(), ipl_world_registry(), Java_dev_ryanhcode_sable_physics_impl_rapier_Rapier3D_addChunk(), Java_dev_ryanhcode_sable_physics_impl_rapier_Rapier3D_addLinearAngularVelocities(), Java_dev_ryanhcode_sable_physics_impl_rapier_Rapier3D_applyForce(), Java_dev_ryanhcode_sable_physics_impl_rapier_Rapier3D_applyForceAndTorque(), Java_dev_ryanhcode_sable_physics_impl_rapier_Rapier3D_changeBlock() (+22 more)

### Community 71 - "Позы рендера контрапций на проекциях (IplContraptionRenderPoses)"
Cohesion: 0.09
Nodes (6): ContraptionVisualLevelMixin, FlywheelStorageVetoMixin, SableContraptionPosesMixin, IplContraptionRenderPoses, MixinDistanceManager, CrossPortalRedstoneMediumBlockEntity

### Community 72 - "Цепочка захвата посоха при флипе корабля (IplGrabChain)"
Cohesion: 0.12
Nodes (4): IplGrabChain, Frame, PendingRotation, RemoteCallables

### Community 73 - "Перенос частиц сквозь порталы (ParticleTeleportation)"
Cohesion: 0.09
Nodes (4): IEParticle, MixinParticleEngine, ParticleTeleportation, Opening

### Community 75 - "Формы и триггеры генерации кастомных порталов (PortalGenForm)"
Cohesion: 0.07
Nodes (8): ClassicalForm, DiligentForm, FlippingFloorSquareNewForm, HeterogeneousForm, PortalGenTrigger, ConventionalDimensionChangeTrigger, ThrowItemTrigger, UseItemTrigger

### Community 76 - "Геометрия апертур и разбиение формы контрапции (IplContraptionShape)"
Cohesion: 0.10
Nodes (5): IplApertureSweep, IplContraptionShape, Aperture, IplTransitSettlement, Bounds

### Community 77 - "Нативное расширение кусков и апертур ABI 10 (ipl_ext.rs)"
Cohesion: 0.15
Nodes (27): crossed_block_unpassed_back_corner_stays_parent_even_outside_lateral_aperture(), dispatcher_cull_keeps_every_voxel_classification_can_reach(), edge(), edge_does_not_cut_material_that_went_around_it(), exact(), invalidate_piece_contacts(), IPL_EDGE_STRIDE, IPL_NATIVE_ABI_LEVEL (+19 more)

### Community 78 - "PacketRedirection.java"
Cohesion: 0.07
Nodes (6): Payloads, IEClientWorld, ImmPtlNetworking, PacketRedirection, ForceBundleCallback, GlobalPortalStorageClient

### Community 81 - "Диспетчер пар столкновений кораблей и террайна (dispatcher.rs)"
Cohesion: 0.10
Nodes (7): ContactManifoldData, get_block_pos(), INTERIOR_COLLISION_CHECK_DISTANCE, INTERIOR_COLLISION_SCALE_FACTOR, is_inside_voxel_collider(), is_interior_collision(), SableDispatcher

### Community 82 - ".initClient"
Cohesion: 0.08
Nodes (6): IPModInfoChecking, ImmPtlInfo, ModIncompatInfo, IPModMainClient, IPModEntryDedicatedServer, CountDownInt

### Community 83 - "Сцены физики и активные воксельные коллайдеры (scene.rs)"
Cohesion: 0.06
Nodes (16): BlockState, ChunkSection, benchmark_find_collision_pairs(), setup_dummy_sable_handle_a(), setup_dummy_sable_handle_b(), setup_sphere(), DEFAULT_COLLISION_PARALLEL_CUTOFF, find_collision_pairs() (+8 more)

### Community 84 - "dev.ryanhcode.sable.companion.math.Pose3dc"
Cohesion: 0.11
Nodes (4): SubLevelAccessor, SubLevelPoseMixin, IplMaterialSnapshot, Pose3dc

### Community 85 - "Отсечение невидимых зон за порталом (FrustumCuller)"
Cohesion: 0.12
Nodes (6): FrustumCuller, BatchTestResult, all_false, all_true, both, Frustum4Planes

### Community 86 - "Октодерево воксельного коллайдера Marten (SubLevelOctree)"
Cohesion: 0.10
Nodes (16): ALL_VOXEL_PHYSICS_STATES, CHUNK_MASK, CHUNK_SHIFT, CHUNK_SIZE, NEEDS_HOOKS_USER_DATA, NO_HOOKS_USER_DATA, OCTREE_CHUNK_SHIFT, OCTREE_CHUNK_SIZE (+8 more)

### Community 87 - "PortalAnimationDriver"
Cohesion: 0.14
Nodes (4): AnimationView, PortalAnimationDriver, RotationAnimation, Builder

### Community 88 - "Нативная симуляция верёвок Sable в Rapier (rope.rs)"
Cohesion: 0.14
Nodes (29): add_rope_joint(), attachment(), attachment_anchor(), create_rope_body(), group_rope_points(), group_rope_preflight_preserves_attachments_and_chart(), Java_dev_ryanhcode_sable_physics_impl_rapier_Rapier3D_addRopePointAtStart(), Java_dev_ryanhcode_sable_physics_impl_rapier_Rapier3D_createRope() (+21 more)

### Community 89 - "ImpulseJointSet"
Cohesion: 0.05
Nodes (25): Coarena, PubSub, PubSubCursor, ImpulseJoint, ImpulseJointHandle, ImpulseJointSet, RigidBodyGraphIndex, Ball (+17 more)

### Community 90 - "Клиентское хранилище сессий и куски призрака (IplStraddleSessionStore)"
Cohesion: 0.06
Nodes (12): IplSessionTimeline, IplStraddleSessionStore, DeferredFrame, GhostView, RemoteCallables, RenderView, ResolvedSession, SessionPortal (+4 more)

### Community 91 - "IplSectionRanges"
Cohesion: 0.22
Nodes (3): IplSectionRanges, Ranges, Recorder

### Community 93 - "Интеграция смены гравитации (GravityChangerInterface)"
Cohesion: 0.05
Nodes (3): Invoker, OnGravityChangerPresent, IEEntity_Collision

### Community 94 - "Серверный трекинг чанков через порталы и жезл порталов"
Cohesion: 0.15
Nodes (5): PortalWandInteraction, CopyingSession, DraggingInfo, DraggingSession, RemoteCallables

### Community 95 - "Перетаскивание корабля посохом через портал (StaffDragSession)"
Cohesion: 0.06
Nodes (7): IplStaffDragSessionControl, RapierPipelineAccessor, RapierPipelineMixin, StaffDragSessionMixin, StaffServerHandlerMixin, Joint, MixinRenderSystem_Fog

### Community 97 - "Uniform"
Cohesion: 0.23
Nodes (4): Uniform, ShaderInstance, IEShader, ProgramBindTest

### Community 98 - "ClientLevel.java"
Cohesion: 0.11
Nodes (3): ClientPortalSpawnEvent, CollisionHelperClient, ImmPtlNetworkingClient

### Community 99 - "net.minecraft.nbt.CompoundTag"
Cohesion: 0.13
Nodes (7): ClientPortalTickEvent, PortalDisposeEvent, PortalEvent, ReadPortalDataEvent, ServerPortalTickEvent, WritePortalDataEvent, PortalExtension

### Community 100 - "Аксессоры часов интерполяции, луча посоха и масс"
Cohesion: 0.06
Nodes (9): InterpolationClockAccessor, SnapshotInterpolatorAccessor, StaffBeamAccessor, MergedMassTrackerAccessor, IEClientLevelData, IERenderSystem, IEChunkCompileTask, IEClipContext (+1 more)

### Community 101 - "net.minecraft.world.level.block.state.BlockState"
Cohesion: 0.03
Nodes (14): IPModMain, MyDecodeException, AbstractDiligentForm, SimpleBlockPredicate, AirPredicate, SimpleBlockPredicateCodec, GlobalTrackedPortal, VerticalConnectingPortal (+6 more)

### Community 102 - "Видимость порталов и аппаратные GL-запросы (PortalRenderInfo)"
Cohesion: 0.11
Nodes (3): PortalRenderInfo, Visibility, GlQueryObject

### Community 103 - "Сетевой транспорт RPC-пакетов Immersive Portals"
Cohesion: 0.12
Nodes (5): PortalSyncPacket, Payload, ImplRemoteProcedureCall, C2SRPCPayload, S2CRPCPayload

### Community 104 - "Синхронизация реестра измерений по сети (DimIdSyncPacket)"
Cohesion: 0.13
Nodes (4): Payloads, IPModEntry, IPModEntryClient, MiscUtilModEntry

### Community 105 - "Документация архитектуры 0.6.0 и история релизов (README060NEW, changelog)"
Cohesion: 0.11
Nodes (32): Работа камер от третьего лица и модов анимации игрока через порталы (PortalCameraClip, FrameCameraInputs, MixinOptions_SeenFromOutside), Расширяемый реестр контрапций и сохранность механизмов при смене измерения в v0.7.0 (IplContraptions, IplPlotEntityTransit), Удары, использование и мгновенный визуальный срез сущностей сквозь порталы в v0.6.2 (CrossPortalPresence, CrossPortalEntityRenderer), changelog.md — Хронология релизов и технических исправлений (v0.5.2 – v0.7.0), Разделение темпоральных буферов и состояния шейдеров Iris для каждого портала в v0.6.2 (IrisViewContexts, IrisHistoryTargets, IrisPortalSurface), Физический пролёт и геометрический разрез частиц сквозь порталы в v0.7.0 (ParticleTeleportation, ClippedQuadConsumer), Цепочка захвата физического посоха через порталы и свёртка петель луча (IplGrabChain, IplBeamRouteSolver), Экранное и пирамидальное отсечение порталов и интеграция cave/entity culling с Sodium в v0.6.2 (PortalScreenCulling, PortalApertureSections) (+24 more)

### Community 106 - "Скрипты проверки шейдеров и таблицы импорта Windows DLL"
Cohesion: 0.08
Nodes (9): expand(), getRandomColor(), analyze(), fix(), Pe, load(), main(), save() (+1 more)

### Community 107 - "Основной рендерер порталов под шейдеры Iris (IrisPortalRenderer)"
Cohesion: 0.10
Nodes (5): IrisForegroundMask, IrisPortalRenderer, LayerView, Footprint, GL11

### Community 111 - "Загрузчики и условия применения Mixin-плагинов"
Cohesion: 0.13
Nodes (3): IPCompatMixinPlugin, IPMixinPlugin, IPPeripheralMixinPlugin

### Community 112 - "Клиентские отладочные команды и стартовые уведомления"
Cohesion: 0.12
Nodes (3): ClientDebugCommand, RemoteCallables, TestRemoteCallable

### Community 114 - "IplGrabLink"
Cohesion: 0.14
Nodes (4): IplGrabChainClient, ChainState, RemoteCallables, IplGrabLink

### Community 115 - "CrossProductMatrix"
Cohesion: 0.14
Nodes (6): CrossProductMatrix, Real, SimdReal, Vector, Vector2<N>, Vector3<N>

### Community 116 - "Генератор парящих островов (NormalSkylandGenerator)"
Cohesion: 0.11
Nodes (4): NormalSkylandGenerator, IEChunkGenerator_AlternateDim, IENoiseGeneratorSettings, IENoiseRouterData

### Community 117 - "Область видимых секций рендера миров IP (ImmPtlViewArea)"
Cohesion: 0.14
Nodes (3): ImmPtlViewArea, Column, Preset

### Community 118 - "Нативные джойнты Sable и обновление якорей всех карт (joints.rs)"
Cohesion: 0.20
Nodes (20): AXES, Java_dev_ryanhcode_sable_physics_impl_rapier_Rapier3D_addFixedConstraint(), Java_dev_ryanhcode_sable_physics_impl_rapier_Rapier3D_addFreeConstraint(), Java_dev_ryanhcode_sable_physics_impl_rapier_Rapier3D_addGenericConstraint(), Java_dev_ryanhcode_sable_physics_impl_rapier_Rapier3D_addRotaryConstraint(), Java_dev_ryanhcode_sable_physics_impl_rapier_Rapier3D_getConstraintImpulses(), Java_dev_ryanhcode_sable_physics_impl_rapier_Rapier3D_isConstraintValid(), Java_dev_ryanhcode_sable_physics_impl_rapier_Rapier3D_lockConstraintAxes() (+12 more)

### Community 119 - "Интеграция с конвейером рендера Iris (IEIrisNewWorldRenderingPipeline)"
Cohesion: 0.08
Nodes (4): IEIrisNewWorldRenderingPipeline, AccessorIrisCenterDepthSampler, AccessorIrisRenderTargets, AccessorIrisShaderStorageBufferHolder

### Community 120 - "Управление уравнениями плоскостей среза (IplClipPlanes)"
Cohesion: 0.10
Nodes (6): IplClipPlanes, Pass, IplClipDiagnostics, IplProgramBindHook, ProgramState, GL20

### Community 121 - "minecraft"
Cohesion: 0.04
Nodes (12): NetherPortalMode, adaptive, disabled, normal, vanilla, IPConfig, ScaleUtilsClient, McRemoteProcedureCall (+4 more)

### Community 124 - "Менеджер дистанции загрузки чанков сервера (IEDistanceManager)"
Cohesion: 0.14
Nodes (3): IEDistanceManager, IEChunkTaskPriorityQueueSorter, IEDistanceManager

### Community 125 - "Index"
Cohesion: 0.04
Nodes (14): &'a Arena<T>, &'a mut Arena<T>, Arena<T>, DEFAULT_CAPACITY, Drain, Entry, Free, Occupied (+6 more)

### Community 127 - "Нативные кинематические коллайдеры контрапций (contraptions.rs)"
Cohesion: 0.23
Nodes (7): get_kinematic_collider_info(), Java_dev_ryanhcode_sable_physics_impl_rapier_Rapier3D_addKinematicContraptionChunkSection(), Java_dev_ryanhcode_sable_physics_impl_rapier_Rapier3D_createKinematicContraption(), Java_dev_ryanhcode_sable_physics_impl_rapier_Rapier3D_removeKinematicContraption(), Java_dev_ryanhcode_sable_physics_impl_rapier_Rapier3D_setKinematicContraptionTransform(), extract_jdouble_array!, extract_jint_array!

### Community 128 - "Документация и журнал изменений движка Rapier"
Cohesion: 0.13
Nodes (25): Rapier Core Physics Source Directory (src/), Rapier Repository Architecture Guide, Rapier Visual Testbed, Examples & Stress Benchmarks, Continuous Collision Detection (CCDSolver, Soft-CCD & Contact Skin), KinematicCharacterController, RaycastVehicle & PID Controllers, Backend-Agnostic DebugRenderPipeline, Rapier Engine Changelog (v0.2.0 – v0.31.0 & Unreleased), ImpulseJointSet, MultibodyJointSet & Inverse Kinematics (+17 more)

### Community 130 - "Доступ к хранилищу миров MinecraftServer"
Cohesion: 0.11
Nodes (4): MixinMinecraft_RedirectedPacket, IEMinecraftServer_Misc, IELevelStorageAccess_Misc, MixinMinecraftServer_Misc

### Community 131 - "Инжектор плоскостей среза в GLSL-шейдеры и Veil (IplClipShaderInjector)"
Cohesion: 0.09
Nodes (7): IplClipShaderInjector, Stage, GEOMETRY, TESSELLATION_EVALUATION, VERTEX, IplVeilCompat, IplVeilShaderPreProcessor

### Community 132 - "SableBridge"
Cohesion: 0.07
Nodes (7): SableBridge, SableImpl, BlockManipulationServer, Context, CrossPortalInteractionEvent, RemoteCallables, CrossPortalPresence

### Community 134 - "O_O"
Cohesion: 0.07
Nodes (5): ImmPtlClientChunkMap, ChunkAccessor, O_O, O_OClient, SignalArged

### Community 135 - "Рендер порталов через трафарет буфера (RendererUsingStencil)"
Cohesion: 0.14
Nodes (3): PortalFogOverlay, Fog, RendererUsingStencil

### Community 136 - "IrisViewContexts"
Cohesion: 0.16
Nodes (3): IrisViewContexts, Context, Slot

### Community 137 - "Pose"
Cohesion: 0.03
Nodes (34): load_from_path(), load_from_raw_mesh(), LoadedShape, MeshLoaderError, Io, MeshConverter, LinkId, urdf_to_colliders() (+26 more)

### Community 138 - "Управление буферами трафарета в RenderTarget"
Cohesion: 0.13
Nodes (3): IEFrameBuffer, MixinMainTarget, MixinRenderTarget

### Community 139 - "CI-бенчмарки производительности Rapier"
Cohesion: 0.08
Nodes (25): BENCHBOT_AMQP_HOST, BENCHBOT_AMQP_PASS, BENCHBOT_AMQP_USER, BENCHBOT_AMQP_VHOST, BENCHBOT_HEAD_REF, BENCHBOT_OTHER_BACKENDS, BENCHBOT_SHA, BENCHBOT_TARGET_COMMIT (+17 more)

### Community 140 - "StaticFieldsSwappingManager"
Cohesion: 0.21
Nodes (3): FogRendererContext, StaticFieldsSwappingManager, ContextRecord

### Community 143 - "net.minecraft.world.level.block.state.BlockState"
Cohesion: 0.10
Nodes (4): NetherPortalLikeForm, PortalGenInfo, DiligentNetherPortalForm, IntrinsicNetherPortalForm

### Community 144 - "Нативная фильтрация контактов по кускам в Rust (hooks.rs, LevelCollider)"
Cohesion: 0.10
Nodes (15): SolverContact, ContactModificationContext, deep_ground_manifold_is_removed_only_from_source_not_image(), ipl_clip_disabled(), IPL_CLIP_DISABLED, IPL_CLIP_FIRST_DROP, neutralize_contact(), neutralize_image() (+7 more)

### Community 145 - "Задачи MyTask"
Cohesion: 0.08
Nodes (10): MyTask, MyTask, MyTask, MyTask, MyTask, MyTask, MyTask, MyTask (+2 more)

### Community 147 - "Настройка частоты солвера и воксельных коллайдеров (voxel_collider.rs)"
Cohesion: 0.18
Nodes (9): Java_dev_ryanhcode_sable_physics_impl_rapier_Rapier3D_configFrequencyAndDamping(), Java_dev_ryanhcode_sable_physics_impl_rapier_Rapier3D_configMinIslandSize(), Java_dev_ryanhcode_sable_physics_impl_rapier_Rapier3D_configSolverIterations(), JOINT_SPRING_DAMPING_RATIO, JOINT_SPRING_FREQUENCY, get_physics_state_mut(), Java_dev_ryanhcode_sable_physics_impl_rapier_Rapier3D_addVoxelColliderBox(), Java_dev_ryanhcode_sable_physics_impl_rapier_Rapier3D_clearVoxelColliderBoxes() (+1 more)

### Community 150 - "qouteall.imm_ptl.core.miscellaneous.IPVanillaCopy"
Cohesion: 0.07
Nodes (8): IEEntityTrackingSection, IESectionedEntityCache, MixinClientLevel_Sound, MixinEntitySection, MixinEntitySectionStorage, MyGameRenderer, CrossPortalSound, LimitedLogger

### Community 151 - "Итераторы арены объектов Rapier"
Cohesion: 0.12
Nodes (6): Drain<'_, T>, IntoIter<T>, Iter<'a, T>, Iter<'_, T>, IterMut<'a, T>, IterMut<'_, T>

### Community 152 - "IrisHistoryTargets"
Cohesion: 0.25
Nodes (3): IrisHistoryTargets, Buffer, History

### Community 155 - ".render"
Cohesion: 0.20
Nodes (3): Run, IplStaffPortalBeamRenderer, FrameRuns

### Community 159 - "Мост вызовов при активном моде Sodium (SodiumInterface)"
Cohesion: 0.14
Nodes (4): IESodiumWorldRenderer, IESodiumRenderSectionManager, Invoker, OnSodiumPresent

### Community 160 - "Ориентация камеры внутри прохода портала (PortalPassView)"
Cohesion: 0.20
Nodes (3): IECameraOrientation, PortalPassView, Frame

### Community 163 - "PortalGenForm"
Cohesion: 0.06
Nodes (7): CustomPortalGeneration, ConvertConventionalPortalForm, FlippingFloorSquareForm, OneWayForm, PortalGenForm, MixinAbstractFireBlock_CVB, IntrinsicPortalGeneration

### Community 164 - ".newGetRandomTriCompositeExpression"
Cohesion: 0.17
Nodes (5): CacheLoader<ChunkPos, RegionErrorTerrainGenerator>, TriNumFunction, TriToTriFuncCPS, RegionErrorTerrainGenerator, Composition

### Community 166 - "net.minecraft.server.MinecraftServer"
Cohesion: 0.07
Nodes (13): DimensionEvents, BeforeRemovingDimensionEvent, ServerDimensionsLoadEvent, ServerCleanupEvent, ChunkLoader, ChunkPosConsumer, ChunkVisibility, PerformanceLevel (+5 more)

### Community 168 - "Быстрое хранение блочной формы портала (FastBlockPortalShape)"
Cohesion: 0.12
Nodes (3): ScalingSquareForm, FastBlockPortalShape, TriIntPredicate

### Community 169 - "SubLevelOctree"
Cohesion: 0.21
Nodes (3): MAX_SIZE, RESIZE_FRACTION, SubLevelOctree

### Community 170 - "IplRouteFrame"
Cohesion: 0.13
Nodes (7): IplModelAnchor, ModelBounds, IplModelRecorder, IplRouteMemory, IplRouteSolver, Boundary, Result

### Community 171 - "ProtoPortalSide"
Cohesion: 0.13
Nodes (4): ClientPortalWandPortalCreation, ProtoPortal, ProtoPortalSide, RenderedPlane

### Community 172 - "Кэши регионов и списков чанков Sodium для порталов"
Cohesion: 0.06
Nodes (9): MixinIrisClearPass, MixinSodiumChunkRenderList, MixinSodiumRenderRegion, IESodiumRenderRegion, IEFrustum, MixinEntityRenderDispatcher, MixinFrustum_FixDeadLoop, MixinFrustum (+1 more)

### Community 173 - "Вспомогательная вёрстка экранов GUI (GuiHelper)"
Cohesion: 0.27
Nodes (4): GuiHelper, LayoutElement, LayoutFunc, Rect

### Community 174 - "Расширение телепортации для особых сущностей (Эндер-дракон)"
Cohesion: 0.23
Nodes (3): ImmPtlEntityExtension, MixinEnderDragon, MixinFishingHook

### Community 175 - "dev.ryanhcode.sable.sublevel.ClientSubLevel"
Cohesion: 0.08
Nodes (7): IplStraddleRenderState, State, RenderSectionAccessor, IplBlockEntityRenderScope, IplSubLevelBlockEntityPass, Flywheel, IplSubLevelRenderVisibility

### Community 177 - "Быстрый обход блоков при поиске рамок порталов (FastBlockAccess)"
Cohesion: 0.13
Nodes (4): LevelChunkSectionAccessor, FastBlockAccess, FrameSearching, FrameSearchingFunc

### Community 178 - "net.minecraft.network.FriendlyByteBuf"
Cohesion: 0.07
Nodes (12): ClientPayloadHandler, C2SConfigCompletePacket, ImmPtlConfigurationTask, ModVersion, S2CConfigStartPacket, GlobalPortalSyncPacket, TeleportPacket, Type (+4 more)

### Community 185 - "Ленивые отображения списков и кортежи (Helper)"
Cohesion: 0.13
Nodes (5): Supplier<T>, Iterator<Tuple<A, B>>, Iterator<T>, AbstractList<B>, Iterator<S>

### Community 186 - "Сброс накопленных импульсов джойнтов при флипе (joint_transit.rs)"
Cohesion: 0.33
Nodes (6): chain_joint(), flexible_chain_resets_every_cache_and_preserves_configuration(), Java_ipl_sable_natives_IplRapierNatives_resetGroupJointImpulses(), missing_member_does_not_partially_mutate_the_chain(), reset_group(), rotated_ball_chain_stays_coherent_in_real_solver_steps()

### Community 187 - "net.minecraft.server.MinecraftServer"
Cohesion: 0.05
Nodes (13): IplTimeline, IplLinks, Group, IplShipFlip, PendingHandoff, IplStraddleSessionSync, Advertised, FrameHop (+5 more)

### Community 189 - "InteractionGraph<N, E>"
Cohesion: 0.16
Nodes (4): ColliderGraphIndex, InteractionGraph<N, E>, InteractionsWithMut<'a, N, E>, TemporaryInteractionIndex

### Community 191 - "Плавное движение привязанных порталов на клиенте (IplClientShipPortalAnchor)"
Cohesion: 0.16
Nodes (4): IplClientShipPortalAnchor, ClientAnchor, RemoteCallables, Signal

### Community 192 - "Случайный выбор функций генератора мира хаоса"
Cohesion: 0.18
Nodes (5): FormulaGenerator, UniNumFunction, RandomSelector, Builder, SimpleBox

### Community 194 - "Виджет строки измерения в меню Dimension Stack"
Cohesion: 0.19
Nodes (5): DimEntryWidget, ArrowType, conflicting, enabled, none

### Community 195 - "Битовые маски групп столкновений Rapier (InteractionGroups)"
Cohesion: 0.22
Nodes (4): InteractionGroups, InteractionTestMode, And, Or

### Community 200 - "IndexMut2"
Cohesion: 0.27
Nodes (3): IndexMut2, [T], Vec<T>

### Community 201 - "SolverVel"
Cohesion: 0.04
Nodes (19): ContactConstraintNormalPart<N>, ContactConstraintTangentPart<N>, ContactConstraintTwistPart<N>, ContactWithCoulombFriction<SimdReal>, ContactWithTwistFriction<SimdReal>, aos!, aos_unchecked!, scatter! (+11 more)

### Community 202 - "Группы карт измерений Атласа в нативах (ChartId, groups.rs)"
Cohesion: 0.33
Nodes (10): chart_bit(), image_group(), level_bit(), level_group(), MAX_CHART_BITS, rope_bit(), rope_group(), terrain_group() (+2 more)

### Community 207 - "scene.rs"
Cohesion: 0.09
Nodes (16): DefaultBroadPhase, OctreeChunkSection, SableEventHandler, get_rigid_body_mut(), ReportedCollision, ChartBuffers, ChartData, MANIFOLD_INDEX_MASK (+8 more)

### Community 208 - ".tellServerToInvoke"
Cohesion: 0.47
Nodes (5): ClientPortalWandPortalCopy, PlacementRequirement, Status, Status_PlacingPortal, Status_SelectPortal

### Community 210 - "Единые клиентские часы интерполяции всех измерений (IplSharedClock)"
Cohesion: 0.14
Nodes (11): IplSharedClock, Info, LATE, RESTART, RESUME, RUNNING, STOPPED, LevelInfo (+3 more)

### Community 211 - "net.minecraft.server.level.DistanceManager"
Cohesion: 0.36
Nodes (3): IEServerChunkCache, MixinDistanceManager_Debug, MixinServerChunkCache

### Community 212 - "Поколоночный поиск блоков в объёме (BlockTraverse)"
Cohesion: 0.31
Nodes (4): BlockTraverse, BiIntFunc, IntFunc, TriIntFunc

### Community 216 - "Модуль PortalWandItem (Mode)"
Cohesion: 0.20
Nodes (4): Mode, COPY_PORTAL, CREATE_PORTAL, DRAG_PORTAL

### Community 217 - "MixinProgram.java"
Cohesion: 0.08
Nodes (8): ChunkedRenderDataMixin, MixinSodiumShaderLoader, MixinShaderInstanceForIris, MixinEffectInstance, MixinGameRenderer_Shaders, MixinProgram, DrawFbInAreaShader, ShaderCodeTransformation

### Community 220 - "Модуль release (with)"
Cohesion: 0.18
Nodes (11): with, distribution, if-no-files-found, java-version, key, merge-multiple, name, path (+3 more)

### Community 221 - "Модуль FUNDING.yml"
Cohesion: 0.18
Nodes (10): community_bridge, custom, github, issuehunt, ko_fi, liberapay, open_collective, otechie (+2 more)

### Community 222 - "Модуль IplClientCommand"
Cohesion: 0.31
Nodes (5): IplClientCommand, PortalShadow, black, none, purple_glass

### Community 227 - "org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable"
Cohesion: 0.02
Nodes (23): FlywheelCompilationMixin, FlywheelEngineOriginMixin, FlywheelVisualizationManagerMixin, SectionCompilerMixin, CompanionProjectOutMixin, LevelAcceleratorMixin, LevelMixin, ServerGamePacketListenerMixin (+15 more)

### Community 229 - "Модуль release.yml"
Cohesion: 0.22
Nodes (9): needs, permissions, runs-on, timeout-minutes, jobs, jar, name, permissions (+1 more)

### Community 234 - "PortalRenderer"
Cohesion: 0.07
Nodes (4): PortalApertureSections, PortalScreenCulling, PortalRenderer, PortalRenderingPredicateEvent

### Community 236 - "Модуль draft_release"
Cohesion: 0.22
Nodes (9): default, description, type, draft_release, on, push, workflow_dispatch, tags (+1 more)

### Community 238 - "MixinCamera"
Cohesion: 0.11
Nodes (4): IECamera, MixinCamera, PehkuiInterfaceInitializerClient, CrossPortalViewRendering

### Community 243 - "Модуль release (natives)"
Cohesion: 0.25
Nodes (8): natives, arch, os, name, runs-on, strategy, timeout-minutes, matrix

### Community 247 - "IntraClusterRelation"
Cohesion: 0.29
Nodes (5): IntraClusterRelation, FLIPPED, PARALLEL, REVERSE, SAME

### Community 253 - "Модуль portal_wand (Immersive Portals Handheld Tool Ite)"
Cohesion: 0.32
Nodes (8): Command Stick Item Texture (command_stick.png), Portal Wand Item Texture (portal_wand.png), Immersive Portals Handheld Tool Item Textures, Overworld Dimension Stack Icon (overworld.png), Vanilla Dimension Stack Preview Icons, The End Dimension Stack Icon (the_end.png), The Nether Dimension Stack Icon (the_nether.png), Immersive Portals Mod Icon (icon.png)

### Community 256 - "Модуль release (steps)"
Cohesion: 0.38
Nodes (7): steps, steps, id, if, name, run, uses

### Community 259 - "net.minecraft.client.gui.screens.Screen"
Cohesion: 0.13
Nodes (3): IPConfigGUI, DimStackEntryEditScreen, DimStackScreen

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

### Community 279 - "Stage"
Cohesion: 0.22
Nodes (8): Stage, Completed, PlacingFirstSideLeftBottom, PlacingFirstSideLeftTop, PlacingFirstSideRightBottom, PlacingSecondSideLeftBottom, PlacingSecondSideLeftTop, PlacingSecondSideRightBottom

### Community 281 - "Модуль IPGlobal (RenderMode)"
Cohesion: 0.40
Nodes (5): RenderMode, compatibility, debug, none, normal

### Community 282 - "Mesh2D"
Cohesion: 0.07
Nodes (4): GeometryPortalShape, Mesh2D, Rect, Vec2d

### Community 285 - "Модуль release (env)"
Cohesion: 0.50
Nodes (4): GH_TOKEN, JAR, VERSION, env

### Community 287 - "Модуль build-cross.sh"
Cohesion: 0.67
Nodes (3): host_path(), MSYS_NO_PATHCONV, build-cross.sh script

### Community 292 - "IplEntityPortalModels"
Cohesion: 0.06
Nodes (7): IplEntityPortalModels, Candidate, Entry, Pass, IplRoutedModel, EntityCullingCompat, Invoker

### Community 294 - "net.minecraft.world.item.ItemStack"
Cohesion: 0.07
Nodes (10): IplStaffFocus, Sample, IEMinecraftServer, IPPerServerInfo, MixinMinecraftServer, MixinItemEntity_P, MixinItemStack, MixinMinecraft_PortalWand (+2 more)

## Knowledge Gaps
- **224 isolated node(s):** `ParallelSolverConstraints<TwoBodyConstraint>`, `NoImpacts`, `IslandManager`, `None`, `SubtreeOptimizer` (+219 more)
  These have ≤1 connection - possible missing edges or undocumented components. (Counts symbols only; 1725 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **164 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Portal` connect `Portal` to `Базовые утилиты и ядро Immersive Portals (Helper, McHelper)`, `org.jetbrains.annotations.Nullable`, `Клиентский рендер порталов и телепортация IP`, `Сущность портала, зеркала и флип корабля (Portal, IplShipFlip)`, `net.minecraft.world.phys.Vec3`, `Управление измерениями и глобальные порталы IP`, `Геометрические формы порталов (PortalShape, Box, Rectangular)`, `ImmPtlChunkTracking`, `DimStackInfo`, `Анимации движения и вращения порталов (NormalAnimation)`, `ServerTeleportationManager`, `net.minecraft.world.entity.player.Player`, `Клиентские хуки Minecraft, сети и частиц`, `at`, `net.minecraft.world.entity.Entity`, `Команды управления порталами и кораблями (/portal, /ipxsable)`, `dev.ryanhcode.sable.sublevel.SubLevel`, `.of`, `Целочисленные коробки и поиск рамок Незер-портала (IntBox)`, `org.joml.Vector3d`, `Кватернионы и привязка порталов к кораблям (IplShipPortalAnchor)`, `MixinClientLevel`, `IplParentDimSync`, `Отображение поз проекций корабля (IplStraddlePoseMap)`, `Луч посоха Sable через цепочки порталов (IplStaffBeamRoutes)`, `NBT-сериализация меток кусков и сессий`, `BlockManipulationClient`, `Рейкасты и захват посохом сквозь проекции (IplProjectionRaycast)`, `Анимации порталов`, `org.spongepowered.asm.mixin.Shadow`, `Сопоставление блочных рамок кастомных порталов (BlockPortalShape)`, `Сессии проекций в Атласе и выбор флипа (IplAtlasStraddleSession)`, `Трекер истории кусков и протяжка проёмов (IplPieceTracker)`, `Черновое построение портала жезлом (ProtoPortal)`, `Жизненный цикл сессий и пути порталов (IplSessionLifecycle)`, `Цепочка захвата посоха при флипе корабля (IplGrabChain)`, `Перенос частиц сквозь порталы (ParticleTeleportation)`, `Геометрия апертур и разбиение формы контрапции (IplContraptionShape)`, `PacketRedirection.java`, `Чтение и декодирование NBT-данных порталов`, `Отсечение невидимых зон за порталом (FrustumCuller)`, `PortalAnimationDriver`, `Клиентское хранилище сессий и куски призрака (IplStraddleSessionStore)`, `GlobalPortalStorage`, `Интеграция смены гравитации (GravityChangerInterface)`, `Серверный трекинг чанков через порталы и жезл порталов`, `Перетаскивание корабля посохом через портал (StaffDragSession)`, `ClientLevel.java`, `net.minecraft.nbt.CompoundTag`, `net.minecraft.world.level.block.state.BlockState`, `Видимость порталов и аппаратные GL-запросы (PortalRenderInfo)`, `Основной рендерер порталов под шейдеры Iris (IrisPortalRenderer)`, `com.mojang.blaze3d.vertex.VertexConsumer`, `IplGrabLink`, `minecraft`, `Лучевой поиск порталов (PortalUtils.raytracePortals)`, `IrisPortalBackdrop`, `SableBridge`, `IrisCompatibilityPortalRenderer`, `O_O`, `Рендер порталов через трафарет буфера (RendererUsingStencil)`, `IrisViewContexts`, `net.minecraft.world.level.block.state.BlockState`, `qouteall.imm_ptl.core.miscellaneous.IPVanillaCopy`, `Ближняя плоскость отсечения перед порталом (FrontClipping, IplPieceClip)`, `Рендер вида сквозь портал во фреймбуфер (WorldRenderInfo)`, `PortalGenForm`, `net.minecraft.server.MinecraftServer`, `Экспериментальный рендерер порталов для Iris`, `Тени и поверхности порталов в Iris (IrisPortalSurface)`, `net.minecraft.server.MinecraftServer`, `Плавное движение привязанных порталов на клиенте (IplClientShipPortalAnchor)`, `Режим совместимости рендера порталов с Iris`, `Автопривязка Незер-порталов на борту кораблей (IplShipNetherPortal)`, `Отладочный режим отрисовки порталов (RendererDebug)`, `org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable`, `Модуль RendererDummy`, `PortalRenderer`, `MixinCamera`, `Mesh2D`?**
  _High betweenness centrality (0.093) - this node is a cross-community bridge._
- **What connects `ParallelSolverConstraints<TwoBodyConstraint>`, `NoImpacts`, `IslandManager` to the rest of the system?**
  _224 weakly-connected nodes found - possible documentation gaps or missing edges._
- **Should `Ядро геометрии и узкой фазы Rapier (ColliderSet, NarrowPhase)` be split into smaller, more focused modules?**
  _Cohesion score 0.01556793562364593 - nodes in this community are weakly interconnected._
- **Why does `Real` connect `Коллайдеры, верёвочные связи и транспорт Rapier` to `Ядро геометрии и узкой фазы Rapier (ColliderSet, NarrowPhase)`, `Математика вращений и трения контактов Rapier`, `utils/mod.rs`, `Pose`, `Шарниры, оси и моторы Rapier (GenericJoint)`, `Многозвенные механизмы и инверсная кинематика Rapier (Multibody)`, `Твёрдые тела, плавучесть и CCD в Rapier (RigidBody)`, `Пайплайн пространственных запросов и контроллер персонажа Rapier`, `Нативная фильтрация контактов по кускам в Rust (hooks.rs, LevelCollider)`, `Построители ограничений джойнтов солвера Rapier`, `Настройка частоты солвера и воксельных коллайдеров (voxel_collider.rs)`, `Сброс накопленных импульсов джойнтов при флипе (joint_transit.rs)`, `PrismaticJoint`, `Корневой JNI-интерфейс нативной библиотеки Rapier (lib.rs)`, `SolverVel`, `Нативное расширение кусков и апертур ABI 10 (ipl_ext.rs)`, `scene.rs`, `Сцены физики и активные воксельные коллайдеры (scene.rs)`, `Нативная симуляция верёвок Sable в Rapier (rope.rs)`, `ImpulseJointSet`, `Модуль boxes.rs`, `Нативные джойнты Sable и обновление якорей всех карт (joints.rs)`?**
  _High betweenness centrality (0.081) - this node is a cross-community bridge._
- **Should `Базовые утилиты и ядро Immersive Portals (Helper, McHelper)` be split into smaller, more focused modules?**
  _Cohesion score 0.024120968192744143 - nodes in this community are weakly interconnected._
- **Why does `Helper` connect `Базовые утилиты и ядро Immersive Portals (Helper, McHelper)` to `org.jetbrains.annotations.Nullable`, `net.minecraft.client.gui.screens.Screen`, `Клиентский рендер порталов и телепортация IP`, `O_O`, `Сущность портала, зеркала и флип корабля (Portal, IplShipFlip)`, `net.minecraft.world.phys.Vec3`, `Управление измерениями и глобальные порталы IP`, `Геометрические формы порталов (PortalShape, Box, Rectangular)`, `Контроллер интерфейса настройки Dimension Stack`, `net.minecraft.world.entity.player.Player`, `Клиентские хуки Minecraft, сети и частиц`, `Mesh2D`, `net.minecraft.world.entity.Entity`, `Команды управления порталами и кораблями (/portal, /ipxsable)`, `Мост вызовов при активном моде Iris (IrisInterface)`, `Целочисленные коробки и поиск рамок Незер-портала (IntBox)`, `Порталы мирового зацикливания (WorldWrappingPortal)`, `PortalGenForm`, `Парсеры аргументов команд порталов`, `Кватернионы и привязка порталов к кораблям (IplShipPortalAnchor)`, `Кэши регионов и списков чанков Sodium для порталов`, `NBT-сериализация меток кусков и сессий`, `Ортогональные повороты сетки блоков (AARotation, IntMatrix3)`, `Ленивые отображения списков и кортежи (Helper)`, `Сопоставление блочных рамок кастомных порталов (BlockPortalShape)`, `Случайный выбор функций генератора мира хаоса`, `Черновое построение портала жезлом (ProtoPortal)`, `PacketRedirection.java`, `Чтение и декодирование NBT-данных порталов`, `Интеграция смены гравитации (GravityChangerInterface)`, `2D-геометрия и срезы (Mesh2D)`, `ClientLevel.java`, `net.minecraft.nbt.CompoundTag`, `net.minecraft.world.level.block.state.BlockState`, `ClientPerformanceMonitor`, `minecraft`, `Лучевой поиск порталов (PortalUtils.raytracePortals)`?**
  _High betweenness centrality (0.036) - this node is a cross-community bridge._
- **Should `Математика вращений и трения контактов Rapier` be split into smaller, more focused modules?**
  _Cohesion score 0.05245901639344262 - nodes in this community are weakly interconnected._