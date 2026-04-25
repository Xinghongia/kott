/**
 * Chapter 01 - 02_可空类型与安全调用
 *
 * 本文件包含 Kotlin 空安全的核心示例代码
 * 可直接复制到 IntelliJ IDEA / Android Studio 或 Kotlin Playground 运行
 */

// ==================== 第一部分：可空类型声明 ====================

fun part1_nullable_types() {
    println("========== Part 1: 可空类型声明 ==========")

    // 不可空类型 - 永远有值
    val name: String = "Kotlin"
    // name = null  // ❌ 编译错误

    // 可空类型 - 可能是 null
    var nullableName: String? = null
    nullableName = "Java"
    nullableName = null

    println("不可空 String: $name")
    println("可空 String?: $nullableName")

    var age: Int? = null
    println("可空 Int?: $age")

    println()
}

// ==================== 第二部分：安全调用操作符 ?. ====================

fun part2_safe_call() {
    println("========== Part 2: 安全调用操作符 ? ==========")

    val name: String? = "Kotlin"

    // ✅ 安全调用 ?. - 值为 null 时直接返回 null
    println("name?.length = ${name?.length}")

    val nullName: String? = null
    println("nullName?.length = ${nullName?.length}")

    println()
}

// ==================== 第三部分：安全调用链 ====================

data class Address(val street: String?, val city: City?)
data class City(val name: String?)
data class Company(val name: String, val address: Address?)

fun part3_safe_call_chain() {
    println("========== Part 3: 安全调用链 ==========")

    val company = Company("TechCorp", Address("123 Main St", City("Beijing")))
    val nullCompany: Company? = null

    // ✅ 一行搞定深层属性访问
    val cityName = company?.address?.city?.name
    println("cityName = $cityName")

    // ✅ 全链为空时返回 null
    val nullCityName = nullCompany?.address?.city?.name
    println("nullCityName = $nullCityName")

    // ✅ 与 Elvis 配合
    val displayName = nullCompany?.address?.city?.name ?: "未知城市"
    println("displayName = $displayName")

    println()
}

// ==================== 第四部分：Elvis 操作符 ?: ====================

fun part4_elvis_operator() {
    println("========== Part 4: Elvis 操作符 ?: ==========")

    val name: String? = null

    // ✅ Elvis 操作符：左侧为 null 时，使用右侧默认值
    val length = name?.length ?: -1
    println("length = $length")

    // ✅ 提供默认值
    val displayName = name ?: "Guest"
    println("displayName = $displayName")

    // ✅ 提前返回
    fun greet(name: String?) {
        val nonNull = name ?: return
        println("Hello, $nonNull!")
    }

    greet("Kotlin")
    greet(null)

    println()
}

// ==================== 第五部分：非空断言 !! ====================

fun part5_not_null_assertion() {
    println("========== Part 5: 非空断言 !! ==========")

    val name: String? = "Kotlin"

    // ✅ 安全调用
    println("name?.length = ${name?.length}")

    // ✅ 非空断言（确信值不为 null 时使用）
    println("name!!.length = ${name!!.length}")

    // ⚠️ 值为 null 时会抛 KotlinNullPointerException
    // val nullName: String? = null
    // nullName!!.length  // 💥 崩溃

    println()
}

// ==================== 第六部分：智能类型转换 ====================

fun part6_smart_cast() {
    println("========== Part 6: 智能类型转换 ==========")

    val str: String? = "Hello"

    // ✅ null 检查后，编译器自动转换类型
    if (str != null) {
        println("str.length (after null check) = ${str.length}")
    }

    // ✅ is 检查后的智能转换
    val obj: Any = "I am a String"

    if (obj is String) {
        println("obj.length (after is String) = ${obj.length}")
    }

    if (obj !is String) {
        println("不是 String")
    } else {
        println("是 String，长度: ${obj.length}")
    }

    println()
}

// ==================== 第七部分：let 与安全调用配合 ====================

fun part7_let_with_safe_call() {
    println("========== Part 7: let 与安全调用配合 ==========")

    val name: String? = "Kotlin"

    // ✅ 安全调用 + let
    name?.let {
        println("name 不为 null，长度: ${it.length}")
    }

    val nullName: String? = null
    nullName?.let {
        println("这行不会打印")
    }

    // ✅ let + Elvis
    val email: String? = null
    val displayEmail = email?.let { "Email: $it" } ?: "No email"
    println("displayEmail = $displayEmail")

    println()
}

// ==================== 第八部分：lateinit 与 by lazy ====================

fun part8_lateinit_and_lazy() {
    println("========== Part 8: lateinit 与 by lazy ==========")

    // 【lateinit】延迟初始化
    class User {
        lateinit var nickname: String
        //lateinit 的核心优势 ：代码更简洁，不用到处写 ?. 和 ?:

        fun setup() {
            nickname = "KotlinMaster"
        }
    }

    val user = User()
    user.setup()
    println("nickname = ${user.nickname}")

    // 【by lazy】惰性初始化
    class HeavyObject {
        init {
            println("HeavyObject 创建中...")
        }

        fun process() = "处理完成" // ✅ 单表达式函数：= 后面直接是返回值
    }

    val heavy by lazy {
        println("第一次访问时才创建...")
        HeavyObject()
    }

    println("对象已定义，尚未创建")
    println("第一次访问: ${heavy.process()}")
    println("第二次访问: ${heavy.process()}")

    println()
}

// ==================== 主函数 ====================

fun main() {
    println("=".repeat(50))
    println("Kotlin 可空类型与安全调用 - 代码示例")
    println("=".repeat(50))
    println()

    part1_nullable_types()
    part2_safe_call()
    part3_safe_call_chain()
    part4_elvis_operator()
    part5_not_null_assertion()
    part6_smart_cast()
    part7_let_with_safe_call()
    part8_lateinit_and_lazy()

    println("=".repeat(50))
    println("所有示例执行完成！")
    println("=".repeat(50))
}
