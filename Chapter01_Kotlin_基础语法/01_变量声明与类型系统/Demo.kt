/**
 * Chapter 01 - 01_变量声明与类型系统
 *
 * 本文件包含 Kotlin 变量声明与类型系统的核心示例代码
 * 可直接复制到 IntelliJ IDEA / Android Studio 或 Kotlin Playground 运行
 */

// ==================== 第一部分：val vs var ====================

fun part1_val_vs_var() {
    println("========== Part 1: val vs var ==========")

    // 【核心区别】
    // val - 不可变引用（类似 Java 的 final），赋值后不能重新指向其他对象
    // var - 可变引用（类似普通变量），可以重新指向其他对象

    // val 示例
    val immutable: String = "不可变"
    // immutable = "新值"  // ❌ 编译错误：Val cannot be reassigned

    // var 示例
    var mutable: String = "可变"
    mutable = "可以重新赋值"  // ✅ 正常工作
    mutable = "再次赋值"       // ✅ 正常工作

    println("val (不可变引用): $immutable")
    println("var (可变引用): $mutable")

    // 【重要】val 并不意味着对象内部状态不可变
    val list = mutableListOf(1, 2, 3)  // list 引用不可变
    list.add(4)                          // ✅ 但 list 指向的对象可以修改
    // list = mutableListOf(5, 6)        // ❌ 编译错误：Val cannot be reassigned
    println("val 指向的 List 可以修改内容: $list")

    println()
}

// ==================== 第二部分：类型推断 ====================

fun part2_type_inference() {
    println("========== Part 2: 类型推断 ==========")

    // Kotlin 编译器会自动推断变量类型
    val number = 42          // 推断为 Int
    val text = "Hello"       // 推断为 String
    val pi = 3.14159         // 推断为 Double
    val flag = true           // 推断为 Boolean

    // 打印类型信息
    println("number 类型: ${number::class.java}")  // int (基本类型)
    println("text 类型: ${text::class.java}")     // class java.lang.String
    println("pi 类型: ${pi::class.java}")        // double
    println("flag 类型: ${flag::class.java}")    // boolean

    // 可以显式声明类型
    val explicit: Int = 100
    val inferred = 200  // 自动推断为 Int

    println("显式声明: explicit = $explicit (类型: ${explicit::class.java})")
    println("类型推断: inferred = $inferred (类型: ${inferred::class.java})")

    // 【底层原理】
    // Kotlin 使用"局部类型推断"，编译器根据初始化表达式的值来推断变量类型
    // 类型推断发生在编译期，不影响运行时性能

    println()
}

// ==================== 第三部分：Kotlin 类型系统 ====================

fun part3_kotlin_type_system() {
    println("========== Part 3: Kotlin 类型系统 ==========")

    // 【Any】所有非空类型的根类型
    val any1: Any = 42           // Int 是 Any 的子类型
    val any2: Any = "Hello"      // String 是 Any 的子类型
    val any3: Any = listOf(1,2)  // List 是 Any 的子类型

    println("Any 可以持有任何非空值:")
    println("  any1 = $any1 (Int)")
    println("  any2 = $any2 (String)")
    println("  any3 = $any3 (List)")

    // Any 只有三个成员方法（类似 Java 的 Object）
    println("  any1.toString() = ${any1.toString()}")
    println("  any1.hashCode() = ${any1.hashCode()}")

    // 【Any?】所有类型的根类型（包括 null）
    val nullable: Any? = null  // ✅ 可以存储 null
    val anyValue: Any? = 42   // ✅ 可以持有任何值包括 null
    println("\nAny? 可以持有 null: nullable = $nullable")
    println("Any? 持有 Int 值: anyValue = $anyValue")

    // 【Unit】表示"无返回值"，类似 Java 的 void
    fun printMessage(msg: String): Unit {
        println("Unit 函数: $msg")
    }
    val result: Unit = printMessage("Hello Unit")
    println("Unit 函数返回值: $result")  // kotlin.Unit

    // 【Nothing】表示"永不返回"
    fun fail(message: String): Nothing {
        throw IllegalStateException(message)
    }

    // Nothing 是所有类型的子类型，可以赋值给任何变量
    val never: Nothing = fail("This always throws")
    // 上面这行会抛异常，下面的代码不会执行

    println()
}

// ==================== 第四部分：Kotlin 基础类型 ====================

fun part4_basic_types() {
    println("========== Part 4: Kotlin 基础类型 ==========")

    // Kotlin 的 Int/Long/Double 等是真正的类，有方法
    val int: Int = 42
    println("Int 是对象，有方法:")
    println("  int.toDouble() = ${int.toDouble()}")
    println("  int.toString() = ${int.toString()}")
    println("  int.coerceIn(0, 100) = ${int.coerceIn(0, 100)}")

    // 【核心区别】Kotlin 中 Int 是对象，不是基本类型
    // 但 Kotlin 编译器会优化，在 JVM 层面仍然使用基本类型 int
    // 只有在需要对象时（如泛型、装箱）才会使用 java.lang.Integer

    // 数值字面量
    val decimal = 123              // 十进制
    val longNum = 999999999999L    // Long 需要 L 后缀
    val hex = 0xFF                 // 十六进制
    val binary = 0b1010            // 二进制
    val million = 1_000_000        // 下划线分隔，便于阅读
    val creditCard = 1234_5678_9012_3456L

    println("\n数值字面量:")
    println("  decimal = $decimal")
    println("  longNum = $longNum")
    println("  hex (0xFF) = $hex")
    println("  binary (0b1010) = $binary")
    println("  million = $million")
    println("  creditCard = $creditCard")

    // Float 和 Double
    val doubleNum = 3.14159        // 默认 Double
    val floatNum = 3.14f           // Float 需要 f/F 后缀

    println("\nFloat vs Double:")
    println("  doubleNum = $doubleNum (类型: ${doubleNum::class.java})")
    println("  floatNum = $floatNum (类型: ${floatNum::class.java})")

    println()
}

// ==================== 第五部分：const val ====================

fun part5_const_val() {
    println("========== Part 5: const val ==========")

    // const val 必须在编译期确定值
    // 相当于 Java 的 static final
    // 编译器会将其内联到使用处

    println("const val MAX_SIZE = $MAX_SIZE")  // 编译器直接替换为 100
    println("const val APP_NAME = $APP_NAME")

    // val 是运行时求值
    val runtimeValue = System.currentTimeMillis()
    println("val runtimeValue = $runtimeValue (运行时求值)")

    // 【对比】
    println("\nconst val vs val:")
    println("  const val → 编译期常量，值直接内联")
    println("  val       → 运行时常量，初始化时求值")
}

// ==================== 主函数 ====================

fun main() {
    println("=".repeat(50))
    println("Kotlin 变量声明与类型系统 - 代码示例")
    println("=".repeat(50))
    println()

    // 执行各部分代码
    part1_val_vs_var()
    part2_type_inference()
    part3_kotlin_type_system()
    part4_basic_types()
    part5_const_val()

    println("=".repeat(50))
    println("所有示例执行完成！")
    println("=".repeat(50))
}

// ==================== 编译期常量定义 ====================

// const val 必须是顶层或 object/companion object 的成员
// 只能是基本类型或 String
const val MAX_SIZE = 100
const val APP_NAME = "KotlinDemo"
