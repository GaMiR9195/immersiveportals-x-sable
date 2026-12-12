# Перенос частиц сквозь порталы (ParticleTeleportation)

> 47 nodes · cohesion 0.12

## Key Concepts

- **ParticleTeleportation** (30 connections) — `src/main/java/qouteall/imm_ptl/core/teleportation/ParticleTeleportation.java`
- **IEParticle** (25 connections) — `src/main/java/qouteall/imm_ptl/core/mixin/client/particle/IEParticle.java`
- **net.minecraft.client.particle.Particle** (23 connections)
- **.drawOtherSide()** (20 connections) — `src/main/java/qouteall/imm_ptl/core/teleportation/ParticleTeleportation.java`
- **.carry()** (18 connections) — `src/main/java/qouteall/imm_ptl/core/teleportation/ParticleTeleportation.java`
- **.draw()** (16 connections) — `src/main/java/qouteall/imm_ptl/core/teleportation/ParticleTeleportation.java`
- **Opening** (14 connections) — `src/main/java/qouteall/imm_ptl/core/teleportation/ParticleTeleportation.java`
- **.render()** (12 connections) — `src/main/java/qouteall/imm_ptl/core/teleportation/ParticleTeleportation.java`
- **.tick()** (12 connections) — `src/main/java/qouteall/imm_ptl/core/teleportation/ParticleTeleportation.java`
- **.setPositions()** (10 connections) — `src/main/java/qouteall/imm_ptl/core/teleportation/ParticleTeleportation.java`
- **.velocity()** (9 connections) — `src/main/java/qouteall/imm_ptl/core/teleportation/ParticleTeleportation.java`
- **.portal_getWorld()** (8 connections) — `src/main/java/qouteall/imm_ptl/core/mixin/client/particle/IEParticle.java`
- **.reach()** (8 connections) — `src/main/java/qouteall/imm_ptl/core/teleportation/ParticleTeleportation.java`
- **IEParticle.java** (6 connections) — `src/main/java/qouteall/imm_ptl/core/mixin/client/particle/IEParticle.java`
- **.ip_setWorld()** (6 connections) — `src/main/java/qouteall/imm_ptl/core/mixin/client/particle/IEParticle.java`
- **.redirectBuildGeometry()** (6 connections) — `src/main/java/qouteall/imm_ptl/core/mixin/client/particle/MixinParticleEngine.java`
- **.crossedPortal()** (6 connections) — `src/main/java/qouteall/imm_ptl/core/teleportation/ParticleTeleportation.java`
- **.mapBottom()** (6 connections) — `src/main/java/qouteall/imm_ptl/core/teleportation/ParticleTeleportation.java`
- **.noteEntrance()** (6 connections) — `src/main/java/qouteall/imm_ptl/core/teleportation/ParticleTeleportation.java`
- **.ip_getXo()** (5 connections) — `src/main/java/qouteall/imm_ptl/core/mixin/client/particle/IEParticle.java`
- **.ip_getYo()** (5 connections) — `src/main/java/qouteall/imm_ptl/core/mixin/client/particle/IEParticle.java`
- **.ip_getZo()** (5 connections) — `src/main/java/qouteall/imm_ptl/core/mixin/client/particle/IEParticle.java`
- **.beginTick()** (5 connections) — `src/main/java/qouteall/imm_ptl/core/teleportation/ParticleTeleportation.java`
- **.keepLeaving()** (5 connections) — `src/main/java/qouteall/imm_ptl/core/teleportation/ParticleTeleportation.java`
- **.otherLevel()** (5 connections) — `src/main/java/qouteall/imm_ptl/core/teleportation/ParticleTeleportation.java`
- *... and 22 more nodes in this community*

## Relationships

- [Аксессоры часов интерполяции, луча посоха и масс](Аксессоры_часов_интерполяции,_луча_посоха_и_масс.md) (15 shared connections)
- [Состояние портала и динамическая телепортация](Состояние_портала_и_динамическая_телепортация.md) (14 shared connections)
- [Матрицы камеры и обёртки рендера (GameRenderer, Staff)](Матрицы_камеры_и_обёртки_рендера_GameRenderer,_Staff.md) (10 shared connections)
- [Клиентские хуки Minecraft, сети и частиц](Клиентские_хуки_Minecraft,_сети_и_частиц.md) (9 shared connections)
- [Загрузчик клиентских миров и звук через порталы (ClientWorldLoader)](Загрузчик_клиентских_миров_и_звук_через_порталы_ClientWorldLoader.md) (7 shared connections)
- [Запись и обрезка квадов моделей (IplModelRecorder, ClippedQuadConsumer)](Запись_и_обрезка_квадов_моделей_IplModelRecorder,_ClippedQuadConsumer.md) (7 shared connections)
- [Геометрическая плоскость и проекции точек (Plane)](Геометрическая_плоскость_и_проекции_точек_Plane.md) (6 shared connections)
- [Сущность портала, зеркала и флип корабля (Portal, IplShipFlip)](Сущность_портала,_зеркала_и_флип_корабля_Portal,_IplShipFlip.md) (4 shared connections)
- [Предметы-инструменты IP и периферия (PortalWandItem)](Предметы-инструменты_IP_и_периферия_PortalWandItem.md) (3 shared connections)
- [Управление измерениями и глобальные порталы IP](Управление_измерениями_и_глобальные_порталы_IP.md) (3 shared connections)
- [Инъекции миксинов рендера, сборки и совместимости](Инъекции_миксинов_рендера,_сборки_и_совместимости.md) (2 shared connections)
- [Компиляция секций чанков и диспетчеры уровней (SectionCompilerMixin)](Компиляция_секций_чанков_и_диспетчеры_уровней_SectionCompilerMixin.md) (2 shared connections)

## Source Files

- `src/main/java/qouteall/imm_ptl/core/mixin/client/particle/IEParticle.java`
- `src/main/java/qouteall/imm_ptl/core/mixin/client/particle/MixinParticleEngine.java`
- `src/main/java/qouteall/imm_ptl/core/teleportation/ParticleTeleportation.java`

## Audit Trail

- EXTRACTED: 177 (83%)
- INFERRED: 36 (17%)
- AMBIGUOUS: 0 (0%)

---

*Part of the graphify knowledge wiki. See [index](index.md) to navigate.*