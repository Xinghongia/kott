# 01_函数基础与默认参数

## 学习目标

- 掌握 Kotlin 函数声明语法
- 熟练使用默认参数
- 理解命名参数的用法
- 掌握可变参数 `vararg`

## 核心知识点

### 一、函数声明

```kotlin
// 无返回值
fun printHello() = println("Hello")

// 有返回值
fun add(a: Int, b: Int): Int = a + b

// 单表达式函数
fun max(a: Int, b: Int) = if (a > b) a else b
```

### 二、默认参数

```kotlin
fun greet(name: String, prefix: String = "Hello") {
    println("$prefix, $name")
}

greet("Kotlin")           // Hello, Kotlin
greet("Kotlin", "Hi")     // Hi, Kotlin
```

### 三、命名参数

```kotlin
fun createUser(
    name: String,
    age: Int = 18,
    email: String = ""
) { ... }

// 使用命名参数，可以跳过中间参数
createUser("Alice", email = "alice@example.com")
```

### 四、可变参数 vararg

```kotlin
fun printAll(vararg items: String) {
    items.forEach { println(it) }
}

printAll("a", "b", "c")
```
