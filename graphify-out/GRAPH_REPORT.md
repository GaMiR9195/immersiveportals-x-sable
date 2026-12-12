# Graph Report - ipsable-tests2  (2026-12-11)

## Corpus Check
- cluster-only mode — file stats not available

## Summary
- 12802 nodes · 47340 edges · 335 communities (192 shown, 143 thin omitted)
- Extraction: 94% EXTRACTED · 6% INFERRED · 0% AMBIGUOUS · INFERRED: 2645 edges (avg confidence: 0.82)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `1dac792c`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- Ядро геометрии и узкой фазы Rapier (ColliderSet, NarrowPhase)
- Базовые утилиты и ядро Immersive Portals (Helper, McHelper)
- Математика вращений и трения контактов Rapier
- Вспомогательные структуры и диагностика IPSable
- Миксины клиента, сети и отладки
- Островной солвер и ограничения контактов Rapier
- Клиентский рендер порталов и телепортация IP
- Коллайдеры, верёвочные связи и транспорт Rapier
- Клиентские хуки Minecraft, сети и частиц
- Шарниры, оси и моторы Rapier (GenericJoint)
- Матрицы камеры и обёртки рендера (GameRenderer, Staff)
- Сущность портала, зеркала и флип корабля (Portal, IplShipFlip)
- Состояние портала и динамическая телепортация
- Многозвенные механизмы и инверсная кинематика Rapier (Multibody)
- Управление измерениями и глобальные порталы IP
- Твёрдые тела, плавучесть и CCD в Rapier (RigidBody)
- Пайплайн пространственных запросов и контроллер персонажа Rapier
- Геометрические формы порталов (PortalShape, Box, Rectangular)
- Серверный трекинг чанков через порталы и жезл порталов
- Построители ограничений джойнтов солвера Rapier
- Перенаправление сетевых пакетов по измерениям (PacketRedirection)
- Стек измерений (DimStack)
- Анимации движения и вращения порталов (NormalAnimation)
- Серверная телепортация игроков и сущностей
- Предметы-инструменты IP и периферия (PortalWandItem)
- Загрузка клиентских миров (ClientWorldLoader)
- Хуки взаимодействия игрока с блоками и освещения Flywheel
- Коллизии сущностей на границе портала (PortalCollisionHandler)
- Команды управления порталами и кораблями (/portal, /ipxsable)
- Дерево проекций корабля и запросы по кускам (IplProjectionTree)
- Стек измерений и загрузчики чанков (Dimension Stack)
- Маршрутизация моделей блок-сущностей и перехват Flywheel
- Граф взаимодействий коллайдеров Rapier (InteractionGraph)
- Целочисленные коробки и поиск рамок Незер-портала (IntBox)
- Порталы мирового зацикливания (WorldWrappingPortal)
- Реестр и рендер контрапций Create на кораблях (IplContraptions)
- Трекеры сущностей и карты чанков сервера (MixinTrackedEntity)
- Дерево проекций и карта поз (IplProjectionTree)
- Разрезание и маршрутизация 3D-моделей через проёмы (IplRouteSolver)
- Кватернионы и привязка порталов к кораблям (IplShipPortalAnchor)
- Синхронизация клиентских миров и пакетов верёвок
- Переезд корабля между измерениями и призрак (IplParentDimSync)
- Отображение поз проекций корабля (IplStraddlePoseMap)
- Проходы отрисовки проекций и трекинг кораблей (LevelRendererProjection)
- Триангуляция 2D-сеток формы портала (Mesh2D)
- Луч посоха Sable через цепочки порталов (IplStaffBeamRoutes)
- NBT-сериализация меток кусков и сессий
- Повоксельная карта кусков и материал контрапций (IplPieceMap)
- Мост Sable и правка блоков на проекции (SableBridge, BlockManipulation)
- Рейкасты и захват посохом сквозь проекции (IplProjectionRaycast)
- Драйверы анимации углов портала (PortalAnimation)
- Коллайдер мира в Rust (LevelCollider)
- Контексты рендера шейдеров Iris в порталах (IrisViewContexts)
- Ортогональные повороты сетки блоков (AARotation, IntMatrix3)
- Форма и границы портала (PortalLike)
- Маршрутизация плотов между измерениями и масштаб Pocket Sized
- CI-пайплайны сборки и публикации Rapier
- Контроллер перехода, сцены Атласа и JNI-мост (IplTransitController)
- Перетаскивание корабля посохом через портал (StaffDragSession)
- Сопоставление блочных рамок кастомных порталов (BlockPortalShape)
- Билеты загрузки чанков и отладочные команды IP (ImmPtlChunkTickets)
- Коллизии сущностей с порталами (CollisionHelper)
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
- Формы и триггеры генерации кастомных порталов (PortalGenForm)
- Геометрия апертур и разбиение формы контрапции (IplContraptionShape)
- Нативное расширение кусков и апертур ABI 10 (ipl_ext.rs)
- Клиентские события и сеть IP
- Генераторы чанков альтернативных измерений (DelegatedChunkGenerator)
- Чтение и декодирование NBT-данных порталов
- Диспетчер пар столкновений кораблей и террайна (dispatcher.rs)
- Проверка версии и несовместимых модов
- Сцены физики и активные воксельные коллайдеры (scene.rs)
- Отрисовка секций корабля по кускам (IplPieceRender)
- Отсечение невидимых зон за порталом (FrustumCuller)
- Октодерево воксельного коллайдера Marten (SubLevelOctree)
- Миксины пайплайна Rapier3D и перехват констрейнтов
- Нативная симуляция верёвок Sable в Rapier (rope.rs)
- Отладочный рендер физической сцены Rapier
- Клиентское хранилище сессий и куски призрака (IplStraddleSessionStore)
- Компиляция секций чанков и диспетчеры уровней (SectionCompilerMixin)
- Хуки привязки GL-шейдеров и диагностика клипа (IplProgramBindHook)
- Интеграция смены гравитации (GravityChangerInterface)
- Парсеры аргументов команд порталов
- Цепочка захвата посоха при флипе корабля (IplGrabChain)
- Поворот и смещение камеры в портале (MixinCamera)
- Юниформы плоскостей среза в ванильном ShaderInstance
- Синхронизация карт верёвок и совместимость с Sodium
- Штифтово-пазовый шарнир Rapier (PinSlotJoint)
- Аксессоры часов интерполяции, луча посоха и масс
- Предикаты блоков для форм генерации порталов
- Видимость порталов и аппаратные GL-запросы (PortalRenderInfo)
- Сетевой транспорт RPC-пакетов Immersive Portals
- Синхронизация реестра измерений по сети (DimIdSyncPacket)
- Документация архитектуры 0.6.0 и история релизов (README060NEW, changelog)
- Скрипты проверки шейдеров и таблицы импорта Windows DLL
- Основной рендерер порталов под шейдеры Iris (IrisPortalRenderer)
- Выбор цели посохом через портал (IplStraddleStaffPick)
- Отрисовка каркасных линий и рамок жезла (WireRenderingHelper)
- Якоря и меж-кадровая память маршрутов моделей (IplRouteMemory)
- Загрузчики и условия применения Mixin-плагинов
- Клиентские отладочные команды и стартовые уведомления
- Форматирование NBT-информации о порталах в чат
- Кэш проходов проекций и проверка фрустума (IplStraddleRenderCache)
- Экранное отсечение и секции апертуры портала (PortalScreenCulling)
- Генератор парящих островов (NormalSkylandGenerator)
- Область видимых секций рендера миров IP (ImmPtlViewArea)
- Нативные джойнты Sable и обновление якорей всех карт (joints.rs)
- Сохранение буферов истории кадра Iris (IrisHistoryTargets)
- Управление уравнениями плоскостей среза (IplClipPlanes)
- Геометрическая плоскость и проекции точек (Plane)
- Лучевой поиск порталов (PortalUtils.raytracePortals)
- Индикатор загрузки чанков в портале (LoadingIndicatorEntity)
- Менеджер дистанции загрузки чанков сервера (IEDistanceManager)
- Поколенческая арена индексов Rapier (Arena)
- Тени и поверхности порталов в Iris (IrisPortalSurface)
- Нативные кинематические коллайдеры контрапций (contraptions.rs)
- Документация и журнал изменений движка Rapier
- Формы зажигания порталов и блок-помощник (NetherPortalLikeForm)
- Доступ к хранилищу миров MinecraftServer
- Инжектор плоскостей среза в GLSL-шейдеры и Veil (IplClipShaderInjector)
- Интеграция с конвейером рендера Iris (IEIrisNewWorldRenderingPipeline)
- Режим совместимости рендера порталов с Iris
- Клиентская карта загруженных чанков IP (ImmPtlClientChunkMap)
- Рендер порталов через трафарет буфера (RendererUsingStencil)
- Загрузчик 3D-мешей для коллайдеров Rapier (rapier3d-meshloader)
- Жёсткое соединение тел в Rapier (FixedJoint)
- Управление буферами трафарета в RenderTarget
- CI-бенчмарки производительности Rapier
- Рукопожатие конфигурации при входе на сервер
- Рендер порталов через отдельный фреймбуфер (RendererUsingFrameBuffer)
- Адаптация окклюзии чанков Sodium к порталам
- Ускоренный поиск обсидиановых рамок Незер-порталов
- Нативная фильтрация контактов по кускам в Rust (hooks.rs, LevelCollider)
- Задачи MyTask
- Мониторинг сборщика мусора и памяти клиента (GcMonitor)
- Настройка частоты солвера и воксельных коллайдеров (voxel_collider.rs)
- Командные палочки отладки и управления (CommandStickItem)
- Контроллер интерфейса настройки Dimension Stack
- Хранилище секций сущностей для быстрого поиска
- Итераторы арены объектов Rapier
- Перенос корабля между измерениями (IplParentDimSync)
- Сетевые кадры координат игроков на проекциях (IplEntityFrames)
- Поиск сущностей и контакты с блоками на проекциях (IplProjectionEntities)
- Утилиты отрисовки фреймбуферов на экран (MyRenderHelper)
- Таймлайн сессий (IplSessionTimeline)
- Сериализация форм и колебательная анимация порталов
- Мост вызовов при активном моде Iris (IrisInterface)
- Мост вызовов при активном моде Sodium (SodiumInterface)
- Ориентация камеры внутри прохода портала (PortalPassView)
- Ближняя плоскость отсечения перед порталом (FrontClipping, IplPieceClip)
- Рендер вида сквозь портал во фреймбуфер (WorldRenderInfo)
- Отрисовка сущностей на границе портала (CrossPortalEntityRenderer)
- Процедурный генератор формул хаотичного ландшафта
- Генератор мира ошибок и хаоса (ErrorTerrainGenerator)
- Материал контрапций (IplContraptionMaterial)
- SIMD-изометрии и векторная математика Rapier
- Быстрое хранение блочной формы портала (FastBlockPortalShape)
- Операции выборки и очистки арены Rapier
- Менеджер датапаков кастомной генерации порталов
- Пружинные соединения тел в Rapier (SpringJoint)
- Кэши регионов и списков чанков Sodium для порталов
- Вспомогательная вёрстка экранов GUI (GuiHelper)
- Точка входа мода для NeoForge (IPModEntry)
- Миксин конвейера Rapier и связи (RapierPipelineMixin)
- Экспериментальный рендерер порталов для Iris
- Быстрый обход блоков при поиске рамок порталов (FastBlockAccess)
- Решение контактных ограничений Rapier
- Кэш ресурсов OpenGL
- Ограниченный логгер
- Запись диапазонов квадов при сборке чанка (IplSectionRanges)
- Топология рёбер маршрутизируемых 3D-моделей (IplRouteTopology)
- Поиск видимых секций чанков через проём портала
- Счётчики профилирования физического шага Rapier
- Ленивые отображения списков и кортежи (Helper)
- Граф связанных кораблей и якорей к миру (IplLinks)
- Сетевая рассылка сессий и дельт меток кусков (IplStraddleSessionSync)
- Очередь подписок на внутренние события Rapier (PubSub)
- SIMD-кватернионы вращения в солвере Rapier
- Источник биомов для альтернативных измерений (ChaosBiomeSource)
- Плавное движение привязанных порталов на клиенте (IplClientShipPortalAnchor)
- Случайный выбор функций генератора мира хаоса
- Доступ к секциям рендера чанков (IERenderSection)
- Виджет строки измерения в меню Dimension Stack
- Битовые маски групп столкновений Rapier (InteractionGroups)
- Поддержка масштабирования сущностей Pehkui (ScaleUtils)
- Прикрепление диапазонов квадов к MeshData
- Экран настройки стека измерений (DimStackScreen)
- Автопривязка Незер-порталов на борту кораблей (IplShipNetherPortal)
- Адаптер поиска сущностей в мире
- Векторные срезы скоростей тел в солвере Rapier
- Группы карт измерений Атласа в нативах (ChartId, groups.rs)
- Декодирование пакетов позиции игрока на проекции
- Отладочный режим отрисовки порталов (RendererDebug)
- Разбиение треугольников 2D-геометрии порталов
- Фильтры исключения тел в запросах Rapier (QueryFilter)
- Сброс накопленных импульсов джойнтов при флипе (joint_transit.rs)
- Расширение телепортации для особых сущностей (Эндер-дракон)
- Кэш планов отрисовки кусков в VertexBuffer
- Единые клиентские часы интерполяции всех измерений (IplSharedClock)
- Маршрутизация коллизий точек верёвок через проёмы (IplRopeRouting)
- Поколоночный поиск блоков в объёме (BlockTraverse)
- Сохранение параметров камеры для проходов кадра
- Список измерений в GUI-виджете (DimListWidget)
- Интерфейс Iris
- Модуль PortalWandItem (Mode)
- Модуль IrisPortalBackdrop
- Модуль GeometryUtil
- Модуль IplLevelRenderDispatcher
- Модуль release (with)
- Модуль FUNDING.yml
- Модуль IplClientCommand
- Модуль StableClientTimer (.update())
- Модуль SelectDimensionScreen (DimStackEntry)
- Модуль QuadTree
- Модуль IplClipUniformPatcher
- Миксины Sable, Flywheel и Create
- Модуль fp_flags (DisableFloatingPointExceptionsFlags)
- Модуль release.yml
- Модуль NormalSkylandGenerator (net.minecraft.world.level.levelgen.)
- Модуль modified_objects (ModifiedObjects<Handle, Object>)
- Модуль integration_parameters (SpringCoefficients<N>)
- Описания ограничений параллельного солвера
- Модуль RendererDummy
- Сцены Атласа (IplScenes)
- Модуль draft_release
- Модуль boxes.rs
- Модуль IplOutlineBuffer
- Анимация портала по умолчанию
- Модуль IplFrameKey
- Клиентский кэш чанков (O_OClient)
- Модуль release (natives)
- Модуль Timer
- Модуль CloudGeometryCache
- Сигналы и подписки (Signal)
- Модуль CloudContext
- Модуль IPOuterClientMisc
- Модуль KeyedTaskList
- Модуль ObjectBuffer
- Модуль portal_wand (Immersive Portals Handheld Tool Ite)
- Модуль solver_counters (SolverCounters)
- Модуль release (steps)
- Модуль collision_detection_counters (CollisionDetectionCounters)
- Модуль DimStackEntryEditScreen
- Модуль CrossPortalPresence.java
- Модуль opencode (graphify)
- Анимации порталов
- Модуль ccd_counters (CCDCounters)
- Модуль stages_counters (StagesCounters)
- Модуль arena (.into_iter())
- Модуль IplStaffPortalBeamStage.java
- Модуль IPGlobal (EndPortalMode)
- Модуль skyland (Immersive Portals Alternate Dimensi)
- Модуль FlywheelStorageAccessor.java
- Модуль run-ci-checks.sh
- Модуль Cargo (rapier3d)
- Модуль ProgramBindTest (.main())
- Модуль ExampleGuiPortalRendering (GuiPortalScreen)
- Глобальные настройки IP (IPGlobal)
- Модуль IPGlobal (RenderMode)
- 2D-геометрия и срезы (Mesh2D)
- Модуль IplClipEquationCache
- Модуль release (env)
- Модуль build-cross.sh
- Модуль counters/mod.rs
- Модуль interaction_groups (Group)
- Модуль LevelChunkSectionAccessor (net.minecraft.world.level.chunk.Lev)
- Модуль Helper (.mapReduce())
- Модуль ChangeAccumulator
- Модуль graph (EdgeReference<'_, E>)
- Модуль IECreateWorldScreen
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

## God Nodes (most connected - your core abstractions)
1. `Vec3` - 882 edges
2. `Portal` - 783 edges
3. `Nullable` - 578 edges
4. `Real` - 466 edges
5. `Nullable` - 218 edges
6. `Nullable` - 218 edges
7. `CompoundTag` - 209 edges
8. `Helper` - 208 edges
9. `ClientLevel` - 205 edges
10. `RigidBodySet` - 180 edges

## Surprising Connections (you probably didn't know these)
- `Attachment` --references--> `Vec3`  [EXTRACTED]
  src/main/java/ipl/sable/transit/IplEntityFrames.java → tests/pieces/fixtures/net/minecraft/world/phys/Vec3.java
- `BodyPoint` --references--> `Vec3`  [EXTRACTED]
  src/main/java/ipl/sable/client/IplStaffBeamRoutes.java → tests/pieces/fixtures/net/minecraft/world/phys/Vec3.java
- `BodyPoint` --references--> `ClientSubLevel`  [EXTRACTED]
  src/main/java/ipl/sable/client/IplStaffBeamRoutes.java → tests/render/fixtures/dev/ryanhcode/sable/sublevel/ClientSubLevel.java
- `FlipChoice` --references--> `Nullable`  [EXTRACTED]
  src/main/java/ipl/sable/transit/IplPieceTracker.java → tests/gl/fixtures/org/jetbrains/annotations/Nullable.java
- `Frame` --references--> `Nullable`  [EXTRACTED]
  src/main/java/ipl/sable/transit/IplContraptionCollision.java → tests/gl/fixtures/org/jetbrains/annotations/Nullable.java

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

## Communities (335 total, 143 thin omitted)

### Community 0 - "Ядро геометрии и узкой фазы Rapier (ColliderSet, NarrowPhase)"
Cohesion: 0.02
Nodes (83): CCDSolver, pair_filtered_out_by_hooks(), PredictedImpacts, Impacts, ImpactsAfterEndTime, NoImpacts, TOIEntry, IslandManager (+75 more)

### Community 1 - "Базовые утилиты и ядро Immersive Portals (Helper, McHelper)"
Cohesion: 0.03
Nodes (8): GravityChangerInterface, IEServerPlayNetworkHandler, ServerTaskList, Helper, BoxEdgeConsumer, IntObjectConsumer, MiscHelper, LongBlockPos

### Community 2 - "Математика вращений и трения контактов Rapier"
Cohesion: 0.02
Nodes (60): Index, Coarena<T>, SimdVector, SdpMatrix3<Real>, CopySign, N, Real, SimdReal (+52 more)

### Community 3 - "Вспомогательные структуры и диагностика IPSable"
Cohesion: 0.03
Nodes (18): DimensionEvents, CLIENT_WORLD_LOAD_EVENT, IplPlotChunkRouting, IplPerfDiagnostics, StaffClientHandlerAccessor, IplVeilCompat, IplApertureGrace, IEClientWorld (+10 more)

### Community 4 - "Миксины клиента, сети и отладки"
Cohesion: 0.02
Nodes (45): ClientLevelMixin, RenderSectionAccessor, SectionOcclusionGraphAccessor, SubLevelRendererMixin, ProjectileMixin, IEIrisShadowRenderTargets, MixinIrisIris, MixinIrisShadowRenderTargets (+37 more)

### Community 5 - "Островной солвер и ограничения контактов Rapier"
Cohesion: 0.02
Nodes (63): Arena, Coarena, HasModifiedFlag, ModifiedObjects, FrictionModel, Coulomb, Simplified, Island (+55 more)

### Community 6 - "Клиентский рендер порталов и телепортация IP"
Cohesion: 0.03
Nodes (33): ClientCleanupEvent, ClientExitEvent, IplForeignPerspective, CHelper, IPFlywheelCompat, IPPortingLibCompat, IrisInterface, SodiumInterface (+25 more)

### Community 7 - "Коллайдеры, верёвочные связи и транспорт Rapier"
Cohesion: 0.02
Nodes (32): CoefficientCombineRule, Average, ClampedSum, Max, Min, Multiply, GenericJoint, RevoluteJoint (+24 more)

### Community 8 - "Клиентские хуки Minecraft, сети и частиц"
Cohesion: 0.02
Nodes (43): ClientLevelGhostEntityMixin, ContraptionHandlerRemoteMixin, CreateActuatorSyncMixin, CreateBearingSyncMixin, CreateClockworkSyncMixin, FlywheelEmbeddedEnvironmentMixin, FlywheelEnvironmentStorageMixin, GlStateManagerMixin (+35 more)

### Community 9 - "Шарниры, оси и моторы Rapier (GenericJoint)"
Cohesion: 0.02
Nodes (30): GenericJoint, GenericJointBuilder, JointAxesMask, JointAxis, AngX, AngY, AngZ, LinX (+22 more)

### Community 10 - "Матрицы камеры и обёртки рендера (GameRenderer, Staff)"
Cohesion: 0.02
Nodes (25): BlockEntityRenderDispatcherRoutingMixin, FinalizeSubLevelPacketMixin, LevelRendererAccessor, LevelRendererContraptionMixin, LevelRendererOcclusionMixin, LevelRendererOutlineMixin, PocketScaleHandshakeMixin, StaffItemRendererMixin (+17 more)

### Community 11 - "Сущность портала, зеркала и флип корабля (Portal, IplShipFlip)"
Cohesion: 0.02
Nodes (7): IplShipFlip, PendingHandoff, IPEntityEventListenableEntity, BreakableMirror, Portal, ClientPortalAcceptSyncEvent, PortalRenderingPredicateEvent

### Community 12 - "Состояние портала и динамическая телепортация"
Cohesion: 0.03
Nodes (17): RemoteCallables, IERayTraceContext, MixinClipContext, RunningDefaultAnimation, Mirror, PortalState, PortalLocalXY, CrossPortalCamera (+9 more)

### Community 13 - "Многозвенные механизмы и инверсная кинематика Rapier (Multibody)"
Cohesion: 0.02
Nodes (37): concat_rb_mass_matrix(), Force, InverseKinematicsOption, Multibody, index_sequence_rearrange_columns(), index_sequence_rearrange_rows(), index_sequence_with_rearranged_rows_mut(), IndexSequence (+29 more)

### Community 14 - "Управление измерениями и глобальные порталы IP"
Cohesion: 0.03
Nodes (25): CLIENT_DIMENSION_DYNAMIC_REMOVE_EVENT, CLIENT_DIMENSION_UPDATE_EVENT, BodyPoint, ServerCommonPacketListenerMixin, PortalAPI, IEPlayerPositionLookS2CPacket, MixinPlayerPositionLookS2CPacket, MixinServerboundMovePlayerPacket_S (+17 more)

### Community 15 - "Твёрдые тела, плавучесть и CCD в Rapier (RigidBody)"
Cohesion: 0.01
Nodes (39): PdController, PdErrors, PidController, MultibodyWorkspace, AxesMask, BodyStatus, RigidBodyActivation, RigidBodyAdditionalMassProps (+31 more)

### Community 16 - "Пайплайн пространственных запросов и контроллер персонажа Rapier"
Cohesion: 0.04
Nodes (32): character_controller_climb_test(), character_controller_ground_detection(), CharacterAutostep, CharacterCollision, CharacterLength, Absolute, Relative, EffectiveCharacterMovement (+24 more)

### Community 17 - "Геометрические формы порталов (PortalShape, Box, Rectangular)"
Cohesion: 0.05
Nodes (8): UnilateralPortalState, BoxPortalShape, InnerSectionRange, PortalShape, RectangularPortalShape, SpecialFlatPortalShape, RayTraceResult, TriangleConsumer

### Community 18 - "Серверный трекинг чанков через порталы и жезл порталов"
Cohesion: 0.04
Nodes (12): ExampleGuiPortalRendering, RemoteCallables, ImmPtlChunkTracking, PlayerWatchRecord, PlayerChunkLoading, IEServerCommonPacketListenerImpl, MixinServerPlayerEntity_MA, PortalWandInteraction (+4 more)

### Community 19 - "Построители ограничений джойнтов солвера Rapier"
Cohesion: 0.02
Nodes (93): BLOCK_SOLVER_ENABLED, IntegrationParameters, SpringCoefficients, JointIndex, unit_joint_limit_constraint(), unit_joint_motor_constraint(), AnyContactConstraintMut, Generic (+85 more)

### Community 20 - "Перенаправление сетевых пакетов по измерениям (PacketRedirection)"
Cohesion: 0.04
Nodes (11): WorldInfoSender, IEChunkHolder, IEClientPlayerInteractionManager, MixinMultiPlayerGameMode, MixinChunkHolder, MixinServerGamePacketListenerImpl_Redirect, MixinPlayerList, PacketRedirection (+3 more)

### Community 21 - "Стек измерений (DimStack)"
Cohesion: 0.07
Nodes (8): DimensionStackAPI, DimensionCollectionCallback, DimensionStackPreUpdateCallback, DimensionStackPreUpdateEvent, DimStackInfo, PortalInfo, DimStackManagement, RemoteCallables

### Community 22 - "Анимации движения и вращения порталов (NormalAnimation)"
Cohesion: 0.07
Nodes (18): PortalAnimationCommand, AnimationBuilderContext, Access<NormalAnimation>, Access<NormalAnimation>, TimingFunctionArgumentType, Builder, NormalAnimation, Builder (+10 more)

### Community 23 - "Серверная телепортация игроков и сущностей"
Cohesion: 0.04
Nodes (7): McHelper, ChunkAccessor, MyDecodeException, Placeholder, RequiemCompat, RequiemCompatClient, ServerTeleportationManager

### Community 24 - "Предметы-инструменты IP и периферия (PortalWandItem)"
Cohesion: 0.03
Nodes (14): IPModMain, MixinItemEntity_P, O_O, AbstractDiligentForm, NetherPortalGeneration, PortalPlaceholderBlock, ResourceProvider, ErrorTerrainComposition (+6 more)

### Community 25 - "Загрузка клиентских миров (ClientWorldLoader)"
Cohesion: 0.10
Nodes (5): ClientWorldLoader, CollisionHelperClient, IEClientPlayNetworkHandler, IEParticleManager, DimensionRenderHelper

### Community 26 - "Хуки взаимодействия игрока с блоками и освещения Flywheel"
Cohesion: 0.03
Nodes (19): FlywheelLightStorageMixin, LocalPlayerMixin, CompanionIntersectMixin, PlayerMixin, MixinLevelRenderer_Optional, MixinClientPayloadHandler, MixinPlayer_Collision, MixinAbstractContainerMenu (+11 more)

### Community 27 - "Коллизии сущностей на границе портала (PortalCollisionHandler)"
Cohesion: 0.07
Nodes (3): PortalCollisionHandler, IEEntity, MixinEntity

### Community 28 - "Команды управления порталами и кораблями (/portal, /ipxsable)"
Cohesion: 0.06
Nodes (6): IplShipPortalCommand, PortalCommand, PortalConsumerThrowsCommandSyntaxException, GlobalTrackedPortal, GeneralBreakablePortal, PortalManipulation

### Community 29 - "Дерево проекций корабля и запросы по кускам (IplProjectionTree)"
Cohesion: 0.14
Nodes (3): EntityGetterProjectionMixin, Attachment, IplProjectionEntities

### Community 30 - "Стек измерений и загрузчики чанков (Dimension Stack)"
Cohesion: 0.05
Nodes (15): BeforeRemovingDimensionEvent, ServerDimensionsLoadEvent, ChunkLoader, ChunkPosConsumer, ChunkVisibility, RemoteCallables, PerformanceLevel, bad (+7 more)

### Community 31 - "Маршрутизация моделей блок-сущностей и перехват Flywheel"
Cohesion: 0.05
Nodes (11): IplCreateKinetics, IplFlywheelFallback, IplModelCandidates, IplPortalModelDiagnostics, IplPortalModels, Flywheel, Pass, Reach (+3 more)

### Community 32 - "Граф взаимодействий коллайдеров Rapier (InteractionGraph)"
Cohesion: 0.06
Nodes (26): Direction, Incoming, Outgoing, DIRECTIONS, Edge, Edge<E>, EdgeIndex, EdgeReference (+18 more)

### Community 33 - "Целочисленные коробки и поиск рамок Незер-портала (IntBox)"
Cohesion: 0.07
Nodes (3): MixinBlockGetter, NetherPortalMatcher, IntBox

### Community 34 - "Порталы мирового зацикливания (WorldWrappingPortal)"
Cohesion: 0.05
Nodes (6): IEServerPlayerEntity, MixinServerPlayer, BorderBarrierFiller, WorldWrappingPortal, WrappingZone, IntrinsicPortalGeneration

### Community 35 - "Реестр и рендер контрапций Create на кораблях (IplContraptions)"
Cohesion: 0.05
Nodes (11): IplContraptionCollisionClient, IplCreateContraptions, Blocks, EntityBlockContactMixin, IplContraptionRender, Flywheel, FlywheelVisuals, IplContraptionKind (+3 more)

### Community 36 - "Трекеры сущностей и карты чанков сервера (MixinTrackedEntity)"
Cohesion: 0.06
Nodes (5): EntitySync, IEChunkMap, IETrackedEntity, MixinChunkMap_E, MixinTrackedEntity

### Community 37 - "Дерево проекций и карта поз (IplProjectionTree)"
Cohesion: 0.10
Nodes (8): FrameMemo, IplProjectionTree, Entry, Node, IplStraddlePoseMap, FrameMemo, PieceCut, StraddleFrame

### Community 38 - "Разрезание и маршрутизация 3D-моделей через проёмы (IplRouteSolver)"
Cohesion: 0.07
Nodes (10): Poses, IplOpening, IplOpenings, IplRouteCut, IplRouteFrame, IplRouteOpening, IplRouteRect, IplRouteSolver (+2 more)

### Community 39 - "Кватернионы и привязка порталов к кораблям (IplShipPortalAnchor)"
Cohesion: 0.07
Nodes (3): IplShipPortalAnchor, Anchor, DQuaternion

### Community 40 - "Синхронизация клиентских миров и пакетов верёвок"
Cohesion: 0.09
Nodes (6): IEClientLevel_Accessor, MixinClientPacketListener_Debug, MixinClientLevel, IEBlockStatePredictionHandler, MixinBlockStatePredictionHandler, MixinMapItemSavedData

### Community 41 - "Переезд корабля между измерениями и призрак (IplParentDimSync)"
Cohesion: 0.06
Nodes (9): IplParentDimSync, Ghost, Cursor, ClientSubLevelAccessor, IplBlockEntityRenderScope, IplSubLevelBlockEntityPass, Flywheel, IplSubLevelRenderVisibility (+1 more)

### Community 42 - "Отображение поз проекций корабля (IplStraddlePoseMap)"
Cohesion: 0.05
Nodes (10): IplClientProjections, StraddleProjection, CanFallHelperMixin, ClientSubLevelMixin, EntityInBlockMixin, EntityOnPosMixin, SubLevelPoseMixin, StraddleMapping (+2 more)

### Community 43 - "Проходы отрисовки проекций и трекинг кораблей (LevelRendererProjection)"
Cohesion: 0.07
Nodes (4): IplProjectionRenderSequence, LevelRendererProjectionMixin, SodiumWorldRendererMixin, MixinMultiBufferSourceBufferSource

### Community 45 - "Луч посоха Sable через цепочки порталов (IplStaffBeamRoutes)"
Cohesion: 0.05
Nodes (13): IplBeamRouteSolver, Iso, IplGrabChainClient, ChainState, RemoteCallables, IplStaffBeamRoutes, Kept, Route (+5 more)

### Community 46 - "NBT-сериализация меток кусков и сессий"
Cohesion: 0.09
Nodes (3): AnchorSavedData, ListTag, Tag

### Community 47 - "Повоксельная карта кусков и материал контрапций (IplPieceMap)"
Cohesion: 0.06
Nodes (4): IplMaterialSnapshot, IplPieceMap, Edge, PieceMapTest

### Community 48 - "Мост Sable и правка блоков на проекции (SableBridge, BlockManipulation)"
Cohesion: 0.06
Nodes (8): ServerGamePacketListenerMixin, SableBridge, SableImpl, BlockManipulationClient, BlockManipulationServer, Context, CrossPortalInteractionEvent, RemoteCallables

### Community 49 - "Рейкасты и захват посохом сквозь проекции (IplProjectionRaycast)"
Cohesion: 0.09
Nodes (8): ClipContextAccessor, ServerLevelMixin, SubLevelAccessor, IplProjectionRaycast, FrameHit, Plan, Cache, PortalCameraClip

### Community 50 - "Драйверы анимации углов портала (PortalAnimation)"
Cohesion: 0.07
Nodes (7): PortalAnimation, Builder, PortalCorner, LEFT_BOTTOM, LEFT_TOP, RIGHT_BOTTOM, RIGHT_TOP

### Community 51 - "Коллайдер мира в Rust (LevelCollider)"
Cohesion: 0.11
Nodes (4): compute_local_aabb_from_bounds(), LevelCollider, update_collider_aabb(), WORLD_SIZE

### Community 52 - "Контексты рендера шейдеров Iris в порталах (IrisViewContexts)"
Cohesion: 0.06
Nodes (10): IrisViewContexts, Binding, Context, Slot, Temporal, MixinIrisCameraPositionTracker, MixinIrisMatrixPrevious, MixinIrisPipelineManager (+2 more)

### Community 53 - "Ортогональные повороты сетки блоков (AARotation, IntMatrix3)"
Cohesion: 0.05
Nodes (26): AARotation, DOWN_ROT0, DOWN_ROT180, DOWN_ROT270, DOWN_ROT90, EAST_ROT0, EAST_ROT180, EAST_ROT270 (+18 more)

### Community 55 - "Маршрутизация плотов между измерениями и масштаб Pocket Sized"
Cohesion: 0.04
Nodes (13): IplTimeline, PocketScaleStateMixin, StopTrackingPacketMixin, VeilPacketContextMixin, StartTrackingPacketMixin, SubLevelContainerAccessor, SubLevelContainerMixin, TrackingSystemMixin (+5 more)

### Community 56 - "CI-пайплайны сборки и публикации Rapier"
Cohesion: 0.05
Nodes (52): env, runs-on, steps, env, runs-on, steps, env, runs-on (+44 more)

### Community 57 - "Контроллер перехода, сцены Атласа и JNI-мост (IplTransitController)"
Cohesion: 0.15
Nodes (6): FlipChoice, IplTransitController, Candidate, Crossing, Step, IplTransitOps

### Community 58 - "Перетаскивание корабля посохом через портал (StaffDragSession)"
Cohesion: 0.10
Nodes (5): IplStaffDragSessionControl, EntityCollisionInfoMixin, StaffDragSessionMixin, StaffServerHandlerMixin, MixinRenderSystem_Fog

### Community 59 - "Сопоставление блочных рамок кастомных порталов (BlockPortalShape)"
Cohesion: 0.08
Nodes (4): DiligentMatcher, TransformedShape, ScalingSquareForm, BlockPortalShape

### Community 60 - "Билеты загрузки чанков и отладочные команды IP (ImmPtlChunkTickets)"
Cohesion: 0.09
Nodes (4): ImmPtlChunkTickets, ChunkTicketInfo, PortalDebugCommands, RateStat

### Community 61 - "Коллизии сущностей с порталами (CollisionHelper)"
Cohesion: 0.08
Nodes (3): CollisionHelper, PortalCollisionEntry, IEEntity_Collision

### Community 62 - "Планировщик отложенных задач (MyTaskList)"
Cohesion: 0.09
Nodes (7): IPModMainClient, DubiousThings, SharedBlockMeshBuffers, MiscGlobals, MyTaskList, MyTask, MyTask

### Community 63 - "Сессии проекций в Атласе и выбор флипа (IplAtlasStraddleSession)"
Cohesion: 0.11
Nodes (4): IplAtlasStraddleSession, Promotion, Session, StraddleKey

### Community 64 - "Обрезка коллизий сущностей и контрапций по плоскости проёма"
Cohesion: 0.07
Nodes (9): Counter, IplBoxCut, Sink, IplContraptionCollision, Frame, IplStraddleCollisionClip, ClippedIterator, State (+1 more)

### Community 65 - "Трекер истории кусков и протяжка проёмов (IplPieceTracker)"
Cohesion: 0.11
Nodes (8): IplPieceTracker, AperturePlan, Body, ContraptionBlock, Crossing, Sweep, Watch, WatchKey

### Community 66 - "Архитектурные спецификации Атласа, рефакторинга и гайд моддеров"
Cohesion: 0.07
Nodes (34): Atomic Rigid-Assembly Crossing & Cross-Portal Rope Routing (Атомарный переход жёстких связок кораблей и натяжение/разрыв верёвок через портал), Atlas Post-0.5.0 Hardening Changelog (Список доработок и стабилизации физики Atlas после слияния 0.5.0 / PR #15), Atlas vs. Dim-Agnostic v2 — Implementation Delta (Сводка реальных изменений при переходе с физики v2 на Atlas M1–M6), Ship-Anchored Moving Portals (Порталы, закреплённые на кораблях: IplShipPortalAnchor, /iplsable_portal и destLock), Vendored Rapier Frame-Mapped Solver Implementation (Реализация portal_prefix, сдвига/поворота манифолдов и преобразования скоростей в солвере), WorldCore Chart Views & Image Collider JNI (Представления карт поверх единого WorldCore и JNI-методы image-коллайдеров в sable_rapier), Atlas Portal Physics M0 Audit Results — Gap Matrix (Аудит M0 внутреннего устройства форка Rapier и нативного крейта), Atlas Unified Rapier World & Coordinate Charts (Единый мир Rapier с координатными картами измерений ChartId) (+26 more)

### Community 67 - "Черновое построение портала жезлом (ProtoPortal)"
Cohesion: 0.04
Nodes (31): PortalLocalXYNormalized, ClientPortalWandPortalCopy, PlacementRequirement, Status, Status_PlacingPortal, Status_SelectPortal, ClientPortalWandPortalCreation, ClientPortalWandPortalDrag (+23 more)

### Community 68 - "Синхронный шаг физики Атласа и сплайс пересечений (IplFusedStep)"
Cohesion: 0.09
Nodes (7): IplFusedStep, Participant, IplPhysicsStepClock, ChunkTicketManagerMixin, PhysicsSystemAccessor, PhysicsSystemMixin, ServerSubLevelContainerMixin

### Community 69 - "Жизненный цикл сессий и пути порталов (IplSessionLifecycle)"
Cohesion: 0.10
Nodes (5): IplSessionLifecycle, Frame, Settlement, IplTransitPath, Vote

### Community 70 - "Корневой JNI-интерфейс нативной библиотеки Rapier (lib.rs)"
Cohesion: 0.15
Nodes (30): get_physics_state(), get_rigid_body_mut(), insert_block_octree(), ipl_world_registry(), Java_dev_ryanhcode_sable_physics_impl_rapier_Rapier3D_addChunk(), Java_dev_ryanhcode_sable_physics_impl_rapier_Rapier3D_addLinearAngularVelocities(), Java_dev_ryanhcode_sable_physics_impl_rapier_Rapier3D_applyForce(), Java_dev_ryanhcode_sable_physics_impl_rapier_Rapier3D_applyForceAndTorque() (+22 more)

### Community 71 - "Позы рендера контрапций на проекциях (IplContraptionRenderPoses)"
Cohesion: 0.09
Nodes (6): ContraptionVisualLevelMixin, FlywheelStorageVetoMixin, SableContraptionPosesMixin, IplContraptionRenderPoses, MixinDistanceManager, CrossPortalRedstoneMediumBlockEntity

### Community 72 - "Разрушаемые и Незер-порталы (BreakablePortalEntity)"
Cohesion: 0.08
Nodes (4): BreakablePortalEntity, OverlayInfo, NetherPortalEntity, OverlayRendering

### Community 73 - "Перенос частиц сквозь порталы (ParticleTeleportation)"
Cohesion: 0.12
Nodes (3): IEParticle, ParticleTeleportation, Opening

### Community 75 - "Формы и триггеры генерации кастомных порталов (PortalGenForm)"
Cohesion: 0.08
Nodes (9): ClassicalForm, DiligentForm, FlippingFloorSquareForm, OneWayForm, PortalGenForm, PortalGenTrigger, ConventionalDimensionChangeTrigger, ThrowItemTrigger (+1 more)

### Community 76 - "Геометрия апертур и разбиение формы контрапции (IplContraptionShape)"
Cohesion: 0.09
Nodes (5): IplApertureSweep, IplContraptionShape, Aperture, IplTransitSettlement, Bounds

### Community 77 - "Нативное расширение кусков и апертур ABI 10 (ipl_ext.rs)"
Cohesion: 0.12
Nodes (28): dispatcher_cull_keeps_every_voxel_classification_can_reach(), edge(), edge_does_not_cut_material_that_went_around_it(), exact(), invalidate_piece_contacts(), IPL_EDGE_STRIDE, IPL_NATIVE_ABI_LEVEL, IPL_NEUTRAL_CONTACT_GAP (+20 more)

### Community 78 - "Клиентские события и сеть IP"
Cohesion: 0.08
Nodes (10): ClientPortalTickEvent, PortalDisposeEvent, PortalEvent, ServerCleanupEvent, ServerPortalTickEvent, PostClientTickEvent, PreGameRenderEvent, ImmPtlNetworkingClient (+2 more)

### Community 80 - "Чтение и декодирование NBT-данных порталов"
Cohesion: 0.09
Nodes (4): ReadPortalDataEvent, WritePortalDataEvent, GeometryPortalShape, CompoundTag

### Community 81 - "Диспетчер пар столкновений кораблей и террайна (dispatcher.rs)"
Cohesion: 0.10
Nodes (7): get_block_pos(), INTERIOR_COLLISION_CHECK_DISTANCE, INTERIOR_COLLISION_SCALE_FACTOR, is_inside_voxel_collider(), is_interior_collision(), SableDispatcher, ChunkAccess

### Community 82 - "Проверка версии и несовместимых модов"
Cohesion: 0.23
Nodes (3): IPModInfoChecking, ImmPtlInfo, ModIncompatInfo

### Community 83 - "Сцены физики и активные воксельные коллайдеры (scene.rs)"
Cohesion: 0.09
Nodes (8): BlockState, ChunkSection, DEFAULT_COLLISION_PARALLEL_CUTOFF, get_overlapping_nodes(), ActiveLevelColliderInfo, ChunkMap, pack_section_pos(), VoxelColliderMap

### Community 84 - "Отрисовка секций корабля по кускам (IplPieceRender)"
Cohesion: 0.09
Nodes (6): IplStraddleRenderState, State, IplPieceRender, Draw, Frame, Plan

### Community 85 - "Отсечение невидимых зон за порталом (FrustumCuller)"
Cohesion: 0.09
Nodes (7): FrustumCuller, BatchTestResult, all_false, all_true, both, Frustum4Planes, BoxPredicateF

### Community 86 - "Октодерево воксельного коллайдера Marten (SubLevelOctree)"
Cohesion: 0.07
Nodes (20): ALL_VOXEL_PHYSICS_STATES, CHUNK_MASK, CHUNK_SHIFT, CHUNK_SIZE, NEEDS_HOOKS_USER_DATA, NO_HOOKS_USER_DATA, OCTREE_CHUNK_SHIFT, OCTREE_CHUNK_SIZE (+12 more)

### Community 87 - "Миксины пайплайна Rapier3D и перехват констрейнтов"
Cohesion: 0.03
Nodes (23): IplClusterOutlineAnchor, BlockClusterOutlineMixin, StaffBeamMixin, StaffBeamNodeAccessor, ContraptionColliderInvoker, ControlledContraptionEntityAccessor, EntitySubLevelUtilMixin, Rapier3DInvoker (+15 more)

### Community 88 - "Нативная симуляция верёвок Sable в Rapier (rope.rs)"
Cohesion: 0.14
Nodes (29): add_rope_joint(), attachment(), attachment_anchor(), create_rope_body(), group_rope_points(), group_rope_preflight_preserves_attachments_and_chart(), Java_dev_ryanhcode_sable_physics_impl_rapier_Rapier3D_addRopePointAtStart(), Java_dev_ryanhcode_sable_physics_impl_rapier_Rapier3D_createRope() (+21 more)

### Community 89 - "Отладочный рендер физической сцены Rapier"
Cohesion: 0.10
Nodes (18): Ball, Cone, Cuboid, Cylinder, DebugRenderBackend, DebugRenderObject, Collider, ColliderAabb (+10 more)

### Community 90 - "Клиентское хранилище сессий и куски призрака (IplStraddleSessionStore)"
Cohesion: 0.08
Nodes (9): IplStraddleSessionStore, DeferredFrame, GhostView, RemoteCallables, RenderView, ResolvedSession, SessionPortal, SurrogateMiss (+1 more)

### Community 91 - "Компиляция секций чанков и диспетчеры уровней (SectionCompilerMixin)"
Cohesion: 0.07
Nodes (8): SectionCompilerMixin, SectionRenderDispatcherAccessor, Pipeline, IERenderSystem, IESectionRenderDispatcher, MixinSectionRenderDispatcher, MixinLevelRenderer_Clouds, MixinSectionBufferBuilderPack

### Community 92 - "Хуки привязки GL-шейдеров и диагностика клипа (IplProgramBindHook)"
Cohesion: 0.09
Nodes (3): IplClipDiagnostics, GL20, GL30

### Community 94 - "Парсеры аргументов команд порталов"
Cohesion: 0.09
Nodes (4): AxisArgumentType, SubCommandArgumentType, DebugUtil, IPFeatureControl

### Community 95 - "Цепочка захвата посоха при флипе корабля (IplGrabChain)"
Cohesion: 0.10
Nodes (5): Segment, IplGrabChain, Frame, PendingRotation, RemoteCallables

### Community 96 - "Поворот и смещение камеры в портале (MixinCamera)"
Cohesion: 0.11
Nodes (4): IECamera, MixinCamera, PehkuiInterfaceInitializerClient, CrossPortalViewRendering

### Community 97 - "Юниформы плоскостей среза в ванильном ShaderInstance"
Cohesion: 0.06
Nodes (12): ChunkedRenderDataMixin, ShaderInstanceClipMixin, MixinSodiumShaderLoader, MixinShaderInstanceForIris, MixinEffectInstance, MixinGameRenderer_Shaders, MixinProgram, DrawFbInAreaShader (+4 more)

### Community 98 - "Синхронизация карт верёвок и совместимость с Sodium"
Cohesion: 0.06
Nodes (10): IplRopeChartSync, IplRopePacketRouting, RopePacketsMixin, RopeStrandChartMixin, MergedMassTrackerAccessor, MixinSodiumRenderSectionManager, MixinSodiumViewport, MixinSodiumWorldRenderer (+2 more)

### Community 99 - "Штифтово-пазовый шарнир Rapier (PinSlotJoint)"
Cohesion: 0.12
Nodes (3): GenericJoint, PinSlotJoint, PinSlotJointBuilder

### Community 100 - "Аксессоры часов интерполяции, луча посоха и масс"
Cohesion: 0.07
Nodes (7): InterpolationClockAccessor, SnapshotInterpolatorAccessor, StaffBeamAccessor, IEClientLevelData, IEClipContext, IEEndDragonFight, IELevelStorageAccess_Misc

### Community 101 - "Предикаты блоков для форм генерации порталов"
Cohesion: 0.09
Nodes (6): ConvertConventionalPortalForm, FlippingFloorSquareNewForm, HeterogeneousForm, SimpleBlockPredicate, AirPredicate, SimpleBlockPredicateCodec

### Community 102 - "Видимость порталов и аппаратные GL-запросы (PortalRenderInfo)"
Cohesion: 0.11
Nodes (3): PortalRenderInfo, Visibility, GlQueryObject

### Community 103 - "Сетевой транспорт RPC-пакетов Immersive Portals"
Cohesion: 0.16
Nodes (3): ImplRemoteProcedureCall, C2SRPCPayload, S2CRPCPayload

### Community 104 - "Синхронизация реестра измерений по сети (DimIdSyncPacket)"
Cohesion: 0.17
Nodes (3): Payloads, Payloads, MiscUtilModEntry

### Community 105 - "Документация архитектуры 0.6.0 и история релизов (README060NEW, changelog)"
Cohesion: 0.11
Nodes (32): Работа камер от третьего лица и модов анимации игрока через порталы (PortalCameraClip, FrameCameraInputs, MixinOptions_SeenFromOutside), Расширяемый реестр контрапций и сохранность механизмов при смене измерения в v0.7.0 (IplContraptions, IplPlotEntityTransit), Удары, использование и мгновенный визуальный срез сущностей сквозь порталы в v0.6.2 (CrossPortalPresence, CrossPortalEntityRenderer), changelog.md — Хронология релизов и технических исправлений (v0.5.2 – v0.7.0), Разделение темпоральных буферов и состояния шейдеров Iris для каждого портала в v0.6.2 (IrisViewContexts, IrisHistoryTargets, IrisPortalSurface), Физический пролёт и геометрический разрез частиц сквозь порталы в v0.7.0 (ParticleTeleportation, ClippedQuadConsumer), Цепочка захвата физического посоха через порталы и свёртка петель луча (IplGrabChain, IplBeamRouteSolver), Экранное и пирамидальное отсечение порталов и интеграция cave/entity culling с Sodium в v0.6.2 (PortalScreenCulling, PortalApertureSections) (+24 more)

### Community 106 - "Скрипты проверки шейдеров и таблицы импорта Windows DLL"
Cohesion: 0.09
Nodes (5): expand(), getRandomColor(), analyze(), fix(), Pe

### Community 107 - "Основной рендерер порталов под шейдеры Iris (IrisPortalRenderer)"
Cohesion: 0.10
Nodes (5): IrisForegroundMask, IrisPortalRenderer, LayerView, NameTagFootprints, Footprint

### Community 108 - "Выбор цели посохом через портал (IplStraddleStaffPick)"
Cohesion: 0.16
Nodes (4): IplStraddleStaffPick, PortalTarget, ProjectionHit, VisibleHit

### Community 109 - "Отрисовка каркасных линий и рамок жезла (WireRenderingHelper)"
Cohesion: 0.08
Nodes (4): WireRenderingHelper, ClippedQuadConsumer, Corner, WandUtil

### Community 110 - "Якоря и меж-кадровая память маршрутов моделей (IplRouteMemory)"
Cohesion: 0.06
Nodes (11): IplProjectionLevelScope, IplDirectModel, IplModelAnchor, ModelBounds, IplModelCapture, IplModelRecorder, Placement, Recording (+3 more)

### Community 111 - "Загрузчики и условия применения Mixin-плагинов"
Cohesion: 0.13
Nodes (3): IPCompatMixinPlugin, IPMixinPlugin, IPPeripheralMixinPlugin

### Community 112 - "Клиентские отладочные команды и стартовые уведомления"
Cohesion: 0.10
Nodes (4): ClientDebugCommand, RemoteCallables, TestRemoteCallable, IPortalInitialScreen

### Community 114 - "Кэш проходов проекций и проверка фрустума (IplStraddleRenderCache)"
Cohesion: 0.23
Nodes (4): IplStraddleRenderCache, Pass, StraddleProjection, RenderCacheTest

### Community 116 - "Генератор парящих островов (NormalSkylandGenerator)"
Cohesion: 0.11
Nodes (4): NormalSkylandGenerator, IEChunkGenerator_AlternateDim, IENoiseGeneratorSettings, IENoiseRouterData

### Community 117 - "Область видимых секций рендера миров IP (ImmPtlViewArea)"
Cohesion: 0.12
Nodes (3): ImmPtlViewArea, Column, Preset

### Community 118 - "Нативные джойнты Sable и обновление якорей всех карт (joints.rs)"
Cohesion: 0.20
Nodes (20): AXES, Java_dev_ryanhcode_sable_physics_impl_rapier_Rapier3D_addFixedConstraint(), Java_dev_ryanhcode_sable_physics_impl_rapier_Rapier3D_addFreeConstraint(), Java_dev_ryanhcode_sable_physics_impl_rapier_Rapier3D_addGenericConstraint(), Java_dev_ryanhcode_sable_physics_impl_rapier_Rapier3D_addRotaryConstraint(), Java_dev_ryanhcode_sable_physics_impl_rapier_Rapier3D_getConstraintImpulses(), Java_dev_ryanhcode_sable_physics_impl_rapier_Rapier3D_isConstraintValid(), Java_dev_ryanhcode_sable_physics_impl_rapier_Rapier3D_lockConstraintAxes() (+12 more)

### Community 119 - "Сохранение буферов истории кадра Iris (IrisHistoryTargets)"
Cohesion: 0.14
Nodes (4): IrisHistoryTargets, Buffer, History, Texture

### Community 120 - "Управление уравнениями плоскостей среза (IplClipPlanes)"
Cohesion: 0.13
Nodes (4): IplClipPlanes, Pass, IplProgramBindHook, ProgramState

### Community 121 - "Геометрическая плоскость и проекции точек (Plane)"
Cohesion: 0.04
Nodes (11): ClientPortalSpawnEvent, IPConfigGUI, ScaleUtilsClient, MixinCreateWorldScreen_CVB, DraggingConstraint, McRemoteProcedureCall, McRemoteProcedureCallClient, ImplRemoteProcedureCallClient (+3 more)

### Community 122 - "Лучевой поиск порталов (PortalUtils.raytracePortals)"
Cohesion: 0.10
Nodes (11): RectInvariant, FLIP_X, FLIP_X_ROTATE_180, FLIP_X_ROTATE_270, FLIP_X_ROTATE_90, IDENTITY, ROTATE_180, ROTATE_270 (+3 more)

### Community 124 - "Менеджер дистанции загрузки чанков сервера (IEDistanceManager)"
Cohesion: 0.10
Nodes (6): IEDistanceManager, IEServerChunkCache, IEChunkTaskPriorityQueueSorter, IEDistanceManager, MixinDistanceManager_Debug, MixinServerChunkCache

### Community 126 - "Тени и поверхности порталов в Iris (IrisPortalSurface)"
Cohesion: 0.11
Nodes (3): IrisPortalSurface, Backdrop, ShadowCaster

### Community 127 - "Нативные кинематические коллайдеры контрапций (contraptions.rs)"
Cohesion: 0.15
Nodes (11): benchmark_find_collision_pairs(), setup_dummy_sable_handle_a(), setup_dummy_sable_handle_b(), setup_sphere(), get_kinematic_collider_info(), Java_dev_ryanhcode_sable_physics_impl_rapier_Rapier3D_addKinematicContraptionChunkSection(), Java_dev_ryanhcode_sable_physics_impl_rapier_Rapier3D_createKinematicContraption(), Java_dev_ryanhcode_sable_physics_impl_rapier_Rapier3D_removeKinematicContraption() (+3 more)

### Community 128 - "Документация и журнал изменений движка Rapier"
Cohesion: 0.13
Nodes (25): Rapier Core Physics Source Directory (src/), Rapier Repository Architecture Guide, Rapier Visual Testbed, Examples & Stress Benchmarks, Continuous Collision Detection (CCDSolver, Soft-CCD & Contact Skin), KinematicCharacterController, RaycastVehicle & PID Controllers, Backend-Agnostic DebugRenderPipeline, Rapier Engine Changelog (v0.2.0 – v0.31.0 & Unreleased), ImpulseJointSet, MultibodyJointSet & Inverse Kinematics (+17 more)

### Community 129 - "Формы зажигания порталов и блок-помощник (NetherPortalLikeForm)"
Cohesion: 0.13
Nodes (3): NetherPortalLikeForm, PortalGenInfo, PortalHelperForm

### Community 130 - "Доступ к хранилищу миров MinecraftServer"
Cohesion: 0.11
Nodes (3): MixinMinecraft_RedirectedPacket, IEMinecraftServer_Misc, MixinMinecraftServer_Misc

### Community 131 - "Инжектор плоскостей среза в GLSL-шейдеры и Veil (IplClipShaderInjector)"
Cohesion: 0.13
Nodes (5): IplClipShaderInjector, Stage, GEOMETRY, TESSELLATION_EVALUATION, VERTEX

### Community 132 - "Интеграция с конвейером рендера Iris (IEIrisNewWorldRenderingPipeline)"
Cohesion: 0.10
Nodes (4): IEIrisNewWorldRenderingPipeline, AccessorIrisCenterDepthSampler, AccessorIrisRenderTargets, AccessorIrisShaderStorageBufferHolder

### Community 135 - "Рендер порталов через трафарет буфера (RendererUsingStencil)"
Cohesion: 0.15
Nodes (3): PortalFogOverlay, Fog, RendererUsingStencil

### Community 136 - "Загрузчик 3D-мешей для коллайдеров Rapier (rapier3d-meshloader)"
Cohesion: 0.13
Nodes (16): load_from_path(), load_from_raw_mesh(), LoadedShape, MeshLoaderError, Io, MeshConverter, MeshConverter, Aabb (+8 more)

### Community 137 - "Жёсткое соединение тел в Rapier (FixedJoint)"
Cohesion: 0.04
Nodes (18): LinkId, urdf_to_colliders(), urdf_to_joint(), urdf_to_pose(), urdf_to_rigid_body(), UrdfJoint, UrdfJointHandle, UrdfLink (+10 more)

### Community 138 - "Управление буферами трафарета в RenderTarget"
Cohesion: 0.15
Nodes (3): IEFrameBuffer, MixinMainTarget, MixinRenderTarget

### Community 139 - "CI-бенчмарки производительности Rapier"
Cohesion: 0.08
Nodes (25): BENCHBOT_AMQP_HOST, BENCHBOT_AMQP_PASS, BENCHBOT_AMQP_USER, BENCHBOT_AMQP_VHOST, BENCHBOT_HEAD_REF, BENCHBOT_OTHER_BACKENDS, BENCHBOT_SHA, BENCHBOT_TARGET_COMMIT (+17 more)

### Community 140 - "Рукопожатие конфигурации при входе на сервер"
Cohesion: 0.07
Nodes (13): ClientPayloadHandler, C2SConfigCompletePacket, ImmPtlConfigurationTask, ModVersion, S2CConfigStartPacket, GlobalPortalSyncPacket, PortalSyncPacket, TeleportPacket (+5 more)

### Community 143 - "Ускоренный поиск обсидиановых рамок Незер-порталов"
Cohesion: 0.12
Nodes (3): MixinAbstractFireBlock_CVB, DiligentNetherPortalForm, IntrinsicNetherPortalForm

### Community 144 - "Нативная фильтрация контактов по кускам в Rust (hooks.rs, LevelCollider)"
Cohesion: 0.12
Nodes (8): deep_ground_manifold_is_removed_only_from_source_not_image(), ipl_clip_disabled(), IPL_CLIP_DISABLED, IPL_CLIP_FIRST_DROP, neutralize_contact(), neutralized_contact_keeps_lane_but_loses_all_cached_impulses(), SablePhysicsHooks, ipl_contact_neutralized()

### Community 145 - "Задачи MyTask"
Cohesion: 0.10
Nodes (8): MyTask, MyTask, MyTask, MyTask, MyTask, MyTask, MyTask, MyTask

### Community 147 - "Настройка частоты солвера и воксельных коллайдеров (voxel_collider.rs)"
Cohesion: 0.18
Nodes (9): Java_dev_ryanhcode_sable_physics_impl_rapier_Rapier3D_configFrequencyAndDamping(), Java_dev_ryanhcode_sable_physics_impl_rapier_Rapier3D_configMinIslandSize(), Java_dev_ryanhcode_sable_physics_impl_rapier_Rapier3D_configSolverIterations(), JOINT_SPRING_DAMPING_RATIO, JOINT_SPRING_FREQUENCY, get_physics_state_mut(), Java_dev_ryanhcode_sable_physics_impl_rapier_Rapier3D_addVoxelColliderBox(), Java_dev_ryanhcode_sable_physics_impl_rapier_Rapier3D_clearVoxelColliderBoxes() (+1 more)

### Community 148 - "Командные палочки отладки и управления (CommandStickItem)"
Cohesion: 0.11
Nodes (4): IplStaffFocus, Sample, CommandStickItem, Data

### Community 150 - "Хранилище секций сущностей для быстрого поиска"
Cohesion: 0.13
Nodes (5): IEEntityTrackingSection, IESectionedEntityCache, IPVanillaCopy, MixinEntitySection, MixinEntitySectionStorage

### Community 151 - "Итераторы арены объектов Rapier"
Cohesion: 0.12
Nodes (6): Drain<'_, T>, IntoIter<T>, Iter<'a, T>, Iter<'_, T>, IterMut<'a, T>, IterMut<'_, T>

### Community 152 - "Перенос корабля между измерениями (IplParentDimSync)"
Cohesion: 0.21
Nodes (3): PendingHandoff, RemoteCallables, PortalMapping

### Community 153 - "Сетевые кадры координат игроков на проекциях (IplEntityFrames)"
Cohesion: 0.22
Nodes (3): ServerEntityMixin, IEEntityTrackerEntry, MixinServerEntity

### Community 156 - "Таймлайн сессий (IplSessionTimeline)"
Cohesion: 0.33
Nodes (3): IplSessionTimeline, TimelineTest, Packet

### Community 157 - "Сериализация форм и колебательная анимация порталов"
Cohesion: 0.12
Nodes (4): RemoteCallables, OscillationAnimation, PortalShapeSerialization, Serializer

### Community 159 - "Мост вызовов при активном моде Sodium (SodiumInterface)"
Cohesion: 0.15
Nodes (3): IESodiumWorldRenderer, Invoker, OnSodiumPresent

### Community 160 - "Ориентация камеры внутри прохода портала (PortalPassView)"
Cohesion: 0.20
Nodes (3): IECameraOrientation, PortalPassView, Frame

### Community 164 - "Процедурный генератор формул хаотичного ландшафта"
Cohesion: 0.29
Nodes (3): CacheLoader<ChunkPos, RegionErrorTerrainGenerator>, RegionErrorTerrainGenerator, Composition

### Community 166 - "Материал контрапций (IplContraptionMaterial)"
Cohesion: 0.17
Nodes (4): IplContraptionMaterial, Cached, Crossing, NativeEntry

### Community 169 - "Операции выборки и очистки арены Rapier"
Cohesion: 0.13
Nodes (7): DEFAULT_CAPACITY, Drain, Entry, Free, Occupied, Iter, IterMut

### Community 170 - "Менеджер датапаков кастомной генерации порталов"
Cohesion: 0.19
Nodes (6): CustomPortalGeneration, InitializationOk, InitializationResult, NotLoadedBecauseNoSrcDimensionValid, NotLoadedBecauseOfDstDimensionInvalid, CustomPortalGenManager

### Community 171 - "Пружинные соединения тел в Rapier (SpringJoint)"
Cohesion: 0.19
Nodes (3): GenericJoint, SpringJoint, SpringJointBuilder

### Community 172 - "Кэши регионов и списков чанков Sodium для порталов"
Cohesion: 0.04
Nodes (12): StaffMouseHandlerMixin, MixinSodiumChunkRenderList, MixinSodiumRenderRegion, IESodiumRenderRegion, IEAbstractClientPlayer, IECustomPayloadPacket, MixinAbstractClientPlayer, MixinBiomeAmbientSoundPlayer (+4 more)

### Community 173 - "Вспомогательная вёрстка экранов GUI (GuiHelper)"
Cohesion: 0.28
Nodes (4): GuiHelper, LayoutElement, LayoutFunc, Rect

### Community 174 - "Точка входа мода для NeoForge (IPModEntry)"
Cohesion: 0.16
Nodes (4): IEServerConfigurationPacketListenerImpl, IPModEntry, IPModEntryClient, IPModEntryDedicatedServer

### Community 177 - "Быстрый обход блоков при поиске рамок порталов (FastBlockAccess)"
Cohesion: 0.18
Nodes (3): FastBlockAccess, FrameSearching, FrameSearchingFunc

### Community 181 - "Запись диапазонов квадов при сборке чанка (IplSectionRanges)"
Cohesion: 0.16
Nodes (4): BufferBuilderAccessor, IplSectionRanges, Layer, Recorder

### Community 185 - "Ленивые отображения списков и кортежи (Helper)"
Cohesion: 0.11
Nodes (5): Supplier<T>, Iterator<Tuple<A, B>>, Iterator<T>, AbstractList<B>, Iterator<S>

### Community 187 - "Сетевая рассылка сессий и дельт меток кусков (IplStraddleSessionSync)"
Cohesion: 0.15
Nodes (3): IplStraddleSessionSync, Advertised, FrameHop

### Community 188 - "Очередь подписок на внутренние события Rapier (PubSub)"
Cohesion: 0.15
Nodes (4): PubSub, PubSub<T>, PubSubCursor, Subscription

### Community 191 - "Плавное движение привязанных порталов на клиенте (IplClientShipPortalAnchor)"
Cohesion: 0.27
Nodes (3): IplClientShipPortalAnchor, ClientAnchor, RemoteCallables

### Community 192 - "Случайный выбор функций генератора мира хаоса"
Cohesion: 0.16
Nodes (6): FormulaGenerator, TriNumFunction, TriToTriFuncCPS, UniNumFunction, RandomSelector, Builder

### Community 194 - "Виджет строки измерения в меню Dimension Stack"
Cohesion: 0.19
Nodes (5): DimEntryWidget, ArrowType, conflicting, enabled, none

### Community 195 - "Битовые маски групп столкновений Rapier (InteractionGroups)"
Cohesion: 0.22
Nodes (4): InteractionGroups, InteractionTestMode, And, Or

### Community 197 - "Прикрепление диапазонов квадов к MeshData"
Cohesion: 0.21
Nodes (3): MeshDataMixin, Holder, Ranges

### Community 201 - "Векторные срезы скоростей тел в солвере Rapier"
Cohesion: 0.06
Nodes (13): aos!, aos_unchecked!, scatter!, scatter_unchecked!, SolverPose, SolverPose<N>, SolverPose<Real>, SolverPose<SimdReal> (+5 more)

### Community 202 - "Группы карт измерений Атласа в нативах (ChartId, groups.rs)"
Cohesion: 0.27
Nodes (12): chart_bit(), image_group(), level_bit(), level_group(), MAX_CHART_BITS, rope_bit(), rope_group(), terrain_group() (+4 more)

### Community 207 - "Сброс накопленных импульсов джойнтов при флипе (joint_transit.rs)"
Cohesion: 0.33
Nodes (6): chain_joint(), flexible_chain_resets_every_cache_and_preserves_configuration(), Java_ipl_sable_natives_IplRapierNatives_resetGroupJointImpulses(), missing_member_does_not_partially_mutate_the_chain(), reset_group(), rotated_ball_chain_stays_coherent_in_real_solver_steps()

### Community 208 - "Расширение телепортации для особых сущностей (Эндер-дракон)"
Cohesion: 0.23
Nodes (3): ImmPtlEntityExtension, MixinEnderDragon, MixinFishingHook

### Community 210 - "Единые клиентские часы интерполяции всех измерений (IplSharedClock)"
Cohesion: 0.12
Nodes (12): IplSharedClock, Info, LATE, RESTART, RESUME, RUNNING, STOPPED, LevelInfo (+4 more)

### Community 211 - "Маршрутизация коллизий точек верёвок через проёмы (IplRopeRouting)"
Cohesion: 0.09
Nodes (3): IplRapierNatives, IplRopeRouting, Anchor

### Community 212 - "Поколоночный поиск блоков в объёме (BlockTraverse)"
Cohesion: 0.31
Nodes (4): BlockTraverse, BiIntFunc, IntFunc, TriIntFunc

### Community 216 - "Модуль PortalWandItem (Mode)"
Cohesion: 0.28
Nodes (4): Mode, COPY_PORTAL, CREATE_PORTAL, DRAG_PORTAL

### Community 220 - "Модуль release (with)"
Cohesion: 0.18
Nodes (11): with, distribution, if-no-files-found, java-version, key, merge-multiple, name, path (+3 more)

### Community 221 - "Модуль FUNDING.yml"
Cohesion: 0.18
Nodes (10): community_bridge, custom, github, issuehunt, ko_fi, liberapay, open_collective, otechie (+2 more)

### Community 222 - "Модуль IplClientCommand"
Cohesion: 0.31
Nodes (5): IplClientCommand, PortalShadow, black, none, purple_glass

### Community 227 - "Миксины Sable, Flywheel и Create"
Cohesion: 0.03
Nodes (21): AssemblyHelperMixin, FlywheelCompilationMixin, FlywheelEngineOriginMixin, FlywheelVisualizationManagerMixin, PocketRenderFrameMixin, RenderDispatcherBlockEntityClipMixin, RenderDispatcherSingleBlockMixin, CompanionProjectOutMixin (+13 more)

### Community 228 - "Модуль fp_flags (DisableFloatingPointExceptionsFlags)"
Cohesion: 0.27
Nodes (4): DisableFloatingPointExceptionsFlags, feholdexcept(), fesetenv(), FlushToZeroDenormalsAreZeroFlags

### Community 229 - "Модуль release.yml"
Cohesion: 0.22
Nodes (9): needs, permissions, runs-on, timeout-minutes, jobs, jar, name, permissions (+1 more)

### Community 233 - "Описания ограничений параллельного солвера"
Cohesion: 0.25
Nodes (8): ConstraintDesc, GenericMultibodyInternal, GenericOneBodyNongrouped, GenericTwoBodyNongrouped, OneBodyGrouped, OneBodyNongrouped, TwoBodyGrouped, TwoBodyNongrouped

### Community 236 - "Модуль draft_release"
Cohesion: 0.22
Nodes (9): default, description, type, draft_release, on, push, workflow_dispatch, tags (+1 more)

### Community 243 - "Модуль release (natives)"
Cohesion: 0.25
Nodes (8): natives, arch, os, name, runs-on, strategy, timeout-minutes, matrix

### Community 253 - "Модуль portal_wand (Immersive Portals Handheld Tool Ite)"
Cohesion: 0.32
Nodes (8): Command Stick Item Texture (command_stick.png), Portal Wand Item Texture (portal_wand.png), Immersive Portals Handheld Tool Item Textures, Overworld Dimension Stack Icon (overworld.png), Vanilla Dimension Stack Preview Icons, The End Dimension Stack Icon (the_end.png), The Nether Dimension Stack Icon (the_nether.png), Immersive Portals Mod Icon (icon.png)

### Community 256 - "Модуль release (steps)"
Cohesion: 0.38
Nodes (7): steps, steps, id, if, name, run, uses

### Community 262 - "Модуль opencode (graphify)"
Cohesion: 0.29
Nodes (6): command, enabled, type, mcp, graphify, $schema

### Community 263 - "Анимации порталов"
Cohesion: 0.07
Nodes (11): AnimationContext, AnimationResult, AnimationView, DeltaUnilateralPortalState, PortalAnimationDriver, RotationAnimation, IntraClusterRelation, FLIPPED (+3 more)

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

### Community 280 - "Глобальные настройки IP (IPGlobal)"
Cohesion: 0.04
Nodes (15): IplVeilShaderPreProcessor, IPGlobal, NetherPortalMode, adaptive, disabled, normal, vanilla, IPMcHelper (+7 more)

### Community 281 - "Модуль IPGlobal (RenderMode)"
Cohesion: 0.40
Nodes (5): RenderMode, compatibility, debug, none, normal

### Community 282 - "2D-геометрия и срезы (Mesh2D)"
Cohesion: 0.14
Nodes (3): SwappingFunc, Rect, Vec2d

### Community 285 - "Модуль release (env)"
Cohesion: 0.50
Nodes (4): GH_TOKEN, JAR, VERSION, env

### Community 287 - "Модуль build-cross.sh"
Cohesion: 0.67
Nodes (3): host_path(), MSYS_NO_PATHCONV, build-cross.sh script

## Knowledge Gaps
- **224 isolated node(s):** `ParallelSolverConstraints<TwoBodyConstraint>`, `NoImpacts`, `IslandManager`, `None`, `SubtreeOptimizer` (+219 more)
  These have ≤1 connection - possible missing edges or undocumented components. (Counts symbols only; 1695 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **143 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Real` connect `Коллайдеры, верёвочные связи и транспорт Rapier` to `Ядро геометрии и узкой фазы Rapier (ColliderSet, NarrowPhase)`, `Математика вращений и трения контактов Rapier`, `Островной солвер и ограничения контактов Rapier`, `Жёсткое соединение тел в Rapier (FixedJoint)`, `Шарниры, оси и моторы Rapier (GenericJoint)`, `Многозвенные механизмы и инверсная кинематика Rapier (Multibody)`, `Твёрдые тела, плавучесть и CCD в Rapier (RigidBody)`, `Пайплайн пространственных запросов и контроллер персонажа Rapier`, `Нативная фильтрация контактов по кускам в Rust (hooks.rs, LevelCollider)`, `Построители ограничений джойнтов солвера Rapier`, `Настройка частоты солвера и воксельных коллайдеров (voxel_collider.rs)`, `Пружинные соединения тел в Rapier (SpringJoint)`, `Корневой JNI-интерфейс нативной библиотеки Rapier (lib.rs)`, `Векторные срезы скоростей тел в солвере Rapier`, `Нативное расширение кусков и апертур ABI 10 (ipl_ext.rs)`, `Сброс накопленных импульсов джойнтов при флипе (joint_transit.rs)`, `Сцены физики и активные воксельные коллайдеры (scene.rs)`, `Нативная симуляция верёвок Sable в Rapier (rope.rs)`, `Отладочный рендер физической сцены Rapier`, `Штифтово-пазовый шарнир Rapier (PinSlotJoint)`, `Модуль boxes.rs`, `Нативные джойнты Sable и обновление якорей всех карт (joints.rs)`, `Нативные кинематические коллайдеры контрапций (contraptions.rs)`?**
  _High betweenness centrality (0.110) - this node is a cross-community bridge._
- **What connects `ParallelSolverConstraints<TwoBodyConstraint>`, `NoImpacts`, `IslandManager` to the rest of the system?**
  _224 weakly-connected nodes found - possible documentation gaps or missing edges._
- **Should `Ядро геометрии и узкой фазы Rapier (ColliderSet, NarrowPhase)` be split into smaller, more focused modules?**
  _Cohesion score 0.017420355566161557 - nodes in this community are weakly interconnected._
- **Why does `Vec3` connect `Состояние портала и динамическая телепортация` to `Базовые утилиты и ядро Immersive Portals (Helper, McHelper)`, `Вспомогательные структуры и диагностика IPSable`, `Миксины клиента, сети и отладки`, `Клиентский рендер порталов и телепортация IP`, `Клиентские хуки Minecraft, сети и частиц`, `Матрицы камеры и обёртки рендера (GameRenderer, Staff)`, `Сущность портала, зеркала и флип корабля (Portal, IplShipFlip)`, `Управление измерениями и глобальные порталы IP`, `Геометрические формы порталов (PortalShape, Box, Rectangular)`, `Серверный трекинг чанков через порталы и жезл порталов`, `Перенаправление сетевых пакетов по измерениям (PacketRedirection)`, `Анимации движения и вращения порталов (NormalAnimation)`, `Серверная телепортация игроков и сущностей`, `Предметы-инструменты IP и периферия (PortalWandItem)`, `Хуки взаимодействия игрока с блоками и освещения Flywheel`, `Коллизии сущностей на границе портала (PortalCollisionHandler)`, `Команды управления порталами и кораблями (/portal, /ipxsable)`, `Дерево проекций корабля и запросы по кускам (IplProjectionTree)`, `Стек измерений и загрузчики чанков (Dimension Stack)`, `Маршрутизация моделей блок-сущностей и перехват Flywheel`, `Целочисленные коробки и поиск рамок Незер-портала (IntBox)`, `Порталы мирового зацикливания (WorldWrappingPortal)`, `Реестр и рендер контрапций Create на кораблях (IplContraptions)`, `Дерево проекций и карта поз (IplProjectionTree)`, `Разрезание и маршрутизация 3D-моделей через проёмы (IplRouteSolver)`, `Кватернионы и привязка порталов к кораблям (IplShipPortalAnchor)`, `Переезд корабля между измерениями и призрак (IplParentDimSync)`, `Отображение поз проекций корабля (IplStraddlePoseMap)`, `Проходы отрисовки проекций и трекинг кораблей (LevelRendererProjection)`, `Луч посоха Sable через цепочки порталов (IplStaffBeamRoutes)`, `NBT-сериализация меток кусков и сессий`, `Мост Sable и правка блоков на проекции (SableBridge, BlockManipulation)`, `Рейкасты и захват посохом сквозь проекции (IplProjectionRaycast)`, `Драйверы анимации углов портала (PortalAnimation)`, `Ортогональные повороты сетки блоков (AARotation, IntMatrix3)`, `Форма и границы портала (PortalLike)`, `Маршрутизация плотов между измерениями и масштаб Pocket Sized`, `Перетаскивание корабля посохом через портал (StaffDragSession)`, `Сопоставление блочных рамок кастомных порталов (BlockPortalShape)`, `Билеты загрузки чанков и отладочные команды IP (ImmPtlChunkTickets)`, `Коллизии сущностей с порталами (CollisionHelper)`, `Сессии проекций в Атласе и выбор флипа (IplAtlasStraddleSession)`, `Трекер истории кусков и протяжка проёмов (IplPieceTracker)`, `Черновое построение портала жезлом (ProtoPortal)`, `Жизненный цикл сессий и пути порталов (IplSessionLifecycle)`, `Разрушаемые и Незер-порталы (BreakablePortalEntity)`, `Перенос частиц сквозь порталы (ParticleTeleportation)`, `Геометрия апертур и разбиение формы контрапции (IplContraptionShape)`, `Клиентские события и сеть IP`, `Чтение и декодирование NBT-данных порталов`, `Отрисовка секций корабля по кускам (IplPieceRender)`, `Отсечение невидимых зон за порталом (FrustumCuller)`, `Миксины пайплайна Rapier3D и перехват констрейнтов`, `Хуки привязки GL-шейдеров и диагностика клипа (IplProgramBindHook)`, `Интеграция смены гравитации (GravityChangerInterface)`, `Цепочка захвата посоха при флипе корабля (IplGrabChain)`, `Поворот и смещение камеры в портале (MixinCamera)`, `Синхронизация карт верёвок и совместимость с Sodium`, `Аксессоры часов интерполяции, луча посоха и масс`, `Видимость порталов и аппаратные GL-запросы (PortalRenderInfo)`, `Выбор цели посохом через портал (IplStraddleStaffPick)`, `Отрисовка каркасных линий и рамок жезла (WireRenderingHelper)`, `Якоря и меж-кадровая память маршрутов моделей (IplRouteMemory)`, `Клиентские отладочные команды и стартовые уведомления`, `Экранное отсечение и секции апертуры портала (PortalScreenCulling)`, `Геометрическая плоскость и проекции точек (Plane)`, `Лучевой поиск порталов (PortalUtils.raytracePortals)`, `Индикатор загрузки чанков в портале (LoadingIndicatorEntity)`, `Тени и поверхности порталов в Iris (IrisPortalSurface)`, `Режим совместимости рендера порталов с Iris`, `Рукопожатие конфигурации при входе на сервер`, `Рендер порталов через отдельный фреймбуфер (RendererUsingFrameBuffer)`, `Командные палочки отладки и управления (CommandStickItem)`, `Перенос корабля между измерениями (IplParentDimSync)`, `Сетевые кадры координат игроков на проекциях (IplEntityFrames)`, `Утилиты отрисовки фреймбуферов на экран (MyRenderHelper)`, `Сериализация форм и колебательная анимация порталов`, `Ближняя плоскость отсечения перед порталом (FrontClipping, IplPieceClip)`, `Рендер вида сквозь портал во фреймбуфер (WorldRenderInfo)`, `Отрисовка сущностей на границе портала (CrossPortalEntityRenderer)`, `Менеджер датапаков кастомной генерации порталов`, `Кэши регионов и списков чанков Sodium для порталов`, `Поиск видимых секций чанков через проём портала`, `Плавное движение привязанных порталов на клиенте (IplClientShipPortalAnchor)`, `Виджет строки измерения в меню Dimension Stack`, `Декодирование пакетов позиции игрока на проекции`, `Маршрутизация коллизий точек верёвок через проёмы (IplRopeRouting)`, `Модуль GeometryUtil`, `Миксины Sable, Flywheel и Create`, `Модуль CloudContext`, `Модуль CrossPortalPresence.java`, `Анимации порталов`, `Модуль ExampleGuiPortalRendering (GuiPortalScreen)`, `Глобальные настройки IP (IPGlobal)`, `2D-геометрия и срезы (Mesh2D)`?**
  _High betweenness centrality (0.098) - this node is a cross-community bridge._
- **Should `Базовые утилиты и ядро Immersive Portals (Helper, McHelper)` be split into smaller, more focused modules?**
  _Cohesion score 0.02645380934854619 - nodes in this community are weakly interconnected._
- **Why does `Portal` connect `Сущность портала, зеркала и флип корабля (Portal, IplShipFlip)` to `Базовые утилиты и ядро Immersive Portals (Helper, McHelper)`, `Вспомогательные структуры и диагностика IPSable`, `Клиентский рендер порталов и телепортация IP`, `Клиентские хуки Minecraft, сети и частиц`, `Матрицы камеры и обёртки рендера (GameRenderer, Staff)`, `Состояние портала и динамическая телепортация`, `Управление измерениями и глобальные порталы IP`, `Геометрические формы порталов (PortalShape, Box, Rectangular)`, `Серверный трекинг чанков через порталы и жезл порталов`, `Стек измерений (DimStack)`, `Анимации движения и вращения порталов (NormalAnimation)`, `Серверная телепортация игроков и сущностей`, `Предметы-инструменты IP и периферия (PortalWandItem)`, `Загрузка клиентских миров (ClientWorldLoader)`, `Коллизии сущностей на границе портала (PortalCollisionHandler)`, `Команды управления порталами и кораблями (/portal, /ipxsable)`, `Дерево проекций корабля и запросы по кускам (IplProjectionTree)`, `Стек измерений и загрузчики чанков (Dimension Stack)`, `Порталы мирового зацикливания (WorldWrappingPortal)`, `Реестр и рендер контрапций Create на кораблях (IplContraptions)`, `Дерево проекций и карта поз (IplProjectionTree)`, `Разрезание и маршрутизация 3D-моделей через проёмы (IplRouteSolver)`, `Кватернионы и привязка порталов к кораблям (IplShipPortalAnchor)`, `Синхронизация клиентских миров и пакетов верёвок`, `Переезд корабля между измерениями и призрак (IplParentDimSync)`, `Отображение поз проекций корабля (IplStraddlePoseMap)`, `Проходы отрисовки проекций и трекинг кораблей (LevelRendererProjection)`, `Триангуляция 2D-сеток формы портала (Mesh2D)`, `Луч посоха Sable через цепочки порталов (IplStaffBeamRoutes)`, `NBT-сериализация меток кусков и сессий`, `Мост Sable и правка блоков на проекции (SableBridge, BlockManipulation)`, `Рейкасты и захват посохом сквозь проекции (IplProjectionRaycast)`, `Драйверы анимации углов портала (PortalAnimation)`, `Контексты рендера шейдеров Iris в порталах (IrisViewContexts)`, `Форма и границы портала (PortalLike)`, `Контроллер перехода, сцены Атласа и JNI-мост (IplTransitController)`, `Перетаскивание корабля посохом через портал (StaffDragSession)`, `Коллизии сущностей с порталами (CollisionHelper)`, `Сессии проекций в Атласе и выбор флипа (IplAtlasStraddleSession)`, `Трекер истории кусков и протяжка проёмов (IplPieceTracker)`, `Черновое построение портала жезлом (ProtoPortal)`, `Жизненный цикл сессий и пути порталов (IplSessionLifecycle)`, `Разрушаемые и Незер-порталы (BreakablePortalEntity)`, `Перенос частиц сквозь порталы (ParticleTeleportation)`, `Геометрия апертур и разбиение формы контрапции (IplContraptionShape)`, `Клиентские события и сеть IP`, `Чтение и декодирование NBT-данных порталов`, `Отсечение невидимых зон за порталом (FrustumCuller)`, `Клиентское хранилище сессий и куски призрака (IplStraddleSessionStore)`, `Интеграция смены гравитации (GravityChangerInterface)`, `Парсеры аргументов команд порталов`, `Цепочка захвата посоха при флипе корабля (IplGrabChain)`, `Поворот и смещение камеры в портале (MixinCamera)`, `Видимость порталов и аппаратные GL-запросы (PortalRenderInfo)`, `Основной рендерер порталов под шейдеры Iris (IrisPortalRenderer)`, `Выбор цели посохом через портал (IplStraddleStaffPick)`, `Отрисовка каркасных линий и рамок жезла (WireRenderingHelper)`, `Форматирование NBT-информации о порталах в чат`, `Экранное отсечение и секции апертуры портала (PortalScreenCulling)`, `Геометрическая плоскость и проекции точек (Plane)`, `Лучевой поиск порталов (PortalUtils.raytracePortals)`, `Тени и поверхности порталов в Iris (IrisPortalSurface)`, `Формы зажигания порталов и блок-помощник (NetherPortalLikeForm)`, `Режим совместимости рендера порталов с Iris`, `Рендер порталов через трафарет буфера (RendererUsingStencil)`, `Рендер порталов через отдельный фреймбуфер (RendererUsingFrameBuffer)`, `Сетевые кадры координат игроков на проекциях (IplEntityFrames)`, `Ближняя плоскость отсечения перед порталом (FrontClipping, IplPieceClip)`, `Рендер вида сквозь портал во фреймбуфер (WorldRenderInfo)`, `Отрисовка сущностей на границе портала (CrossPortalEntityRenderer)`, `Кэши регионов и списков чанков Sodium для порталов`, `Экспериментальный рендерер порталов для Iris`, `Поиск видимых секций чанков через проём портала`, `Плавное движение привязанных порталов на клиенте (IplClientShipPortalAnchor)`, `Поддержка масштабирования сущностей Pehkui (ScaleUtils)`, `Автопривязка Незер-порталов на борту кораблей (IplShipNetherPortal)`, `Отладочный режим отрисовки порталов (RendererDebug)`, `Модуль IrisPortalBackdrop`, `Модуль RendererDummy`, `Анимация портала по умолчанию`, `Модуль CrossPortalPresence.java`, `Анимации порталов`, `Глобальные настройки IP (IPGlobal)`, `2D-геометрия и срезы (Mesh2D)`?**
  _High betweenness centrality (0.068) - this node is a cross-community bridge._
- **Should `Математика вращений и трения контактов Rapier` be split into smaller, more focused modules?**
  _Cohesion score 0.015107743310442814 - nodes in this community are weakly interconnected._