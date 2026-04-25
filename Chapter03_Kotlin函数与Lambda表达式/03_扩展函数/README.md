# 03_扩展函数

## 学习目标

- 理解扩展函数的概念
- 掌握为已有类添加方法
- 理解扩展函数的原理

## 核心知识点

### 一、扩展函数定义

```kotlin
// 为 String 添加一个方法
fun String.lastChar(): Char = this[length - 1]

// 使用
"Hello".lastChar()  // 'o'
```

### 二、扩展属性

```kotlin
val String.lastChar: Char
    get() = this[length - 1]
```

### 三、扩展 vs 成员

- 同名时，成员优先
- 扩展不会真正修改原类
