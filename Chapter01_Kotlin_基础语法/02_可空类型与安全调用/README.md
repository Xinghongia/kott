# 02_可空类型与安全调用

## 学习目标

完成本章节学习后，你将掌握：
- Kotlin 空安全的设计哲学与实现原理
- 可空类型 `?` 的声明与使用
- 安全调用操作符 `?.` 的链式调用
- Elvis 操作符 `?:` 提供默认值
- 非空断言 `!!` 的使用场景与风险
- 智能类型转换的机制

---

## 一、Kotlin 空安全的设计哲学

### 1.1 Java 中的 NPE 问题

```java
// Java 中到处都是 NPE 风险
public class User {
    private String name;
    private Address address;
}

public class Address {
    private String street;
    private City city;
}

public class City {
    private String name;
}

// 调用深层属性时的噩梦
String cityName = user.getAddress().getCity().getName();
// 每一次 get 都可能返回 null，需要大量 null 检查
if (user != null && user.getAddress() != null
    && user.getAddress().getCity() != null) {
    cityName = user.getAddress().getCity().getName();
}
```

### 1.2 Kotlin 的解决方案：让 NPE 在编译期暴露

```kotlin
// Kotlin 的设计原则：
// 1. 类型系统区分可空与不可空
// 2. 可空类型无法直接调用方法
// 3. 必须在使用前进行 null 检查

fun main() {
    var name: String = "Kotlin"   // 不可空，永远有值
    name = null                   // ❌ 编译错误

    var nullable: String? = "可以为空"
    nullable = null               // ✅ 正常编译
}
```

---

## 二、可空类型声明与使用

### 2.1 基本语法

```kotlin
// 不可空类型 - 永远有值
val name: String = "Kotlin"

// 可空类型 - 可能为 null
val nullableName: String? = null

// 常见类型都可以是可空的
var age: Int? = null           // 可空的 Int
var list: List<Int>? = null    // 可空的 List
var user: User? = null         // 可空的 User
```

### 2.2 可空类型的方法调用限制

```kotlin
fun main() {
    var name: String? = "Kotlin"

    // ❌ 编译错误：只能安全调用（safe call）
    println(name.length)

    // ✅ 安全调用
    println(name?.length)

    // ✅ 明确为 null 时
    name = null
    println(name?.length)  // 打印 null
}
```

---

## 三、安全调用操作符 `?.`

### 3.1 基本用法

```kotlin
fun main() {
    val user: User? = User("Kotlin", Address("Street"))

    // ❌ Java 风格：多层 null 检查
    if (user != null) {
        if (user.address != null) {
            println(user.address.street)
        }
    }

    // ✅ Kotlin 安全调用链
    println(user?.address?.street)  // 一行搞定
}
```

### 3.2 安全调用链的返回值

```kotlin
fun main() {
    val user: User? = null

    // 安全调用链的返回值类型也是可空的
    val street: String? = user?.address?.street
    println(street)  // null

    val length: Int? = user?.name?.length
    println(length)  // null
}
```

### 3.3 安全调用与 let 配合

```kotlin
fun main() {
    val name: String? = "Kotlin"

    // ❌ 普通写法
    if (name != null) {
        println(name.length)
    }

    // ✅ 安全调用 + let（空安全执行 lambda）
    name?.let { nonNullName ->
        println(nonNullName.length)
    }

    // ✅ 更简洁：it 隐式参数
    name?.let {
        println(it.length)
    }

    // ✅ name 为 null 时，let 块不执行
    val nullName: String? = null
    nullName?.let {
        println("这段代码不会执行")
    }
}
```

---

## 四、Elvis 操作符 `?:`

### 4.1 基本用法

```kotlin
fun main() {
    val name: String? = null

    // ❌ 传统写法
    val length = if (name != null) name.length else -1

    // ✅ Elvis 操作符
    val length2 = name?.length ?: -1
}
```

### 4.2 Elvis 操作符的返回值

```kotlin
fun main() {
    // Elvis 操作符两侧类型必须兼容
    val name: String? = "Kotlin"

    // ✅ String? 和 String 是兼容的
    val result1: String? = name ?: "default"

    // ✅ Int? 和 Int 字面量兼容
    val age: Int? = null
    val ageOrDefault: Int? = age ?: 18

    // ❌ 类型不兼容会编译错误
    // val num: Int = age ?: "default"  // ❌ Int 和 String 不兼容
}
```

### 4.3 Elvis 操作符的提前返回

```kotlin
// 常见用法：在函数开头校验参数
fun processUser(name: String?, age: Int?) {
    // 如果 name 为 null，直接 return
    val nonNullName = name ?: return

    // 如果 age 为 null，抛出异常
    val nonNullAge = age ?: throw IllegalArgumentException("Age required")

    // 后续代码可以安全使用 nonNullName 和 nonNullAge
    println("Processing $nonNullName, age: $nonNullAge")
}

fun main() {
    processUser(null, 18)  // 不会打印，直接返回
    processUser("Kotlin", null)  // 抛出异常
}
```

---

## 五、非空断言 `!!`

### 5.1 基本用法

```kotlin
fun main() {
    val name: String? = "Kotlin"

    // ✅ 安全调用：返回 Int?
    val length1 = name?.length
    println(length1)  // 6

    // ✅ 非空断言：返回 Int（强制解包）
    val length2 = name!!.length
    println(length2)  // 6
}
```

### 5.2 `!!` 的风险

```kotlin
fun main() {
    val name: String? = null

    // ✅ 非空断言在值为 null 时会抛出 NPE
    // val length = name!!.length  // KotlinNullPointerException

    // 使用场景：开发者确信值不为 null，但编译器无法证明
    println(name?.length ?: "值为 null")
}
```

### 5.3 何时使用 `!!`

```kotlin
// ✅ 合理使用场景
class User {
    lateinit var address: String  // 延迟初始化，初始化后不可能为 null

    fun init() {
        address = "Beijing"
    }

    fun printAddress() {
        // 在确认已初始化后，可以使用 !!
        println(address!!)
    }
}

// ❌ 不推荐使用场景：避免在业务代码中大量使用
fun processUser(user: User?) {
    // 滥用 !!：代码难看，且可能抛出 NPE
    println(user!!.name!!.uppercase())
}
```

---

## 六、智能类型转换

### 6.1 Kotlin 的智能转换

```kotlin
fun main() {
    val str: String? = "Hello"

    // ❌ 普通可空类型不能直接调用方法
    // str.length  // 编译错误

    // ✅ null 检查后，编译器自动转换类型为 String
    if (str != null) {
        println(str.length)  // 编译器知道 str 是 String
    }

    // ✅ 安全调用本身就是一种智能转换
    str?.let {
        println(it.length)  // it 的类型是 String
    }
}
```

### 6.2 `is` 操作符与智能转换

```kotlin
fun main() {
    val obj: Any = "Hello"

    // ✅ is 检查后自动转换
    if (obj is String) {
        // obj 在这个分支中自动转换为 String
        println(obj.length)  // 不需要 (obj as String)
    }

    // ✅ !is 时的智能转换
    if (obj !is String) {
        println("不是 String")
    } else {
        // obj 在这个分支中自动转换为 String
        println(obj.length)
    }

    // ✅ 在 || 表达式右侧智能转换
    if (obj !is String || obj.length > 0) {
        // obj 在 || 右侧是 String
        println("String with length: ${obj.length}")
    }
}
```

### 6.3 需要注意的情况

```kotlin
fun main() {
    var name: String? = "Kotlin"

    // ❌ 局部可空变量在重新赋值后可能失去智能转换
    if (name != null) {
        // name = "Java"  // ❌ 如果取消注释，下面的 name 会变成 Java 引用
        println(name.length)  // 仍然安全，但语义上 name 可能已变
    }

    // ✅ 成员变量可能外部修改，不保证智能转换
    class User {
        var name: String? = null

        fun printName() {
            if (name != null) {
                // ❌ 不保证安全，因为 name 可能被其他线程修改
                // println(name.length)  // 可能报错
                println(name!!.length)  // 需要 !!
            }
        }
    }
}
```

---

## 七、安全调用链实战

### 7.1 复杂对象的安全访问

```kotlin
class Company(val name: String, val address: Address?)
class Address(val street: String?, val city: City?)
class City(val name: String?)

fun main() {
    val company: Company? = Company("TechCorp", Address("123 Main", City("Beijing")))

    // ✅ 安全调用链：返回 null 而不是 NPE
    val cityName: String? = company?.address?.city?.name
    println(cityName)  // Beijing

    // ✅ 部分链式调用
    val street: String? = company?.address?.street
    println(street)  // 123 Main

    // ✅ 与 Elvis 配合
    val displayName = company?.address?.city?.name ?: "未知城市"
    println(displayName)  // Beijing

    // ✅ 全链为空
    val nullCompany: Company? = null
    val nullCityName = nullCompany?.address?.city?.name ?: "未知城市"
    println(nullCityName)  // 未知城市
}
```

### 7.2 安全调用与范围函数

```kotlin
data class User(val name: String, val email: String?)

fun main() {
    val user: User? = User("Kotlin", "kotlin@example.com")

    // ✅ 安全调用 + let + Elvis
    val emailLength = user?.email?.let { it.length } ?: 0
    println("Email length: $emailLength")  // 16

    // ✅ email 为 null 时
    val nullUser = User("NoEmail", null)
    val nullEmailLength = nullUser.email?.let { it.length } ?: 0
    println("Email length: $nullEmailLength")  // 0
}
```

---

## 八、lateinit 与 by lazy 的空安全配合

### 8.1 lateinit var

```kotlin
class User {
    // 延迟初始化，初始化前不可访问
    lateinit var nickname: String

    fun init() {
        nickname = "KotlinMaster"
    }

    fun printNickname() {
        // ✅ 使用前检查 isInitialized
        if (::nickname.isInitialized) {
            println(nickname)
        }
    }
}

fun main() {
    val user = User()
    // user.nickname  // ❌ 未初始化异常

    user.init()
    println(user.nickname)  // ✅ KotlinMaster
}
```

### 8.2 by lazy

```kotlin
class User(val name: String) {
    // 延迟初始化，首次访问时才计算，且只计算一次
    val upperCaseName: String by lazy {
        println("Computing uppercase...")
        name.uppercase()
    }
}

fun main() {
    val user = User("kotlin")
    println("User created")

    println(user.upperCaseName)  // Computing uppercase...  KOTLIN
    println(user.upperCaseName)  // KOTLIN（不会再次计算）
}
```

---

## 九、完整示例代码

```kotlin
/**
 * Chapter 01 - 可空类型与安全调用
 * 完整代码示例
 */
data class Person(
    val name: String,
    val email: String?,
    val address: Address?
)

data class Address(
    val street: String?,
    val city: City?
)

data class City(
    val name: String?
)

fun main() {
    println("=== Kotlin 可空类型与安全调用 ===\n")

    // 1. 基本可空类型
    println("1. 基本可空类型：")
    var nullableName: String? = null
    nullableName = "Kotlin"
    println("   nullableName?.length = ${nullableName?.length}")

    // 2. 安全调用链
    println("\n2. 安全调用链：")
    val person = Person("Kotlin", "kotlin@example.com", Address("123 Main St", City("Beijing")))
    val cityName = person.address?.city?.name
    println("   cityName = $cityName")  // Beijing

    val nullPerson = Person("Null", null, null)
    val nullCityName = nullPerson.address?.city?.name
    println("   nullCityName = $nullCityName")  // null

    // 3. Elvis 操作符
    println("\n3. Elvis 操作符：")
    val defaultCity = nullPerson.address?.city?.name ?: "Unknown City"
    println("   defaultCity = $defaultCity")  // Unknown City

    // 4. !! 非空断言（谨慎使用）
    println("\n4. !! 非空断言：")
    val certainNotNull: String? = "I am sure it's not null"
    println("   certainNotNull!!.length = ${certainNotNull!!.length}")

    // 5. 安全调用 + let
    println("\n5. 安全调用 + let：")
    nullPerson.email?.let {
        println("   Email exists: $it")
    } ?: println("   No email provided")

    // 6. 智能类型转换
    println("\n6. 智能类型转换：")
    val any: Any = "I am a String"
    if (any is String) {
        println("   any.length (after is check) = ${any.length}")
    }

    // 7. 提前返回模式
    println("\n7. 提前返回模式：")
    fun processEmail(email: String?) {
        val nonNullEmail = email ?: return
        println("   Processing: $nonNullEmail")
    }
    processEmail("test@example.com")
    processEmail(null)  // 不打印任何内容

    // 8. Elvis + 异常
    println("\n8. Elvis + 异常：")
    fun getOrThrow(age: Int?): Int {
        return age ?: throw IllegalArgumentException("Age cannot be null")
    }
    println("   getOrThrow(25) = ${getOrThrow(25)}")
    // getOrThrow(null)  // 抛出 IllegalArgumentException
}

// === 编译期常量 ===
const val APP_NAME = "KotlinNullSafety"

/**
 * User 类用于演示 lateinit
 */
class User {
    lateinit var nickname: String

    fun setup() {
        nickname = "KotlinMaster"
    }
}
```

---

## 十、常见错误与避坑指南

### 坑 1：滥用 `!!` 操作符

```kotlin
// ❌ 滥用 !!：代码中到处是 !!
fun processUser(user: User?) {
    val name = user!!.name!!  // 可能随时 NPE
    val email = user!!.email!!.uppercase()  // 噩梦
}

// ✅ 正确做法：使用安全调用 + Elvis
fun processUserBetter(user: User?) {
    val name = user?.name ?: "Unknown"
    val email = user?.email?.uppercase() ?: "No email"
}
```

### 坑 2：可空集合 vs 空集合

```kotlin
// ❌ 混淆可空集合和空集合
val nullableList: List<Int>? = null  // 可空
val emptyList: List<Int> = emptyList()  // 空集合，不是 null

// 判断
nullableList?.isEmpty()  // null（可空调用）
emptyList.isEmpty()       // true（确定不是 null）
```

### 坑 3：String? 与 String 的 == 比较

```kotlin
fun main() {
    val a: String? = null
    val b: String? = null

    // ✅ == 比较的是值，自动处理 null
    println(a == b)  // true
    println(a == null)  // true

    // ✅ === 比较的是引用
    println(a === b)  // true（都是 null，引用相同）
}
```

### 坑 4：lateinit 未初始化检查

```kotlin
class User {
    lateinit var email: String
}

fun main() {
    val user = User()
    // println(user.email)  // UninitializedPropertyAccessException

    // ✅ 使用 isInitialized 检查
    if (user::email.isInitialized) {
        println(user.email)
    }
}
```

---

## 十一、练习题

### 练习 2.1：安全调用链重构

```kotlin
/**
 * 将以下 Java 代码转换为使用 Kotlin 安全调用的代码
 *
 * public String getStreetName(User user) {
 *     if (user != null && user.getAddress() != null
 *         && user.getAddress().getCity() != null
 *         && user.getAddress().getCity().getStreet() != null) {
 *         return user.getAddress().getCity().getStreet().getName();
 *     }
 *     return "Unknown";
 * }
 */

// 你的答案：
fun getStreetName(user: User?): String {
    ???
}
```

### 练习 2.2：实现安全获取字符串长度

```kotlin
/**
 * 编写一个函数，安全地获取字符串长度
 * - 如果字符串为 null，返回 -1
 * - 如果字符串为空，返回 0
 * - 如果字符串有内容，返回实际长度
 */
fun getSafeStringLength(str: String?): Int {
    // 你的答案
}
```

---

## 十二、参考答案

### 练习 2.1 参考答案

```kotlin
fun getStreetName(user: User?): String {
    return user?.address?.city?.street?.name ?: "Unknown"
}
```

### 练习 2.2 参考答案

```kotlin
fun getSafeStringLength(str: String?): Int {
    return str?.length ?: -1
    // 或者更详细的版本：
    // return str?.ifEmpty { 0 }?.length ?: -1
}
```

---

## 十三、总结

| 概念 | 操作符 | 说明 |
|------|--------|------|
| 可空类型 | `Type?` | 可能为 null 的类型 |
| 安全调用 | `?.` | 链式安全访问，为 null 返回 null |
| Elvis 操作符 | `?:` | 左侧为 null 时使用右侧默认值 |
| 非空断言 | `!!` | 强制解包，null 时抛异常 |
| 安全调用 + let | `?.let { }` | 非空时执行 lambda |
| 智能转换 | `is`/`!is` | 类型检查后自动转换类型 |
| 延迟初始化 | `lateinit` | 后期初始化的 var 属性 |
| 惰性求值 | `by lazy` | 首次访问时计算，只计算一次 |

---

## 下一章节

[03_字符串模板与区间表达式](../03_字符串模板与区间表达式/README.md)

---

## 相关资源

- [Kotlin 官方文档 - Null Safety](https://kotlinlang.org/docs/null-safety.html)
- [Kotlin 官方文档 - Equality](https://kotlinlang.org/docs/equality.html)
