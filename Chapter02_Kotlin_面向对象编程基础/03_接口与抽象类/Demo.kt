/**
 * Chapter 02 - 03_接口与抽象类
 *
 * 本文件包含接口与抽象类的核心示例代码
 */

// ==================== 第一部分：接口定义 ====================

fun part1_interface() {
    println("========== Part 1: 接口定义 ==========")

    interface Drawable {
        val color: String  // 接口属性
        fun draw()        // 抽象方法
    }

    class Circle(override val color: String) : Drawable {
        override fun draw() = println("画一个 ${color}色 圆")
    }

    val circle: Drawable = Circle("红")
    circle.draw()

    println()
}

// ==================== 第二部分：接口默认实现 ====================

fun part2_default_implementation() {
    println("========== Part 2: 接口默认实现 ==========")

    interface Logger {
        fun log(msg: String)

        fun defaultLog(msg: String) = println("默认日志: $msg")
    }

    class ConsoleLogger : Logger {
        override fun log(msg: String) = println("控制台日志: $msg")
    }

    val logger: Logger = ConsoleLogger()
    logger.log("自定义消息")
    logger.defaultLog("默认消息")

    println()
}

// ==================== 第三部分：接口多实现 ====================

fun part3_multi_implementation() {
    println("========== Part 3: 接口多实现 ==========")

    interface A {
        fun call() = "A"
    }

    interface B {
        fun call() = "B"
    }

    // ✅ 类可以实现多个接口
    class C : A, B {
        override fun call() = "C"
    }

    val c = C()
    println("c.call() = ${c.call()}")

    println()
}

// ==================== 第四部分：抽象类 ====================

fun part4_abstract_class() {
    println("========== Part 4: 抽象类 ==========")

    abstract class Shape {
        abstract fun area(): Double

        fun description() = println("图形面积: ${area()}")
    }

    class Rectangle(val w: Double, val h: Double) : Shape() {
        override fun area() = w * h
    }

    val rect = Rectangle(5.0, 3.0)
    rect.description()

    println()
}

// ==================== 第五部分：抽象类 vs 接口 ====================

fun part5_abstract_vs_interface() {
    println("========== Part 5: 抽象类 vs 接口 ==========")

    // 抽象类：有状态、有构造函数
    abstract class Animal(val name: String) {
        abstract fun sound()
    }

    // 接口：无状态、无构造函数
    interface Flyable {
        fun fly() = println("飞")
    }

    class Dog(name: String) : Animal(name) {
        override fun sound() = println("汪汪")
    }

    class Bird(name: String) : Animal(name), Flyable {
        override fun sound() = println("叽叽")
    }

    val dog = Dog("旺财")
    val bird = Bird("小鸟")

    dog.sound()
    bird.sound()
    bird.fly()

    println()
}

// ==================== 第六部分：接口属性冲突 ====================

fun part6_conflict() {
    println("========== Part 6: 接口属性冲突 ==========")

    interface Base {
        val id: String
            get() = "Base"
    }

    interface Derived {
        val id: String
            get() = "Derived"
    }

    class MyClass : Base, Derived {
        override val id: String
            get() = super<Base>.id + " + " + super<Derived>.id
    }

    println(MyClass().id)

    println()
}

// ==================== 第七部分：接口中的 var 属性 ====================

fun part7_interface_var() {
    println("========== Part 7: 接口中 var 属性 ==========")

    interface User {
        var name: String  // var 可以有 getter/setter
        val email: String  // val 只有 getter
    }

    class Student : User {
        override var name: String = "学生"
        override val email: String = "student@example.com"
    }

    val user: User = Student()
    user.name = "Alice"  // ✅ var 可以修改
    println("name=${user.name}, email=${user.email}")

    println()
}

// ==================== 主函数 ====================

fun main() {
    println("=".repeat(50))
    println("接口与抽象类 - 代码示例")
    println("=".repeat(50))
    println()

    part1_interface()
    part2_default_implementation()
    part3_multi_implementation()
    part4_abstract_class()
    part5_abstract_vs_interface()
    part6_conflict()
    part7_interface_var()

    println("=".repeat(50))
    println("所有示例执行完成！")
    println("=".repeat(50))
}
