# 03_接口与抽象类

## 学习目标

- 掌握接口的定义与实现
- 理解抽象类的使用场景
- 区分接口与抽象类的选择
- 理解接口默认实现

## 核心知识点

### 一、接口定义

```kotlin
interface Drawable {
    fun draw()
    val color: String  // 接口属性
}

class Circle : Drawable {
    override val color = "red"
    override fun draw() = println("画圆")
}
```

### 二、接口默认实现

```kotlin
interface Logger {
    fun log(msg: String)

    fun defaultLog() = println("默认实现: $msg")
}

class ConsoleLogger : Logger {
    override fun log(msg: String) = println(msg)
}
```

### 三、抽象类

```kotlin
abstract class Shape {
    abstract fun area(): Double

    fun description() = "这是一个图形"
}
```
