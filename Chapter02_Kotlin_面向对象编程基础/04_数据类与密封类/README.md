# 04_数据类与密封类

## 学习目标

- 掌握 `data class` 自动生成的方法
- 熟练使用 `copy` 方法
- 理解解构声明
- 掌握 `sealed class` 限制继承

## 核心知识点

### 一、data class

```kotlin
data class User(val name: String, val age: Int)

val user = User("Kotlin", 18)
println(user)           // toString()
println(user.name)       // name
println(user.copy())     // copy()
println(user.copy(age=20))  // copy 并修改
```

### 二、自动生成的方法

- `equals()` / `hashCode()`
- `toString()`
- `copy()`
- `componentN()` - 解构

### 三、sealed class

```kotlin
sealed class Result
class Success(val data: String) : Result()
class Error(val msg: String) : Result()

fun handle(result: Result) = when (result) {
    is Success -> println(result.data)
    is Error -> println(result.msg)
}
```

### 四、sealed vs enum

| 特性 | enum | sealed |
|------|------|--------|
| 实例数量 | 固定 | 不限 |
| 状态 | 常量 | 可带状态 |
| when 穷举 | 自动 | 必须 |
