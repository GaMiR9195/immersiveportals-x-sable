# Мост вызовов при активном моде Sodium (SodiumInterface)

> 23 nodes · cohesion 0.15

## Key Concepts

- **OnSodiumPresent** (11 connections) — `src/main/java/qouteall/imm_ptl/core/compat/sodium_compatibility/SodiumInterface.java`
- **Invoker** (10 connections) — `src/main/java/qouteall/imm_ptl/core/compat/sodium_compatibility/SodiumInterface.java`
- **IESodiumWorldRenderer** (8 connections) — `src/main/java/qouteall/imm_ptl/core/compat/mixin/sodium/IESodiumWorldRenderer.java`
- **Override** (8 connections)
- **.restoreContextWithCurrentWorldRenderer()** (6 connections) — `src/main/java/qouteall/imm_ptl/core/compat/sodium_compatibility/SodiumInterface.java`
- **.switchContextWithCurrentWorldRenderer()** (6 connections) — `src/main/java/qouteall/imm_ptl/core/compat/sodium_compatibility/SodiumInterface.java`
- **.ip_getLastCameraPos()** (5 connections) — `src/main/java/qouteall/imm_ptl/core/compat/mixin/sodium/IESodiumWorldRenderer.java`
- **.ip_getRenderSectionManager()** (5 connections) — `src/main/java/qouteall/imm_ptl/core/compat/mixin/sodium/IESodiumWorldRenderer.java`
- **.ip_setLastCameraPos()** (5 connections) — `src/main/java/qouteall/imm_ptl/core/compat/mixin/sodium/IESodiumWorldRenderer.java`
- **.ip_swapContext()** (5 connections) — `src/main/java/qouteall/imm_ptl/core/compat/sodium_compatibility/IESodiumRenderSectionManager.java`
- **.isRenderDistanceOutdated()** (4 connections) — `src/main/java/qouteall/imm_ptl/core/compat/sodium_compatibility/SodiumInterface.java`
- **.ip_getRenderDistance()** (3 connections) — `src/main/java/qouteall/imm_ptl/core/compat/mixin/sodium/IESodiumWorldRenderer.java`
- **.createNewContext()** (3 connections) — `src/main/java/qouteall/imm_ptl/core/compat/sodium_compatibility/SodiumInterface.java`
- **.isRenderDistanceOutdated()** (3 connections) — `src/main/java/qouteall/imm_ptl/core/compat/sodium_compatibility/SodiumInterface.java`
- **.onClientChunkLoaded()** (3 connections) — `src/main/java/qouteall/imm_ptl/core/compat/sodium_compatibility/SodiumInterface.java`
- **.createNewContext()** (3 connections) — `src/main/java/qouteall/imm_ptl/core/compat/sodium_compatibility/SodiumInterface.java`
- **.markSpriteActive()** (3 connections) — `src/main/java/qouteall/imm_ptl/core/compat/sodium_compatibility/SodiumInterface.java`
- **.onClientChunkLoaded()** (3 connections) — `src/main/java/qouteall/imm_ptl/core/compat/sodium_compatibility/SodiumInterface.java`
- **.onClientChunkUnloaded()** (3 connections) — `src/main/java/qouteall/imm_ptl/core/compat/sodium_compatibility/SodiumInterface.java`
- **Vector3d** (2 connections)
- **.restoreContextWithCurrentWorldRenderer()** (2 connections) — `src/main/java/qouteall/imm_ptl/core/compat/sodium_compatibility/SodiumInterface.java`
- **.switchContextWithCurrentWorldRenderer()** (2 connections) — `src/main/java/qouteall/imm_ptl/core/compat/sodium_compatibility/SodiumInterface.java`
- **.isSodiumPresent()** (2 connections) — `src/main/java/qouteall/imm_ptl/core/compat/sodium_compatibility/SodiumInterface.java`

## Relationships

- [Синхронизация карт верёвок и совместимость с Sodium](Синхронизация_карт_верёвок_и_совместимость_с_Sodium.md) (8 shared connections)
- [Переключение миров при рендере и буферы (MixinLevelRenderer)](Переключение_миров_при_рендере_и_буферы_MixinLevelRenderer.md) (5 shared connections)
- [Аксессоры часов интерполяции, луча посоха и масс](Аксессоры_часов_интерполяции,_луча_посоха_и_масс.md) (4 shared connections)
- [Загрузчик клиентских миров и звук через порталы (ClientWorldLoader)](Загрузчик_клиентских_миров_и_звук_через_порталы_ClientWorldLoader.md) (4 shared connections)
- [Клиентский рендер порталов и телепортация IP](Клиентский_рендер_порталов_и_телепортация_IP.md) (3 shared connections)
- [Тени и поверхности порталов в Iris (IrisPortalSurface)](Тени_и_поверхности_порталов_в_Iris_IrisPortalSurface.md) (2 shared connections)
- [Клиентская карта загруженных чанков IP (ImmPtlClientChunkMap)](Клиентская_карта_загруженных_чанков_IP_ImmPtlClientChunkMap.md) (2 shared connections)
- [Инъекции миксинов рендера, сборки и совместимости](Инъекции_миксинов_рендера,_сборки_и_совместимости.md) (1 shared connections)
- [Управление измерениями и глобальные порталы IP](Управление_измерениями_и_глобальные_порталы_IP.md) (1 shared connections)
- [Точка входа мода для NeoForge (IPModEntry)](Точка_входа_мода_для_NeoForge_IPModEntry.md) (1 shared connections)

## Source Files

- `src/main/java/qouteall/imm_ptl/core/compat/mixin/sodium/IESodiumWorldRenderer.java`
- `src/main/java/qouteall/imm_ptl/core/compat/sodium_compatibility/IESodiumRenderSectionManager.java`
- `src/main/java/qouteall/imm_ptl/core/compat/sodium_compatibility/SodiumInterface.java`

## Audit Trail

- EXTRACTED: 52 (76%)
- INFERRED: 16 (24%)
- AMBIGUOUS: 0 (0%)

---

*Part of the graphify knowledge wiki. See [index](index.md) to navigate.*