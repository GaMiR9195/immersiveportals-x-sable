# Разрушаемые и Незер-порталы (BreakablePortalEntity)

> 48 nodes · cohesion 0.07

## Key Concepts

- **BreakablePortalEntity** (39 connections) — `src/main/java/qouteall/imm_ptl/core/portal/nether_portal/BreakablePortalEntity.java`
- **.getCurrentCameraPos()** (19 connections) — `src/main/java/qouteall/imm_ptl/core/CHelper.java`
- **NetherPortalEntity** (13 connections) — `src/main/java/qouteall/imm_ptl/core/portal/nether_portal/NetherPortalEntity.java`
- **GeneralBreakablePortal** (12 connections) — `src/main/java/qouteall/imm_ptl/core/portal/nether_portal/GeneralBreakablePortal.java`
- **.renderBreakablePortalOverlay()** (10 connections) — `src/main/java/qouteall/imm_ptl/core/render/OverlayRendering.java`
- **.render()** (10 connections) — `src/main/java/qouteall/imm_ptl/core/render/PortalEntityRenderer.java`
- **.onRenderPortalEntity()** (9 connections) — `src/main/java/qouteall/imm_ptl/core/render/OverlayRendering.java`
- **.markShouldBreak()** (8 connections) — `src/main/java/qouteall/imm_ptl/core/portal/nether_portal/BreakablePortalEntity.java`
- **.checkPortalIntegrity()** (7 connections) — `src/main/java/qouteall/imm_ptl/core/portal/nether_portal/BreakablePortalEntity.java`
- **.isPortalPaired()** (7 connections) — `src/main/java/qouteall/imm_ptl/core/portal/nether_portal/BreakablePortalEntity.java`
- **OverlayInfo** (7 connections) — `src/main/java/qouteall/imm_ptl/core/portal/nether_portal/BreakablePortalEntity.java`
- **.tick()** (7 connections) — `src/main/java/qouteall/imm_ptl/core/portal/nether_portal/BreakablePortalEntity.java`
- **.isOtherSideChunkLoaded()** (6 connections) — `src/main/java/qouteall/imm_ptl/core/portal/Portal.java`
- **OverlayRendering** (6 connections) — `src/main/java/qouteall/imm_ptl/core/render/OverlayRendering.java`
- **.getQuads()** (6 connections) — `src/main/java/qouteall/imm_ptl/core/render/OverlayRendering.java`
- **.frameLevel()** (5 connections) — `src/main/java/qouteall/imm_ptl/core/portal/nether_portal/BreakablePortalEntity.java`
- **.addSoundAndParticle()** (5 connections) — `src/main/java/qouteall/imm_ptl/core/portal/nether_portal/NetherPortalEntity.java`
- **.getActualOverlay()** (5 connections) — `src/main/java/qouteall/imm_ptl/core/portal/nether_portal/NetherPortalEntity.java`
- **.getPointInPlane()** (5 connections) — `src/main/java/qouteall/imm_ptl/core/portal/Portal.java`
- **.breakPortalOnThisSide()** (4 connections) — `src/main/java/qouteall/imm_ptl/core/portal/nether_portal/BreakablePortalEntity.java`
- **.getActualOverlay()** (4 connections) — `src/main/java/qouteall/imm_ptl/core/portal/nether_portal/BreakablePortalEntity.java`
- **.isPortalValid()** (4 connections) — `src/main/java/qouteall/imm_ptl/core/portal/nether_portal/BreakablePortalEntity.java`
- **Override** (4 connections)
- **GeneralBreakablePortal.java** (4 connections) — `src/main/java/qouteall/imm_ptl/core/portal/nether_portal/GeneralBreakablePortal.java`
- **Override** (4 connections)
- *... and 23 more nodes in this community*

## Relationships

- [Сущность портала, зеркала и флип корабля (Portal, IplShipFlip)](Сущность_портала,_зеркала_и_флип_корабля_Portal,_IplShipFlip.md) (21 shared connections)
- [Базовые утилиты и ядро Immersive Portals (Helper, McHelper)](Базовые_утилиты_и_ядро_Immersive_Portals_Helper,_McHelper.md) (21 shared connections)
- [Клиентский рендер порталов и телепортация IP](Клиентский_рендер_порталов_и_телепортация_IP.md) (7 shared connections)
- [Переключение миров при рендере и буферы (MixinLevelRenderer)](Переключение_миров_при_рендере_и_буферы_MixinLevelRenderer.md) (7 shared connections)
- [Команды управления порталами и кораблями (/portal, /ipxsable)](Команды_управления_порталами_и_кораблями_-portal,_-ipxsable.md) (6 shared connections)
- [Состояние портала и динамическая телепортация](Состояние_портала_и_динамическая_телепортация.md) (5 shared connections)
- [Управление измерениями и глобальные порталы IP](Управление_измерениями_и_глобальные_порталы_IP.md) (5 shared connections)
- [Ближняя плоскость отсечения перед порталом (FrontClipping, IplPieceClip)](Ближняя_плоскость_отсечения_перед_порталом_FrontClipping,_IplPieceClip.md) (3 shared connections)
- [Порталы мирового зацикливания (WorldWrappingPortal)](Порталы_мирового_зацикливания_WorldWrappingPortal.md) (3 shared connections)
- [Формы зажигания порталов и блок-помощник (NetherPortalLikeForm)](Формы_зажигания_порталов_и_блок-помощник_NetherPortalLikeForm.md) (3 shared connections)
- [Чтение и декодирование NBT-данных порталов](Чтение_и_декодирование_NBT-данных_порталов.md) (3 shared connections)
- [Стек измерений и загрузчики чанков (Dimension Stack)](Стек_измерений_и_загрузчики_чанков_Dimension_Stack.md) (3 shared connections)

## Source Files

- `src/main/java/qouteall/imm_ptl/core/CHelper.java`
- `src/main/java/qouteall/imm_ptl/core/portal/Portal.java`
- `src/main/java/qouteall/imm_ptl/core/portal/nether_portal/BreakablePortalEntity.java`
- `src/main/java/qouteall/imm_ptl/core/portal/nether_portal/GeneralBreakablePortal.java`
- `src/main/java/qouteall/imm_ptl/core/portal/nether_portal/NetherPortalEntity.java`
- `src/main/java/qouteall/imm_ptl/core/render/FrontClipping.java`
- `src/main/java/qouteall/imm_ptl/core/render/OverlayRendering.java`
- `src/main/java/qouteall/imm_ptl/core/render/PortalEntityRenderer.java`
- `src/main/java/qouteall/imm_ptl/core/render/renderer/PortalRenderer.java`

## Audit Trail

- EXTRACTED: 175 (91%)
- INFERRED: 18 (9%)
- AMBIGUOUS: 0 (0%)

---

*Part of the graphify knowledge wiki. See [index](index.md) to navigate.*