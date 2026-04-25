/**
 * Chapter 02 - 01_类与构造函数
 *
 * 本文件包含类与构造函数的核心示例代码
 */

// ==================== 第一部分：类声明基础 ====================

fun part1_class_declaration() {
    println("========== Part 1: 类声明基础 ==========")

    // ✅ 简单类
    class User

    // ✅ 创建实例（不用 new）
    val user = User()
    println("User instance: $user")

    // ✅ 带属性的类
    class Person(val name: String, var age: Int)

    val person = Person("Kotlin", 18)
    println("Person: name=${person.name}, age=${person.age}")

    person.age = 20  // var 可以修改
    println("After birthday: age=${person.age}")

    println()
}

// ==================== 第二部分：主构造函数 ====================

fun part2_primary_constructor() {
    println("========== Part 2: 主构造函数 ==========")

    // ✅ 完整写法
    class User1 constructor(name: String) {
        val name: String = name
    }

    // ✅ 简化写法：参数直接作为属性
    class User2(val name: String)

    // ✅ 带 var/var 的参数
    class User3(val name: String, var age: Int)

    val u1 = User1("Alice")
    val u2 = User2("Bob")
    val u3 = User3("Charlie", 25)

    println("u1.name = ${u1.name}")
    println("u2.name = ${u2.name}")
    println("u3.name = ${u3.name}, u3.age = ${u3.age}")

    println()
}

// ==================== 第三部分：init 块 ====================

fun part3_init_block() {
    println("========== Part 3: init 块 ==========")

    class User(name: String) {
        val name: String

        init {
            println("init 块执行中...")
            this.name = name.uppercase()  // 可以在 init 里处理
        }
    }

    val user = User("kotlin")
    println("Final name: ${user.name}")

    println()
}

// ==================== 第四部分：多 init 块 ====================

fun part4_multiple_init() {
    println("========== Part 4: 多 init 块 ==========")

    class User(name: String, age: Int) {
        val name: String
        val age: Int

        init {
            println("第一个 init 块")
            this.name = name.uppercase()
        }

        init {
            println("第二个 init 块")
            this.age = age * 2
        }
    }

    val user = User("kotlin", 18)
    println("User: name=${user.name}, age=${user.age}")

    println()
}

// ==================== 第五部分：次构造函数 ====================

fun part5_secondary_constructor() {
    println("========== Part 5: 次构造函数 ==========")

    class User(val name: String) {
        var age: Int = 0
        var email: String = ""

        // ✅ 次构造函数必须委托主构造函数
        constructor(name: String, age: Int) : this(name) {
            this.age = age
        }

        // ✅ 可以有多个次构造函数
        constructor(name: String, age: Int, email: String) : this(name, age) {
            this.email = email
        }
    }

    val u1 = User("Alice")
    val u2 = User("Bob", 20)
    val u3 = User("Charlie", 25, "charlie@example.com")

    println("u1: name=${u1.name}, age=${u1.age}, email=${u1.email}")
    println("u2: name=${u2.name}, age=${u2.age}, email=${u2.email}")
    println("u3: name=${u3.name}, age=${u3.age}, email=${u3.email}")

    println()
}

// ==================== 第六部分：默认值参数 ====================

fun part6_default_parameters() {
    println("========== Part 6: 默认值参数 ==========")

    // ✅ 构造函数参数默认值（更简洁）
    class User(
        val name: String,
        val age: Int = 18,  // 默认值
        val email: String = ""  // 默认值
    )

    val u1 = User("Alice")
    val u2 = User("Bob", 20)
    val u3 = User("Charlie", 25, "charlie@example.com")

    println("u1: name=${u1.name}, age=${u1.age}")
    println("u2: name=${u2.name}, age=${u2.age}")
    println("u3: name=${u3.name}, age=${u3.age}, email=${u3.email}")

    println()
}

// ==================== 第七部分：私有构造函数 ====================

fun part7_private_constructor() {
    println("========== Part 7: 私有构造函数 ==========")

    // ✅ 私有构造函数：禁止外部创建实例
    class Singleton private constructor() {
        val value = "I am singleton"

        companion object {
            // 只能通过 companion 创建
            val instance = Singleton()
        }
    }

    // val s = Singleton()  // ❌ 编译错误
    val s = Singleton.instance  // ✅
    println("Singleton: ${s.value}")

    println()
}

// ==================== 主函数 ====================

fun main() {
    println("=".repeat(50))
    println("类与构造函数 - 代码示例")
    println("=".repeat(50))
    println()

    part1_class_declaration()
    part2_primary_constructor()
    part3_init_block()
    part4_multiple_init()
    part5_secondary_constructor()
    part6_default_parameters()
    part7_private_constructor()

    println("=".repeat(50))
    println("所有示例执行完成！")
    println("=".repeat(50))
}
