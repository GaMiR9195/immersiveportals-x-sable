# Graph Report - ipsable-tests2  (2026-12-12)

## Corpus Check
- cluster-only mode — file stats not available

## Summary
- 12830 nodes · 47279 edges · 357 communities (191 shown, 166 thin omitted)
- Extraction: 94% EXTRACTED · 6% INFERRED · 0% AMBIGUOUS · INFERRED: 2650 edges (avg confidence: 0.82)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `c4fac9c5`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- Ядро геометрии и узкой фазы Rapier (ColliderSet, NarrowPhase)
- Helper
- Математика вращений и трения контактов Rapier
- Вспомогательные структуры и диагностика IPSable
- Миксины клиента, сети и отладки
- SolverBodies
- Клиентский рендер порталов и телепортация IP
- Коллайдеры, верёвочные связи и транспорт Rapier
- org.spongepowered.asm.mixin.Pseudo
- Шарниры, оси и моторы Rapier (GenericJoint)
- Матрицы камеры и обёртки рендера (GameRenderer, Staff)
- Состояние портала и динамическая телепортация
- Многозвенные механизмы и инверсная кинематика Rapier (Multibody)
- net.minecraft.world.level.Level
- Твёрдые тела, плавучесть и CCD в Rapier (RigidBody)
- Пайплайн пространственных запросов и контроллер персонажа Rapier
- Геометрические формы порталов (PortalShape, Box, Rectangular)
- ImmPtlChunkTracking
- Построители ограничений джойнтов солвера Rapier
- MixinMultiPlayerGameMode
- Стек измерений (DimStack)
- Анимации движения и вращения порталов (NormalAnimation)
- Серверная телепортация игроков и сущностей
- net.minecraft.world.entity.player.Player
- ClientLevel
- com.llamalad7.mixinextras.injector.wrapoperation.Operation
- org.spongepowered.asm.mixin.Shadow
- Команды управления порталами и кораблями (/portal, /ipxsable)
- Дерево проекций корабля и запросы по кускам (IplProjectionTree)
- ChunkLoader
- Маршрутизация моделей блок-сущностей и перехват Flywheel
- Граф взаимодействий коллайдеров Rapier (InteractionGraph)
- Целочисленные коробки и поиск рамок Незер-портала (IntBox)
- Порталы мирового зацикливания (WorldWrappingPortal)
- net.minecraft.world.entity.Entity
- Трекеры сущностей и карты чанков сервера (MixinTrackedEntity)
- Дерево проекций и карта поз (IplProjectionTree)
- IplOpening
- Кватернионы и привязка порталов к кораблям (IplShipPortalAnchor)
- Синхронизация клиентских миров и пакетов верёвок
- IplParentDimSync
- ClientSubLevel
- net.minecraft.client.renderer.RenderType
- Луч посоха Sable через цепочки порталов (IplStaffBeamRoutes)
- NBT-сериализация меток кусков и сессий
- Повоксельная карта кусков и материал контрапций (IplPieceMap)
- SableBridge
- Рейкасты и захват посохом сквозь проекции (IplProjectionRaycast)
- Драйверы анимации углов портала (PortalAnimation)
- Коллайдер мира в Rust (LevelCollider)
- Контексты рендера шейдеров Iris в порталах (IrisViewContexts)
- Ортогональные повороты сетки блоков (AARotation, IntMatrix3)
- Portal
- Маршрутизация плотов между измерениями и масштаб Pocket Sized
- CI-пайплайны сборки и публикации Rapier
- Контроллер перехода, сцены Атласа и JNI-мост (IplTransitController)
- PortalAPI
- Сопоставление блочных рамок кастомных порталов (BlockPortalShape)
- Билеты загрузки чанков и отладочные команды IP (ImmPtlChunkTickets)
- PrismaticJoint
- Планировщик отложенных задач (MyTaskList)
- Сессии проекций в Атласе и выбор флипа (IplAtlasStraddleSession)
- Обрезка коллизий сущностей и контрапций по плоскости проёма
- Трекер истории кусков и протяжка проёмов (IplPieceTracker)
- Архитектурные спецификации Атласа, рефакторинга и гайд моддеров
- Черновое построение портала жезлом (ProtoPortal)
- Синхронный шаг физики Атласа и сплайс пересечений (IplFusedStep)
- Жизненный цикл сессий и пути порталов (IplSessionLifecycle)
- Корневой JNI-интерфейс нативной библиотеки Rapier (lib.rs)
- Позы рендера контрапций на проекциях (IplContraptionRenderPoses)
- Разрушаемые и Незер-порталы (BreakablePortalEntity)
- Перенос частиц сквозь порталы (ParticleTeleportation)
- Миксины загрузки чанков (ChunkMap)
- DiligentForm
- Геометрия апертур и разбиение формы контрапции (IplContraptionShape)
- Нативное расширение кусков и апертур ABI 10 (ipl_ext.rs)
- ImmPtlNetworkConfig.java
- Генераторы чанков альтернативных измерений (DelegatedChunkGenerator)
- Чтение и декодирование NBT-данных порталов
- Диспетчер пар столкновений кораблей и террайна (dispatcher.rs)
- Проверка версии и несовместимых модов
- Сцены физики и активные воксельные коллайдеры (scene.rs)
- Реестр и рендер контрапций Create на кораблях (IplContraptions)
- Отсечение невидимых зон за порталом (FrustumCuller)
- Октодерево воксельного коллайдера Marten (SubLevelOctree)
- Миксины пайплайна Rapier3D и перехват констрейнтов
- Нативная симуляция верёвок Sable в Rapier (rope.rs)
- Отладочный рендер физической сцены Rapier
- Клиентское хранилище сессий и куски призрака (IplStraddleSessionStore)
- Компиляция секций чанков и диспетчеры уровней (SectionCompilerMixin)
- org.slf4j.Logger
- net.minecraft.core.Direction
- Серверный трекинг чанков через порталы и жезл порталов
- IplGrabChain.java
- net.minecraft.world.level.BlockGetter
- ShaderInstance
- org.joml.Vector3d
- Штифтово-пазовый шарнир Rapier (PinSlotJoint)
- Аксессоры часов интерполяции, луча посоха и масс
- net.minecraft.server.level.ServerLevel
- Видимость порталов и аппаратные GL-запросы (PortalRenderInfo)
- Сетевой транспорт RPC-пакетов Immersive Portals
- Синхронизация реестра измерений по сети (DimIdSyncPacket)
- Документация архитектуры 0.6.0 и история релизов (README060NEW, changelog)
- Скрипты проверки шейдеров и таблицы импорта Windows DLL
- Основной рендерер порталов под шейдеры Iris (IrisPortalRenderer)
- Выбор цели посохом через портал (IplStraddleStaffPick)
- Отрисовка каркасных линий и рамок жезла (WireRenderingHelper)
- IplModelAnchor
- Загрузчики и условия применения Mixin-плагинов
- Клиентские отладочные команды и стартовые уведомления
- Форматирование NBT-информации о порталах в чат
- .ip_broadcastMerged
- Экранное отсечение и секции апертуры портала (PortalScreenCulling)
- Генератор парящих островов (NormalSkylandGenerator)
- Область видимых секций рендера миров IP (ImmPtlViewArea)
- Нативные джойнты Sable и обновление якорей всех карт (joints.rs)
- IrisHistoryTargets.java
- Управление уравнениями плоскостей среза (IplClipPlanes)
- Геометрическая плоскость и проекции точек (Plane)
- Лучевой поиск порталов (PortalUtils.raytracePortals)
- Индикатор загрузки чанков в портале (LoadingIndicatorEntity)
- Менеджер дистанции загрузки чанков сервера (IEDistanceManager)
- Поколенческая арена индексов Rapier (Arena)
- IrisPortalBackdrop
- Нативные кинематические коллайдеры контрапций (contraptions.rs)
- Документация и журнал изменений движка Rapier
- IntrinsicPortalGeneration
- Доступ к хранилищу миров MinecraftServer
- Инжектор плоскостей среза в GLSL-шейдеры и Veil (IplClipShaderInjector)
- Мост Sable и правка блоков на проекции (SableBridge, BlockManipulation)
- Режим совместимости рендера порталов с Iris
- Клиентская карта загруженных чанков IP (ImmPtlClientChunkMap)
- Рендер порталов через трафарет буфера (RendererUsingStencil)
- Загрузчик 3D-мешей для коллайдеров Rapier (rapier3d-meshloader)
- Pose
- Управление буферами трафарета в RenderTarget
- CI-бенчмарки производительности Rapier
- net.minecraft.network.protocol.common.custom.CustomPacketPayload
- Жёсткое соединение тел в Rapier (FixedJoint)
- Адаптация окклюзии чанков Sodium к порталам
- net.minecraft.world.level.block.state.BlockState
- Нативная фильтрация контактов по кускам в Rust (hooks.rs, LevelCollider)
- Задачи MyTask
- Мониторинг сборщика мусора и памяти клиента (GcMonitor)
- Настройка частоты солвера и воксельных коллайдеров (voxel_collider.rs)
- Командные палочки отладки и управления (CommandStickItem)
- Контроллер интерфейса настройки Dimension Stack
- EntityGetterProjectionMixin.java
- Итераторы арены объектов Rapier
- net.minecraft.world.entity.EntityType
- Якоря и меж-кадровая память маршрутов моделей (IplRouteMemory)
- Поиск сущностей и контакты с блоками на проекциях (IplProjectionEntities)
- dev.ryanhcode.sable.sublevel.SubLevel
- Таймлайн сессий (IplSessionTimeline)
- Сериализация форм и колебательная анимация порталов
- Мост вызовов при активном моде Iris (IrisInterface)
- Мост вызовов при активном моде Sodium (SodiumInterface)
- Ориентация камеры внутри прохода портала (PortalPassView)
- Ближняя плоскость отсечения перед порталом (FrontClipping, IplPieceClip)
- Рендер вида сквозь портал во фреймбуфер (WorldRenderInfo)
- net.minecraft.world.level.LevelAccessor
- .newGetRandomTriCompositeExpression
- Генератор мира ошибок и хаоса (ErrorTerrainGenerator)
- Стек измерений и загрузчики чанков (Dimension Stack)
- SIMD-изометрии и векторная математика Rapier
- Быстрое хранение блочной формы портала (FastBlockPortalShape)
- Операции выборки и очистки арены Rapier
- IplRouteFrame
- ProtoPortalSide
- Кэши регионов и списков чанков Sodium для порталов
- Вспомогательная вёрстка экранов GUI (GuiHelper)
- Точка входа мода для NeoForge (IPModEntry)
- Переезд корабля между измерениями и призрак (IplParentDimSync)
- Экспериментальный рендерер порталов для Iris
- Быстрый обход блоков при поиске рамок порталов (FastBlockAccess)
- Рукопожатие конфигурации при входе на сервер
- Тени и поверхности порталов в Iris (IrisPortalSurface)
- StraddleMapping
- Запись диапазонов квадов при сборке чанка (IplSectionRanges)
- Топология рёбер маршрутизируемых 3D-моделей (IplRouteTopology)
- SectionPos
- Счётчики профилирования физического шага Rapier
- Ленивые отображения списков и кортежи (Helper)
- Разрезание и маршрутизация 3D-моделей через проёмы (IplRouteSolver)
- net.minecraft.server.MinecraftServer
- Очередь подписок на внутренние события Rapier (PubSub)
- InteractionGraph<N, E>
- Источник биомов для альтернативных измерений (ChaosBiomeSource)
- Плавное движение привязанных порталов на клиенте (IplClientShipPortalAnchor)
- Случайный выбор функций генератора мира хаоса
- Доступ к секциям рендера чанков (IERenderSection)
- Виджет строки измерения в меню Dimension Stack
- Битовые маски групп столкновений Rapier (InteractionGroups)
- Поддержка масштабирования сущностей Pehkui (ScaleUtils)
- Прикрепление диапазонов квадов к MeshData
- DimStackInfo
- Автопривязка Незер-порталов на борту кораблей (IplShipNetherPortal)
- .render
- Векторные срезы скоростей тел в солвере Rapier
- Группы карт измерений Атласа в нативах (ChartId, groups.rs)
- Декодирование пакетов позиции игрока на проекции
- Отладочный режим отрисовки порталов (RendererDebug)
- Разбиение треугольников 2D-геометрии порталов
- dev.ryanhcode.sable.companion.math.BoundingBox3dc
- scene.rs
- .tellServerToInvoke
- Кэш планов отрисовки кусков в VertexBuffer
- Единые клиентские часы интерполяции всех измерений (IplSharedClock)
- Маршрутизация коллизий точек верёвок через проёмы (IplRopeRouting)
- Поколоночный поиск блоков в объёме (BlockTraverse)
- CrossProduct
- Список измерений в GUI-виджете (DimListWidget)
- MixinServerLevel.java
- Модуль PortalWandItem (Mode)
- Юниформы плоскостей среза в ванильном ShaderInstance
- Модуль GeometryUtil
- Модуль IplLevelRenderDispatcher
- Модуль release (with)
- Модуль FUNDING.yml
- Модуль IplClientCommand
- Модуль StableClientTimer (.update())
- Модуль SelectDimensionScreen (DimStackEntry)
- Модуль QuadTree
- Модуль IplClipUniformPatcher
- org.spongepowered.asm.mixin.injection.Inject
- Модуль fp_flags (DisableFloatingPointExceptionsFlags)
- Модуль release.yml
- Модуль NormalSkylandGenerator (net.minecraft.world.level.levelgen.)
- Модуль modified_objects (ModifiedObjects<Handle, Object>)
- Модуль integration_parameters (SpringCoefficients<N>)
- ClientPortalWandPortalCreation
- PortalRenderer
- IplShipFlip.java
- Модуль draft_release
- Модуль boxes.rs
- Поворот и смещение камеры в портале (MixinCamera)
- IPortalInitialScreen.java
- Модуль IplFrameKey
- Coarena<T>
- ClientPerformanceMonitor
- Модуль release (natives)
- Модуль Timer
- Модуль CloudGeometryCache
- Сигналы и подписки (Signal)
- DimIdSyncPacket
- Animated
- Модуль CloudContext
- Модуль IPOuterClientMisc
- Модуль KeyedTaskList
- Модуль ObjectBuffer
- Модуль portal_wand (Immersive Portals Handheld Tool Ite)
- Модуль solver_counters (SolverCounters)
- Модуль release (steps)
- MixinServerPlayer.java
- Модуль collision_detection_counters (CollisionDetectionCounters)
- Модуль DimStackEntryEditScreen
- Модуль CrossPortalPresence.java
- Модуль opencode (graphify)
- MixinServerPlayerGameMode
- MixinEntity_U.java
- Модуль ccd_counters (CCDCounters)
- Модуль stages_counters (StagesCounters)
- Модуль arena (.into_iter())
- PortalUtils
- PortalApertureSections
- Модуль IPGlobal (EndPortalMode)
- .deserialize
- Модуль skyland (Immersive Portals Alternate Dimensi)
- IplFlywheelFallback
- Модуль run-ci-checks.sh
- MixinClipContext
- Модуль Cargo (rapier3d)
- .addTriangle
- Stage
- NetherPortalMode
- Модуль IPGlobal (RenderMode)
- Mesh2D
- Vec2d
- Модуль IplClipEquationCache
- Модуль release (env)
- Модуль build-cross.sh
- Модуль counters/mod.rs
- Модуль interaction_groups (Group)
- MixinChunkStatusTasks_BedrockReplacement.java
- BufferAccess
- IplRoutedModel
- Модуль ChangeAccumulator
- .of
- Модуль graph (EdgeReference<'_, E>)
- MixinCreateWorldScreen_CVB.java
- .copyPlotBlocks
- .from_iter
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
- pubsub.rs
- .tryReplaceWithPacketData
- .createRedirectedMessage
- IEServerConfigurationPacketListenerImpl.java
- .record
- 2D-геометрия и срезы (Mesh2D)
- SignalArged
- Iter<'a, T>

## God Nodes (most connected - your core abstractions)
1. `Vec3` - 867 edges
2. `Portal` - 762 edges
3. `Nullable` - 535 edges
4. `Real` - 466 edges
5. `Helper` - 208 edges
6. `Nullable` - 207 edges
7. `Nullable` - 207 edges
8. `CompoundTag` - 193 edges
9. `ClientLevel` - 191 edges
10. `RigidBodySet` - 180 edges

## Surprising Connections (you probably didn't know these)
- `CollisionInfo` --references--> `Vec3`  [EXTRACTED]
  src/main/java/qouteall/imm_ptl/core/teleportation/TeleportationUtil.java → tests/pieces/fixtures/net/minecraft/world/phys/Vec3.java
- `PortalPointOffset` --references--> `Vec3`  [EXTRACTED]
  src/main/java/qouteall/imm_ptl/core/teleportation/TeleportationUtil.java → tests/pieces/fixtures/net/minecraft/world/phys/Vec3.java
- `Attachment` --references--> `Vec3`  [EXTRACTED]
  src/main/java/ipl/sable/transit/IplEntityFrames.java → tests/pieces/fixtures/net/minecraft/world/phys/Vec3.java
- `BodyPoint` --references--> `Vec3`  [EXTRACTED]
  src/main/java/ipl/sable/client/IplStaffBeamRoutes.java → tests/pieces/fixtures/net/minecraft/world/phys/Vec3.java
- `BodyPoint` --references--> `ClientSubLevel`  [EXTRACTED]
  src/main/java/ipl/sable/client/IplStaffBeamRoutes.java → tests/render/fixtures/dev/ryanhcode/sable/sublevel/ClientSubLevel.java

## Import Cycles
- 1-file cycle: `natives/engine/rapier/src/pipeline/physics_pipeline.rs -> natives/engine/rapier/src/pipeline/physics_pipeline.rs`
- 1-file cycle: `natives/engine/rapier/src/dynamics/joint/multibody_joint/multibody.rs -> natives/engine/rapier/src/dynamics/joint/multibody_joint/multibody.rs`
- 1-file cycle: `natives/engine/rapier/src/geometry/collider_components.rs -> natives/engine/rapier/src/geometry/collider_components.rs`
- 1-file cycle: `natives/engine/rapier/src/control/character_controller.rs -> natives/engine/rapier/src/control/character_controller.rs`
- 1-file cycle: `natives/engine/rapier/src/geometry/mesh_converter.rs -> natives/engine/rapier/src/geometry/mesh_converter.rs`
- 1-file cycle: `natives/engine/rapier/src/utils/pos_ops.rs -> natives/engine/rapier/src/utils/pos_ops.rs`
- 1-file cycle: `natives/engine/rapier/src/utils/rotation_ops.rs -> natives/engine/rapier/src/utils/rotation_ops.rs`
- 1-file cycle: `natives/engine/rapier/src/utils/matrix_column.rs -> natives/engine/rapier/src/utils/matrix_column.rs`
- 2-file cycle: `natives/engine/rapier/src/dynamics/joint/impulse_joint/impulse_joint_set.rs -> natives/engine/rapier/src/dynamics/rigid_body_set.rs -> natives/engine/rapier/src/dynamics/joint/impulse_joint/impulse_joint_set.rs`
- 2-file cycle: `natives/engine/rapier/src/dynamics/rigid_body_set.rs -> natives/engine/rapier/src/geometry/collider_set.rs -> natives/engine/rapier/src/dynamics/rigid_body_set.rs`
- 2-file cycle: `natives/engine/rapier/src/dynamics/rigid_body_set.rs -> natives/engine/rapier/src/pipeline/physics_pipeline.rs -> natives/engine/rapier/src/dynamics/rigid_body_set.rs`
- 2-file cycle: `natives/engine/rapier/src/utils/scalar_type.rs -> natives/engine/rapier/src/utils/simd_select.rs -> natives/engine/rapier/src/utils/scalar_type.rs`
- 2-file cycle: `natives/engine/rapier/src/geometry/narrow_phase.rs -> natives/engine/rapier/src/pipeline/physics_pipeline.rs -> natives/engine/rapier/src/geometry/narrow_phase.rs`
- 2-file cycle: `natives/engine/rapier/src/dynamics/ccd/ccd_solver.rs -> natives/engine/rapier/src/geometry/narrow_phase.rs -> natives/engine/rapier/src/dynamics/ccd/ccd_solver.rs`
- 2-file cycle: `natives/engine/rapier/src/dynamics/island_manager/manager.rs -> natives/engine/rapier/src/dynamics/island_manager/optimizer.rs -> natives/engine/rapier/src/dynamics/island_manager/manager.rs`
- 2-file cycle: `natives/engine/rapier/src/dynamics/island_manager/manager.rs -> natives/engine/rapier/src/dynamics/joint/impulse_joint/impulse_joint_set.rs -> natives/engine/rapier/src/dynamics/island_manager/manager.rs`
- 2-file cycle: `natives/engine/rapier/src/dynamics/island_manager/manager.rs -> natives/engine/rapier/src/dynamics/rigid_body_set.rs -> natives/engine/rapier/src/dynamics/island_manager/manager.rs`
- 2-file cycle: `natives/engine/rapier/src/dynamics/island_manager/manager.rs -> natives/engine/rapier/src/geometry/collider_set.rs -> natives/engine/rapier/src/dynamics/island_manager/manager.rs`
- 2-file cycle: `natives/engine/rapier/src/dynamics/island_manager/manager.rs -> natives/engine/rapier/src/geometry/narrow_phase.rs -> natives/engine/rapier/src/dynamics/island_manager/manager.rs`
- 2-file cycle: `natives/engine/rapier/src/dynamics/island_manager/island.rs -> natives/engine/rapier/src/dynamics/island_manager/manager.rs -> natives/engine/rapier/src/dynamics/island_manager/island.rs`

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

## Communities (357 total, 166 thin omitted)

### Community 0 - "Ядро геометрии и узкой фазы Rapier (ColliderSet, NarrowPhase)"
Cohesion: 0.02
Nodes (105): Arena, Index, Coarena, HasModifiedFlag, ModifiedObjects, CCDSolver, pair_filtered_out_by_hooks(), PredictedImpacts (+97 more)

### Community 1 - "Helper"
Cohesion: 0.02
Nodes (23): ServerPortalTickEvent, AxisArgumentType, SubCommandArgumentType, TimingFunctionArgumentType, GravityChangerInterface, DebugUtil, IEDistanceManager, IPPerServerInfo (+15 more)

### Community 2 - "Математика вращений и трения контактов Rapier"
Cohesion: 0.02
Nodes (30): parry::utils::SdpMatrix3<SimdReal>, SdpMatrix3<Real>, CopySign, N, Real, SimdReal, Vector2<N>, Vector3<N> (+22 more)

### Community 3 - "Вспомогательные структуры и диагностика IPSable"
Cohesion: 0.04
Nodes (13): IplProjectionLevelScope, IplClusterOutlineAnchor, BlockClusterOutlineMixin, MeshDataMixin, RenderedLineSegment, RenderedSphere, Circle, Sphere (+5 more)

### Community 4 - "Миксины клиента, сети и отладки"
Cohesion: 0.03
Nodes (40): BlockEntityRenderDispatcherRoutingMixin, FlywheelEnvironmentStorageMixin, FlywheelLightStorageMixin, FlywheelStorageAccessor, FlywheelStorageVetoMixin, LevelRendererOcclusionMixin, SectionOcclusionGraphAccessor, ProjectileMixin (+32 more)

### Community 5 - "SolverBodies"
Cohesion: 0.02
Nodes (88): BLOCK_SOLVER_ENABLED, FrictionModel, Coulomb, Simplified, categorize_contacts(), AnyContactConstraintMut, Generic, WithCoulombFriction (+80 more)

### Community 6 - "Клиентский рендер порталов и телепортация IP"
Cohesion: 0.02
Nodes (44): ClientCleanupEvent, ClientExitEvent, ClientPortalSpawnEvent, ClientPortalTickEvent, PortalDisposeEvent, PortalEvent, ServerCleanupEvent, IplForeignPerspective (+36 more)

### Community 7 - "Коллайдеры, верёвочные связи и транспорт Rapier"
Cohesion: 0.02
Nodes (38): DynamicRayCastVehicleController, RayCastInfo, resolve_single_bilateral(), resolve_single_unilateral(), Wheel, WheelContactPoint, WheelContactPoint<'a>, WheelDesc (+30 more)

### Community 8 - "org.spongepowered.asm.mixin.Pseudo"
Cohesion: 0.03
Nodes (27): AssemblyHelperMixin, ContraptionHandlerRemoteMixin, CreateActuatorSyncMixin, CreateBearingSyncMixin, CreateClockworkSyncMixin, RopePacketsMixin, RopeStrandChartMixin, StopTrackingPacketMixin (+19 more)

### Community 9 - "Шарниры, оси и моторы Rapier (GenericJoint)"
Cohesion: 0.02
Nodes (38): SpringCoefficients, FixedJoint, FixedJointBuilder, GenericJoint, GenericJoint, GenericJointBuilder, JointAxesMask, JointAxis (+30 more)

### Community 10 - "Матрицы камеры и обёртки рендера (GameRenderer, Staff)"
Cohesion: 0.02
Nodes (24): LevelRendererAccessor, SubLevelBlockEntityRendererMixin, Invoker, MixinEntityCullingLevelRenderer, MixinIrisClearPass, Invoker, IEGameRenderer, IEWorldRenderer (+16 more)

### Community 12 - "Состояние портала и динамическая телепортация"
Cohesion: 0.07
Nodes (8): RunningDefaultAnimation, DefaultPortalAnimation, PortalState, TeleportationUtil, CollisionInfo, PortalPointOffset, PortalPointVelocity, Teleportation

### Community 13 - "Многозвенные механизмы и инверсная кинематика Rapier (Multibody)"
Cohesion: 0.02
Nodes (43): concat_rb_mass_matrix(), Force, InverseKinematicsOption, Multibody, index_sequence_rearrange_columns(), index_sequence_rearrange_rows(), index_sequence_with_rearranged_rows_mut(), IndexSequence (+35 more)

### Community 14 - "net.minecraft.world.level.Level"
Cohesion: 0.02
Nodes (29): CLIENT_DIMENSION_DYNAMIC_REMOVE_EVENT, CLIENT_DIMENSION_UPDATE_EVENT, ServerCommonPacketListenerMixin, DimensionalChunkPos, PortalDebugCommands, IEChunkMap, IEEntityTrackerEntry, IEPlayerPositionLookS2CPacket (+21 more)

### Community 15 - "Твёрдые тела, плавучесть и CCD в Rapier (RigidBody)"
Cohesion: 0.02
Nodes (7): RigidBodyActivation, SleepRootState, TraversalPending, Traversed, Unknown, RigidBody, RigidBodyBuilder

### Community 16 - "Пайплайн пространственных запросов и контроллер персонажа Rapier"
Cohesion: 0.05
Nodes (22): character_controller_climb_test(), character_controller_ground_detection(), CharacterAutostep, CharacterCollision, CharacterLength, Absolute, Relative, EffectiveCharacterMovement (+14 more)

### Community 17 - "Геометрические формы порталов (PortalShape, Box, Rectangular)"
Cohesion: 0.02
Nodes (14): IplStaffFocus, Sample, IEFrustum, BoxPortalShape, InnerSectionRange, PortalShape, RectangularPortalShape, SpecialFlatPortalShape (+6 more)

### Community 18 - "ImmPtlChunkTracking"
Cohesion: 0.08
Nodes (5): ImmPtlChunkTracking, PlayerWatchRecord, RemoteCallables, PlayerChunkLoading, MixinServerGamePacketListenerImpl_ChunkSync

### Community 19 - "Построители ограничений джойнтов солвера Rapier"
Cohesion: 0.03
Nodes (74): IntegrationParameters, JointGraphEdge, JointIndex, unit_joint_limit_constraint(), unit_joint_motor_constraint(), categorize_joints(), ConstraintsCounts, ParallelInteractionGroups (+66 more)

### Community 22 - "Анимации движения и вращения порталов (NormalAnimation)"
Cohesion: 0.04
Nodes (29): PortalAnimationCommand, AnimationBuilderContext, Access<NormalAnimation>, Access<NormalAnimation>, AnimationContext, AnimationResult, AnimationView, DeltaUnilateralPortalState (+21 more)

### Community 23 - "Серверная телепортация игроков и сущностей"
Cohesion: 0.06
Nodes (5): RemoteCallables, MixinThrownEnderPearl, RequiemCompat, RequiemCompatClient, ServerTeleportationManager

### Community 24 - "net.minecraft.world.entity.player.Player"
Cohesion: 0.03
Nodes (14): TestRemoteCallable, IPMcHelper, MixinPlayer_Collision, MixinBucketItem, MixinItemStack, ResourceProvider, CommandStickItem, MixinDebugRenderer (+6 more)

### Community 25 - "ClientLevel"
Cohesion: 0.02
Nodes (28): DimensionEvents, CLIENT_WORLD_LOAD_EVENT, IplContraptionCollisionClient, ClientWorldLoaderMixin, BlockManipulationClient, ClientWorldLoader, EntityCullingCompat, IEAbstractClientPlayer (+20 more)

### Community 26 - "com.llamalad7.mixinextras.injector.wrapoperation.Operation"
Cohesion: 0.02
Nodes (26): CanFallHelperMixin, ChunkedRenderDataMixin, FinalizeSubLevelPacketMixin, LevelRendererContraptionMixin, PocketScaleHandshakeMixin, SnapshotInterpolatorAccessor, StaffClientHandlerMixin, StaffItemRendererMixin (+18 more)

### Community 27 - "org.spongepowered.asm.mixin.Shadow"
Cohesion: 0.03
Nodes (7): PocketScaleStateMixin, CollisionHelper, CollisionHelperClient, PortalCollisionHandler, MixinMinecraft_B, IEEntity_Collision, MixinEntity

### Community 28 - "Команды управления порталами и кораблями (/portal, /ipxsable)"
Cohesion: 0.07
Nodes (4): IplShipPortalCommand, PortalCommand, PortalConsumerThrowsCommandSyntaxException, PortalManipulation

### Community 30 - "ChunkLoader"
Cohesion: 0.08
Nodes (5): ChunkLoader, ChunkPosConsumer, MixinItemEntity_P, MixinServerPlayerEntity_MA, CustomPortalGenManager

### Community 31 - "Маршрутизация моделей блок-сущностей и перехват Flywheel"
Cohesion: 0.09
Nodes (10): IplModelCandidates, IplPortalModel, IplPortalModelDiagnostics, IplPortalModels, Flywheel, Pass, Reach, NEAR (+2 more)

### Community 32 - "Граф взаимодействий коллайдеров Rapier (InteractionGraph)"
Cohesion: 0.08
Nodes (24): Direction, Incoming, Outgoing, DIRECTIONS, Edge, Edge<E>, EdgeIndex, EdgeReference (+16 more)

### Community 34 - "Порталы мирового зацикливания (WorldWrappingPortal)"
Cohesion: 0.18
Nodes (3): BorderBarrierFiller, WorldWrappingPortal, WrappingZone

### Community 35 - "net.minecraft.world.entity.Entity"
Cohesion: 0.04
Nodes (12): IplCreateContraptions, Blocks, ContraptionColliderInvoker, ContraptionColliderPiecesMixin, ControlledContraptionEntityAccessor, IplContraptionCollision, IplContraptionKind, IplContraptions (+4 more)

### Community 36 - "Трекеры сущностей и карты чанков сервера (MixinTrackedEntity)"
Cohesion: 0.06
Nodes (4): EntitySync, IETrackedEntity, MixinChunkMap_E, MixinTrackedEntity

### Community 37 - "Дерево проекций и карта поз (IplProjectionTree)"
Cohesion: 0.15
Nodes (5): PlayerMixin, FrameMemo, IplProjectionTree, Node, PieceCut

### Community 39 - "Кватернионы и привязка порталов к кораблям (IplShipPortalAnchor)"
Cohesion: 0.05
Nodes (4): TransformationManager, RemoteCallables, OneLockDraggingResult, DQuaternion

### Community 40 - "Синхронизация клиентских миров и пакетов верёвок"
Cohesion: 0.12
Nodes (5): IEClientLevel_Accessor, MixinClientLevel, IEBlockStatePredictionHandler, MixinBlockStatePredictionHandler, MixinMapItemSavedData

### Community 41 - "IplParentDimSync"
Cohesion: 0.08
Nodes (6): IplParentDimSync, Ghost, PendingHandoff, RemoteCallables, PortalMapping, BodyPoint

### Community 42 - "ClientSubLevel"
Cohesion: 0.03
Nodes (24): IplClientProjections, StraddleProjection, IplProjectionRenderSequence, Cursor, IplStraddleRenderCache, Pass, IplStraddleRenderState, State (+16 more)

### Community 43 - "net.minecraft.client.renderer.RenderType"
Cohesion: 0.07
Nodes (8): IplOutlineBuffer, Run, IplStaffPortalBeamRenderer, FrameRuns, IplStaffPortalBeamStage, LevelRendererProjectionMixin, SodiumWorldRendererMixin, MixinMultiBufferSourceBufferSource

### Community 45 - "Луч посоха Sable через цепочки порталов (IplStaffBeamRoutes)"
Cohesion: 0.08
Nodes (11): IplBeamRouteSolver, Iso, IplGrabChainClient, ChainState, RemoteCallables, IplStaffBeamRoutes, Kept, Route (+3 more)

### Community 47 - "Повоксельная карта кусков и материал контрапций (IplPieceMap)"
Cohesion: 0.07
Nodes (3): IplPieceMap, Edge, PieceMapTest

### Community 49 - "Рейкасты и захват посохом сквозь проекции (IplProjectionRaycast)"
Cohesion: 0.11
Nodes (5): ClipContextAccessor, IplProjectionRaycast, FrameHit, Plan, PortalCameraClip

### Community 50 - "Драйверы анимации углов портала (PortalAnimation)"
Cohesion: 0.05
Nodes (9): PortalAnimation, UnilateralPortalState, Builder, PortalLocalXY, PortalCorner, LEFT_BOTTOM, LEFT_TOP, RIGHT_BOTTOM (+1 more)

### Community 51 - "Коллайдер мира в Rust (LevelCollider)"
Cohesion: 0.11
Nodes (5): PointProjection, compute_local_aabb_from_bounds(), LevelCollider, update_collider_aabb(), WORLD_SIZE

### Community 52 - "Контексты рендера шейдеров Iris в порталах (IrisViewContexts)"
Cohesion: 0.08
Nodes (7): IrisViewContexts, Binding, Context, Slot, Temporal, MixinIrisProgramUniforms, MixinIrisSmoothing

### Community 54 - "Portal"
Cohesion: 0.02
Nodes (6): PortalCollisionEntry, EndPortalEntity, Portal, ClientPortalAcceptSyncEvent, TransformationDesc, PortalLike

### Community 55 - "Маршрутизация плотов между измерениями и масштаб Pocket Sized"
Cohesion: 0.11
Nodes (3): SubLevelContainerAccessor, SubLevelContainerMixin, TrackingSystemMixin

### Community 56 - "CI-пайплайны сборки и публикации Rapier"
Cohesion: 0.05
Nodes (52): env, runs-on, steps, env, runs-on, steps, env, runs-on (+44 more)

### Community 57 - "Контроллер перехода, сцены Атласа и JNI-мост (IplTransitController)"
Cohesion: 0.13
Nodes (6): IplLinks, Group, IplTransitController, Candidate, Crossing, Step

### Community 58 - "PortalAPI"
Cohesion: 0.08
Nodes (5): PortalAPI, VerticalConnectingPortal, ConnectorType, ceil, floor

### Community 59 - "Сопоставление блочных рамок кастомных порталов (BlockPortalShape)"
Cohesion: 0.08
Nodes (4): DiligentMatcher, TransformedShape, ScalingSquareForm, BlockPortalShape

### Community 60 - "Билеты загрузки чанков и отладочные команды IP (ImmPtlChunkTickets)"
Cohesion: 0.08
Nodes (6): ImmPtlChunkTickets, ChunkTicketInfo, IEServerChunkCache, MixinDistanceManager_Debug, MixinServerChunkCache, RateStat

### Community 61 - "PrismaticJoint"
Cohesion: 0.09
Nodes (3): GenericJoint, PrismaticJoint, PrismaticJointBuilder

### Community 62 - "Планировщик отложенных задач (MyTaskList)"
Cohesion: 0.09
Nodes (3): IPModMainClient, DubiousThings, SharedBlockMeshBuffers

### Community 63 - "Сессии проекций в Атласе и выбор флипа (IplAtlasStraddleSession)"
Cohesion: 0.12
Nodes (4): IplAtlasStraddleSession, Promotion, Session, StraddleKey

### Community 64 - "Обрезка коллизий сущностей и контрапций по плоскости проёма"
Cohesion: 0.20
Nodes (5): IplBoxCut, Sink, Frame, Split, LocalHalfSpace

### Community 65 - "Трекер истории кусков и протяжка проёмов (IplPieceTracker)"
Cohesion: 0.06
Nodes (14): LevelPlotMixin, IplContraptionMaterial, Cached, Crossing, NativeEntry, IplPieceTracker, AperturePlan, Body (+6 more)

### Community 66 - "Архитектурные спецификации Атласа, рефакторинга и гайд моддеров"
Cohesion: 0.07
Nodes (34): Atomic Rigid-Assembly Crossing & Cross-Portal Rope Routing (Атомарный переход жёстких связок кораблей и натяжение/разрыв верёвок через портал), Atlas Post-0.5.0 Hardening Changelog (Список доработок и стабилизации физики Atlas после слияния 0.5.0 / PR #15), Atlas vs. Dim-Agnostic v2 — Implementation Delta (Сводка реальных изменений при переходе с физики v2 на Atlas M1–M6), Ship-Anchored Moving Portals (Порталы, закреплённые на кораблях: IplShipPortalAnchor, /iplsable_portal и destLock), Vendored Rapier Frame-Mapped Solver Implementation (Реализация portal_prefix, сдвига/поворота манифолдов и преобразования скоростей в солвере), WorldCore Chart Views & Image Collider JNI (Представления карт поверх единого WorldCore и JNI-методы image-коллайдеров в sable_rapier), Atlas Portal Physics M0 Audit Results — Gap Matrix (Аудит M0 внутреннего устройства форка Rapier и нативного крейта), Atlas Unified Rapier World & Coordinate Charts (Единый мир Rapier с координатными картами измерений ChartId) (+26 more)

### Community 67 - "Черновое построение портала жезлом (ProtoPortal)"
Cohesion: 0.11
Nodes (6): ClientPortalWandPortalDrag, DraggingContext, SelectionStatus, CustomTextOverlay, Entry, RenderedPlane

### Community 68 - "Синхронный шаг физики Атласа и сплайс пересечений (IplFusedStep)"
Cohesion: 0.12
Nodes (5): IplFusedStep, Participant, IplPhysicsStepClock, PhysicsSystemAccessor, PhysicsSystemMixin

### Community 69 - "Жизненный цикл сессий и пути порталов (IplSessionLifecycle)"
Cohesion: 0.12
Nodes (4): IplSessionLifecycle, Frame, Settlement, IplTransitPath

### Community 70 - "Корневой JNI-интерфейс нативной библиотеки Rapier (lib.rs)"
Cohesion: 0.13
Nodes (31): get_physics_state(), get_rigid_body_mut(), insert_block_octree(), ipl_world_registry(), Java_dev_ryanhcode_sable_physics_impl_rapier_Rapier3D_addChunk(), Java_dev_ryanhcode_sable_physics_impl_rapier_Rapier3D_addLinearAngularVelocities(), Java_dev_ryanhcode_sable_physics_impl_rapier_Rapier3D_applyForce(), Java_dev_ryanhcode_sable_physics_impl_rapier_Rapier3D_applyForceAndTorque() (+23 more)

### Community 71 - "Позы рендера контрапций на проекциях (IplContraptionRenderPoses)"
Cohesion: 0.12
Nodes (4): ContraptionVisualLevelMixin, SableContraptionPosesMixin, IplContraptionRenderPoses, MixinDistanceManager

### Community 73 - "Перенос частиц сквозь порталы (ParticleTeleportation)"
Cohesion: 0.10
Nodes (4): IEParticle, MixinParticleEngine, ParticleTeleportation, Opening

### Community 76 - "Геометрия апертур и разбиение формы контрапции (IplContraptionShape)"
Cohesion: 0.07
Nodes (7): IplApertureSweep, IplContraptionShape, IplMaterialSnapshot, Aperture, IplTransitSettlement, Bounds, Vote

### Community 77 - "Нативное расширение кусков и апертур ABI 10 (ipl_ext.rs)"
Cohesion: 0.12
Nodes (28): dispatcher_cull_keeps_every_voxel_classification_can_reach(), edge(), edge_does_not_cut_material_that_went_around_it(), exact(), invalidate_piece_contacts(), IPL_EDGE_STRIDE, IPL_NATIVE_ABI_LEVEL, IPL_NEUTRAL_CONTACT_GAP (+20 more)

### Community 78 - "ImmPtlNetworkConfig.java"
Cohesion: 0.07
Nodes (11): Payloads, IEPlayerMoveC2SPacket, MixinClientboundPlayerPositionPacket, MixinServerBoundMovePlayerPacket, MixinServerboundMovePlayerPacketPos, MixinServerBoundMovePlayerPacketPosRot, MixinServerboundMovePlayerPacketRot, MixinServerboundMovePlayerPacketStatusOnly (+3 more)

### Community 80 - "Чтение и декодирование NBT-данных порталов"
Cohesion: 0.11
Nodes (3): ReadPortalDataEvent, WritePortalDataEvent, CompoundTag

### Community 81 - "Диспетчер пар столкновений кораблей и террайна (dispatcher.rs)"
Cohesion: 0.11
Nodes (6): get_block_pos(), INTERIOR_COLLISION_CHECK_DISTANCE, INTERIOR_COLLISION_SCALE_FACTOR, is_inside_voxel_collider(), is_interior_collision(), SableDispatcher

### Community 82 - "Проверка версии и несовместимых модов"
Cohesion: 0.13
Nodes (3): IPModInfoChecking, ImmPtlInfo, ModIncompatInfo

### Community 83 - "Сцены физики и активные воксельные коллайдеры (scene.rs)"
Cohesion: 0.09
Nodes (14): BlockState, ChunkSection, DEFAULT_COLLISION_PARALLEL_CUTOFF, find_collision_pairs(), get_overlapping_nodes(), compute_buoyancy(), do_drag(), do_float() (+6 more)

### Community 84 - "Реестр и рендер контрапций Create на кораблях (IplContraptions)"
Cohesion: 0.10
Nodes (4): ClientLevelGhostEntityMixin, IplContraptionRender, Flywheel, FlywheelVisuals

### Community 85 - "Отсечение невидимых зон за порталом (FrustumCuller)"
Cohesion: 0.06
Nodes (9): FrustumCuller, BatchTestResult, all_false, all_true, both, Frustum4Planes, DraggingConstraint, BoxPredicateF (+1 more)

### Community 86 - "Октодерево воксельного коллайдера Marten (SubLevelOctree)"
Cohesion: 0.07
Nodes (20): ALL_VOXEL_PHYSICS_STATES, CHUNK_MASK, CHUNK_SHIFT, CHUNK_SIZE, NEEDS_HOOKS_USER_DATA, NO_HOOKS_USER_DATA, OCTREE_CHUNK_SHIFT, OCTREE_CHUNK_SIZE (+12 more)

### Community 87 - "Миксины пайплайна Rapier3D и перехват констрейнтов"
Cohesion: 0.05
Nodes (9): StaffMouseHandlerMixin, Rapier3DInvoker, Rapier3DMixin, RapierPipelineAccessor, RapierPipelineMixin, Joint, IEChunkMap_Accessor, IEChunkHolder_Debug (+1 more)

### Community 88 - "Нативная симуляция верёвок Sable в Rapier (rope.rs)"
Cohesion: 0.14
Nodes (29): add_rope_joint(), attachment(), attachment_anchor(), create_rope_body(), group_rope_points(), group_rope_preflight_preserves_attachments_and_chart(), Java_dev_ryanhcode_sable_physics_impl_rapier_Rapier3D_addRopePointAtStart(), Java_dev_ryanhcode_sable_physics_impl_rapier_Rapier3D_createRope() (+21 more)

### Community 89 - "Отладочный рендер физической сцены Rapier"
Cohesion: 0.10
Nodes (18): Ball, Cone, Cuboid, Cylinder, DebugRenderBackend, DebugRenderObject, Collider, ColliderAabb (+10 more)

### Community 90 - "Клиентское хранилище сессий и куски призрака (IplStraddleSessionStore)"
Cohesion: 0.08
Nodes (9): IplStraddleSessionStore, DeferredFrame, GhostView, RemoteCallables, RenderView, ResolvedSession, SessionPortal, SurrogateMiss (+1 more)

### Community 92 - "org.slf4j.Logger"
Cohesion: 0.04
Nodes (6): IplClipDiagnostics, IplVeilCompat, MixinConnection_Debug, GlobalPortalStorage, MiscGlobals, LimitedLogger

### Community 93 - "net.minecraft.core.Direction"
Cohesion: 0.04
Nodes (27): Invoker, OnGravityChangerPresent, AARotation, DOWN_ROT0, DOWN_ROT180, DOWN_ROT270, DOWN_ROT90, EAST_ROT0 (+19 more)

### Community 94 - "Серверный трекинг чанков через порталы и жезл порталов"
Cohesion: 0.11
Nodes (7): ExampleGuiPortalRendering, RemoteCallables, PortalWandInteraction, CopyingSession, DraggingInfo, DraggingSession, RemoteCallables

### Community 95 - "IplGrabChain.java"
Cohesion: 0.06
Nodes (8): IplStaffDragSessionControl, StaffDragSessionMixin, StaffServerHandlerAccessor, StaffServerHandlerMixin, IplGrabChain, Frame, PendingRotation, RemoteCallables

### Community 96 - "net.minecraft.world.level.BlockGetter"
Cohesion: 0.07
Nodes (6): ClientLevelMixin, StaffBeamMixin, StaffBeamNodeAccessor, VeilPostProcessingMixin, ServerLevelMixin, MixinCamera

### Community 97 - "ShaderInstance"
Cohesion: 0.09
Nodes (10): ShaderInstanceClipMixin, DrawFbInAreaShader, SignalBiArged, Uniform, ShaderInstance, GL20, GL41, Write (+2 more)

### Community 98 - "org.joml.Vector3d"
Cohesion: 0.10
Nodes (3): IplRopeChartSync, IplRopePacketRouting, IplApertureGrace

### Community 99 - "Штифтово-пазовый шарнир Rapier (PinSlotJoint)"
Cohesion: 0.09
Nodes (3): GenericJoint, PinSlotJoint, PinSlotJointBuilder

### Community 100 - "Аксессоры часов интерполяции, луча посоха и масс"
Cohesion: 0.07
Nodes (8): InterpolationClockAccessor, SectionRenderDispatcherAccessor, StaffBeamAccessor, MergedMassTrackerAccessor, IERenderSystem, IESectionRenderDispatcher, IEChunkCompileTask, IEClipContext

### Community 101 - "net.minecraft.server.level.ServerLevel"
Cohesion: 0.04
Nodes (21): MyDecodeException, CustomPortalGeneration, InitializationOk, InitializationResult, NotLoadedBecauseNoSrcDimensionValid, NotLoadedBecauseOfDstDimensionInvalid, AbstractDiligentForm, FlippingFloorSquareForm (+13 more)

### Community 102 - "Видимость порталов и аппаратные GL-запросы (PortalRenderInfo)"
Cohesion: 0.11
Nodes (3): PortalRenderInfo, Visibility, GlQueryObject

### Community 103 - "Сетевой транспорт RPC-пакетов Immersive Portals"
Cohesion: 0.22
Nodes (3): ImplRemoteProcedureCall, C2SRPCPayload, S2CRPCPayload

### Community 105 - "Документация архитектуры 0.6.0 и история релизов (README060NEW, changelog)"
Cohesion: 0.11
Nodes (32): Работа камер от третьего лица и модов анимации игрока через порталы (PortalCameraClip, FrameCameraInputs, MixinOptions_SeenFromOutside), Расширяемый реестр контрапций и сохранность механизмов при смене измерения в v0.7.0 (IplContraptions, IplPlotEntityTransit), Удары, использование и мгновенный визуальный срез сущностей сквозь порталы в v0.6.2 (CrossPortalPresence, CrossPortalEntityRenderer), changelog.md — Хронология релизов и технических исправлений (v0.5.2 – v0.7.0), Разделение темпоральных буферов и состояния шейдеров Iris для каждого портала в v0.6.2 (IrisViewContexts, IrisHistoryTargets, IrisPortalSurface), Физический пролёт и геометрический разрез частиц сквозь порталы в v0.7.0 (ParticleTeleportation, ClippedQuadConsumer), Цепочка захвата физического посоха через порталы и свёртка петель луча (IplGrabChain, IplBeamRouteSolver), Экранное и пирамидальное отсечение порталов и интеграция cave/entity culling с Sodium в v0.6.2 (PortalScreenCulling, PortalApertureSections) (+24 more)

### Community 106 - "Скрипты проверки шейдеров и таблицы импорта Windows DLL"
Cohesion: 0.08
Nodes (9): expand(), getRandomColor(), analyze(), fix(), Pe, load(), main(), save() (+1 more)

### Community 107 - "Основной рендерер порталов под шейдеры Iris (IrisPortalRenderer)"
Cohesion: 0.11
Nodes (4): IrisForegroundMask, IrisPortalRenderer, LayerView, Footprint

### Community 108 - "Выбор цели посохом через портал (IplStraddleStaffPick)"
Cohesion: 0.13
Nodes (4): IplStraddleStaffPick, PortalTarget, ProjectionHit, VisibleHit

### Community 109 - "Отрисовка каркасных линий и рамок жезла (WireRenderingHelper)"
Cohesion: 0.10
Nodes (3): WireRenderingHelper, ClippedQuadConsumer, Corner

### Community 110 - "IplModelAnchor"
Cohesion: 0.14
Nodes (6): IplDirectModel, IplModelAnchor, ModelBounds, IplModelCapture, IplModelRecorder, IplRouteMemory

### Community 111 - "Загрузчики и условия применения Mixin-плагинов"
Cohesion: 0.13
Nodes (3): IPCompatMixinPlugin, IPMixinPlugin, IPPeripheralMixinPlugin

### Community 114 - ".ip_broadcastMerged"
Cohesion: 0.09
Nodes (7): WorldInfoSender, MixinClientConnection, IEServerCommonPacketListenerImpl, MixinPlayerList, MixinPlayerList_P, MixinPlayerManager_MA, MixinPlayerList_Misc

### Community 116 - "Генератор парящих островов (NormalSkylandGenerator)"
Cohesion: 0.11
Nodes (4): NormalSkylandGenerator, IEChunkGenerator_AlternateDim, IENoiseGeneratorSettings, IENoiseRouterData

### Community 117 - "Область видимых секций рендера миров IP (ImmPtlViewArea)"
Cohesion: 0.12
Nodes (3): ImmPtlViewArea, Column, Preset

### Community 118 - "Нативные джойнты Sable и обновление якорей всех карт (joints.rs)"
Cohesion: 0.20
Nodes (20): AXES, Java_dev_ryanhcode_sable_physics_impl_rapier_Rapier3D_addFixedConstraint(), Java_dev_ryanhcode_sable_physics_impl_rapier_Rapier3D_addFreeConstraint(), Java_dev_ryanhcode_sable_physics_impl_rapier_Rapier3D_addGenericConstraint(), Java_dev_ryanhcode_sable_physics_impl_rapier_Rapier3D_addRotaryConstraint(), Java_dev_ryanhcode_sable_physics_impl_rapier_Rapier3D_getConstraintImpulses(), Java_dev_ryanhcode_sable_physics_impl_rapier_Rapier3D_isConstraintValid(), Java_dev_ryanhcode_sable_physics_impl_rapier_Rapier3D_lockConstraintAxes() (+12 more)

### Community 119 - "IrisHistoryTargets.java"
Cohesion: 0.05
Nodes (10): IEIrisNewWorldRenderingPipeline, IrisHistoryTargets, Buffer, History, Texture, AccessorIrisCenterDepthSampler, AccessorIrisRenderTargets, AccessorIrisShaderStorageBufferHolder (+2 more)

### Community 120 - "Управление уравнениями плоскостей среза (IplClipPlanes)"
Cohesion: 0.11
Nodes (5): IplClipPlanes, Pass, IplProgramBindHook, ProgramState, MixinIrisMatrixPrevious

### Community 121 - "Геометрическая плоскость и проекции точек (Plane)"
Cohesion: 0.05
Nodes (7): StaffClientHandlerAccessor, IECamera, IPConfigGUI, ScaleUtilsClient, McRemoteProcedureCall, McRemoteProcedureCallClient, MixinGui_Overlay

### Community 122 - "Лучевой поиск порталов (PortalUtils.raytracePortals)"
Cohesion: 0.08
Nodes (9): RectInvariant, FLIP_X, FLIP_X_ROTATE_180, FLIP_X_ROTATE_270, FLIP_X_ROTATE_90, IDENTITY, ROTATE_180, ROTATE_270 (+1 more)

### Community 126 - "IrisPortalBackdrop"
Cohesion: 0.11
Nodes (3): IrisPortalBackdrop, PortalTexture, Backdrop

### Community 127 - "Нативные кинематические коллайдеры контрапций (contraptions.rs)"
Cohesion: 0.15
Nodes (11): benchmark_find_collision_pairs(), setup_dummy_sable_handle_a(), setup_dummy_sable_handle_b(), setup_sphere(), get_kinematic_collider_info(), Java_dev_ryanhcode_sable_physics_impl_rapier_Rapier3D_addKinematicContraptionChunkSection(), Java_dev_ryanhcode_sable_physics_impl_rapier_Rapier3D_createKinematicContraption(), Java_dev_ryanhcode_sable_physics_impl_rapier_Rapier3D_removeKinematicContraption() (+3 more)

### Community 128 - "Документация и журнал изменений движка Rapier"
Cohesion: 0.13
Nodes (25): Rapier Core Physics Source Directory (src/), Rapier Repository Architecture Guide, Rapier Visual Testbed, Examples & Stress Benchmarks, Continuous Collision Detection (CCDSolver, Soft-CCD & Contact Skin), KinematicCharacterController, RaycastVehicle & PID Controllers, Backend-Agnostic DebugRenderPipeline, Rapier Engine Changelog (v0.2.0 – v0.31.0 & Unreleased), ImpulseJointSet, MultibodyJointSet & Inverse Kinematics (+17 more)

### Community 129 - "IntrinsicPortalGeneration"
Cohesion: 0.15
Nodes (3): MixinFlintAndSteelItem_CVB, IntrinsicPortalGeneration, PortalHelperForm

### Community 130 - "Доступ к хранилищу миров MinecraftServer"
Cohesion: 0.11
Nodes (3): IEMinecraftServer_Misc, IELevelStorageAccess_Misc, MixinMinecraftServer_Misc

### Community 131 - "Инжектор плоскостей среза в GLSL-шейдеры и Veil (IplClipShaderInjector)"
Cohesion: 0.13
Nodes (6): IplClipShaderInjector, Stage, GEOMETRY, TESSELLATION_EVALUATION, VERTEX, IplVeilShaderPreProcessor

### Community 132 - "Мост Sable и правка блоков на проекции (SableBridge, BlockManipulation)"
Cohesion: 0.16
Nodes (5): ServerGamePacketListenerMixin, BlockManipulationServer, Context, CrossPortalInteractionEvent, RemoteCallables

### Community 133 - "Режим совместимости рендера порталов с Iris"
Cohesion: 0.08
Nodes (3): IPIrisHelper, IrisCompatibilityPortalRenderer, RendererUsingFrameBuffer

### Community 135 - "Рендер порталов через трафарет буфера (RendererUsingStencil)"
Cohesion: 0.13
Nodes (3): PortalFogOverlay, Fog, RendererUsingStencil

### Community 136 - "Загрузчик 3D-мешей для коллайдеров Rapier (rapier3d-meshloader)"
Cohesion: 0.13
Nodes (16): load_from_path(), load_from_raw_mesh(), LoadedShape, MeshLoaderError, Io, MeshConverter, MeshConverter, Aabb (+8 more)

### Community 137 - "Pose"
Cohesion: 0.02
Nodes (36): PdController, PdErrors, PidController, MultibodyWorkspace, AxesMask, BodyStatus, RigidBodyAdditionalMassProps, Mass (+28 more)

### Community 138 - "Управление буферами трафарета в RenderTarget"
Cohesion: 0.08
Nodes (5): IEFrameBuffer, MixinMainTarget, MixinRenderTarget, GLResourceCache, GL30

### Community 139 - "CI-бенчмарки производительности Rapier"
Cohesion: 0.08
Nodes (25): BENCHBOT_AMQP_HOST, BENCHBOT_AMQP_PASS, BENCHBOT_AMQP_USER, BENCHBOT_AMQP_VHOST, BENCHBOT_HEAD_REF, BENCHBOT_OTHER_BACKENDS, BENCHBOT_SHA, BENCHBOT_TARGET_COMMIT (+17 more)

### Community 140 - "net.minecraft.network.protocol.common.custom.CustomPacketPayload"
Cohesion: 0.14
Nodes (5): ImmPtlConfigurationTask, PortalSyncPacket, Type, addDimensionList, mainDimensionList

### Community 141 - "Жёсткое соединение тел в Rapier (FixedJoint)"
Cohesion: 0.15
Nodes (12): LinkId, urdf_to_colliders(), urdf_to_joint(), urdf_to_pose(), urdf_to_rigid_body(), UrdfJoint, UrdfJointHandle, UrdfLink (+4 more)

### Community 143 - "net.minecraft.world.level.block.state.BlockState"
Cohesion: 0.06
Nodes (5): ClassicalForm, NetherPortalLikeForm, PortalPlaceholderBlock, DiligentNetherPortalForm, IntrinsicNetherPortalForm

### Community 144 - "Нативная фильтрация контактов по кускам в Rust (hooks.rs, LevelCollider)"
Cohesion: 0.11
Nodes (8): deep_ground_manifold_is_removed_only_from_source_not_image(), ipl_clip_disabled(), IPL_CLIP_DISABLED, IPL_CLIP_FIRST_DROP, neutralize_contact(), neutralized_contact_keeps_lane_but_loses_all_cached_impulses(), SablePhysicsHooks, ipl_contact_neutralized()

### Community 145 - "Задачи MyTask"
Cohesion: 0.08
Nodes (10): MyTask, MyTask, MyTask, MyTask, MyTask, MyTask, MyTask, MyTask (+2 more)

### Community 147 - "Настройка частоты солвера и воксельных коллайдеров (voxel_collider.rs)"
Cohesion: 0.18
Nodes (9): Java_dev_ryanhcode_sable_physics_impl_rapier_Rapier3D_configFrequencyAndDamping(), Java_dev_ryanhcode_sable_physics_impl_rapier_Rapier3D_configMinIslandSize(), Java_dev_ryanhcode_sable_physics_impl_rapier_Rapier3D_configSolverIterations(), JOINT_SPRING_DAMPING_RATIO, JOINT_SPRING_FREQUENCY, get_physics_state_mut(), Java_dev_ryanhcode_sable_physics_impl_rapier_Rapier3D_addVoxelColliderBox(), Java_dev_ryanhcode_sable_physics_impl_rapier_Rapier3D_clearVoxelColliderBoxes() (+1 more)

### Community 149 - "Контроллер интерфейса настройки Dimension Stack"
Cohesion: 0.13
Nodes (3): DimStackGuiController, DimStackGuiModel, DimStackScreen

### Community 150 - "EntityGetterProjectionMixin.java"
Cohesion: 0.09
Nodes (7): EntityGetterBridgeMixin, EntityGetterProjectionMixin, IEEntityTrackingSection, IESectionedEntityCache, IELevelEntityGetterAdapter, MixinEntitySection, MixinEntitySectionStorage

### Community 151 - "Итераторы арены объектов Rapier"
Cohesion: 0.18
Nodes (4): Drain<'_, T>, IntoIter<T>, Iter<'_, T>, IterMut<'_, T>

### Community 152 - "net.minecraft.world.entity.EntityType"
Cohesion: 0.11
Nodes (5): IPModMain, BreakableMirror, GlobalTrackedPortal, GeneralBreakablePortal, NetherPortalEntity

### Community 155 - "dev.ryanhcode.sable.sublevel.SubLevel"
Cohesion: 0.11
Nodes (4): Cache, Entry, FrameMemo, StraddleFrame

### Community 156 - "Таймлайн сессий (IplSessionTimeline)"
Cohesion: 0.33
Nodes (3): IplSessionTimeline, TimelineTest, Packet

### Community 157 - "Сериализация форм и колебательная анимация порталов"
Cohesion: 0.10
Nodes (3): RemoteCallables, PortalShapeSerialization, Serializer

### Community 159 - "Мост вызовов при активном моде Sodium (SodiumInterface)"
Cohesion: 0.11
Nodes (5): IESodiumWorldRenderer, MixinSodiumRenderSectionManager, IESodiumRenderSectionManager, OnSodiumPresent, SodiumRenderingContext

### Community 160 - "Ориентация камеры внутри прохода портала (PortalPassView)"
Cohesion: 0.18
Nodes (3): IECameraOrientation, PortalPassView, Frame

### Community 162 - "Рендер вида сквозь портал во фреймбуфер (WorldRenderInfo)"
Cohesion: 0.19
Nodes (3): GuiPortalScreen, Builder, IsometricParameters

### Community 164 - ".newGetRandomTriCompositeExpression"
Cohesion: 0.19
Nodes (5): CacheLoader<ChunkPos, RegionErrorTerrainGenerator>, TriNumFunction, TriToTriFuncCPS, RegionErrorTerrainGenerator, Composition

### Community 166 - "Стек измерений и загрузчики чанков (Dimension Stack)"
Cohesion: 0.14
Nodes (6): ChunkVisibility, PerformanceLevel, bad, good, medium, ServerPerformanceMonitor

### Community 169 - "Операции выборки и очистки арены Rapier"
Cohesion: 0.13
Nodes (7): DEFAULT_CAPACITY, Drain, Entry, Free, Occupied, Iter, IterMut

### Community 170 - "IplRouteFrame"
Cohesion: 0.22
Nodes (4): IplRouteFrame, IplRouteSolver, Boundary, Result

### Community 172 - "Кэши регионов и списков чанков Sodium для порталов"
Cohesion: 0.09
Nodes (4): MixinSodiumChunkRenderList, MixinSodiumRenderRegion, IESodiumRenderRegion, MixinPlayerChunkSender

### Community 173 - "Вспомогательная вёрстка экранов GUI (GuiHelper)"
Cohesion: 0.28
Nodes (4): GuiHelper, LayoutElement, LayoutFunc, Rect

### Community 175 - "Переезд корабля между измерениями и призрак (IplParentDimSync)"
Cohesion: 0.15
Nodes (4): RenderSectionAccessor, IplBlockEntityRenderScope, IplSubLevelBlockEntityPass, Flywheel

### Community 177 - "Быстрый обход блоков при поиске рамок порталов (FastBlockAccess)"
Cohesion: 0.12
Nodes (4): LevelChunkSectionAccessor, FastBlockAccess, FrameSearching, FrameSearchingFunc

### Community 178 - "Рукопожатие конфигурации при входе на сервер"
Cohesion: 0.18
Nodes (5): C2SConfigCompletePacket, ModVersion, S2CConfigStartPacket, GlobalPortalSyncPacket, TeleportPacket

### Community 179 - "Тени и поверхности порталов в Iris (IrisPortalSurface)"
Cohesion: 0.18
Nodes (3): IrisPortalSurface, ShadowCaster, MixinIrisShadowRenderer

### Community 181 - "Запись диапазонов квадов при сборке чанка (IplSectionRanges)"
Cohesion: 0.19
Nodes (4): BufferBuilderAccessor, IplSectionRanges, Layer, Recorder

### Community 185 - "Ленивые отображения списков и кортежи (Helper)"
Cohesion: 0.13
Nodes (5): Supplier<T>, Iterator<Tuple<A, B>>, Iterator<T>, AbstractList<B>, Iterator<S>

### Community 186 - "Разрезание и маршрутизация 3D-моделей через проёмы (IplRouteSolver)"
Cohesion: 0.17
Nodes (3): IplRouteCut, IplRouteOpening, IplRouteRect

### Community 187 - "net.minecraft.server.MinecraftServer"
Cohesion: 0.04
Nodes (15): BeforeRemovingDimensionEvent, ServerDimensionsLoadEvent, IplTimeline, MinecraftServerMixin, IplPlotEntityTransit, IplShipFlip, PendingHandoff, IplShipPortalAnchor (+7 more)

### Community 191 - "Плавное движение привязанных порталов на клиенте (IplClientShipPortalAnchor)"
Cohesion: 0.23
Nodes (3): IplClientShipPortalAnchor, ClientAnchor, RemoteCallables

### Community 192 - "Случайный выбор функций генератора мира хаоса"
Cohesion: 0.15
Nodes (6): ErrorTerrainComposition, FormulaGenerator, UniNumFunction, RandomSelector, Builder, SimpleBox

### Community 194 - "Виджет строки измерения в меню Dimension Stack"
Cohesion: 0.19
Nodes (5): DimEntryWidget, ArrowType, conflicting, enabled, none

### Community 195 - "Битовые маски групп столкновений Rapier (InteractionGroups)"
Cohesion: 0.22
Nodes (4): InteractionGroups, InteractionTestMode, And, Or

### Community 197 - "Прикрепление диапазонов квадов к MeshData"
Cohesion: 0.16
Nodes (3): Plan, Holder, Ranges

### Community 198 - "DimStackInfo"
Cohesion: 0.17
Nodes (7): DimensionStackAPI, DimensionCollectionCallback, DimensionStackPreUpdateCallback, DimensionStackPreUpdateEvent, DimStackEntry, DimStackInfo, PortalInfo

### Community 202 - "Группы карт измерений Атласа в нативах (ChartId, groups.rs)"
Cohesion: 0.33
Nodes (10): chart_bit(), image_group(), level_bit(), level_group(), MAX_CHART_BITS, rope_bit(), rope_group(), terrain_group() (+2 more)

### Community 203 - "Декодирование пакетов позиции игрока на проекции"
Cohesion: 0.16
Nodes (4): MovePlayerPacketMixin, IplEntityFrames, Attachment, MovePacketPosition

### Community 206 - "dev.ryanhcode.sable.companion.math.BoundingBox3dc"
Cohesion: 0.19
Nodes (3): IplStraddleCollisionClip, ClippedIterator, State

### Community 207 - "scene.rs"
Cohesion: 0.12
Nodes (13): chain_joint(), flexible_chain_resets_every_cache_and_preserves_configuration(), Java_ipl_sable_natives_IplRapierNatives_resetGroupJointImpulses(), missing_member_does_not_partially_mutate_the_chain(), reset_group(), rotated_ball_chain_stays_coherent_in_real_solver_steps(), ReportedCollision, ChartBuffers (+5 more)

### Community 208 - ".tellServerToInvoke"
Cohesion: 0.22
Nodes (7): ClientPortalWandPortalCopy, PlacementRequirement, Status, Status_PlacingPortal, Status_SelectPortal, WandUtil, RenderedPoint

### Community 210 - "Единые клиентские часы интерполяции всех измерений (IplSharedClock)"
Cohesion: 0.07
Nodes (15): IplSharedClock, Info, LATE, RESTART, RESUME, RUNNING, STOPPED, LevelInfo (+7 more)

### Community 211 - "Маршрутизация коллизий точек верёвок через проёмы (IplRopeRouting)"
Cohesion: 0.10
Nodes (3): IplRapierNatives, IplRopeRouting, Anchor

### Community 212 - "Поколоночный поиск блоков в объёме (BlockTraverse)"
Cohesion: 0.26
Nodes (4): BlockTraverse, BiIntFunc, IntFunc, TriIntFunc

### Community 213 - "CrossProduct"
Cohesion: 0.23
Nodes (6): CrossProduct, Real, T, Vector, Vector2<T>, Vector3<T>

### Community 215 - "MixinServerLevel.java"
Cohesion: 0.21
Nodes (4): IEServerEntityManager, IEServerWorld, MixinPersistentEntitySectionManager, MixinServerLevel

### Community 216 - "Модуль PortalWandItem (Mode)"
Cohesion: 0.20
Nodes (4): Mode, COPY_PORTAL, CREATE_PORTAL, DRAG_PORTAL

### Community 217 - "Юниформы плоскостей среза в ванильном ShaderInstance"
Cohesion: 0.20
Nodes (3): MixinSodiumShaderLoader, MixinEffectInstance, ShaderCodeTransformation

### Community 220 - "Модуль release (with)"
Cohesion: 0.18
Nodes (11): with, distribution, if-no-files-found, java-version, key, merge-multiple, name, path (+3 more)

### Community 221 - "Модуль FUNDING.yml"
Cohesion: 0.18
Nodes (10): community_bridge, custom, github, issuehunt, ko_fi, liberapay, open_collective, otechie (+2 more)

### Community 222 - "Модуль IplClientCommand"
Cohesion: 0.31
Nodes (5): IplClientCommand, PortalShadow, black, none, purple_glass

### Community 227 - "org.spongepowered.asm.mixin.injection.Inject"
Cohesion: 0.02
Nodes (32): FlywheelCompilationMixin, FlywheelEmbeddedEnvironmentMixin, FlywheelEngineOriginMixin, FlywheelVisualizationManagerMixin, GlStateManagerMixin, LocalPlayerMixin, MinecraftMixin, PocketRenderFrameMixin (+24 more)

### Community 228 - "Модуль fp_flags (DisableFloatingPointExceptionsFlags)"
Cohesion: 0.27
Nodes (4): DisableFloatingPointExceptionsFlags, feholdexcept(), fesetenv(), FlushToZeroDenormalsAreZeroFlags

### Community 229 - "Модуль release.yml"
Cohesion: 0.22
Nodes (9): needs, permissions, runs-on, timeout-minutes, jobs, jar, name, permissions (+1 more)

### Community 234 - "PortalRenderer"
Cohesion: 0.09
Nodes (3): PortalRenderer, PortalRenderingPredicateEvent, RendererDummy

### Community 235 - "IplShipFlip.java"
Cohesion: 0.09
Nodes (3): IplScenes, IplPerfDiagnostics, ChunkTicketManagerMixin

### Community 236 - "Модуль draft_release"
Cohesion: 0.22
Nodes (9): default, description, type, draft_release, on, push, workflow_dispatch, tags (+1 more)

### Community 243 - "Модуль release (natives)"
Cohesion: 0.25
Nodes (8): natives, arch, os, name, runs-on, strategy, timeout-minutes, matrix

### Community 247 - "DimIdSyncPacket"
Cohesion: 0.22
Nodes (3): ClientPayloadHandler, MiscNetworking, DimIdSyncPacket

### Community 248 - "Animated"
Cohesion: 0.29
Nodes (4): Animated, TimeSupplier, TimingFunction, TypeInfo

### Community 253 - "Модуль portal_wand (Immersive Portals Handheld Tool Ite)"
Cohesion: 0.32
Nodes (8): Command Stick Item Texture (command_stick.png), Portal Wand Item Texture (portal_wand.png), Immersive Portals Handheld Tool Item Textures, Overworld Dimension Stack Icon (overworld.png), Vanilla Dimension Stack Preview Icons, The End Dimension Stack Icon (the_end.png), The Nether Dimension Stack Icon (the_nether.png), Immersive Portals Mod Icon (icon.png)

### Community 256 - "Модуль release (steps)"
Cohesion: 0.38
Nodes (7): steps, steps, id, if, name, run, uses

### Community 262 - "Модуль opencode (graphify)"
Cohesion: 0.29
Nodes (6): command, enabled, type, mcp, graphify, $schema

### Community 268 - "Модуль arena (.into_iter())"
Cohesion: 0.40
Nodes (3): &'a Arena<T>, &'a mut Arena<T>, IntoIter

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

### Community 280 - "NetherPortalMode"
Cohesion: 0.40
Nodes (5): NetherPortalMode, adaptive, disabled, normal, vanilla

### Community 281 - "Модуль IPGlobal (RenderMode)"
Cohesion: 0.40
Nodes (5): RenderMode, compatibility, debug, none, normal

### Community 285 - "Модуль release (env)"
Cohesion: 0.50
Nodes (4): GH_TOKEN, JAR, VERSION, env

### Community 287 - "Модуль build-cross.sh"
Cohesion: 0.67
Nodes (3): host_path(), MSYS_NO_PATHCONV, build-cross.sh script

### Community 296 - "MixinCreateWorldScreen_CVB.java"
Cohesion: 0.14
Nodes (3): IECreateWorldScreen, MixinCreateWorldScreen_CVB, MixinCreateWorldScreenMoreTab_CVB

## Knowledge Gaps
- **224 isolated node(s):** `ParallelSolverConstraints<TwoBodyConstraint>`, `NoImpacts`, `IslandManager`, `None`, `SubtreeOptimizer` (+219 more)
  These have ≤1 connection - possible missing edges or undocumented components. (Counts symbols only; 1704 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **166 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Portal` connect `Portal` to `Helper`, `Вспомогательные структуры и диагностика IPSable`, `Клиентский рендер порталов и телепортация IP`, `Матрицы камеры и обёртки рендера (GameRenderer, Staff)`, `.generateScaledViewEndPortal`, `Состояние портала и динамическая телепортация`, `net.minecraft.world.level.Level`, `Геометрические формы порталов (PortalShape, Box, Rectangular)`, `Анимации движения и вращения порталов (NormalAnimation)`, `Серверная телепортация игроков и сущностей`, `net.minecraft.world.entity.player.Player`, `ClientLevel`, `com.llamalad7.mixinextras.injector.wrapoperation.Operation`, `org.spongepowered.asm.mixin.Shadow`, `Команды управления порталами и кораблями (/portal, /ipxsable)`, `ChunkLoader`, `net.minecraft.world.entity.Entity`, `Дерево проекций и карта поз (IplProjectionTree)`, `IplOpening`, `Кватернионы и привязка порталов к кораблям (IplShipPortalAnchor)`, `Синхронизация клиентских миров и пакетов верёвок`, `ClientSubLevel`, `Луч посоха Sable через цепочки порталов (IplStaffBeamRoutes)`, `NBT-сериализация меток кусков и сессий`, `SableBridge`, `Рейкасты и захват посохом сквозь проекции (IplProjectionRaycast)`, `Драйверы анимации углов портала (PortalAnimation)`, `Контексты рендера шейдеров Iris в порталах (IrisViewContexts)`, `Контроллер перехода, сцены Атласа и JNI-мост (IplTransitController)`, `PortalAPI`, `Сессии проекций в Атласе и выбор флипа (IplAtlasStraddleSession)`, `Черновое построение портала жезлом (ProtoPortal)`, `Жизненный цикл сессий и пути порталов (IplSessionLifecycle)`, `Разрушаемые и Незер-порталы (BreakablePortalEntity)`, `Перенос частиц сквозь порталы (ParticleTeleportation)`, `Чтение и декодирование NBT-данных порталов`, `Отсечение невидимых зон за порталом (FrustumCuller)`, `Клиентское хранилище сессий и куски призрака (IplStraddleSessionStore)`, `org.slf4j.Logger`, `net.minecraft.core.Direction`, `Серверный трекинг чанков через порталы и жезл порталов`, `IplGrabChain.java`, `org.joml.Vector3d`, `Видимость порталов и аппаратные GL-запросы (PortalRenderInfo)`, `Основной рендерер порталов под шейдеры Iris (IrisPortalRenderer)`, `Выбор цели посохом через портал (IplStraddleStaffPick)`, `Отрисовка каркасных линий и рамок жезла (WireRenderingHelper)`, `Экранное отсечение и секции апертуры портала (PortalScreenCulling)`, `Геометрическая плоскость и проекции точек (Plane)`, `Лучевой поиск порталов (PortalUtils.raytracePortals)`, `IrisPortalBackdrop`, `Режим совместимости рендера порталов с Iris`, `Рендер порталов через трафарет буфера (RendererUsingStencil)`, `Адаптация окклюзии чанков Sodium к порталам`, `net.minecraft.world.level.block.state.BlockState`, `net.minecraft.world.entity.EntityType`, `dev.ryanhcode.sable.sublevel.SubLevel`, `Ближняя плоскость отсечения перед порталом (FrontClipping, IplPieceClip)`, `Рендер вида сквозь портал во фреймбуфер (WorldRenderInfo)`, `Стек измерений и загрузчики чанков (Dimension Stack)`, `Экспериментальный рендерер порталов для Iris`, `Тени и поверхности порталов в Iris (IrisPortalSurface)`, `SectionPos`, `net.minecraft.server.MinecraftServer`, `Плавное движение привязанных порталов на клиенте (IplClientShipPortalAnchor)`, `Поддержка масштабирования сущностей Pehkui (ScaleUtils)`, `Автопривязка Незер-порталов на борту кораблей (IplShipNetherPortal)`, `.render`, `Отладочный режим отрисовки порталов (RendererDebug)`, `.tellServerToInvoke`, `PortalRenderer`, `IplShipFlip.java`, `Поворот и смещение камеры в портале (MixinCamera)`, `.findEntitiesRough`, `Модуль CrossPortalPresence.java`, `MixinEntity_U.java`, `PortalUtils`, `PortalApertureSections`, `Mesh2D`, `Vec2d`?**
  _High betweenness centrality (0.107) - this node is a cross-community bridge._
- **What connects `ParallelSolverConstraints<TwoBodyConstraint>`, `NoImpacts`, `IslandManager` to the rest of the system?**
  _224 weakly-connected nodes found - possible documentation gaps or missing edges._
- **Should `Ядро геометрии и узкой фазы Rapier (ColliderSet, NarrowPhase)` be split into smaller, more focused modules?**
  _Cohesion score 0.015148534330120008 - nodes in this community are weakly interconnected._
- **Why does `Real` connect `Коллайдеры, верёвочные связи и транспорт Rapier` to `Ядро геометрии и узкой фазы Rapier (ColliderSet, NarrowPhase)`, `Математика вращений и трения контактов Rapier`, `SolverBodies`, `Pose`, `Шарниры, оси и моторы Rapier (GenericJoint)`, `Жёсткое соединение тел в Rapier (FixedJoint)`, `Многозвенные механизмы и инверсная кинематика Rapier (Multibody)`, `Твёрдые тела, плавучесть и CCD в Rapier (RigidBody)`, `Пайплайн пространственных запросов и контроллер персонажа Rapier`, `Нативная фильтрация контактов по кускам в Rust (hooks.rs, LevelCollider)`, `Построители ограничений джойнтов солвера Rapier`, `Настройка частоты солвера и воксельных коллайдеров (voxel_collider.rs)`, `PrismaticJoint`, `Корневой JNI-интерфейс нативной библиотеки Rapier (lib.rs)`, `Нативное расширение кусков и апертур ABI 10 (ipl_ext.rs)`, `scene.rs`, `Сцены физики и активные воксельные коллайдеры (scene.rs)`, `CrossProduct`, `Нативная симуляция верёвок Sable в Rapier (rope.rs)`, `Отладочный рендер физической сцены Rapier`, `Штифтово-пазовый шарнир Rapier (PinSlotJoint)`, `Модуль boxes.rs`, `Нативные джойнты Sable и обновление якорей всех карт (joints.rs)`, `Нативные кинематические коллайдеры контрапций (contraptions.rs)`?**
  _High betweenness centrality (0.107) - this node is a cross-community bridge._
- **Should `Helper` be split into smaller, more focused modules?**
  _Cohesion score 0.01899964651820431 - nodes in this community are weakly interconnected._
- **Why does `Vec3` connect `Геометрические формы порталов (PortalShape, Box, Rectangular)` to `Helper`, `Вспомогательные структуры и диагностика IPSable`, `Клиентский рендер порталов и телепортация IP`, `org.spongepowered.asm.mixin.Pseudo`, `Матрицы камеры и обёртки рендера (GameRenderer, Staff)`, `.generateScaledViewEndPortal`, `Состояние портала и динамическая телепортация`, `net.minecraft.world.level.Level`, `Анимации движения и вращения порталов (NormalAnimation)`, `Серверная телепортация игроков и сущностей`, `net.minecraft.world.entity.player.Player`, `ClientLevel`, `com.llamalad7.mixinextras.injector.wrapoperation.Operation`, `org.spongepowered.asm.mixin.Shadow`, `Команды управления порталами и кораблями (/portal, /ipxsable)`, `Дерево проекций корабля и запросы по кускам (IplProjectionTree)`, `ChunkLoader`, `Маршрутизация моделей блок-сущностей и перехват Flywheel`, `Целочисленные коробки и поиск рамок Незер-портала (IntBox)`, `Порталы мирового зацикливания (WorldWrappingPortal)`, `net.minecraft.world.entity.Entity`, `Дерево проекций и карта поз (IplProjectionTree)`, `IplOpening`, `Кватернионы и привязка порталов к кораблям (IplShipPortalAnchor)`, `IplParentDimSync`, `ClientSubLevel`, `net.minecraft.client.renderer.RenderType`, `Луч посоха Sable через цепочки порталов (IplStaffBeamRoutes)`, `NBT-сериализация меток кусков и сессий`, `SableBridge`, `Рейкасты и захват посохом сквозь проекции (IplProjectionRaycast)`, `Драйверы анимации углов портала (PortalAnimation)`, `Ортогональные повороты сетки блоков (AARotation, IntMatrix3)`, `Portal`, `Маршрутизация плотов между измерениями и масштаб Pocket Sized`, `PortalAPI`, `Сессии проекций в Атласе и выбор флипа (IplAtlasStraddleSession)`, `Черновое построение портала жезлом (ProtoPortal)`, `Перенос частиц сквозь порталы (ParticleTeleportation)`, `ImmPtlNetworkConfig.java`, `Чтение и декодирование NBT-данных порталов`, `Отсечение невидимых зон за порталом (FrustumCuller)`, `Миксины пайплайна Rapier3D и перехват констрейнтов`, `org.slf4j.Logger`, `net.minecraft.core.Direction`, `Серверный трекинг чанков через порталы и жезл порталов`, `IplGrabChain.java`, `net.minecraft.world.level.BlockGetter`, `org.joml.Vector3d`, `Аксессоры часов интерполяции, луча посоха и масс`, `net.minecraft.server.level.ServerLevel`, `Видимость порталов и аппаратные GL-запросы (PortalRenderInfo)`, `Выбор цели посохом через портал (IplStraddleStaffPick)`, `Отрисовка каркасных линий и рамок жезла (WireRenderingHelper)`, `IplModelAnchor`, `Клиентские отладочные команды и стартовые уведомления`, `.ip_broadcastMerged`, `Экранное отсечение и секции апертуры портала (PortalScreenCulling)`, `Управление уравнениями плоскостей среза (IplClipPlanes)`, `Геометрическая плоскость и проекции точек (Plane)`, `Лучевой поиск порталов (PortalUtils.raytracePortals)`, `Индикатор загрузки чанков в портале (LoadingIndicatorEntity)`, `Режим совместимости рендера порталов с Iris`, `Рендер порталов через трафарет буфера (RendererUsingStencil)`, `net.minecraft.network.protocol.common.custom.CustomPacketPayload`, `Адаптация окклюзии чанков Sodium к порталам`, `net.minecraft.world.level.block.state.BlockState`, `net.minecraft.world.entity.EntityType`, `dev.ryanhcode.sable.sublevel.SubLevel`, `Сериализация форм и колебательная анимация порталов`, `Ближняя плоскость отсечения перед порталом (FrontClipping, IplPieceClip)`, `Рендер вида сквозь портал во фреймбуфер (WorldRenderInfo)`, `Стек измерений и загрузчики чанков (Dimension Stack)`, `ProtoPortalSide`, `Переезд корабля между измерениями и призрак (IplParentDimSync)`, `Рукопожатие конфигурации при входе на сервер`, `Тени и поверхности порталов в Iris (IrisPortalSurface)`, `StraddleMapping`, `SectionPos`, `net.minecraft.server.MinecraftServer`, `Плавное движение привязанных порталов на клиенте (IplClientShipPortalAnchor)`, `Виджет строки измерения в меню Dimension Stack`, `.render`, `Декодирование пакетов позиции игрока на проекции`, `.tellServerToInvoke`, `Единые клиентские часы интерполяции всех измерений (IplSharedClock)`, `Маршрутизация коллизий точек верёвок через проёмы (IplRopeRouting)`, `Модуль GeometryUtil`, `org.spongepowered.asm.mixin.injection.Inject`, `ClientPortalWandPortalCreation`, `PortalRenderer`, `IplShipFlip.java`, `Поворот и смещение камеры в портале (MixinCamera)`, `Animated`, `Модуль CloudContext`, `MixinServerPlayer.java`, `.findEntitiesRough`, `Модуль CrossPortalPresence.java`, `PortalUtils`, `PortalApertureSections`, `MixinClipContext`, `Vec2d`, `IplRoutedModel`?**
  _High betweenness centrality (0.098) - this node is a cross-community bridge._
- **Should `Математика вращений и трения контактов Rapier` be split into smaller, more focused modules?**
  _Cohesion score 0.02242674283296308 - nodes in this community are weakly interconnected._