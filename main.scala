// Scala 3 函数组合示例
@main
def main(): Unit =
  // 定义基础函数
  val f: Int => Int = _ + 1   // 加1
  val g: Int => Int = _ * 2   // 乘2

  // andThen: 先执行调用者，再执行参数
  val fThenG = f.andThen(g)
  println(s"(1 + 1) * 2 = ${fThenG(1)}")

  // compose: 先执行参数，再执行调用者
  val fComposeG = f.compose(g)
  println(s"(1 * 2) + 1 = ${fComposeG(1)}")

  // 使用 |@| 操作符 (需要 cats)
  // 这里演示手动实现

  // 函数的函数: 高阶函数转换
  def pipe[T](f: T => T): T => T = f
  val result = pipe(f)(5)
  println(s"pipe(f)(5) = $result")

  // 使用 |> (pipe) 操作符 (Scala 3)
  // 需要定义隐式

  // 双向组合
  def swapCompose[A, B, C](f: A => B, g: B => C): A => C = f andThen g
  val h = swapCompose(f, g)
  println(s"组合函数 h(3) = ${h(3)}")

  // 组合多个函数
  val functions = List((_: Int) + 1, (_: Int) * 2, (_: Int) - 3)
  val combined = functions.reduce(_ andThen _)
  println(s"组合多个函数: combined(5) = ${combined(5)}")

  // 函数的flip
  def flip[A, B, C](f: A => B => C): B => A => C =
    (b: B) => (a: A) => f(a)(b)

  val f1: Int => Int => Int = (a: Int) => (b: Int) => a + b
  val flipped = flip(f1)
  println(s"flip: flipped(2)(3) = ${flipped(2)(3)}")

// 柯里化函数的组合
@main
def curriedComposition(): Unit =
  def f(a: Int)(b: Int): Int = a + b
  def g(c: Int): Int = c * 2

  // 组合柯里化函数
  def composeCurried(f: Int => Int => Int, g: Int => Int): Int => Int =
    (x: Int) => f(g(x))(x)

  val h = composeCurried(f, g)
  println(s"组合柯里化函数 h(3) = ${h(3)}")  // 3*2 + 3 = 9
