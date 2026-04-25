# 02_Lambda表达式与高阶函数

## 学习目标

- 掌握 Lambda 表达式语法
- 理解 it 隐式参数
- 掌握高阶函数的使用
- 理解函数类型

## 核心知识点

### 一、Lambda 表达式

```kotlin
// 完整语法
val sum = { a: Int, b: Int -> a + b }

// 隐式参数 it（单参数时）
val double = { x: Int -> x * 2 }
val double2: (Int) -> Int = { it * 2 }
```

### 二、高阶函数

```kotlin
// 函数作为参数
fun apply(num: Int, op: (Int) -> Int): Int = op(num)

apply(5) { it * 2 }  // 10
```

### 三、常用高阶函数

```kotlin
listOf(1, 2, 3).map { it * 2 }      // [2, 4, 6]
listOf(1, 2, 3).filter { it > 1 }  // [2, 3]
listOf(1, 2, 3).forEach { println(it) }
```
