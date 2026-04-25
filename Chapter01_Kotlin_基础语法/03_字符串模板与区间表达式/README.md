# 03_字符串模板与区间表达式

## 学习目标

完成本章节学习后，你将掌握：
- 字符串模板语法 `$variable` 和 `${expression}`
- Raw String（原始字符串）的用法与转义
- 多行字符串的缩进处理
- Kotlin 区间（Range）的概念与操作符
- 序列（Sequence）的惰性求值特性
- `in`/`!in` 操作符在区间和条件判断中的应用

---

## 一、字符串模板：告别繁琐拼接

### 1.1 Java 字符串拼接的痛点

```java
// Java 中的字符串拼接
String name = "Kotlin";
int version = 1_9;
String message = "Hello, " + name + "! Version is " + version;
String complex = "User: " + user.getName() + ", Age: " + user.getAge() + ", City: " + user.getCity().getName();
```

### 1.2 Kotlin 字符串模板解决方案

```kotlin
fun main() {
    val name = "Kotlin"
    val version = 1.9

    // ✅ 简单变量插值
    val message = "Hello, $name! Version is $version"
    println(message)  // Hello, Kotlin! Version is 1.9

    // ✅ 表达式插值
    val length = "Length of name is ${name.length}"
    println(length)  // Length of name is 6

    // ✅ 支持计算表达式
    val info = "Next version: ${version + 0.1}"
    println(info)  // Next version: 2.0
}
```

### 1.3 字符串模板的底层原理

字符串模板在编译时被转换为字符串构建器调用：

```kotlin
// Kotlin 源代码
val name = "Kotlin"
val message = "Hello, $name!"

// 编译后等价于 Java
String name = "Kotlin";
String message = "Hello, " + name + "!";
```

### 1.4 复杂表达式与函数调用

```kotlin
fun main() {
    val user = User("Kotlin", 18)

    // ✅ 在 ${} 中可以调用方法
    println("User: ${user.name.uppercase()}")  // User: KOTLIN

    // ✅ 支持条件表达式
    val age = 20
    println("Age status: ${if (age >= 18) "Adult" else "Minor"}")

    // ✅ 支持属性链式调用
    val items = listOf(1, 2, 3)
    println("Sum: ${items.sum()}")

    // ✅ 字符串模板中访问集合元素
    val first = items.first()
    println("First item: ${items[0]}")
}
```

---

## 二、Raw String（原始字符串）

### 2.1 基本用法

```kotlin
fun main() {
    // 普通字符串：需要转义
    val normal = "Line1\nLine2"  // 包含换行符
    println(normal)

    // Raw String：用 triple quotes，保留字面内容
    val raw = """
        Line1
        Line2
    """.trimIndent()
    println(raw)
}
```

### 2.2 Raw String 的转义问题

```kotlin
fun main() {
    // ❌ Raw String 中不能直接使用双引号
    // val invalid = """ "Hello" """  // 编译错误

    // ✅ 解决方案：使用 trimMargin 或处理引号
    val withQuote = """ "Hello" """.trimIndent()
    println(withQuote)

    // ✅ 多行字符串常用 trimIndent() 去除缩进
    val multiline = """
        |这是第一行
        |这是第二行
        |这是第三行
    """.trimMargin()
    println(multiline)
}
```

### 2.3 Raw String 的 trimMargin

```kotlin
fun main() {
    // 默认 trimMargin() 去除 | 前导空白
    val text = """
        |第一行内容
        |第二行内容
        |第三行内容
    """.trimMargin()

    // ✅ 自定义边界标记
    val custom = """
        #自定义边界
        #也可以这样
    """.trimMargin("#")

    // ✅ trimIndent 去除公共缩进
    val indented = """
        保持缩进
        但会去除公共部分
    """.trimIndent()
}
```

### 2.4 Raw String 实战：SQL/正则/JSON

```kotlin
fun main() {
    // ✅ SQL 查询
    val sql = """
        SELECT id, name, email
        FROM users
        WHERE status = 'active'
        ORDER BY created_at DESC
    """.trimIndent()
    println("SQL Query:\n$sql\n")

    // ✅ 正则表达式（不用纠结转义）
    val regex = """
        ^\d{3}  # 区号
        -       # 连字符
        \d{4}$  # 号码
    """.trimIndent()
    println("Regex: $regex\n")

    // ✅ JSON 数据
    val json = """
        {
            "name": "Kotlin",
            "version": "1.9",
            "features": ["Null safety", "Coroutines", "Extension functions"]
        }
    """.trimIndent()
    println("JSON:\n$json")
}
```

---

## 三、区间（Range）基础

### 3.1 区间表达式语法

```kotlin
fun main() {
    // ✅ 闭区间：包含两端点 [1, 10]
    val range1 = 1..10
    println("Range 1..10: ${range1.toList()}")

    // ✅ 半开区间：包含起始，不包含结束 [1, 10)
    val range2 = 1 until 10
    println("Range 1 until 10: ${range2.toList()}")

    // ✅ 递减区间
    val range3 = 10 downTo 1
    println("Range 10 downTo 1: ${range3.toList()}")

    // ✅ 指定步长
    val range4 = 1..10 step 2
    println("Range 1..10 step 2: ${range4.toList()}")

    // ✅ 反向指定步长
    val range5 = 10 downTo 1 step 2
    println("Range 10 downTo 1 step 2: ${range5.toList()}")
}
```

### 3.2 区间操作符详解

```kotlin
fun main() {
    // .. 闭区间操作符
    println(5..10)           // 5, 6, 7, 8, 9, 10
    println((5..10).toList())

    // until 半开区间
    println(5 until 10)     // 5, 6, 7, 8, 9
    println((5 until 10).toList())

    // downTo 递减
    println(5 downTo 1)     // 5, 4, 3, 2, 1
    println((5 downTo 1).toList())

    // step 步长
    println(0..10 step 3)    // 0, 3, 6, 9
    println((0..10 step 3).toList())
}
```

### 3.3 字符区间

```kotlin
fun main() {
    // ✅ 字符区间
    val charRange = 'a'..'z'
    println("a..z: ${charRange.toList()}")

    // ✅ 检查字符是否在区间内
    println("'c' in a..z: ${'c' in charRange}")
    println("'A' in a..z: ${'A' in charRange}")

    // ✅ 用于循环
    for (char in 'A'..'F') {
        print("$char ")  // A B C D E F
    }
    println()

    // ✅ 字符区间结合步长
    for (char in 'A'..'Z' step 2) {
        print("$char ")  // A C E G I K M O Q S U W Y
    }
}
```

---

## 四、`in` 操作符：区间成员检查

### 4.1 基本用法

```kotlin
fun main() {
    val num = 5

    // ✅ in 检查是否在区间内
    println("$num in 1..10: ${num in 1..10}")    // true
    println("$num in 11..20: ${num in 11..20}")  // false

    // ✅ !in 检查是否不在区间内
    println("$num !in 1..10: ${num !in 1..10}")  // false
}
```

### 4.2 `in` 在条件判断中的应用

```kotlin
fun main() {
    val score = 85

    // ✅ 代替 Java 的 && 链
    if (score in 90..100) {
        println("Grade: A")
    } else if (score in 80..89) {
        println("Grade: B")
    } else if (score in 70..79) {
        println("Grade: C")
    } else {
        println("Grade: D or below")
    }

    // ✅ 结合 when 使用
    val grade = when (score) {
        in 90..100 -> "A"
        in 80..89 -> "B"
        in 70..79 -> "C"
        in 60..69 -> "D"
        else -> "F"
    }
    println("Grade result: $grade")
}
```

### 4.3 `in` 与自定义对象

```kotlin
fun main() {
    // ✅ 整数区间
    println(5 in 1..10)  // true

    // ✅ 字符区间
    println('c' in 'a'..'z')  // true

    // ✅ Comparable 区间
    println("apple" in "a".."z")  // true（字典序比较）
    println("banana" in "a".."z")  // true

    // ✅ 区间可以用于任何实现了 Comparable 的类型
    println(3.14 in 1.0..5.0)  // true
}
```

---

## 五、序列（Sequence）：惰性求值的区间

### 5.1 序列 vs 集合

```kotlin
fun main() {
    // ✅ List：立即求值
    val list = listOf(1, 2, 3, 4, 5)
    println("List: $list")

    // ✅ Sequence：惰性求值（类似 Java Stream）
    val sequence = sequenceOf(1, 2, 3, 4, 5)
    println("Sequence: $sequence")  // 不会打印元素
}
```

### 5.2 序列的惰性特性

```kotlin
fun main() {
    // 创建一个会产生副作用的序列
    val numbers = sequence {
        println("Generating 1")
        yield(1)
        println("Generating 2")
        yield(2)
        println("Generating 3")
        yield(3)
    }

    println("Sequence created, not executed yet")

    println("Taking first element:")
    println(numbers.first())  // 只执行到第一个 yield

    println("\nTaking all elements:")
    println(numbers.toList())  // 重新执行全部
}
```

### 5.3 序列操作符

```kotlin
fun main() {
    // ✅ 链式操作（惰性执行）
    val result = sequenceOf(1, 2, 3, 4, 5)
        .filter { print("f$it ") ; it % 2 == 0 }  // filter
        .map { print("m$it ") ; it * 2 }          // map
        .take(2)                                    // take
        .toList()

    println("\nResult: $result")
    // 输出：f1 f2 m2 f3 m4 f4 f5 m6 Result: [4, 8]

    // 对比 List 的立即执行
    println("\nList version:")
    val listResult = listOf(1, 2, 3, 4, 5)
        .filter { print("f$it ") ; it % 2 == 0 }
        .map { print("m$it ") ; it * 2 }
        .take(2)
        .toList()

    println("\nList Result: $listResult")
    // 输出：f1 f2 f3 f4 f5 m2 m4 Result: [4, 8]
}
```

### 5.4 何时使用序列

```kotlin
fun main() {
    // ✅ 大数据集 + 链式操作 → 使用 Sequence
    val millionNumbers = (1..1_000_000).asSequence()

    // 只处理前 10 个，中间的不会计算
    val first10 = millionNumbers
        .filter { it % 2 == 0 }
        .map { it * 2 }
        .take(10)
        .toList()

    println("First 10 even doubles: $first10")

    // ✅ 小数据集 → 使用 List（开销更小）
    val smallList = listOf(1, 2, 3, 4, 5)
        .filter { it % 2 == 0 }
        .map { it * 2 }
        .toList()

    println("Small list result: $smallList")
}
```

---

## 六、区间与序列的实用场景

### 6.1 循环遍历

```kotlin
fun main() {
    // ✅ 基础循环
    print("1..5: ")
    for (i in 1..5) {
        print("$i ")
    }
    println()

    // ✅ 逆序循环
    print("5 downTo 1: ")
    for (i in 5 downTo 1) {
        print("$i ")
    }
    println()

    // ✅ 跳过末尾
    print("1 until 5: ")
    for (i in 1 until 5) {
        print("$i ")
    }
    println()

    // ✅ 带步长
    print("0..10 step 2: ")
    for (i in 0..10 step 2) {
        print("$i ")
    }
}
```

### 6.2 边界检查

```kotlin
fun main() {
    // ✅ 数值边界检查
    fun clamp(value: Int, min: Int, max: Int): Int {
        return when {
            value < min -> min
            value > max -> max
            else -> value
        }
    }

    println(clamp(15, 0, 10))  // 10
    println(clamp(-5, 0, 10))  // 0
    println(clamp(5, 0, 10))   // 5

    // ✅ 使用 coerceIn 简化
    val num = 15
    println(num.coerceIn(0, 10))  // 10
    println(num.coerceIn(0, 10))  // 0
}
```

### 6.3 日期/时间处理

```kotlin
fun main() {
    // ✅ 年度月份区间
    val months = 1..12

    fun getSeason(month: Int): String {
        return when (month) {
            in 3..5 -> "Spring"
            in 6..8 -> "Summer"
            in 9..11 -> "Autumn"
            12, 1, 2 -> "Winter"
            else -> "Invalid month"
        }
    }

    println("Month 3 is ${getSeason(3)}")  // Spring
    println("Month 12 is ${getSeason(12)}")  // Winter

    // ✅ 工作日判断
    val workDays = 1..5  // Monday to Friday
    fun isWorkDay(day: Int) = day in workDays

    println("Day 1 (Mon): ${isWorkDay(1)}")  // true
    println("Day 6 (Sat): ${isWorkDay(6)}")  // false
}
```

---

## 七、完整示例代码

```kotlin
/**
 * Chapter 01 - 字符串模板与区间表达式
 * 完整代码示例
 */
data class User(val name: String, val age: Int, val email: String?)

fun main() {
    println("=== Kotlin 字符串模板与区间表达式 ===\n")

    // 1. 字符串模板基础
    println("1. 字符串模板：")
    val name = "Kotlin"
    val version = 1.9
    println("   Hello, $name! Version $version")
    println("   Name length: ${name.length}")
    println("   Next version: ${version + 0.1}")

    // 2. 字符串模板 + 表达式
    println("\n2. 字符串模板表达式：")
    val user = User("Alice", 25, "alice@example.com")
    println("   User info: ${user.name}, Age: ${user.age}")
    println("   Email uppercase: ${user.email?.uppercase() ?: "No email"}")

    // 3. Raw String 基本用法
    println("\n3. Raw String：")
    val rawString = """
        |Line 1: Hello
        |Line 2: Kotlin
        |Line 3: World
    """.trimMargin()
    println(rawString)

    // 4. Raw String 用于 SQL
    println("\n4. Raw String 用于 SQL：")
    val sql = """
        |SELECT id, name, email
        |FROM users
        |WHERE age >= 18
        |ORDER BY name
    """.trimIndent()
    println(sql)

    // 5. 闭区间 [1, 10]
    println("\n5. 闭区间 1..10：")
    val closedRange = 1..10
    println("   Contains 5: ${5 in closedRange}")
    println("   To list: ${closedRange.toList()}")

    // 6. 半开区间 [1, 10)
    println("\n6. 半开区间 1 until 10：")
    val halfOpenRange = 1 until 10
    println("   Contains 10: ${10 in halfOpenRange}")
    println("   To list: ${halfOpenRange.toList()}")

    // 7. 递减区间
    println("\n7. 递减区间 10 downTo 1：")
    val descendingRange = 10 downTo 1
    println("   To list: ${descendingRange.toList()}")

    // 8. 带步长
    println("\n8. 带步长 0..10 step 2：")
    val steppedRange = 0..10 step 2
    println("   To list: ${steppedRange.toList()}")

    // 9. in 操作符
    println("\n9. in 操作符：")
    val score = 85
    val grade = when (score) {
        in 90..100 -> "A"
        in 80..89 -> "B"
        in 70..79 -> "C"
        in 60..69 -> "D"
        else -> "F"
    }
    println("   Score $score → Grade $grade")

    // 10. 字符区间
    println("\n10. 字符区间：")
    val vowelCount = "aeiou".count { it in "aeiou" }
    println("   'a' in vowels: ${'a' in "aeiou"}")
    println("   Vowel count in 'aeiou': $vowelCount")

    // 11. Sequence 惰性求值
    println("\n11. Sequence 惰性求值：")
    val seq = sequenceOf(1, 2, 3, 4, 5)
        .map { "Number: $it" }
    println("   Sequence created (no output yet)")
    println("   First: ${seq.first()}")
}

// 演示用数据类
data class Product(val name: String, val price: Double, val category: String)
```

---

## 八、常见错误与避坑指南

### 坑 1：`$` 字面量

```kotlin
fun main() {
    // ❌ 编译错误：$ 后面的内容被当作变量名
    // val price = "The price is $5"

    // ✅ 使用转义或拼接
    val price = "The price is ${'$'}5"
    println(price)  // The price is $5

    // ✅ 或者直接拼接
    val price2 = "The price is " + "$" + "5"
}
```

### 坑 2：区间端点类型

```kotlin
fun main() {
    // ❌ 区间两端的类型必须一致
    // val mixed = 1..2.5  // 编译错误

    // ✅ Int 区间
    val intRange = 1..10

    // ✅ Double 区间
    val doubleRange = 1.0..10.0

    // ✅ 字符区间
    val charRange = 'a'..'z'
}
```

### 坑 3：区间包含性

```kotlin
fun main() {
    // ❌ 常见误解：until 和 .. 混淆
    println("1..5 contains 5: ${5 in 1..5}")      // true
    println("1 until 5 contains 5: ${5 in 1 until 5}")  // false

    // ✅ 小心边界
    fun isEven(n: Int) = n % 2 == 0

    // 这个函数只检查 2, 4 而不是 0, 2, 4
    fun checkEvensUntil5() = (0..4).filter(::isEven)  // 包含 0, 2, 4
}
```

### 坑 4：Raw String 缩进

```kotlin
fun main() {
    // ❌ trimIndent() 会保留首行缩进
    val bad = """
        Line one
        Line two
    """.trimIndent()
    println(bad)  // 可能有前导空白

    // ✅ 正确做法：第一行留空或用 |
    val good = """
        |Line one
        |Line two
    """.trimMargin()

    // ✅ trimMargin 只去除 | 前面的空白
    val withPrefix = """
        #First line
        #Second line
    """.trimMargin("#")
}
```

---

## 九、练习题

### 练习 3.1：格式化用户信息

```kotlin
/**
 * 使用字符串模板格式化用户信息
 * 输出格式：User{name='Alice', age=25, email='alice@example.com'}
 */
fun formatUser(user: User): String {
    // 你的答案
}
```

### 练习 3.2：验证年份区间

```kotlin
/**
 * 判断年份是否在合理范围内
 * 合理范围：1900 - 当前年份
 * 返回格式："Year XXXX is valid" 或 "Year XXXX is invalid"
 */
fun validateYear(year: Int): String {
    // 你的答案
}
```

### 练习 3.3：统计元音字母

```kotlin
/**
 * 统计字符串中元音字母（aeiouAEIOU）的数量
 * 使用字符区间进行判断
 */
fun countVowels(text: String): Int {
    // 你的答案
}
```

---

## 十、参考答案

### 练习 3.1 参考答案

```kotlin
fun formatUser(user: User): String {
    return "User{name='${user.name}', age=${user.age}, email=${user.email ?: "null"}}"
    // 或者更简洁的写法：
    // "User{name='${user.name}', age=${user.age}, email=${user.email}}"
}
```

### 练习 3.2 参考答案

```kotlin
fun validateYear(year: Int): String {
    val currentYear = 2026  // 或者 java.time.Year.now().value
    return if (year in 1900..currentYear) {
        "Year $year is valid"
    } else {
        "Year $year is invalid"
    }
}
```

### 练习 3.3 参考答案

```kotlin
fun countVowels(text: String): Int {
    val vowels = "aeiouAEIOU"
    return text.count { it in vowels }
}
```

---

## 十一、总结

| 概念 | 语法/示例 | 说明 |
|------|-----------|------|
| 字符串模板 | `"Hello, $name"` | 变量插值 |
| 表达式模板 | `"Length: ${str.length}"` | 表达式插值 |
| Raw String | `"""..."""`.trimIndent() | 保留字面内容 |
| 闭区间 | `1..10` | 包含两端 |
| 半开区间 | `1 until 10` | 包含起始，不含结束 |
| 递减 | `10 downTo 1` | 递减 |
| 步长 | `step 2` | 间隔 |
| `in` | `5 in 1..10` | 区间成员检查 |
| `!in` | `5 !in 1..10` | 非区间成员检查 |
| Sequence | `sequenceOf(1,2,3)` | 惰性求值 |

---

## 下一章节

[04_基础类型转换与运算](../04_基础类型转换与运算/README.md)

---

## 相关资源

- [Kotlin 官方文档 - Strings](https://kotlinlang.org/docs/strings.html)
- [Kotlin 官方文档 - Ranges](https://kotlinlang.org/docs/ranges.html)
- [Kotlin 官方文档 - Break and Continue](https://kotlinlang.org/docs/returns.html)
