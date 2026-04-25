# 04_基础类型转换与运算

## 学习目标

完成本章节学习后，你将掌握：
- Kotlin 的显式类型转换原则
- 基础类型之间的转换方法（toInt/toLong/toDouble 等）
- 字符串与数值之间的转换
- Kotlin 运算符与 Java 的差异
- 位运算操作符（shl/shr/ushr/and/or/xor）
- Kotlin 的比较操作符（结构相等 vs 引用相等）

---

## 一、Kotlin 类型转换原则

### 1.1 Java 的隐式类型转换

```java
// Java 中可以隐式转换（小类型 → 大类型）
int intVal = 42;
long longVal = intVal;     // 自动转换为 long
double doubleVal = intVal; // 自动转换为 double

// Java 中大类型转小类型需要强制转换（可能有精度损失）
int result = (int) 3.14;   // result = 3
```

### 1.2 Kotlin 的显式类型转换

```kotlin
fun main() {
    // ❌ Kotlin 不允许隐式类型转换
    val intVal: Int = 42
    // val longVal: Long = intVal  // ❌ 编译错误

    // ✅ 必须显式调用转换函数
    val longVal: Long = intVal.toLong()

    // ✅ 所有数字类型都有对应的转换方法
    val doubleVal: Double = intVal.toDouble()
    val floatVal: Float = intVal.toFloat()
    val shortVal: Short = intVal.toShort()
    val byteVal: Byte = intVal.toByte()
}
```

### 1.3 转换函数一览

```kotlin
fun main() {
    // ✅ Byte 转换
    val b: Byte = 127
    println(b.toInt())    // 127
    println(b.toLong())   // 127
    println(b.toDouble()) // 127.0
    println(b.toString()) // "127"

    // ✅ Int 转换
    val i: Int = 42
    println(i.toByte())   // 42
    println(i.toShort())  // 42
    println(i.toLong())   // 42
    println(i.toFloat())  // 42.0
    println(i.toDouble()) // 42.0
    println(i.toChar())   // '*' (ASCII 42)

    // ✅ Long 转换
    val l: Long = 1_000_000
    println(l.toInt())    // 1000000（可能溢出）
    println(l.toString()) // "1000000"

    // ✅ Double/Float 转换
    val d: Double = 3.14159
    println(d.toInt())    // 3（截断，非四舍五入）
    println(d.toLong())   // 3
    println(d.toFloat())  // 3.14159
}
```

---

## 二、字符串与数值转换

### 2.1 字符串转数值

```kotlin
fun main() {
    // ✅ String.toInt() / toLong() / toDouble()
    val str = "42"
    println(str.toInt())      // 42
    println(str.toLong())     // 42
    println(str.toDouble())   // 42.0

    // ✅ 带进制转换
    val hex = "FF"
    println(hex.toInt(16))    // 255

    val binary = "1010"
    println(binary.toInt(2))  // 10

    // ❌ 转换失败的异常处理
    try {
        "not a number".toInt()
    } catch (e: NumberFormatException) {
        println("Invalid number format")
    }

    // ✅ 安全转换：toIntOrNull
    val result = "not a number".toIntOrNull()
    println(result)  // null

    val safeResult = "42".toIntOrNull()
    println(safeResult)  // 42
}
```

### 2.2 数值转字符串

```kotlin
fun main() {
    val num = 42

    // ✅ toString() 方法
    println(num.toString())       // "42"

    // ✅ 指定进制转换
    println(255.toString(16))     // "ff"
    println(10.toString(2))      // "1010"

    // ✅ Double 格式化
    val pi = 3.14159
    println(pi.toString())        // "3.14159"
    println("%.2f".format(pi))   // "3.14"

    // ✅ String template 方式
    println("$num")                // "42"
}
```

---

## 三、Kotlin 运算符

### 3.1 算术运算符

```kotlin
fun main() {
    val a = 10
    val b = 3

    // ✅ 基本算术运算
    println("$a + $b = ${a + b}")  // 13
    println("$a - $b = ${a - b}")  // 7
    println("$a * $b = ${a * b}")  // 30
    println("$a / $b = ${a / b}")  // 3（整数除法）
    println("$a % $b = ${a % b}")  // 1

    // ✅ Double 除法
    val doubleResult = a.toDouble() / b
    println("$a / $b (double) = $doubleResult")  // 3.333...

    // ✅ 复合赋值运算符
    var x = 10
    x += 5
    println("x after += 5: $x")  // 15
    x -= 3
    println("x after -= 3: $x")  // 12
    x *= 2
    println("x after *= 2: $x")  // 24
    x /= 4
    println("x after /= 4: $x")  // 6
}
```

### 3.2 关系运算符

```kotlin
fun main() {
    println("5 > 3: ${5 > 3}")    // true
    println("5 < 3: ${5 < 3}")    // false
    println("5 >= 5: ${5 >= 5}")  // true
    println("5 <= 4: ${5 <= 4}")  // false

    // ✅ 字符串比较（字典序）
    println("'apple' < 'banana': ${"apple" < "banana"}")  // true

    // ✅ 浮点数比较（注意精度问题）
    val a = 0.1 + 0.2
    val b = 0.3
    println("$a == $b: ${a == b}")  // false（浮点数精度问题）

    // ✅ 使用 eps 容忍度比较
    fun floatEquals(a: Double, b: Double, eps: Double = 1e-10): Boolean {
        return kotlin.math.abs(a - b) < eps
    }
    println("floatEquals($a, $b): ${floatEquals(a, b)}")  // true
}
```

### 3.3 逻辑运算符

```kotlin
fun main() {
    val x = true
    val y = false

    // ✅ 逻辑运算
    println("x && y: ${x && y}")  // false
    println("x || y: ${x || y}")  // true
    println("!x: ${!x}")          // false

    // ✅ 短路求值
    fun a(): Boolean {
        println("a() called")
        return true
    }
    fun b(): Boolean {
        println("b() called")
        return false
    }

    println("\nShort-circuit AND:")
    println("Result: ${a() && b()}")  // 只调用 a()，不调用 b()

    println("\nShort-circuit OR:")
    println("Result: ${false || b()}")  // 只调用 b()
}
```

### 3.4 in 操作符与区间

```kotlin
fun main() {
    // ✅ in 检查成员关系
    println("5 in 1..10: ${5 in 1..10}")    // true
    println("'a' in 'a'..'z': ${'a' in 'a'..'z'}")  // true

    // ✅ !in 检查非成员
    println("15 !in 1..10: ${15 !in 1..10}")  // true

    // ✅ when 中的 in
    val score = 85
    val grade = when (score) {
        in 90..100 -> "A"
        in 80..89 -> "B"
        in 70..79 -> "C"
        else -> "D"
    }
    println("Score $score → Grade $grade")  // B
}
```

---

## 四、位运算

### 4.1 Kotlin 位运算操作符

| 操作符 | 名称 | Java 对应 | 示例 |
|--------|------|-----------|------|
| `shl` | 带符号左移 | `<<` | `8 shl 1` = 16 |
| `shr` | 带符号右移 | `>>` | `16 shr 1` = 8 |
| `ushr` | 无符号右移 | `>>>` | `-16 ushr 1` |
| `and` | 位与 | `&` | `5 and 3` = 1 |
| `or` | 位或 | `\|` | `5 or 3` = 7 |
| `xor` | 位异或 | `^` | `5 xor 3` = 6 |
| `inv` | 位非 | `~` | `5.inv()` = -6 |

### 4.2 位移操作

```kotlin
fun main() {
    // ✅ 有符号左移（SHL）
    println("8 shl 1 = ${8 shl 1}")   // 16 (1000 → 10000)
    println("8 shl 2 = ${8 shl 2}")   // 32

    // ✅ 有符号右移（SHR）- 符号位扩展
    println("16 shr 1 = ${16 shr 1}")  // 8
    println("-16 shr 2 = ${-16 shr 2}")  // -4

    // ✅ 无符号右移（USHR）- 零扩展
    println("-16 ushr 2 = ${-16 ushr 2}")  // 1073741823
    println("16 ushr 2 = ${16 ushr 2}")    // 4
}
```

### 4.3 位逻辑运算

```kotlin
fun main() {
    // ✅ 位与 (AND)
    println("5 and 3 = ${5 and 3}")  // 1
    // 5 = 0101
    // 3 = 0011
    // 5 & 3 = 0001 = 1

    // ✅ 位或 (OR)
    println("5 or 3 = ${5 or 3}")  // 7
    // 5 = 0101
    // 3 = 0011
    // 5 | 3 = 0111 = 7

    // ✅ 位异或 (XOR)
    println("5 xor 3 = ${5 xor 3}")  // 6
    // 5 = 0101
    // 3 = 0011
    // 5 ^ 3 = 0110 = 6

    // ✅ 位非 (INV)
    println("5.inv() = ${5.inv()}")  // -6
    // ~5 = -6
}
```

### 4.4 位运算实战应用

```kotlin
fun main() {
    // ✅ 权限标志位（FLAG_READ = 1, FLAG_WRITE = 2, FLAG_EXECUTE = 4）
    val FLAG_READ = 1    // 0001
    val FLAG_WRITE = 2   // 0010
    val FLAG_EXECUTE = 4 // 0100

    // 组合权限
    val permission = FLAG_READ or FLAG_WRITE  // 0011 = 3
    println("Has READ: ${permission and FLAG_READ != 0}")  // true
    println("Has WRITE: ${permission and FLAG_WRITE != 0}")  // true
    println("Has EXECUTE: ${permission and FLAG_EXECUTE != 0}")  // false

    // 添加权限
    val updatedPermission = permission or FLAG_EXECUTE  // 0111 = 7
    println("After adding EXECUTE: $updatedPermission")

    // 移除权限
    val finalPermission = updatedPermission and FLAG_EXECUTE.inv()  // 0011 = 3
    println("After removing EXECUTE: $finalPermission")
}
```

---

## 五、比较操作符

### 5.1 结构相等（Structural Equality）

```kotlin
fun main() {
    // ✅ == 比较值内容（调用 equals()）
    val a = listOf(1, 2, 3)
    val b = listOf(1, 2, 3)
    println("a == b: ${a == b}")  // true（内容相同）

    val user1 = User("Kotlin", 18)
    val user2 = User("Kotlin", 18)
    println("user1 == user2: ${user1 == user2}")  // true（data class 自动生成 equals）

    // ✅ String 的 == 比较内容
    val s1 = "Hello"
    val s2 = "Hello"
    println("s1 == s2: ${s1 == s2}")  // true
}
```

### 5.2 引用相等（Reference Equality）

```kotlin
fun main() {
    // ✅ === 比较引用地址
    val a = listOf(1, 2, 3)
    val b = listOf(1, 2, 3)
    val c = a

    println("a === b: ${a === b}")  // false（不同对象）
    println("a === c: ${a === c}")  // true（同一引用）

    // ✅ 字符串驻留（String Interning）
    val s1 = "Hello"
    val s2 = "Hello"
    println("s1 === s2: ${s1 === s2}")  // true（字符串字面量被驻留）

    val s3 = String("Hello".toCharArray())
    println("s1 === s3: ${s1 === s3}")  // false（new 创建的新对象）

    // ✅ 基本类型装箱后的缓存
    val i1 = 127
    val i2 = 127
    println("i1 === i2 (127): ${i1 === i2}")  // true（缓存范围 -128~127）

    val i3 = 128
    val i4 = 128
    println("i3 === i4 (128): ${i3 === i4}")  // false（超出缓存范围）
}
```

### 5.3 比较操作符（Comparison Operators）

```kotlin
fun main() {
    // ✅ compareTo 操作符
    println("'a' < 'b': ${'a' < 'b'}")  // true
    println("10 > 5: ${10 > 5}")  // true

    // ✅ 字符串字典序比较
    println("'apple' < 'banana': ${"apple" < "banana"}")  // true
    println("'z' > 'a': ${'z' > 'a'}")  // true

    // ✅ 浮点数比较（注意 NaN 和 Infinity）
    println("Double.NaN < 0: ${Double.NaN < 0}")  // false
    println("Double.NaN >= 0: ${Double.NaN >= 0}")  // false
    println("-0.0 < 0.0: ${-0.0 < 0.0}")  // false（但 -0.0 == 0.0）
}
```

---

## 六、运算符重载

### 6.1 Kotlin 运算符是语法糖

```kotlin
fun main() {
    // ✅ 这些表达式是等价的
    val a = 5 + 3   // 实际上调用 a.plus(3)
    val b = 5.plus(3)

    println("5 + 3 = $a")  // 8
    println("5.plus(3) = $b")  // 8

    // ✅ 其他运算符
    println("10 - 3 = ${10 - 3}")  // 7
    println("4 * 2 = ${4 * 2}")    // 8
    println("15 / 4 = ${15 / 4}")  // 3
    println("17 % 5 = ${17 % 5}")  // 2
}
```

### 6.2 自定义运算符重载（后面章节详细讲解）

```kotlin
// 自定义运算符重载示例（见 Chapter 10 扩展函数）
data class Point(val x: Int, val y: Int)

// 定义运算符
operator fun Point.plus(other: Point): Point {
    return Point(x + other.x, y + other.y)
}

fun main() {
    val p1 = Point(1, 2)
    val p2 = Point(3, 4)
    val p3 = p1 + p2  // 使用 + 运算符
    println("p3 = $p3")  // Point(x=4, y=6)
}
```

---

## 七、完整示例代码

```kotlin
/**
 * Chapter 01 - 基础类型转换与运算
 * 完整代码示例
 */
data class User(val name: String, val age: Int)

fun main() {
    println("=== Kotlin 类型转换与运算 ===\n")

    // 1. 显式类型转换
    println("1. 显式类型转换：")
    val intVal: Int = 42
    println("   Int to Long: ${intVal.toLong()}")
    println("   Int to Double: ${intVal.toDouble()}")
    println("   Int to String: ${intVal.toString()}")

    // 2. 字符串转数值
    println("\n2. 字符串转数值：")
    val numStr = "255"
    println("   \"255\".toInt() = ${numStr.toInt()}")
    println("   \"255\".toInt(16) = ${numStr.toInt(16)}")
    println("   \"invalid\".toIntOrNull() = ${"invalid".toIntOrNull()}")

    // 3. 算术运算符
    println("\n3. 算术运算符：")
    val a = 17
    val b = 5
    println("   $a + $b = ${a + b}")  // 22
    println("   $a - $b = ${a - b}")  // 12
    println("   $a * $b = ${a * b}")  // 85
    println("   $a / $b = ${a / b}")  // 3
    println("   $a % $b = ${a % b}")  // 2

    // 4. 位运算
    println("\n4. 位运算：")
    val flags = 0b1101  // 13
    println("   flags = ${flags.toString(2)}")
    println("   flags shl 1 = ${flags shl 1}")  // 26
    println("   flags shr 1 = ${flags shr 1}")  // 6
    println("   flags and 0b0100 = ${flags and 0b0100}")  // 检查第三位

    // 5. 比较运算符
    println("\n5. 比较运算符：")
    println("   5 > 3: ${5 > 3}")
    println("   'apple' < 'banana': ${"apple" < "banana"}")
    println("   listOf(1) == listOf(1): ${listOf(1) == listOf(1)}")
    println("   listOf(1) === listOf(1): ${listOf(1) === listOf(1)}")

    // 6. 逻辑运算符
    println("\n6. 逻辑运算符：")
    val x = true
    val y = false
    println("   true && false: ${x && y}")  // false
    println("   true || false: ${x || y}")  // true
    println("   !true: ${!x}")  // false

    // 7. in 操作符
    println("\n7. in 操作符：")
    println("   5 in 1..10: ${5 in 1..10}")
    println("   'c' in 'a'..'z': ${'c' in 'a'..'z'}")
    println("   'A' !in 'a'..'z': ${'A' !in 'a'..'z'}")
}

// 演示权限位运算的数据类
data class Permission(val flags: Int) {
    companion object {
        const val READ = 1
        const val WRITE = 2
        const val EXECUTE = 4
    }

    fun hasPermission(flag: Int): Boolean = (flags and flag) != 0
    fun addPermission(flag: Int): Permission = Permission(flags or flag)
    fun removePermission(flag: Int): Permission = Permission(flags and flag.inv())
}
```

---

## 八、常见错误与避坑指南

### 坑 1：整数除法

```kotlin
fun main() {
    // ❌ Java 和 Kotlin 中整数除法都向下取整
    println("7 / 2 = ${7 / 2}")  // 3，不是 3.5

    // ✅ 转换为浮点数
    println("7.0 / 2 = ${7.0 / 2}")  // 3.5
    println("7 / 2.0 = ${7 / 2.0}")  // 3.5
    println("7.toDouble() / 2 = ${7.toDouble() / 2}")  // 3.5
}
```

### 坑 2：Long 类型转换溢出

```kotlin
fun main() {
    // ❌ Long 转 Int 可能溢出
    val largeLong = 2_000_000_000L
    val intVal = largeLong.toInt()
    println("Large Long to Int: $intVal")  // 可能不是期望的值

    // ✅ 安全转换
    val safeInt = largeLong.coerceIn(Int.MIN_VALUE.toLong(), Int.MAX_VALUE.toLong()).toInt()
    println("Safe Int: $safeInt")
}
```

### 坑 3：Float 的精度问题

```kotlin
fun main() {
    // ❌ Float 精度不足以表示大数
    val largeFloat = 1_000_000_000.0f
    println("Large Float: ${largeFloat}")  // 1.0E9

    // ✅ Double 提供更高精度
    val largeDouble = 1_000_000_000.0
    println("Large Double: ${largeDouble}")  // 1.000000000E9

    // ✅ 使用 BigDecimal 精确计算
    println("Use BigDecimal for precise calculations")
}
```

### 坑 4：Boolean 的装箱比较

```kotlin
fun main() {
    // ❌ Boolean 装箱后的 == 比较
    val b1 = Boolean.TRUE
    val b2 = Boolean.TRUE
    println("b1 == b2: ${b1 == b2}")  // true（值比较）
    println("b1 === b2: ${b1 === b2}")  // 可能 false（不同对象）

    // ✅ 推荐直接使用原始类型
    val b3 = true
    val b4 = true
    println("b3 == b4: ${b3 == b4}")  // true
    println("b3 === b4: ${b3 === b4}")  // true（Kotlin 优化）
}
```

---

## 九、练习题

### 练习 4.1：进制转换

```kotlin
/**
 * 实现一个函数，将十进制数转换为二进制字符串
 * 不使用内置的 toString(2)
 */
fun toBinaryString(num: Int): String {
    // 你的答案
}
```

### 练习 4.2：权限检查

```kotlin
/**
 * 使用位运算实现权限系统
 * FLAG_READ = 1, FLAG_WRITE = 2, FLAG_EXECUTE = 4
 *
 * 实现 hasPermission, addPermission, removePermission 函数
 */
class PermissionManager(var flags: Int) {
    fun hasPermission(flag: Int): Boolean {
        // 你的答案
    }

    fun addPermission(flag: Int) {
        // 你的答案
    }

    fun removePermission(flag: Int) {
        // 你的答案
    }
}
```

### 练习 4.3：安全数值转换

```kotlin
/**
 * 实现一个安全转换函数
 * - 如果字符串是有效数字，返回 Double
 * - 如果是无效格式，返回默认值 0.0
 */
fun safeParseDouble(str: String?): Double {
    // 你的答案
}
```

---

## 十、参考答案

### 练习 4.1 参考答案

```kotlin
fun toBinaryString(num: Int): String {
    if (num == 0) return "0"

    val bits = mutableListOf<String>()
    var n = num

    while (n > 0) {
        bits.add(if (n and 1 == 1) "1" else "0")
        n = n shr 1
    }

    return bits.reversed().joinToString("")
}

// 或者使用区间反转
fun toBinaryString2(num: Int): String {
    if (num == 0) return "0"
    return (0..31)
        .map { if (num shr (31 - it) and 1 == 1) "1" else "0" }
        .dropWhile { it == "0" }
        .joinToString("")
}
```

### 练习 4.2 参考答案

```kotlin
class PermissionManager(var flags: Int) {
    fun hasPermission(flag: Int): Boolean {
        return (flags and flag) == flag
    }

    fun addPermission(flag: Int) {
        flags = flags or flag
    }

    fun removePermission(flag: Int) {
        flags = flags and flag.inv()
    }
}
```

### 练习 4.3 参考答案

```kotlin
fun safeParseDouble(str: String?): Double {
    return str?.toDoubleOrNull() ?: 0.0
}
```

---

## 十一、总结

| 类别 | 关键点 |
|------|--------|
| 类型转换 | Kotlin 需要显式转换，不允许隐式转换 |
| 转换函数 | `toInt()`, `toLong()`, `toDouble()`, `toString()` |
| 安全转换 | `toIntOrNull()` 等返回 null 而非抛异常 |
| 算术运算符 | `+`, `-`, `*`, `/`, `%` 与 Java 类似 |
| 位运算 | `shl`, `shr`, `ushr`, `and`, `or`, `xor`, `inv` |
| 比较 | `==` 值比较，`===` 引用比较 |
| `in` 操作符 | 成员检查，可用于区间和集合 |

---

## 相关资源

- [Kotlin 官方文档 - Basic Types](https://kotlinlang.org/docs/basic-types.html)
- [Kotlin 官方文档 - Operations](https://kotlinlang.org/docs/basic-syntax.html#operations)
