# 01_类与构造函数

## 学习目标

- 理解 Kotlin 类默认 final 的设计理念
- 掌握主构造函数与次构造函数的区别
- 熟练使用 init 块进行初始化逻辑
- 区分 val 和 var 属性

## 核心知识点

### 一、类声明

```kotlin
// ✅ Kotlin 类默认 final，不能直接继承
class User

// ✅ 需要继承？加 open
open class Animal

// ✅ 有属性的类
class User(val name: String, var age: Int)
```

### 二、主构造函数

```kotlin
// 完整写法
class User constructor(name: String, age: Int) {
    val name = name
    var age = age
}

// 简化写法（常用）
class User(val name: String, var age: Int)

// 主构造函数参数直接作为属性
```

### 三、init 块

```kotlin
class User(name: String) {
    val name: String

    init {
        // 构造函数参数在这里可用
        this.name = name.uppercase()
        println("User created: $name")
    }
}
```

### 四、次构造函数

```kotlin
class User(val name: String) {
    var age: Int = 0

    // 次构造函数必须调用主构造函数
    constructor(name: String, age: Int) : this(name) {
        this.age = age
    }
}
```

### 五、属性声明

| 类型 | 说明 | Java 对应 |
|------|------|-----------|
| `val x: Int` | 只读属性（无 setter） | `final int x` |
| `var x: Int` | 可变属性（有 getter/setter） | `int x` |
