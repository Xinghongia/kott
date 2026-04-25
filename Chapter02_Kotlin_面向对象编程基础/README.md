# Chapter 02: Kotlin 面向对象编程基础

## 学习导航

| 小节 | 核心内容 |
|------|----------|
| [01_类与构造函数](./01_类与构造函数/) | 类声明、主/次构造函数、init 块、属性 |
| [02_继承与重写](./02_继承与重写/) | open 类、override、super、类层次结构 |
| [03_接口与抽象类](./03_接口与抽象类/) | 接口、抽象类、默认实现、多继承 |
| [04_数据类与密封类](./04_数据类与密封类/) | data class、copy、解构、sealed class |

## 核心概念速览

```
Kotlin 类默认 final → 需要 open 才能被继承
Kotlin 构造函数 → 主构造函数 + 次构造函数
Kotlin 属性 → val(只读) / var(可变)
Kotlin 接口 → 支持默认实现
```

## 与 Java 的核心差异

| Java | Kotlin |
|------|--------|
| `class A {}` | `class A` (默认 final) |
| 构造函数名同类名 | `constructor` 关键字 |
| `extends A` | `class B : A()` |
| `@Override` | `override` (强制) |
| `static` | `companion object` |
