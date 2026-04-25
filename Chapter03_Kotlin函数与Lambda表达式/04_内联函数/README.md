# 04_内联函数

## 学习目标

- 理解 Lambda 的运行时开销
- 掌握 inline 的原理
- 区分 noinline 和 crossinline

## 核心知识点

### 一、Lambda 的问题

```kotlin
// Lambda 每次调用都会创建对象，有运行时开销
listOf(1, 2, 3).forEach { println(it) }
```

### 二、inline 解决

```kotlin
// inline 让编译器把 lambda 代码直接嵌入调用处
inline fun forEach(action: (Int) -> Unit) { ... }

// 调用处变成：
for (item in list) {
    println(item)  // 直接内联，没有对象创建
}
```

### 三、noinline 和 crossinline

| 修饰符 | 说明 |
|--------|------|
| `inline` | 内联所有 lambda |
| `noinline` | 某个 lambda 不内联 |
| `crossinline` | 强制内联，不能 return |
