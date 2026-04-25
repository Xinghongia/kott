/**
 * Chapter 02 - 02_继承与重写
 *
 * 本文件包含继承与重写的核心示例代码
 */

// ==================== 第一部分：类默认 final ====================

fun part1_final_by_default() {
    println("========== Part 1: 类默认 final ==========")

    // ✅ Kotlin 类默认 final，不能直接继承
    class User(val name: String)

    // ❌ 编译错误：Class 'Admin' is final and cannot be inherited
    // class Admin : User()

    // ✅ 需要加 open 才能被继承
    open class Animal(val name: String) {
        open fun sound() = "..."
    }

    class Dog(name: String) : Animal(name) {
        override fun sound() = "汪汪"
    }

    val dog = Dog("旺财")
    println("Dog: ${dog.name} -> ${dog.sound()}")

    println()
}

// ==================== 第二部分：方法重写 ====================

fun part2_method_override() {
    println("========== Part 2: 方法重写 ==========")

    open class Shape {
        open fun draw() = println("画图形")
        fun description() = println("这是一个图形")
    }

    class Circle : Shape() {
        // ✅ override 强制显式标注
        override fun draw() = println("画圆圈")
    }

    val shape: Shape = Circle()
    shape.draw()  // 调用的是 Circle 的实现
    shape.description()  // 继承自 Shape

    println()
}

// ==================== 第三部分：属性重写 ====================

fun part3_property_override() {
    println("========== Part 3: 属性重写 ==========")

    open class Person {
        open val name: String = "未知"
        open val age: Int = 0
    }

    class Student : Person() {
        override val name: String = "学生"
        override val age: Int = 18
    }

    val person: Person = Student()
    println("Person: name=${person.name}, age=${person.age}")

    println()
}

// ==================== 第四部分：super 调用父类 ====================

fun part4_super() {
    println("========== Part 4: super 调用父类 ==========")

    open class Base {
        open fun info() = println("Base info")
        open val id: String = "Base"
    }

    class Derived : Base() {
        override fun info() {
            println("Derived 开始")
            super.info()  // ✅ 调用父类方法
            println("Derived 结束")
        }

        override val id: String = "Derived"

        fun showBaseId() {
            println("Base id: ${super.id}")  // ✅ 调用父类属性
        }
    }

    val d = Derived()
    d.info()
    d.showBaseId()

    println()
}

// ==================== 第五部分：多层继承 ====================

fun part5_multi_level() {
    println("========== Part 5: 多层继承 ==========")

    open class A {
        open fun call() = "A"
    }

    open class B : A() {
        override fun call() = "B"
    }

    class C : B() {
        override fun call() = "C"
    }

    val c = C()
    println("c.call() = ${c.call()}")  // C

    val b: B = C()
    println("b.call() = ${b.call()}")  // C（多态）

    val a: A = C()
    println("a.call() = ${a.call()}")  // C（多态）

    println()
}

// ==================== 第六部分：抽象类 ====================

fun part6_abstract_class() {
    println("========== Part 6: 抽象类 ==========")

    abstract class Shape {
        abstract fun area(): Double  // 抽象方法，必须重写

        fun description() = println("这是一个 ${this::class.simpleName}")  // 非抽象方法
    }

    class Circle(val radius: Double) : Shape() {
        override fun area() = 3.14159 * radius * radius
    }

    class Rectangle(val width: Double, val height: Double) : Shape() {
        override fun area() = width * height
    }

    val shapes = listOf(Circle(5.0), Rectangle(4.0, 3.0))
    shapes.forEach {
        it.description()
        println("面积: ${it.area()}")
    }

    println()
}

// ==================== 第七部分：构造器传参 ====================

fun part7_constructor_params() {
    println("========== Part 7: 构造器传参 ==========")

    open class Person(val name: String, val age: Int) {
        open fun info() = "Name: $name, Age: $age"
    }

    class Student(name: String, age: Int, val grade: String) : Person(name, age) {
        override fun info() = "${super.info()}, Grade: $grade"
    }

    val student = Student("Alice", 18, "A")
    println(student.info())

    println()
}

// ==================== 主函数 ====================

fun main() {
    println("=".repeat(50))
    println("继承与重写 - 代码示例")
    println("=".repeat(50))
    println()

    part1_final_by_default()
    part2_method_override()
    part3_property_override()
    part4_super()
    part5_multi_level()
    part6_abstract_class()
    part7_constructor_params()

    println("=".repeat(50))
    println("所有示例执行完成！")
    println("=".repeat(50))
}
