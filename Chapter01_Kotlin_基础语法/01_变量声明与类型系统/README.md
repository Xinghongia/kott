# 01_变量声明与类型系统

## 学习目标

完成本章节学习后，你将掌握：
- `val` 与 `var` 的本质区别和使用场景
- Kotlin 类型系统的层次结构
- `const val` 编译期常量的原理
- 类型推断的底层机制
- Kotlin 基础类型（Int, Long, Double 等）与 Java 的核心差异

---

## 一、val 与 var：不可变引用 vs 可变引用

### 1.1 核心概念对比

| 声明方式 | 关键字 | 引用可变性 | 相当于 Java 中的 |
|----------|--------|-----------|-------------------|
| 不可变引用 | `val` | 初始化后不可重新赋值 | `final` 变量 |
| 可变引用 | `var` | 可以重新赋值 | 普通变量 |

### 1.2 代码示例

```kotlin
fun main() {
    // val 声明不可变引用
    val name: String = "Kotlin"
    // name = "Java"  // ❌ 编译错误：Val cannot be reassigned

    // var 声明可变引用
    var age: Int = 18
    age = 19  // ✅ 正常工作
    age = 20  // ✅ 正常工作

    // val 并不意味着对象内部状态不可变
    val list = mutableListOf(1, 2, 3)  // list 引用不可变
    list.add(4)                          // ✅ 但 list 指向的对象可以修改
    // list = mutableListOf(5, 6)        // ❌ 编译错误：Val cannot be reassigned
}
```

### 1.3 设计哲学：为什么 Kotlin 鼓励使用 val？

```java
// Java 中的常见问题
public class User {
    private final String name;  // final 变量
    private List<String> items; // 非 final

    public User(String name) {
        this.name = name;       // 只能赋值一次
        this.items = new ArrayList<>();  // 但集合引用可变
    }

    public void addItem(String item) {
        // items 引用可以正常使用
        // 但无法保证开发者不会 later 写出 items = new ArrayList<>()
        this.items.add(item);
    }
}
```

```kotlin
// Kotlin 的解决方案：明确的可变性标记
class User(val name: String) {  // name 是不可变的（val）
    val items = mutableListOf<String>()  // items 指向的对象可以修改
    // 但 items 引用不可变，不会被意外重新赋值
}
```

### 1.4 最佳实践

```kotlin
// ✅ 优先使用 val，var 仅在必要时使用
val immutableList = listOf(1, 2, 3)     // 列表内容不可变
var mutableList = mutableListOf(1, 2, 3) // 列表内容和引用都可变

// ✅ 函数参数默认 val（参数本身就是只读的）
fun processData(data: List<Int>) {  // data 引用不可变
    // data = listOf(4, 5)  // ❌ 编译错误
    data.forEach { println(it) }   // ✅ 可以读取
}

// ✅ 在 lambda 中使用 val
val lambda = { x: Int ->
    val result = x * 2  // result 是 val
    result + 1
}
```

---

## 二、类型推断：编译器帮你做类型推导

### 2.1 基本类型推断

```kotlin
fun main() {
    // 显式声明类型
    val explicit: Int = 123

    // 类型推断：编译器自动推断为 Int
    val inferred = 123  // Int

    // 浮点数字面量推断为 Double
    val pi = 3.14159    // Double

    // 长整数需要显式标记 L
    val longNum = 9999999999L  // Long

    // 字符
    val letter = 'A'           // Char
}
```

### 2.2 类型推断的底层原理

Kotlin 编译器使用 **局部类型推断（Local Type Inference）**，基于上下文和初始化表达式推断变量类型：

```kotlin
// 1. 根据右值推断类型
val num = 42          // Int
val text = "Hello"    // String

// 2. 根据使用上下文推断
fun getString(): String = "Result"
val result = getString()  // result 被推断为 String

// 3. 先验类型（Prior Type）
val map = mutableMapOf<String, Int>()
map["key"] = 123  // 编译器知道 value 应该是 Int 类型
```

### 2.3 Nothing 类型与类型推断边界

当编译器无法推断类型时，会使用 `Nothing` 表示"无值"：

```kotlin
fun fail(message: String): Nothing {
    throw IllegalStateException(message)
}

val x = if (true) {
    42
} else {
    fail("This will never execute")
}
// x 的类型是 Int，因为 if-else 表达式必须返回同一类型
```

---

## 三、Kotlin 类型系统层次结构

```
                    ┌──────────┐
                    │   Any    │  ← 所有非空类型的超类型
                    └────┬─────┘
                         │
            ┌────────────┼────────────┐
            │            │            │
            ▼            ▼            ▼
       ┌────────┐   ┌────────┐   ┌──────────┐
       │ Unit   │   │ Any?   │   │ Nothing  │
       └────────┘   └────────┘   └──────────┘
                           │            ▲
                           │            │
                           └──────┬─────┘
                                  │
                            所有可空类型的超类型
```

### 3.1 Any：所有非空类型的根

```kotlin
fun main() {
    val any1: Any = 42           // Int 是 Any 的子类型
    val any2: Any = "Hello"      // String 是 Any 的子类型
    val any3: Any = listOf(1,2)  // List 是 Any 的子类型

    // Any 只有三个成员方法
    println(any1.toString())     // "42"
    println(any1.hashCode())     // 42
    println(any1.equals(42))      // true

    // 注意：不能直接调用 Int 特有的方法
    // any1.toDouble()  // ❌ 编译错误：Any 没有此方法
}
```

### 3.2 Any?：所有类型的根（包括空）

```kotlin
fun main() {
    val nullable: Any? = null  // ✅ 可以存储 null

    // Any? 可以安全地持有任何值
    val value1: Any? = 42
    val value2: Any? = "Hello"
    val value3: Any? = null
}
```

### 3.3 Unit：表示"无返回值"，相当于 Java 的 void

```kotlin
// Java
void printMessage(String msg) {
    System.out.println(msg);
}

// Kotlin
fun printMessage(msg: String): Unit {  // Unit 可以省略
    println(msg)
}

// 但 Kotlin 中函数永远返回 Unit，即使声明返回 Unit 也会返回 Unit 实例
val result: Unit = printMessage("Hello")
println(result)  // kotlin.Unit
```

### 3.4 Nothing：表示"此函数永不返回"

```kotlin
// Java 中的 System.exit()
// public static void exit(int status)

// Kotlin 中的 Nothing
fun infiniteLoop(): Nothing {
    while (true) {
        // 永不返回
    }
}

fun fail(message: String): Nothing {
    throw IllegalStateException(message)
}

// Nothing 是所有类型的子类型
val never: Nothing = fail("This always throws")  // ✅ 合法
```

---

## 四、Kotlin 基础类型：万物皆对象

### 4.1 数值类型对比

| Kotlin 类型 | Java 对应 | 位宽 | 取值范围 |
|-------------|-----------|------|---------|
| `Byte` | byte | 8-bit | -128 ~ 127 |
| `Short` | short | 16-bit | -32768 ~ 32767 |
| `Int` | int | 32-bit | -2³¹ ~ 2³¹-1 |
| `Long` | long | 64-bit | -2⁶³ ~ 2⁶³-1 |
| `Float` | float | 32-bit | ±3.4E38 |
| `Double` | double | 64-bit | ±1.8E308 |

### 4.2 核心区别：Kotlin 的 Int 是真正的对象

```java
// Java 中 int 是基本类型，不是对象
int a = 42;
int b = a;       // 值拷贝
a = a + 1;       // b 不受影响

Integer c = 42;  // 装箱后的对象
c.compareTo(43) // 可以调用方法
```

```kotlin
fun main() {
    // Kotlin 中 Int 是类，有方法
    val a: Int = 42
    println(a.toDouble())       // 42.0
    println(a.toString())       // "42"
    println(a.coerceIn(0, 100)) // 42

    // Int 装箱（自动发生）
    val boxed: Int = a         // 装箱为 java.lang.Integer
    val unboxed: Int = boxed   // 拆箱回 Int

    // 数值比较
    println(a == boxed)        // true（值比较）
    println(a === boxed)      // true（同一对象，因缓存）
}
```

### 4.3 数值字面量

```kotlin
fun main() {
    // 十进制
    val decimal = 123

    // Long 类型
    val longNum = 999999999999L

    // 十六进制
    val hex = 0xFF             // 255

    // 二进制
    val binary = 0b1010        // 10

    // Double（默认浮点类型）
    val doubleNum = 3.14

    // Float（需要 F/f 后缀）
    val floatNum = 3.14f        // Float
    val floatNum2: Float = 3.14 // ❌ 需要显式或 F 后缀

    // 下划线分隔（便于阅读）
    val million = 1_000_000
    val bytes = 0b1101_0010
    val creditCard = 1234_5678_9012_3456L
}
```

---

## 五、const val：编译期常量

### 5.1 const val vs val

| 特性 | `const val` | `val` |
|------|------------|-------|
| 求值时机 | 编译期 | 运行时 |
| 内存分配 | 内联到使用处 | 运行时读取 |
| 性能 | 更高 | 普通 |
| 限制 | 只能是基本类型或 String | 任意类型 |

### 5.2 代码示例

```kotlin
// const val 必须是顶层或 object 成员
const val MAX_SIZE = 100           // ✅ 编译期常量
const val APP_NAME = "MyApp"       // ✅ String 也是允许的
const val PI = 3.14159             // ✅ 基本类型

class Config {
    companion object {
        const val TIMEOUT = 30      // ✅ object/companion object 中允许
    }
}

// val 是运行时求值
val timeStamp = System.currentTimeMillis()  // ❌ 不能用 const

fun main() {
    println(MAX_SIZE)  // 编译器直接替换为 100
    println(timeStamp)  // 运行时调用 System.currentTimeMillis()
}
```

### 5.3 const val 的限制

```kotlin
// const val 只能用于基本类型和 String
const val INT_CONST = 42           // ✅
const val STRING_CONST = "Hello"   // ✅
const val DOUBLE_CONST = 3.14      // ✅

// ❌ 以下用法都是错误的
const val LIST_CONST = listOf(1,2,3)  // listOf 返回 List<Int>，不是基本类型
const val CUSTOM = SomeClass.VALUE      // 不能是自定义类的属性

// const val 不能用于局部变量
fun foo() {
    const val LOCAL = 100  // ❌ 编译错误：Const can only be used as a top-level or object member
}
```

---

## 六、代码实践：完整示例

```kotlin
/**
 * Chapter 01 - 变量声明与类型系统
 * 完整代码示例
 */
fun main() {
    println("=== Kotlin 变量声明与类型系统 ===\n")

    // 1. val vs var
    println("1. val vs var 演示：")
    val immutable = "不可变"
    // immutable = "新值"  // ❌ 编译错误
    var mutable = "可变"
    mutable = "可以重新赋值"
    println("   val: $immutable")
    println("   var: $mutable")

    // 2. 类型推断
    println("\n2. 类型推断演示：")
    val inferredInt = 42        // 推断为 Int
    val inferredStr = "Hello"    // 推断为 String
    val inferredDouble = 3.14   // 推断为 Double
    println("   inferredInt: $inferredInt (类型: ${inferredInt::class.java})")
    println("   inferredStr: $inferredStr (类型: ${inferredStr::class.java})")
    println("   inferredDouble: $inferredDouble (类型: ${inferredDouble::class.java})")

    // 3. Kotlin 类型系统
    println("\n3. Kotlin 类型系统演示：")
    val anyValue: Any = 42
    println("   Any 类型的值: $anyValue")

    val nullableValue: Any? = null
    println("   Any? 可以是 null: $nullableValue")

    fun returnNothing(): Nothing = throw IllegalStateException("永不返回")
    println("   Nothing 类型用于永不返回的函数")

    // 4. Kotlin 基础类型（万物皆对象）
    println("\n4. Kotlin 基础类型演示：")
    val int: Int = 42
    println("   Int 是对象，有方法: ${int.toDouble()}")

    val longNum = 1_000_000L
    println("   Long 支持下划线: $longNum")

    val hex = 0xFF
    val binary = 0b1010
    println("   十六进制: $hex, 二进制: $binary")

    // 5. const val 编译期常量
    println("\n5. const val 演示：")
    println("   MAX_SIZE 是编译期常量: $MAX_SIZE")
    println("   编译器会将 MAX_SIZE 直接替换为 100")

    // 6. 基本类型的方法调用
    println("\n6. 基本类型的方法调用：")
    val number = 255
    println("   Int 的方法: number.toString(16) = ${number.toString(16)}")
    println("   Int 的方法: number.coerceIn(0, 100) = ${number.coerceIn(0, 100)}")
}

// 编译期常量
const val MAX_SIZE = 100
```

---

## 七、常见错误与避坑指南

### 坑 1：val 并不等同于 Java 的 final

```kotlin
// ❌ 常见误解：val 声明的集合不能修改
val list = listOf(1, 2, 3)
list.add(4)  // ❌ 编译错误：listOf() 返回不可变列表

// ✅ val 指的是引用不可变，不是对象不可变
val mutableList = mutableListOf(1, 2, 3)
mutableList.add(4)  // ✅ 正常工作
```

### 坑 2：类型推断在链式调用中的陷阱

```kotlin
// ❌ 错误：编译器无法推断类型
val result = null  // 推断为 Nothing?
// result.toString()  // ❌ 编译错误

// ✅ 正确做法：提供类型信息
val result: String? = null
val result2: Any = 42
```

### 坑 3：Int vs Integer 装箱开销

```kotlin
// ❌ 在性能敏感代码中注意装箱操作
fun process(list: List<Int>) {  // list 是 List<Integer>（装箱）
    // 每一次解包都有性能开销
}

// ✅ 使用原生类型数组避免装箱
fun processArray(array: IntArray) {  // IntArray 是原生 int[] 数组
    // 无装箱开销
}
```

---

## 八、练习题

### 练习 1.1：变量声明基础

```kotlin
/**
 * 将以下 Java 代码转换为 Kotlin
 *
 * public class User {
 *     private final String name;
 *     private int age;
 *     public User(String name, int age) {
 *         this.name = name;
 *         this.age = age;
 *     }
 *     public String getName() { return name; }
 *     public int getAge() { return age; }
 *     public void setAge(int age) { this.age = age; }
 * }
 */

// 你的答案：
class User(???) {
    ???
}
```

### 练习 1.2：类型推断实践

```kotlin
/**
 * 尝试让编译器推断出正确的类型
 */

// 推断 1：让 number 推断为 Int
val number = ???

// 推断 2：让 message 推断为 String
val message = ???

// 推断 3：让 flag 推断为 Boolean
val flag = ???
```

---

## 九、参考答案

### 练习 1.1 参考答案

```kotlin
class User(val name: String, var age: Int)
// 主构造函数的 val/var 直接生成属性
// val name  →  相当于 Java 的 private final String name + getter
// var age   →  相当于 Java 的 private int age + getter + setter
```

### 练习 1.2 参考答案

```kotlin
// 推断 1
val number = 42  // 整数推断为 Int

// 推断 2
val message = "Hello Kotlin"  // 字符串推断为 String

// 推断 3
val flag = true  // 布尔值推断为 Boolean
```

---

## 十、总结

| 概念 | 关键点 |
|------|--------|
| `val` | 不可变引用，优先使用 |
| `var` | 可变引用，仅在必要时使用 |
| 类型推断 | 编译器基于上下文推断类型 |
| `Any` | 所有非空类型的根 |
| `Any?` | 所有类型的根（包括 null） |
| `Unit` | 表示"无返回值" |
| `Nothing` | 表示"永不返回" |
| `const val` | 编译期常量，仅限基本类型和 String |

---

## 下一章节

[02_可空类型与安全调用](../02_可空类型与安全调用/README.md)

---

## 相关资源

- [Kotlin 官方文档 - Basic Types](https://kotlinlang.org/docs/basic-types.html)
- [Kotlin 官方文档 - Variables](https://kotlinlang.org/docs/basic-syntax.html#variables)
