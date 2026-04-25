/**
 * Chapter 03 - 01_函数基础与默认参数
 *
 * 本文件包含函数基础与默认参数的核心示例代码
 */

// ==================== 第一部分：函数声明 ====================

fun part1_function_declaration() {
    println("========== Part 1: 函数声明 ==========")

    // ✅ 无返回值的函数
    fun printSum(a: Int, b: Int) {
        println("Sum: ${a + b}")
    }
    printSum(3, 5)

    // ✅ 有返回值的函数
    fun add(a: Int, b: Int): Int {
        return a + b
    }
    println("3 + 5 = ${add(3, 5)}")

    // ✅ 单表达式函数（= 直接返回）
    fun multiply(a: Int, b: Int) = a * b
    println("3 * 5 = ${multiply(3, 5)}")//15

    // ✅ 返回 Unit（相当于 Java 的 void）
    fun sayHello(name: String): Unit {
        println("Hello, $name")
    }
    sayHello("Kotlin")//Hello, Kotlin

    // ✅ 单表达式函数返回 Unit
    fun log(msg: String): Unit = println("LOG: $msg")
    log("Info message")

    println()
}

// ==================== 第二部分：默认参数 ====================

fun part2_default_parameters() {
    println("========== Part 2: 默认参数 ==========")

    // ✅ 带默认参数的函数
    fun greet(name: String, prefix: String = "Hello") {
        println("$prefix, $name!")
    }

    greet("Kotlin")           // 使用默认 prefix
    greet("Kotlin", "Hi")    // 覆盖默认 prefix

    // ✅ 默认参数用在中间
    fun createUser(
        name: String,
        age: Int = 18,        // 默认值
        email: String = ""     // 默认值
    ) {
        println("User: name=$name, age=$age, email=$email")
    }

    createUser("Alice")
    createUser("Bob", 20)
    createUser("Charlie", 25, "charlie@example.com")

    println()
}

// ==================== 第三部分：命名参数 ====================

fun part3_named_parameters() {
    println("========== Part 3: 命名参数 ==========")

    fun createUser(
        name: String,
        age: Int = 18,
        email: String = ""
    ) {
        println("User: name=$name, age=$age, email=$email")
    }

    // ✅ 使用命名参数可以跳过中间参数
    createUser("Alice")                                      // 全用默认值
    createUser("Bob", email = "bob@example.com")             // 只指定 email
    createUser("Charlie", email = "charlie@example.com", age = 30)  // 指定 email 和 age

    // ✅ 命名参数让代码更清晰
    fun configure(
        host: String,
        port: Int = 8080,
        ssl: Boolean = false,
        timeout: Int = 30000
    ) {
        println("Configure: host=$host, port=$port, ssl=$ssl, timeout=$timeout")
    }

    configure("localhost", ssl = true, timeout = 5000)

    println()
}

// ==================== 第四部分：可变参数 vararg ====================

fun part4_vararg() {
    println("========== Part 4: 可变参数 vararg ==========")

    // ✅ vararg 类似 Java 的 ...，但用 * 展开
    fun printAll(vararg items: String) {
        for (item in items) {
            print("$item ")
        }
        println()
    }

    printAll("a", "b", "c")
    printAll("Hello", "World", "Kotlin")

    // ✅ 用 * 展开数组
    val array = arrayOf("x", "y", "z")
    printAll(*array)  // 类似 Java 的 ...array

    // ✅ 实际例子：listOf 就是 vararg
    val list = listOf(1, 2, 3, 4, 5)
    println("List: $list")

    println()
}

// ==================== 第五部分：局部函数 ====================

fun part5_local_function() {
    println("========== Part 5: 局部函数 ==========")

    // ✅ 函数内部可以定义函数
    fun outerFunction() {
        println("Outer")

        fun innerFunction() {
            println("Inner")
        }

        innerFunction()
    }

    outerFunction()

    // ✅ 局部函数可以访问外层函数的变量
    fun calculate(a: Int, b: Int) {
        fun add() = a + b
        fun subtract() = a - b
        fun multiply() = a * b

        println("a + b = ${add()}")
        println("a - b = ${subtract()}")
        println("a * b = ${multiply()}")
    }

    calculate(10, 3)

    println()
}

// ==================== 第六部分：函数引用 ====================

fun part6_function_reference() {
    println("========== Part 6: 函数引用 ==========")

    fun isEven(n: Int) = n % 2 == 0

    // ✅ 用 :: 获取函数引用
    val predicate: (Int) -> Boolean = ::isEven

    println("::isEven 引用: $predicate")
    println("isEven(4) = ${predicate(4)}")
    println("isEven(5) = ${predicate(5)}")

    // ✅ 用于高阶函数参数
    val numbers = listOf(1, 2, 3, 4, 5)
    val evens = numbers.filter(::isEven)
    println("偶数: $evens")

    println()
}

// ==================== 主函数 ====================

fun main() {
    println("=".repeat(50))
    println("函数基础与默认参数 - 代码示例")
    println("=".repeat(50))
    println()

    part1_function_declaration()
    part2_default_parameters()
    part3_named_parameters()
    part4_vararg()
    part5_local_function()
    part6_function_reference()

    println("=".repeat(50))
    println("所有示例执行完成！")
    println("=".repeat(50))
}
