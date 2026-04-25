/**
 * Chapter 02 - 04_数据类与密封类
 *
 * 本文件包含数据类与密封类的核心示例代码
 */

// ==================== 第一部分：data class 基础 ====================

fun part1_data_class() {
    println("========== Part 1: data class 基础 ==========")

    // ✅ data class 自动生成 equals, hashCode, toString, copy, componentN
    data class User(val name: String, val age: Int)

    val user1 = User("Alice", 18)
    val user2 = User("Alice", 18)

    println("user1 = $user1")
    println("user1 == user2: ${user1 == user2}")  // true（equals）
    println("user1.hashCode() == user2.hashCode(): ${user1.hashCode() == user2.hashCode()}")

    println()
}

// ==================== 第二部分：copy 方法 ====================

fun part2_copy() {
    println("========== Part 2: copy 方法 ==========")

    data class User(val name: String, val age: Int)

    val alice = User("Alice", 18)

    // ✅ copy 创建副本，可修改部分属性
    val olderAlice = alice.copy(age = 19)
    val bob = alice.copy(name = "Bob")

    println("original: $alice")
    println("olderAlice: $olderAlice")
    println("bob: $bob")

    println()
}

// ==================== 第三部分：解构声明 ====================

fun part3_destructuring() {
    println("========== Part 3: 解构声明 ==========")

    data class User(val name: String, val age: Int)

    val user = User("Alice", 18)

    // ✅ 解构声明：componentN 函数
    val (name, age) = user
    println("解构: name=$name, age=$age")

    // ✅ 在 for 循环中解构
    val users = listOf(User("A", 1), User("B", 2))
    for ((n, a) in users) {
        println("name=$n, age=$a")
    }

    println()
}

// ==================== 第四部分：sealed class 基础 ====================

fun part4_sealed_class() {
    println("========== Part 4: sealed class 基础 ==========")

    sealed class Result {
        abstract fun message(): String
    }

    class Success(val data: String) : Result() {
        override fun message() = "成功: $data"
    }

    class Error(val msg: String) : Result() {
        override fun message() = "错误: $msg"
    }

    fun handle(result: Result): String = when (result) {
        is Success -> result.message()
        is Error -> result.message()
    }

    println(handle(Success("OK")))
    println(handle(Error("Not Found")))

    println()
}

// ==================== 第五部分：sealed vs enum ====================

fun part5_sealed_vs_enum() {
    println("========== Part 5: sealed vs enum ==========")

    // ✅ enum：实例固定
    enum class Color { RED, GREEN, BLUE }

    // ✅ sealed class：实例不限，可带状态
    sealed class Shape
    class Circle(val radius: Double) : Shape()
    class Rectangle(val w: Double, val h: Double) : Shape()

    fun area(shape: Shape): Double = when (shape) {
        is Circle -> 3.14 * shape.radius * shape.radius
        is Rectangle -> shape.w * shape.h
    }

    println("Circle area: ${area(Circle(5.0))}")
    println("Rectangle area: ${area(Rectangle(4.0, 3.0))}")

    println()
}

// ==================== 第六部分：data class + sealed ====================

fun part6_data_sealed() {
    println("========== Part 6: data class + sealed ==========")

    sealed class ApiResult<out T> {
        data class Success<T>(val data: T) : ApiResult<T>()
        data class Error(val message: String) : ApiResult<Nothing>()
        object Loading : ApiResult<Nothing>()
    }

    fun <T> handleResult(result: ApiResult<T>): String = when (result) {
        is ApiResult.Success -> "数据: ${result.data}"
        is ApiResult.Error -> "错误: ${result.message}"
        ApiResult.Loading -> "加载中..."
    }

    println(handleResult(ApiResult.Success("Hello")))
    println(handleResult(ApiResult.Error("Network Error")))
    println(handleResult(ApiResult.Loading))

    println()
}

// ==================== 第七部分：data class 使用限制 ====================

fun part7_data_class_restrictions() {
    println("========== Part 7: data class 使用限制 ==========")

    // ❌ data class 限制：
    // 1. 不能是 open, abstract, sealed, inner
    // 2. 主构造函数必须至少有1个参数
    // 3. 主构造函数参数必须是 val 或 var
    // 4. 不能有继承自 data class

    // ✅ 有效 data class
    data class Point(val x: Int, val y: Int)

    // ✅ 解构
    val (px, py) = Point(1, 2)
    println("Point($px, $py)")

    println()
}

// ==================== 主函数 ====================

fun main() {
    println("=".repeat(50))
    println("数据类与密封类 - 代码示例")
    println("=".repeat(50))
    println()

    part1_data_class()
    part2_copy()
    part3_destructuring()
    part4_sealed_class()
    part5_sealed_vs_enum()
    part6_data_sealed()
    part7_data_class_restrictions()

    println("=".repeat(50))
    println("所有示例执行完成！")
    println("=".repeat(50))
}
