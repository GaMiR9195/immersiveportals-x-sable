# Доступ к секциям рендера чанков (IERenderSection)

> 16 nodes · cohesion 0.19

## Key Concepts

- **IERenderSection** (9 connections) — `src/main/java/qouteall/imm_ptl/core/ducks/IERenderSection.java`
- **MixinRenderSection** (9 connections) — `src/main/java/qouteall/imm_ptl/core/mixin/client/render/MixinRenderSection.java`
- **.getRenderSectionAt()** (9 connections) — `src/main/java/qouteall/imm_ptl/core/render/ImmPtlViewArea.java`
- **Override** (4 connections)
- **.portal_fullyReset()** (4 connections) — `src/main/java/qouteall/imm_ptl/core/mixin/client/render/MixinRenderSection.java`
- **.portal_fullyReset()** (3 connections) — `src/main/java/qouteall/imm_ptl/core/ducks/IERenderSection.java`
- **.portal_getMark()** (3 connections) — `src/main/java/qouteall/imm_ptl/core/ducks/IERenderSection.java`
- **.portal_setIndex()** (3 connections) — `src/main/java/qouteall/imm_ptl/core/ducks/IERenderSection.java`
- **.portal_setMark()** (3 connections) — `src/main/java/qouteall/imm_ptl/core/ducks/IERenderSection.java`
- **.portal_getMark()** (3 connections) — `src/main/java/qouteall/imm_ptl/core/mixin/client/render/MixinRenderSection.java`
- **.portal_setIndex()** (3 connections) — `src/main/java/qouteall/imm_ptl/core/mixin/client/render/MixinRenderSection.java`
- **.portal_setMark()** (3 connections) — `src/main/java/qouteall/imm_ptl/core/mixin/client/render/MixinRenderSection.java`
- **.reset()** (3 connections) — `src/main/java/qouteall/imm_ptl/core/mixin/client/render/MixinRenderSection.java`
- **.onChunkUnload()** (2 connections) — `src/main/java/qouteall/imm_ptl/core/render/ImmPtlViewArea.java`
- **IERenderSection.java** (1 connections) — `src/main/java/qouteall/imm_ptl/core/ducks/IERenderSection.java`
- **SectionRenderDispatcher.RenderSection** (1 connections)

## Relationships

- [Область видимых секций рендера миров IP (ImmPtlViewArea)](Область_видимых_секций_рендера_миров_IP_ImmPtlViewArea.md) (4 shared connections)
- [Инъекции миксинов рендера, сборки и совместимости](Инъекции_миксинов_рендера,_сборки_и_совместимости.md) (3 shared connections)
- [Адаптация окклюзии чанков Sodium к порталам](Адаптация_окклюзии_чанков_Sodium_к_порталам.md) (2 shared connections)
- [Целочисленные коробки и поиск рамок Незер-портала (IntBox)](Целочисленные_коробки_и_поиск_рамок_Незер-портала_IntBox.md) (2 shared connections)
- [Базовые утилиты и ядро Immersive Portals (Helper, McHelper)](Базовые_утилиты_и_ядро_Immersive_Portals_Helper,_McHelper.md) (1 shared connections)
- [Клиентский рендер порталов и телепортация IP](Клиентский_рендер_порталов_и_телепортация_IP.md) (1 shared connections)
- [Маршрутизация плотов между измерениями и масштаб Pocket Sized](Маршрутизация_плотов_между_измерениями_и_масштаб_Pocket_Sized.md) (1 shared connections)
- [Вспомогательные структуры и диагностика IPSable](Вспомогательные_структуры_и_диагностика_IPSable.md) (1 shared connections)
- [Стек измерений и загрузчики чанков (Dimension Stack)](Стек_измерений_и_загрузчики_чанков_Dimension_Stack.md) (1 shared connections)
- [Поиск видимых секций чанков через проём портала](Поиск_видимых_секций_чанков_через_проём_портала.md) (1 shared connections)

## Source Files

- `src/main/java/qouteall/imm_ptl/core/ducks/IERenderSection.java`
- `src/main/java/qouteall/imm_ptl/core/mixin/client/render/MixinRenderSection.java`
- `src/main/java/qouteall/imm_ptl/core/render/ImmPtlViewArea.java`

## Audit Trail

- EXTRACTED: 32 (80%)
- INFERRED: 8 (20%)
- AMBIGUOUS: 0 (0%)

---

*Part of the graphify knowledge wiki. See [index](index.md) to navigate.*