/**
 * Chapter 03 - 03_扩展函数
 *
 * 本文件包含扩展函数的核心示例代码
 */

// ==================== 第一部分：扩展函数基础 ====================

fun part1_extension_basics() {
    println("========== Part 1: 扩展函数基础 ==========")

    // ✅ 为 String 添加一个方法
    fun String.lastChar(): Char = this[length - 1]

    println("Hello".lastChar())  // 'o'

    // ✅ 为 Int 添加一个方法
    fun Int.isEven(): Boolean = this % 2 == 0

    println("4.isEven() = ${4.isEven()}")
    println("5.isEven() = ${5.isEven()}")

    println()
}

// ==================== 第二部分：扩展属性 ====================

fun part2_extension_property() {
    println("========== Part 2: 扩展属性 ==========")

    // ✅ 扩展属性（只有 getter，因为 val）
    val String.lastChar: Char
        get() = this[length - 1]

    // ✅ 可变扩展属性
    var StringBuilder.lastChar: Char
        get() = this[length - 1]
        set(value: Char) {
            this.setCharAt(length - 1, value)
        }

    val sb = StringBuilder("Hello")
    println("原始: $sb, lastChar: ${sb.lastChar}")

    sb.lastChar = '!'
    println("修改后: $sb, lastChar: ${sb.lastChar}")

    println()
}

// ==================== 第三部分：扩展函数原理 ====================

fun part3_extension_principle() {
    println("========== Part 3: 扩展函数原理 ==========")

    // ✅ 扩展函数编译后会变成静态方法
    // "Hello".lastChar() 变成 Utils.lastChar("Hello")
    // 所以可以有空安全版本

    fun String?.orEmpty(): String = this ?: ""

    val nullStr: String? = null
    val emptyStr = nullStr.orEmpty()
    println("null.orEmpty() = \"$emptyStr\"")

    println()
}

// ==================== 第四部分：扩展 vs 成员 ====================

fun part4_extension_vs_member() {
    println("========== Part 4: 扩展 vs 成员 ==========")

    class MyString {
        fun foo() = "成员方法"
    }

    // ✅ 同名扩展函数不会覆盖成员方法，成员优先
    fun MyString.foo() = "扩展方法"

    val obj = MyString()
    println("obj.foo() = ${obj.foo()}")  // "成员方法"

    println()
}

// ==================== 第五部分：在类内部定义扩展 ====================

fun part5_member_extension() {
    println("========== Part 5: 在类内部定义扩展 ==========")

    class Outer {
        val name = "Outer"

        // ✅ 在类内部定义的扩展函数，可以访问 private 成员
        fun String.addPrefix(): String {
            return "[$name] $this"
        }

        fun test() {
            val result = "Kotlin".addPrefix()
            println("result = $result")
        }
    }

    Outer().test()

    println()
}

// ==================== 第六部分：泛型扩展函数 ====================

fun part6_generic_extension() {
    println("========== Part 6: 泛型扩展函数 ==========")

    // ✅ 为所有类型添加扩展
    fun <T> T.printAndReturn(): T {
        println("Value: $this")
        return this
    }

    val num = 42.printAndReturn()
    val str = "Hello".printAndReturn()

    // ✅ 为 List 添加扩展
    fun <T> List<T>.secondOrNull(): T? = if (size >= 2) this[1] else null

    val list = listOf("a", "b", "c")
    println("secondOrNull: ${list.secondOrNull()}")

    println()
}

// ==================== 第七部分：扩展用于判空 ====================

fun part7_safe_extension() {
    println("========== Part 7: 扩展用于判空 ==========")

    // ✅ 可空接收者的扩展函数
    fun String?.isNullOrBlank(): Boolean = this == null || this.isBlank()

    val s1: String? = null
    val s2: String? = ""
    val s3: String? = "   "

    println("null.isNullOrBlank() = ${s1.isNullOrBlank()}")
    println("\"\".isNullOrBlank() = ${s2.isNullOrBlank()}")
    println("\"   \".isNullOrBlank() = ${s3.isNullOrBlank()}")

    println()
}

// ==================== 第八部分：扩展的实际应用 ====================

fun part8_practical_extensions() {
    println("========== Part 8: 扩展的实际应用 ==========")

    // ✅ 常见扩展函数
    val str = "  Hello Kotlin  "

    println("原字符串: \"$str\"")
    println("trim(): \"${str.trim()}\"")
    println("isBlank(): ${str.isBlank()}")

    // ✅ 自定义扩展
    fun String.toTitleCase(): String {
        return split(" ").joinToString(" ") { word ->
            word.replaceFirstChar { it.uppercase() }
        }
    }

    val title = "hello world kotlin".toTitleCase()
    println("toTitleCase(): $title")

    // ✅ 链式调用
    val result = "  Hello World!  "
        .trim()
        .lowercase()
        .replaceFirstChar { it.uppercase() }

    println("链式: $result")

    println()
}

// ==================== 主函数 ====================

fun main() {
    println("=".repeat(50))
    println("扩展函数 - 代码示例")
    println("=".repeat(50))
    println()

    part1_extension_basics()
    part2_extension_property()
    part3_extension_principle()
    part4_extension_vs_member()
    part5_member_extension()
    part6_generic_extension()
    part7_safe_extension()
    part8_practical_extensions()

    println("=".repeat(50))
    println("所有示例执行完成！")
    println("=".repeat(50))
}
