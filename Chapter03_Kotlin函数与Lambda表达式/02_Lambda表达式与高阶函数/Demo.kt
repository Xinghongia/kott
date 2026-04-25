/**
 * Chapter 03 - 02_Lambda表达式与高阶函数
 *
 * 本文件包含 Lambda 表达式与高阶函数的核心示例代码
 */

// ==================== 第一部分：Lambda 基础 ====================

fun part1_lambda_basics() {
    println("========== Part 1: Lambda 基础 ==========")

    // ✅ Lambda 完整语法：{ 参数 -> 返回值 }
    val sum = { a: Int, b: Int -> a + b }
    println("sum(3, 5) = ${sum(3, 5)}")

    // ✅ 单参数时用 it
    val double = { x: Int -> x * 2 }
    val double2: (Int) -> Int = { it * 2 }  // 显式类型时可用 it
    println("double(7) = ${double(7)}")
    println("double2(7) = ${double2(7)}")

    // ✅ Lambda 作为最后一个参数
    listOf(1, 2, 3).forEach { item ->
        println("Item: $item")
    }

    // ✅ 单参数可省略，用 it
    listOf(1, 2, 3).forEach { println(it) }

    println()
}

// ==================== 第二部分：高阶函数 ====================

fun part2_higher_order_functions() {
    println("========== Part 2: 高阶函数 ==========")

    // ✅ 函数作为参数：高阶函数
    fun applyOperation(n: Int, op: (Int) -> Int): Int {
        return op(n)
    }

    val result1 = applyOperation(5) { it * 2 }  // 10
    val result2 = applyOperation(5) { it + 10 } // 15
    val result3 = applyOperation(5) { it * it } // 25

    println("applyOperation(5) { it * 2 } = $result1")
    println("applyOperation(5) { it + 10 } = $result2")
    println("applyOperation(5) { it * it } = $result3")

    // ✅ 函数作为返回值
    fun multiplier(factor: Int): (Int) -> Int {
        return { n -> n * factor }
    }

    val double = multiplier(2)
    val triple = multiplier(3)
    val tenTimes = multiplier(10)

    println("double(5) = ${double(5)}")   // 10
    println("triple(5) = ${triple(5)}")   // 15
    println("tenTimes(5) = ${tenTimes(5)}") // 50

    println()
}

// ==================== 第三部分：常用集合操作 ====================

fun part3_collection_operations() {
    println("========== Part 3: 常用集合操作 ==========")

    val numbers = listOf(1, 2, 3, 4, 5, 6, 7, 8, 9, 10)

    // ✅ map：转换每个元素
    val doubled = numbers.map { it * 2 }
    println("map { it * 2 }: $doubled")

    // ✅ filter：过滤元素
    val evens = numbers.filter { it % 2 == 0 }
    println("filter { it % 2 == 0 }: $evens")

    // ✅ reduce：累计计算
    val sum = numbers.reduce { acc, n -> acc + n }
    println("reduce { acc + n } sum = $sum")

    // ✅ fold：带初始值的累计
    val product = numbers.fold(1) { acc, n -> acc * n }
    println("fold(1) { acc * n } product = $product")

    // ✅ any：是否有任意满足条件
    val hasEven = numbers.any { it % 2 == 0 }
    println("any { it % 2 == 0 } = $hasEven")

    // ✅ all：是否全部满足条件
    val allPositive = numbers.all { it > 0 }
    println("all { it > 0 } = $allPositive")

    // ✅ find：找第一个满足条件的
    val firstEven = numbers.find { it % 2 == 0 }
    println("find { it % 2 == 0 } = $firstEven")

    println()
}

// ==================== 第四部分：Lambda 返回值 ====================

fun part4_lambda_return() {
    println("========== Part 4: Lambda 返回值 ==========")

    // ✅ Lambda 最后一行是返回值
    val add = { a: Int, b: Int ->
        val result = a + b
        result  // 最后一行的值作为返回值
    }
    println("add(3, 5) = ${add(3, 5)}")

    // ✅ 注意：return 在 Lambda 中不是立即返回
    // Lambda 中的 return 只有在内联函数中才能工作
    fun findFirstEven(numbers: List<Int>, predicate: (Int) -> Boolean): Int? {
        return numbers.filter(predicate).firstOrNull()
    }

    val result = findFirstEven(listOf(1, 3, 5, 6, 7)) { it % 2 == 0 }
    println("findFirstEven result = $result")

    println()
}

// ==================== 第五部分：Lambda vs 方法引用 ====================

fun part5_lambda_vs_method_reference() {
    println("========== Part 5: Lambda vs 方法引用 ==========")

    val numbers = listOf(1, 2, 3, 4, 5)

    // ✅ Lambda
    val sum1 = numbers.map { it * 2 }
    println("Lambda: $sum1")

    // ✅ 方法引用
    val sum2 = numbers.map(Int::toString)
    println("方法引用: $sum2")

    // ✅ 类::方法引用
    fun isPositive(n: Int) = n > 0
    val filtered = numbers.filter(::isPositive)
    println("filter(::isPositive): $filtered")

    println()
}

// ==================== 第六部分：解构声明 ====================

fun part6_destructuring() {
    println("========== Part 6: 解构声明 ==========")

    // ✅ Lambda 中解构
    val pairs = listOf("a" to 1, "b" to 2, "c" to 3)

    // map 解构
    pairs.map { (key, value) -> "$key=$value" }.forEach { println(it) }

    // ✅ Pair 解构
    val (name, age) = "Kotlin" to 18
    println("解构 Pair: name=$name, age=$age")

    // ✅ 在 Lambda 参数中解构
    val scores = listOf("Alice" to 95, "Bob" to 87, "Charlie" to 92)
    scores.forEach { (student, score) ->
        println("$student scored $score")
    }

    println()
}

// ==================== 第七部分：作用域函数 ====================

fun part7_scope_functions() {
    println("========== Part 7: 作用域函数 ==========")

    data class User(var name: String, var age: Int)

    // ✅ let：返回 lambda 结果
    val result = "Hello".let { it.uppercase() }.let { it + " WORLD" }
    println("let chain: $result")

    // ✅ run：在对象上执行代码块，返回最后一行
    val length = "Kotlin".run {
        this.length * 2
    }
    println("run result: $length")

    // ✅ with：用对象作为参数调用方法
    val info = with(StringBuilder()) {
        append("Hello")
        append(" ")
        append("World")
        toString()
    }
    println("with result: $info")

    // ✅ apply：返回对象本身
    val user = User("Alice", 18).apply {
        this.age = 20  // 修改属性
    }
    println("apply result: $user")

    // ✅ also：返回对象本身，类似 apply 但 it 引用
    val list = mutableListOf(1, 2, 3).also {
        it.add(4)
        it.add(5)
    }
    println("also result: $list")

    println()
}

// ==================== 主函数 ====================

fun main() {
    println("=".repeat(50))
    println("Lambda 表达式与高阶函数 - 代码示例")
    println("=".repeat(50))
    println()

    part1_lambda_basics()
    part2_higher_order_functions()
    part3_collection_operations()
    part4_lambda_return()
    part5_lambda_vs_method_reference()
    part6_destructuring()
    part7_scope_functions()

    println("=".repeat(50))
    println("所有示例执行完成！")
    println("=".repeat(50))
}
