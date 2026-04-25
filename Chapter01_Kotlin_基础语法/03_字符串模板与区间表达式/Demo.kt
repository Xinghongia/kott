/**
 * Chapter 01 - 03_字符串模板与区间表达式
 *
 * 本文件包含字符串模板和区间表达式的核心示例代码
 */

// ==================== 第一部分：字符串模板基础 ====================

fun part1_string_template() {
    println("========== Part 1: 字符串模板基础 ==========")

    val name = "Kotlin"
    val version = 1.9

    // ✅ 简单变量插值 $variable
    println("Hello, $name")
    println("Version is $version")

    // ✅ 表达式插值 ${expression}
    println("Length: ${name.length}")
    println("Next: ${version + 0.1}")

    println()
}

// ==================== 第二部分：字符串模板原理 ====================

fun part2_template_principle() {
    println("========== Part 2: 字符串模板原理 ==========")

    // Kotlin 字符串模板在编译时转换为字符串拼接
    // "Hello, $name" 编译后等价于 "Hello, " + name

    val a = 1
    val b = 2

    // ✅ $ 可以直接嵌入变量
    println("a = $a, b = $b")

    // ✅ ${} 可以放表达式
    println("a + b = ${a + b}")
    println("a > b = ${a > b}")

    // ✅ 调用方法
    val str = "Hello Kotlin"
    println("Uppercase: ${str.uppercase()}")
    println("First char: ${str.first()}")

    println()
}

// ==================== 第三部分：Raw String 原始字符串 ====================

fun part3_raw_string() {
    println("========== Part 3: Raw String 原始字符串 ==========")

    // ✅ 普通字符串需要转义
    val normal = "Line1\\nLine2"
    println("普通字符串: $normal")

    // ✅ Raw String 用三引号，保留字面内容
    val raw = """
        Line1
        Line2
        Line3
    """.trimIndent() //trimIndent() = 去除 Raw String 的公共前导缩进，让多行字符串更整洁。

    println("Raw String:\n$raw")

    println()
}

// ==================== 第四部分：Raw String 用于 SQL/JSON ====================

fun part4_raw_string_practical() {
    println("========== Part 4: Raw String 实战 ==========")

    // ✅ SQL 查询
    val sql = """
        SELECT id, name, email
        FROM users
        WHERE age >= 18
        ORDER BY name
    """.trimIndent()
    println("SQL:\n$sql\n")

    // ✅ 正则表达式（不用纠结转义）
    val regex = """
        ^\d{3}    # 区号
        -         # 连字符
        \d{4}$    # 号码
    """.trimIndent()
    println("Regex:\n$regex\n")

    println()
}

// ==================== 第五部分：闭区间 ====================

fun part5_closed_range() {
    println("========== Part 5: 闭区间 ==========")

    // ✅ 闭区间 1..10 = [1, 10]，包含两端
    val range = 1..10

    println("1..10 包含: ${range.toList()}")
    println("5 in 1..10: ${5 in range}")

    // ✅ 字符闭区间
    val charRange = 'a'..'z'
    println("'m' in a..z: ${'m' in charRange}")

    println()
}

// ==================== 第六部分：半开区间 ====================

fun part6_half_open_range() {
    println("========== Part 6: 半开区间 ==========")

    // ✅ 半开区间 1 until 10 = [1, 10)，包含起始，不含结束
    val range = 1 until 10

    println("1 until 10 包含: ${range.toList()}")
    println("9 in 1 until 10: ${9 in range}")
    println("10 in 1 until 10: ${10 in range}")  // false

    println()
}

// ==================== 第七部分：递减区间 ====================

fun part7_down_to() {
    println("========== Part 7: 递减区间 ==========")

    // ✅ 递减
    val range = 10 downTo 1
    println("10 downTo 1: ${range.toList()}")

    // ✅ 带步长
    val stepped = 10 downTo 1 step 2
    println("10 downTo 1 step 2: ${stepped.toList()}")

    println()
}

// ==================== 第八部分：step 步长 ====================

fun part8_step() {
    println("========== Part 8: step 步长 ==========")

    val range = 0..10 step 2
    println("0..10 step 2: ${range.toList()}")

    val reversed = 10 downTo 0 step 3
    println("10 downTo 0 step 3: ${reversed.toList()}")

    println()
}

// ==================== 第九部分：in 操作符 ====================

fun part9_in_operator() {
    println("========== Part 9: in 操作符 ==========")

    val score = 85

    // ✅ in 检查是否在区间内
    println("85 in 90..100: ${score in 90..100}")  // false
    println("85 in 80..89: ${score in 80..89}")    // true

    // ✅ !in 检查不在区间内
    println("85 !in 90..100: ${score !in 90..100}")  // true

    // ✅ when 中使用 in
    val grade = when (score) {
        in 90..100 -> "A"
        in 80..89 -> "B"
        in 70..79 -> "C"
        else -> "D"
    }
    println("Score $score → Grade $grade")

    println()
}

// ==================== 第十部分：区间循环 ====================

fun part10_range_loop() {
    println("========== Part 10: 区间循环 ==========")

    print("for i in 1..5: ")
    for (i in 1..5) {
        print("$i ")
    }
    println()

    print("for i in 1 until 5: ")
    for (i in 1 until 5) {
        print("$i ")
    }
    println()

    print("for i in 5 downTo 1: ")
    for (i in 5 downTo 1) {
        print("$i ")
    }
    println()

    print("for i in 0..10 step 2: ")
    for (i in 0..10 step 2) {
        print("$i ")
    }
    println()

    println()
}

// ==================== 主函数 ====================

fun main() {
    println("=".repeat(50))
    println("字符串模板与区间表达式 - 代码示例")
    println("=".repeat(50))
    println()

    part1_string_template()
    part2_template_principle()
    part3_raw_string()
    part4_raw_string_practical()
    part5_closed_range()
    part6_half_open_range()
    part7_down_to()
    part8_step()
    part9_in_operator()
    part10_range_loop()

    println("=".repeat(50))
    println("所有示例执行完成！")
    println("=".repeat(50))
}
