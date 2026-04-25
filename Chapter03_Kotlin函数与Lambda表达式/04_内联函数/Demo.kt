/**
 * Chapter 03 - 04_内联函数
 *
 * 本文件包含内联函数的核心示例代码
 */

// ==================== 第一部分：Lambda 的开销 ====================

fun part1_lambda_overhead() {
    println("========== Part 1: Lambda 的开销 ==========")

    // ✅ Lambda 每次调用都会创建对象（函数类型）
    // 这在高性能场景下会有开销

    listOf(1, 2, 3).forEach { println(it) }
    // 实际等价于：
    // for (item in list) {
    //     println(item)
    // }
    // 但多了对象创建的开销

    println()
}

// ==================== 第二部分：inline 基本用法 ====================

fun part2_inline_basics() {
    println("========== Part 2: inline 基本用法 ==========")

    // ✅ inline：让编译器把 lambda 代码直接嵌入调用处
    inline fun forEachInt(list: List<Int>, action: (Int) -> Unit) {
        for (item in list) {
            action(item)
        }
    }

    // 调用处变成：
    // val list = listOf(1, 2, 3)
    // for (item in list) {
    //     println(item)
    // }
    // 没有对象创建！

    forEachInt(listOf(1, 2, 3)) { println(it) }

    println()
}

// ==================== 第三部分：inline vs noinline ====================

fun part3_inline_vs_noinline() {
    println("========== Part 3: inline vs noinline ==========")

    // ✅ noinline：某个 lambda 不内联
    inline fun example(
        first: (Int) -> Unit,
        noinline second: () -> Unit  // 这个不会内联
    ) {
        println("执行 first")
        first(1)

        println("执行 second")
        second()  // 以对象方式调用
    }

    example(
        { println("first lambda: $it") },
        { println("second lambda") }
    )

    println()
}

// ==================== 第四部分：crossinline ====================

fun part4_crossinline() {
    println("========== Part 4: crossinline ==========")

    // ✅ crossinline：强制 lambda 不能 return
    // 用于确保 lambda 一定执行完毕

    inline fun executeWithLogging(
        crossinline action: () -> Unit
    ) {
        println("开始执行")
        action()  // action 必须执行，不能提前 return
        println("执行完毕")
    }

    executeWithLogging {
        println("执行中...")
        // return  // ❌ 不能 return
    }

    println()
}

// ==================== 第五部分：inline 的限制 ====================

fun part5_inline_restrictions() {
    println("========== Part 5: inline 的限制 ==========")

    // ✅ inline 只对函数类型参数有效
    // 普通参数不受影响

    inline fun process(
        value: Int,        // 普通参数，正常内联
        action: () -> Unit // Lambda 参数，会内联
    ) {
        println("value = $value")  // 正常内联
        action()  // Lambda 内联
    }

    process(42) {
        println("Lambda 执行")
    }

    println()
}

// ==================== 第六部分：reified 具体化类型 ====================

fun part6_reified() {
    println("========== Part 6: reified 具体化类型 ==========")

    // ✅ reified：运行时保留泛型类型信息（只有 inline 函数可用）
    inline fun <reified T> printTypeName() {
        println("T 是: ${T::class.simpleName}")
    }

    printTypeName<Int>()       // T 是: Int
    printTypeName<String>()     // T 是: String
    printTypeName<List<*>>()    // T 是: List

    // ✅ 用 reified 实现类型检查
    inline fun <reified T> isType(value: Any): Boolean {
        return value is T
    }

    println("42 is Int: ${isType<Int>(42)}")
    println("\"hello\" is Int: ${isType<Int>("hello")}")

    println()
}

// ==================== 第七部分：实际应用 ====================

fun part7_practical_inline() {
    println("========== Part 7: 实际应用 ==========")

    // ✅ 标准库的 repeat 就是内联函数
    repeat(3) { i ->
        println("第 ${i + 1} 次")
    }

    // ✅ 自定义内联集合操作
    inline fun <T> List<T>.myFilter(predicate: (T) -> Boolean): List<T> {
        val result = mutableListOf<T>()
        for (item in this) {
            if (predicate(item)) {
                result.add(item)
            }
        }
        return result
    }

    val numbers = listOf(1, 2, 3, 4, 5, 6)
    val evens = numbers.myFilter { it % 2 == 0 }
    println("偶数: $evens")

    println()
}

// ==================== 第八部分：非局部返回 ====================

fun part8_non_local_return() {
    println("========== Part 8: 非局部返回 ==========")

    // ✅ inline 函数中的 lambda 可以 return
    inline fun findFirstEven(
        numbers: List<Int>,
        action: (Int) -> Unit
    ) {
        for (n in numbers) {
            if (n % 2 == 0) {
                action(n)
                return  // 直接返回 findFirstEven
            }
        }
    }

    println("开始查找")
    findFirstEven(listOf(1, 3, 5, 6, 7)) { n ->
        println("找到偶数: $n")
    }
    println("查找结束")

    // ✅ 如果不是 inline，lambda 中的 return 只能返回 lambda 本身
    println()
}

// ==================== 主函数 ====================

fun main() {
    println("=".repeat(50))
    println("内联函数 - 代码示例")
    println("=".repeat(50))
    println()

    part1_lambda_overhead()
    part2_inline_basics()
    part3_inline_vs_noinline()
    part4_crossinline()
    part5_inline_restrictions()
    part6_reified()
    part7_practical_inline()
    part8_non_local_return()

    println("=".repeat(50))
    println("所有示例执行完成！")
    println("=".repeat(50))
}
