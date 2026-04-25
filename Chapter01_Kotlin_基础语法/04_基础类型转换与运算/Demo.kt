/**
 * Chapter 01 - 04_基础类型转换与运算
 *
 * 本文件包含类型转换和运算符的核心示例代码
 */

// ==================== 第一部分：显式类型转换 ====================

fun part1_explicit_conversion() {
    println("========== Part 1: 显式类型转换 ==========")

    // ❌ Kotlin 不允许隐式转换
    // val longVal: Long = intVal  // 编译错误

    // ✅ 必须显式调用转换方法
    val intVal: Int = 42
    val longVal: Long = intVal.toLong()
    val doubleVal: Double = intVal.toDouble()

    println("Int $intVal → Long $longVal")
    println("Int $intVal → Double $doubleVal")

    // ✅ 常用转换方法
    val d: Double = 3.14159
    println("Double to Int: ${d.toInt()}")    // 3（截断）
    println("Double to Long: ${d.toLong()}")  // 3
    println("Double to String: ${d.toString()}")  // "3.14159"

    println()
}

// ==================== 第二部分：字符串与数值转换 ====================

fun part2_string_conversion() {
    println("========== Part 2: 字符串与数值转换 ==========")

    // ✅ 字符串转数值
    val str = "255"
    println("\"255\".toInt() = ${str.toInt()}")
    println("\"255\".toInt(16) = ${str.toInt(16)}")  // 十六进制转十进制
    println("\"1010\".toInt(2) = ${"1010".toInt(2)}")  // 二进制转十进制

    // ✅ 安全转换（失败返回 null）
    val invalid = "not a number".toIntOrNull()
    println("\"not a number\".toIntOrNull() = $invalid")

    // ✅ 数值转字符串
    val num = 42
    println("42.toString() = ${num.toString()}")
    println("255.toString(16) = ${255.toString(16)}")  // "ff"

    println()
}

// ==================== 第三部分：算术运算符 ====================

fun part3_arithmetic_operators() {
    println("========== Part 3: 算术运算符 ==========")

    val a = 10
    val b = 3

    println("$a + $b = ${a + b}")  // 13
    println("$a - $b = ${a - b}")  // 7
    println("$a * $b = ${a * b}")  // 30
    println("$a / $b = ${a / b}")  // 3（整数除法）
    println("$a % $b = ${a % b}")  // 1

    // ✅ Double 除法
    val doubleResult = a.toDouble() / b
    println("$a / $b (double) = $doubleResult")  // 3.333...

    println()
}

// ==================== 第四部分：比较运算符 ====================

fun part4_comparison_operators() {
    println("========== Part 4: 比较运算符 ==========")

    println("5 > 3: ${5 > 3}")    // true
    println("5 < 3: ${5 < 3}")    // false
    println("5 >= 5: ${5 >= 5}")  // true
    println("5 <= 4: ${5 <= 4}")  // false

    // ✅ 字符串比较（字典序）
    println("\"apple\" < \"banana\": ${"apple" < "banana"}")

    println()
}

// ==================== 第五部分：位运算 ====================

fun part5_bitwise_operators() {
    println("========== Part 5: 位运算 ==========")

    // ✅ 位移操作
    println("8 shl 1 = ${8 shl 1}")   // 16 (左移1位)
    println("16 shr 1 = ${16 shr 1}")  // 8 (右移1位)

    // ✅ 位逻辑
    println("5 and 3 = ${5 and 3}")   // 1 (0101 & 0011 = 0001)
    println("5 or 3 = ${5 or 3}")     // 7 (0101 | 0011 = 0111)
    println("5 xor 3 = ${5 xor 3}")    // 6 (0101 ^ 0011 = 0110)

    // ✅ 位运算实用场景：权限标志
    val FLAG_READ = 1    // 0001
    val FLAG_WRITE = 2   // 0010
    val FLAG_EXECUTE = 4 // 0100

    var permission = FLAG_READ or FLAG_WRITE  // 0011
    println("Has READ: ${permission and FLAG_READ != 0}")  // true
    println("Has EXECUTE: ${permission and FLAG_EXECUTE != 0}")  // false

    // 添加权限
    permission = permission or FLAG_EXECUTE  // 0111
    println("After add EXECUTE: $permission")

    println()
}

// ==================== 第六部分：相等比较 ====================

fun part6_equality() {
    println("========== Part 6: 相等比较 ==========")

    // ✅ == 值比较（调用 equals）
    val a = listOf(1, 2, 3)
    val b = listOf(1, 2, 3)
    println("a == b (list): ${a == b}")  // true（内容相同）

    // ✅ === 引用比较
    println("a === b (list): ${a === b}")  // false（不同对象）

    // ✅ 字符串
    val s1 = "Hello"
    val s2 = "Hello"
    println("s1 == s2: ${s1 == s2}")  // true
    println("s1 === s2: ${s1 === s2}")  // true（字符串驻留）

    println()
}

// ==================== 第七部分：in 操作符 ====================

fun part7_in_operator() {
    println("========== Part 7: in 操作符 ==========")

    // ✅ 数值区间
    println("5 in 1..10: ${5 in 1..10}")    // true
    println("15 in 1..10: ${15 in 1..10}")  // false

    // ✅ 字符区间
    println("'c' in 'a'..'z': ${'c' in 'a'..'z'}")  // true

    // ✅ 集合
    println("3 in listOf(1, 2, 3): ${3 in listOf(1, 2, 3)}")

    println()
}

// ==================== 主函数 ====================

fun main() {
    println("=".repeat(50))
    println("基础类型转换与运算 - 代码示例")
    println("=".repeat(50))
    println()

    part1_explicit_conversion()
    part2_string_conversion()
    part3_arithmetic_operators()
    part4_comparison_operators()
    part5_bitwise_operators()
    part6_equality()
    part7_in_operator()

    println("=".repeat(50))
    println("所有示例执行完成！")
    println("=".repeat(50))
}
