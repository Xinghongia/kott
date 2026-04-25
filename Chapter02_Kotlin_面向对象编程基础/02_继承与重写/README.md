# 02_继承与重写

## 学习目标

- 理解 Kotlin 类默认 final 的原因
- 掌握 `open` 关键字的使用
- 熟练使用 `override` 重写方法
- 理解 `super` 调用父类实现

## 核心知识点

### 一、类默认 final

```kotlin
// ❌ Kotlin 类默认 final，不能继承
class User
class Admin : User()  // 编译错误

// ✅ 需要加 open 才能被继承
open class User
class Admin : User()  // OK
```

### 二、方法重写

```kotlin
open class Animal {
    open fun sound() = "..."
}

class Dog : Animal() {
    override fun sound() = "汪汪"
}
```

### 三、super 调用父类

```kotlin
class Cat : Animal() {
    override fun sound() = "喵喵"
}
```
