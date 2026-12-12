# Модуль CloudContext

> 8 nodes · cohesion 0.36

## Key Concepts

- **CloudContext** (16 connections) — `src/main/java/qouteall/imm_ptl/core/render/context_management/CloudContext.java`
- **.portal_onEndCloudRendering()** (5 connections) — `src/main/java/qouteall/imm_ptl/core/mixin/client/render/optimization/MixinLevelRenderer_Clouds.java`
- **.portal_yieldCloudContext()** (4 connections) — `src/main/java/qouteall/imm_ptl/core/mixin/client/render/optimization/MixinLevelRenderer_Clouds.java`
- **.init()** (3 connections) — `src/main/java/qouteall/imm_ptl/core/render/context_management/CloudContext.java`
- **.appendContext()** (2 connections) — `src/main/java/qouteall/imm_ptl/core/render/context_management/CloudContext.java`
- **.cleanup()** (2 connections) — `src/main/java/qouteall/imm_ptl/core/render/context_management/CloudContext.java`
- **.CloudContext()** (1 connections) — `src/main/java/qouteall/imm_ptl/core/render/context_management/CloudContext.java`
- **.dispose()** (1 connections) — `src/main/java/qouteall/imm_ptl/core/render/context_management/CloudContext.java`

## Relationships

- [Переключение миров при рендере и буферы (MixinLevelRenderer)](Переключение_миров_при_рендере_и_буферы_MixinLevelRenderer.md) (4 shared connections)
- [Управление измерениями и глобальные порталы IP](Управление_измерениями_и_глобальные_порталы_IP.md) (3 shared connections)
- [Клиентский рендер порталов и телепортация IP](Клиентский_рендер_порталов_и_телепортация_IP.md) (3 shared connections)
- [Клиентское перетаскивание порталов жезлом (PortalWandDrag)](Клиентское_перетаскивание_порталов_жезлом_PortalWandDrag.md) (1 shared connections)
- [Состояние портала и динамическая телепортация](Состояние_портала_и_динамическая_телепортация.md) (1 shared connections)
- [Инъекции миксинов рендера, сборки и совместимости](Инъекции_миксинов_рендера,_сборки_и_совместимости.md) (1 shared connections)
- [Кэш OpenGL-ресурсов для вложенных проходов порталов](Кэш_OpenGL-ресурсов_для_вложенных_проходов_порталов.md) (1 shared connections)

## Source Files

- `src/main/java/qouteall/imm_ptl/core/mixin/client/render/optimization/MixinLevelRenderer_Clouds.java`
- `src/main/java/qouteall/imm_ptl/core/render/context_management/CloudContext.java`

## Audit Trail

- EXTRACTED: 24 (100%)
- INFERRED: 0 (0%)
- AMBIGUOUS: 0 (0%)

---

*Part of the graphify knowledge wiki. See [index](index.md) to navigate.*