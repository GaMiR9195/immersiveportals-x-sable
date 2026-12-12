# Тени и поверхности порталов в Iris (IrisPortalSurface)

> 31 nodes · cohesion 0.11

## Key Concepts

- **ShadowCaster** (14 connections) — `src/main/java/qouteall/imm_ptl/core/compat/iris_compatibility/IrisPortalSurface.java`
- **IrisPortalSurface** (13 connections) — `src/main/java/qouteall/imm_ptl/core/compat/iris_compatibility/IrisPortalSurface.java`
- **.renderSurface()** (11 connections) — `src/main/java/qouteall/imm_ptl/core/compat/iris_compatibility/IrisPortalSurface.java`
- **.renderShadowCasters()** (9 connections) — `src/main/java/qouteall/imm_ptl/core/compat/iris_compatibility/IrisPortalSurface.java`
- **.ShadowCaster()** (9 connections) — `src/main/java/qouteall/imm_ptl/core/compat/iris_compatibility/IrisPortalSurface.java`
- **net.minecraft.client.renderer.texture.TextureAtlasSprite** (8 connections)
- **Backdrop** (7 connections) — `src/main/java/qouteall/imm_ptl/core/compat/iris_compatibility/IrisPortalSurface.java`
- **.peek()** (6 connections) — `src/main/java/qouteall/imm_ptl/core/compat/iris_compatibility/IrisPortalBackdrop.java`
- **.getId()** (5 connections) — `src/main/java/qouteall/imm_ptl/core/compat/iris_compatibility/IrisPortalSurface.java`
- **.backdropLocation()** (5 connections) — `src/main/java/qouteall/imm_ptl/core/compat/iris_compatibility/IrisPortalSurface.java`
- **.emit()** (5 connections) — `src/main/java/qouteall/imm_ptl/core/compat/iris_compatibility/IrisPortalSurface.java`
- **.subdivide()** (4 connections) — `src/main/java/qouteall/imm_ptl/core/compat/iris_compatibility/IrisPortalSurface.java`
- **Override** (4 connections)
- **.peekAttachment()** (4 connections) — `src/main/java/qouteall/imm_ptl/core/compat/iris_compatibility/IrisViewContexts.java`
- **.markSpriteActive()** (4 connections) — `src/main/java/qouteall/imm_ptl/core/compat/sodium_compatibility/SodiumInterface.java`
- **.load()** (3 connections) — `src/main/java/qouteall/imm_ptl/core/compat/iris_compatibility/IrisPortalSurface.java`
- **.shadowBuffers()** (3 connections) — `src/main/java/qouteall/imm_ptl/core/compat/iris_compatibility/IrisPortalSurface.java`
- **.clipToCell()** (3 connections) — `src/main/java/qouteall/imm_ptl/core/compat/iris_compatibility/IrisPortalSurface.java`
- **.emitTile()** (3 connections) — `src/main/java/qouteall/imm_ptl/core/compat/iris_compatibility/IrisPortalSurface.java`
- **net.minecraft.client.renderer.texture.AbstractTexture** (2 connections)
- **.textureIdOfSlot()** (2 connections) — `src/main/java/qouteall/imm_ptl/core/compat/iris_compatibility/IrisPortalBackdrop.java`
- **.Backdrop()** (2 connections) — `src/main/java/qouteall/imm_ptl/core/compat/iris_compatibility/IrisPortalSurface.java`
- **.releaseId()** (2 connections) — `src/main/java/qouteall/imm_ptl/core/compat/iris_compatibility/IrisPortalSurface.java`
- **.setFilter()** (2 connections) — `src/main/java/qouteall/imm_ptl/core/compat/iris_compatibility/IrisPortalSurface.java`
- **.clamp01()** (2 connections) — `src/main/java/qouteall/imm_ptl/core/compat/iris_compatibility/IrisPortalSurface.java`
- *... and 6 more nodes in this community*

## Relationships

- [Клиентские хуки Minecraft, сети и частиц](Клиентские_хуки_Minecraft,_сети_и_частиц.md) (6 shared connections)
- [Контексты рендера шейдеров Iris в порталах (IrisViewContexts)](Контексты_рендера_шейдеров_Iris_в_порталах_IrisViewContexts.md) (4 shared connections)
- [Загрузчик клиентских миров и звук через порталы (ClientWorldLoader)](Загрузчик_клиентских_миров_и_звук_через_порталы_ClientWorldLoader.md) (3 shared connections)
- [Модуль IrisPortalBackdrop](Модуль_IrisPortalBackdrop.md) (3 shared connections)
- [Предметы-инструменты IP и периферия (PortalWandItem)](Предметы-инструменты_IP_и_периферия_PortalWandItem.md) (3 shared connections)
- [Матрицы камеры и обёртки рендера (GameRenderer, Staff)](Матрицы_камеры_и_обёртки_рендера_GameRenderer,_Staff.md) (3 shared connections)
- [Сущность портала, зеркала и флип корабля (Portal, IplShipFlip)](Сущность_портала,_зеркала_и_флип_корабля_Portal,_IplShipFlip.md) (3 shared connections)
- [Мост вызовов при активном моде Sodium (SodiumInterface)](Мост_вызовов_при_активном_моде_Sodium_SodiumInterface.md) (2 shared connections)
- [Разрушаемые и Незер-порталы (BreakablePortalEntity)](Разрушаемые_и_Незер-порталы_BreakablePortalEntity.md) (2 shared connections)
- [Состояние портала и динамическая телепортация](Состояние_портала_и_динамическая_телепортация.md) (2 shared connections)
- [Запись и обрезка квадов моделей (IplModelRecorder, ClippedQuadConsumer)](Запись_и_обрезка_квадов_моделей_IplModelRecorder,_ClippedQuadConsumer.md) (2 shared connections)
- [Клиентский рендер порталов и телепортация IP](Клиентский_рендер_порталов_и_телепортация_IP.md) (1 shared connections)

## Source Files

- `src/main/java/qouteall/imm_ptl/core/compat/iris_compatibility/IrisPortalBackdrop.java`
- `src/main/java/qouteall/imm_ptl/core/compat/iris_compatibility/IrisPortalSurface.java`
- `src/main/java/qouteall/imm_ptl/core/compat/iris_compatibility/IrisViewContexts.java`
- `src/main/java/qouteall/imm_ptl/core/compat/sodium_compatibility/SodiumInterface.java`

## Audit Trail

- EXTRACTED: 85 (91%)
- INFERRED: 8 (9%)
- AMBIGUOUS: 0 (0%)

---

*Part of the graphify knowledge wiki. See [index](index.md) to navigate.*