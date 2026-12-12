# Триангуляция 2D-сеток формы портала (Mesh2D)

> 75 nodes · cohesion 0.07

## Key Concepts

- **Mesh2D** (86 connections) — `src/main/java/qouteall/q_misc_util/my_util/Mesh2D.java`
- **.invokeSculpt()** (19 connections) — `src/main/java/qouteall/imm_ptl/core/commands/PortalCommand.java`
- **.getStoredTriangleNum()** (18 connections) — `src/main/java/qouteall/q_misc_util/my_util/Mesh2D.java`
- **.isTriangleValid()** (16 connections) — `src/main/java/qouteall/q_misc_util/my_util/Mesh2D.java`
- **Vec2d** (15 connections) — `src/main/java/qouteall/q_misc_util/my_util/Vec2d.java`
- **.addTriangle()** (10 connections) — `src/main/java/qouteall/q_misc_util/my_util/Mesh2D.java`
- **.fixTJunction()** (10 connections) — `src/main/java/qouteall/q_misc_util/my_util/Mesh2D.java`
- **.enableTriangleLookup()** (9 connections) — `src/main/java/qouteall/q_misc_util/my_util/Mesh2D.java`
- **.subtractTriangleForOneTriangle()** (9 connections) — `src/main/java/qouteall/q_misc_util/my_util/Mesh2D.java`
- **.toTag()** (9 connections) — `src/main/java/qouteall/q_misc_util/my_util/Mesh2D.java`
- **.setPortalShapeByMesh()** (8 connections) — `src/main/java/qouteall/imm_ptl/core/commands/PortalCommand.java`
- **.getSlicePolygonOfCube()** (8 connections) — `src/main/java/qouteall/q_misc_util/my_util/GeometryUtil.java`
- **.addTriangle()** (8 connections) — `src/main/java/qouteall/q_misc_util/my_util/Mesh2D.java`
- **.fromTag()** (8 connections) — `src/main/java/qouteall/q_misc_util/my_util/Mesh2D.java`
- **.isPointUsed()** (8 connections) — `src/main/java/qouteall/q_misc_util/my_util/Mesh2D.java`
- **.tryFixIntersectedTriangle()** (8 connections) — `src/main/java/qouteall/q_misc_util/my_util/Mesh2D.java`
- **.tryToCollapseOuterEdgeAndTooShortEdges()** (8 connections) — `src/main/java/qouteall/q_misc_util/my_util/Mesh2D.java`
- **.crossProduct2D()** (7 connections) — `src/main/java/qouteall/q_misc_util/Helper.java`
- **.boxIntersects()** (7 connections) — `src/main/java/qouteall/q_misc_util/my_util/Mesh2D.java`
- **.compactPointStorage()** (7 connections) — `src/main/java/qouteall/q_misc_util/my_util/Mesh2D.java`
- **.getStoredPointNum()** (7 connections) — `src/main/java/qouteall/q_misc_util/my_util/Mesh2D.java`
- **.getTriangleIdListInTriangleLookup()** (7 connections) — `src/main/java/qouteall/q_misc_util/my_util/Mesh2D.java`
- **.toJson()** (7 connections) — `src/main/java/qouteall/q_misc_util/my_util/Mesh2D.java`
- **.traverseTrianglesByBB()** (7 connections) — `src/main/java/qouteall/q_misc_util/my_util/Mesh2D.java`
- **.makePortalRound()** (6 connections) — `src/main/java/qouteall/imm_ptl/core/portal/PortalManipulation.java`
- *... and 50 more nodes in this community*

## Relationships

- [Геометрические формы порталов (PortalShape, Box, Rectangular)](Геометрические_формы_порталов_PortalShape,_Box,_Rectangular.md) (20 shared connections)
- [Разбиение треугольников 2D-геометрии порталов](Разбиение_треугольников_2D-геометрии_порталов.md) (12 shared connections)
- [Базовые утилиты и ядро Immersive Portals (Helper, McHelper)](Базовые_утилиты_и_ядро_Immersive_Portals_Helper,_McHelper.md) (10 shared connections)
- [Команды управления порталами и кораблями (/portal, /ipxsable)](Команды_управления_порталами_и_кораблями_-portal,_-ipxsable.md) (8 shared connections)
- [Чтение и декодирование NBT-данных порталов](Чтение_и_декодирование_NBT-данных_порталов.md) (8 shared connections)
- [NBT-сериализация меток кусков и сессий](NBT-сериализация_меток_кусков_и_сессий.md) (7 shared connections)
- [Вспомогательные структуры и диагностика IPSable](Вспомогательные_структуры_и_диагностика_IPSable.md) (5 shared connections)
- [Модуль GeometryUtil](Модуль_GeometryUtil.md) (5 shared connections)
- [Модуль QuadTree](Модуль_QuadTree.md) (5 shared connections)
- [Поиск видимых секций чанков через проём портала](Поиск_видимых_секций_чанков_через_проём_портала.md) (4 shared connections)
- [Удалённые вызовы RPC и события жизненного цикла порталов](Удалённые_вызовы_RPC_и_события_жизненного_цикла_порталов.md) (3 shared connections)
- [Геометрическая плоскость и проекции точек (Plane)](Геометрическая_плоскость_и_проекции_точек_Plane.md) (3 shared connections)

## Source Files

- `src/main/java/qouteall/imm_ptl/core/commands/PortalCommand.java`
- `src/main/java/qouteall/imm_ptl/core/portal/PortalManipulation.java`
- `src/main/java/qouteall/imm_ptl/core/portal/shape/SpecialFlatPortalShape.java`
- `src/main/java/qouteall/q_misc_util/Helper.java`
- `src/main/java/qouteall/q_misc_util/my_util/GeometryUtil.java`
- `src/main/java/qouteall/q_misc_util/my_util/Mesh2D.java`
- `src/main/java/qouteall/q_misc_util/my_util/Vec2d.java`

## Audit Trail

- EXTRACTED: 271 (86%)
- INFERRED: 43 (14%)
- AMBIGUOUS: 0 (0%)

---

*Part of the graphify knowledge wiki. See [index](index.md) to navigate.*