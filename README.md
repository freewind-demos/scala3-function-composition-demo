# Scala3 函数组合示例

## 简介

展示 Scala 3 中函数组合的多种方式，包括 andThen、compose 等。

## 基本原理

函数组合是将多个函数合并成一个新函数的过程，新函数依次执行各个函数。

## 启动和使用

```bash
scala-cli run .
```

## 教程

### andThen vs compose

```scala
val f: Int => Int = _ + 1   // 加1
val g: Int => Int = _ * 2   // 乘2

val fThenG = f.andThen(g)   // 先 f 后 g
val fComposeG = f.compose(g) // 先 g 后 f
```

- **andThen**: `f.andThen(g)` 等同于 `x => g(f(x))`
- **compose**: `f.compose(g)` 等同于 `x => f(g(x))`

### 组合多个函数

```scala
val functions = List((_: Int) + 1, (_: Int) * 2, (_: Int) - 3)
val combined = functions.reduce(_ andThen _)
combined(5)  // (((5 + 1) * 2) - 3) = 9
```

### 柯里化函数的组合

```scala
def f(a: Int)(b: Int): Int = a + b
def g(c: Int): Int = c * 2

def composeCurried(f: Int => Int => Int, g: Int => Int): Int => Int =
  (x: Int) => f(g(x))(x)
```

## 关键代码详解

```scala
val fThenG = f.andThen(g)
println(fThenG(1))  // (1 + 1) * 2 = 4
```
先执行 f(x)，再执行 g(result)。

```scala
val fComposeG = f.compose(g)
println(fComposeG(1))  // (1 * 2) + 1 = 3
```
先执行 g(x)，再执行 f(result)。
