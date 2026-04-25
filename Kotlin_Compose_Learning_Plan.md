# Kotlin 全栈与 Jetpack Compose 系统化学习计划

> 本计划专为具备 Java、Vue、SpringBoot 全栈开发基础的软件工程专业学生设计
>
> 学习目标：精通 Kotlin 语言核心特性、彻底掌握 Jetpack Compose 声明式 UI 框架
>
> 前置要求：熟悉 Java 面向对象编程、了解任意一种前端框架（如 Vue）响应式思想

---

## 学习路径总览

```
┌─────────────────────────────────────────────────────────────────────────┐
│                        Kotlin + Compose 学习路线                         │
├─────────────────────────────────────────────────────────────────────────┤
│                                                                         │
│  第一阶段：Kotlin 语言基础入门 (Chapter 01 - Chapter 05)                │
│  ├── Chapter 01: Kotlin 基础语法与类型系统                               │
│  ├── Chapter 02: Kotlin 面向对象编程基础                                  │
│  ├── Chapter 03: Kotlin 函数与 Lambda 表达式                            │
│  ├── Chapter 04: Kotlin 集合框架与操作符                                 │
│  └── Chapter 05: Kotlin 空安全与类型系统进阶                             │
│                                                                         │
│  第二阶段：Kotlin 语言核心进阶 (Chapter 06 - Chapter 11)                 │
│  ├── Chapter 06: Kotlin 协程基础与挂起函数                               │
│  ├── Chapter 07: Kotlin 协程上下文与调度器                              │
│  ├── Chapter 08: Kotlin Flow 数据流                                     │
│  ├── Chapter 09: Kotlin 泛型深入与类型变体                              │
│  ├── Chapter 10: Kotlin 扩展函数与属性底层原理                          │
│  └── Chapter 11: Kotlin 委托与属性委托                                  │
│                                                                         │
│  第三阶段：Jetpack Compose 基础 (Chapter 12 - Chapter 17)               │
│  ├── Chapter 12: Compose 声明式 UI 核心心智模型                          │
│  ├── Chapter 13: Compose 常用基础组件                                    │
│  ├── Chapter 14: Compose 布局系统                                       │
│  ├── Chapter 15: Compose 状态管理与 State Hoisting                       │
│  ├── Chapter 16: Compose 副作用处理                                     │
│  └── Chapter 17: Compose 主题与样式                                      │
│                                                                         │
│  第四阶段：Jetpack Compose 进阶 (Chapter 18 - Chapter 23)                │
│  ├── Chapter 18: Compose 动画系统                                        │
│  ├── Chapter 19: Compose 手势与交互                                      │
│  ├── Chapter 20: Compose Navigation 导航                                │
│  ├── Chapter 21: Compose 列表与 LazyColumn 性能优化                      │
│  └── Chapter 22: Compose 自定义组件与底层原理                            │
│                                                                         │
│  第五阶段：Jetpack 全家桶整合 (Chapter 23 - Chapter 28)                  │
│  ├── Chapter 23: ViewModel 与 MVVM 架构                                 │
│  ├── Chapter 24: Room 数据库与 Compose 整合                              │
│  ├── Chapter 25: Hilt 依赖注入                                          │
│  ├── Chapter 26: Retrofit + OkHttp 网络请求                              │
│  └── Chapter 27: Coil 图片加载                                          │
│                                                                         │
│  第六阶段：企业级实战项目                                                │
│  ├── Project 01: TODO 清单应用                                          │
│  ├── Project 02: WanAndroid 客户端                                       │
│  └── Project 03: MVVM/MVI 通用项目模板                                   │
│                                                                         │
└─────────────────────────────────────────────────────────────────────────┘
```

---

## 第一阶段：Kotlin 语言基础入门

> **学习目标**：建立 Kotlin 语言基础，掌握与 Java 的核心差异
>
> **建议时长**：2-3 周
>
> **学习方法**：对比 Java 语法，理解 Kotlin 语法糖背后的设计哲学

### Chapter 01: Kotlin 基础语法与类型系统

**核心知识点**：

| 知识点 | Java 对比 | Kotlin 核心特性 |
|--------|-----------|-----------------|
| 变量声明 | `int a = 1;` | `val a: Int = 1` (val/var 区分) |
| 可空类型 | N/A | `String?` 空安全类型 |
| 类型推断 | 不支持 | `val a = 123` 编译器自动推断 |
| 字符串模板 | `"a=" + a` | `"a=$a"` 支持表达式 `${}` |
| 原始类型 | int, long, double | 统一为 Int, Long, Double（万物皆对象） |
| 常量定义 | `static final` | `const val` 编译期常量 |
| 位运算 | `<< >> >>>` | `shl shr ushr` 中缀表达式 |
| 区间/序列 | N/A | `1..10`, `1 until 10`, `10 downTo 1` |

**需要掌握的内容**：
- `val` vs `var` 的本质区别与使用场景
- Kotlin 类型层次结构（Any, Any?, Unit, Nothing）
- 可空类型 `?` 的安全调用链（`?.`, `?:`, `!!`）
- Kotlin 基础类型的字面量表示（`0xFF`, `1_000_000`）
- 区间表达式与 `in` 操作符

**文件夹**：`Chapter01_Kotlin_Basic_Syntax/`

---

### Chapter 02: Kotlin 面向对象编程基础

**核心知识点**：

| 知识点 | Java 对比 | Kotlin 核心特性 |
|--------|-----------|-----------------|
| 类声明 | `public class A` | `class A` (默认 final) |
| 构造函数 | `public A(int a)` | `constructor(a: Int)` 和 `init` 块 |
| 次构造函数 | N/A | `constructor(): this(0)` 委托机制 |
| 主构造函数 | N/A | `class A(val a: Int)` 参数即属性 |
| 继承 | `extends` | `open class A` + `class B: A()` |
| 方法重写 | `@Override` | `override` 关键字（强制显式） |
| 抽象类 | `abstract class` | `abstract class`（同为 open） |
| 接口 | `interface` | 接口支持默认实现 (`fun foo() = ...`) |
| 访问修饰符 | public/protected/private | 新增 `internal`（模块内可见） |
| 嵌套类 | `static class` | 默认静态嵌套，`inner class` 才有外部引用 |
| 数据类 | N/A | `data class` 自动生成 equals/hashCode/toString |
| 密封类 | N/A | `sealed class` 限制继承层级 |

**需要掌握的内容**：
- 主构造函数 vs 次构造函数的调用链与 `init` 块执行顺序
- `open`/`final` 类的设计哲学（为什么 Kotlin 类默认 final）
- 数据类的 `copy` 方法与解构声明
- 密封类 vs 枚举类的选择场景
- 伴生对象 `companion object` 与静态成员

**文件夹**：`Chapter02_OOP_Basics/`

---

### Chapter 03: Kotlin 函数与 Lambda 表达式

**核心知识点**：

| 知识点 | Java 对比 | Kotlin 核心特性 |
|--------|-----------|-----------------|
| 函数声明 | `int add(int a, int b)` | `fun add(a: Int, b: Int): Int` |
| 默认参数 | 不支持 | `fun foo(a: Int = 10)` |
| 命名参数 | N/A | `foo(b = 2, a = 1)` |
| 可变参数 | `int... args` | `vararg args: Int` + spread 操作符 `*` |
| 单表达式函数 | N/A | `fun add(a, b) = a + b` |
| 局部函数 | N/A | 函数内部可定义函数 |
| 扩展函数 | N/A | `fun String.lastChar() = this[length-1]` |
| Lambda 表达式 | `(a, b) -> a + b` | `{ a: Int, b: Int -> a + b }` |
| 高阶函数 | 接口回调 | 函数类型 `(Int) -> String` |
| 内联函数 | N/A | `inline` 减少 Lambda 运行时开销 |
| 具体化类型参数 | N/A | `reified` 在运行时保留泛型类型信息 |

**需要掌握的内容**：
- 函数类型语法 `((Int, String) -> Boolean)?` 与空安全
- Lambda 表达式的 `$0`/`it` 隐式参数
- Lambda 最后一参数的 trailing lambda 语法
- `::method` 方法引用与函数组合
- `run`/`let`/`also`/`apply`/`with` 标准库函数的作用域与返回值

**文件夹**：`Chapter03_Functions_Lambda/`

---

### Chapter 04: Kotlin 集合框架与操作符

**核心知识点**：

| 知识点 | Java 对比 | Kotlin 核心特性 |
|--------|-----------|-----------------|
| 集合类型 | List/Set/Map | `listOf`, `mutableListOf`, `setOf`, `mapOf` 等 |
| 只读 vs 可变 | N/A | `List` vs `MutableList` 类型系统区分 |
| 创建方式 | `new ArrayList<>()` | `arrayListOf`, `hashMapOf`, `linkedMapOf` |
| 集合转换 | 手动遍历 | `map`, `filter`, `reduce` 等函数式操作 |
| 惰性序列 | Stream API | `asSequence()` 惰性求值链 |
| 伴生对象 | Collections 工具类 | 直接通过接口扩展函数 |

**需要掌握的内容**：
- `Collection` vs `Iterable` vs `Sequence` 的区别
- 集合操作符的执行时机（立即 vs 惰性）
- `sequenceOf` vs `listOf` 的性能差异场景
- `groupBy`/`partition`/`associate` 等高级转换
- Map 的 `getValue`/`getOrElse`/`getOrDefault`
- `fold`/`reduce`/`scan` 累计操作的差异

**文件夹**：`Chapter04_Collections/`

---

### Chapter 05: Kotlin 空安全与类型系统进阶

**核心知识点**：

| 知识点 | Java 对比 | Kotlin 核心特性 |
|--------|-----------|-----------------|
| 空安全基础 | N/A | `String?` 可空类型 vs `String` 非空类型 |
| 安全调用 | NPE 检查 | `?.` 链式安全调用 |
| Elvis 操作符 | 三元表达式 | `?: ` 提供默认值 |
| 非空断言 | N/A | `!!` 手动断言（避免滥用） |
| 智能类型转换 | instanceof + cast | 编译器自动类型推断 |
| 延迟初始化 | 立即赋值 | `lateinit var` 延迟初始化属性 |
| 惰性求值 | 双重检查锁定 | `by lazy` 委托模式 |
| 类型检查 | `instanceof` | `is` 操作符（自动智能转换） |
| 强制类型转换 | (Type) cast | `as` (可能抛异常) vs `as?` (安全转换) |

**需要掌握的内容**：
- Kotlin 空安全的设计哲学（让 NPE 在编译期暴露）
- `?.let { }` 链式调用与空安全的组合使用
- `lateinit` vs `by lazy` 的选择场景与限制
- 平台类型 `platformType` 与 Java 互操作的空安全
- `Any`/`Any?`/`Unit`/`Nothing` 类型层次结构

**文件夹**：`Chapter05_Null_Safety_Advanced/`

---

## 第二阶段：Kotlin 语言核心进阶

> **学习目标**：深入理解 Kotlin 高级特性，掌握协程与 Flow 实现原理
>
> **建议时长**：3-4 周
>
> **学习方法**：结合 Kotlin 编译器源码理解底层实现，多写实战代码

### Chapter 06: Kotlin 协程基础与挂起函数

**核心知识点**：

| 知识点 | 传统方案对比 | Kotlin 核心概念 |
|--------|-------------|-----------------|
| 异步方案 | Callback/Thread/CompletableFuture | 协程轻量级并发 |
| 挂起函数 | N/A | `suspend` 关键字标记 |
| 协程构建器 | N/A | `launch`, `async`, `runBlocking` |
| 协程作用域 | N/A | `coroutineScope`, `withContext` |
| 延迟值 | Future/Deferred | `Deferred` 接口与 `await()` |
| 结构化并发 | N/A | 协程作用域自动管理生命周期 |

**需要掌握的内容**：
- 协程 vs Thread 的本质区别（用户态 vs 内核态）
- 挂起函数的 CPS（Continuation Passing Style）转换原理
- `launch` vs `async` 的选择场景
- 协程的取消机制与 `isActive` 检查
- 协程异常传播机制（根协程 vs 子协程）

**文件夹**：`Chapter06_Coroutines_Basics/`

---

### Chapter 07: Kotlin 协程上下文与调度器

**核心知识点**：

| 知识点 | 说明 | 使用场景 |
|--------|------|----------|
| CoroutineContext | 协程执行环境，包含 Job + Dispatcher + CoroutineName 等 | 传递协程配置 |
| Dispatchers.Main | Android 主线程调度器 | UI 更新 |
| Dispatchers.IO | IO 密集型任务调度器 | 网络/文件读写 |
| Dispatchers.Default | CPU 密集型任务调度器 | 计算/排序 |
| Dispatchers.Unconfined | 不限制线程 | 特殊场景 |
| withContext | 切换上下文 | 线程切换 |
| ThreadLocal | N/A | `ThreadLocalKey` 传递数据 |
| 拦截器 | `ContinuationInterceptor` | 自定义调度逻辑 |

**需要掌握的内容**：
- `CoroutineContext` 的 `+` 操作符合并与 `fold` 遍历
- `Dispatchers` 的线程池原理（IO vs Default 共享 vs 单例）
- `withContext` 的返回值与异常处理
- 在 ViewModel/Activity/Compose 中使用协程的最佳实践
- 协程上下文传递与 `CoroutineName`/`CoroutineId` 调试

**文件夹**：`Chapter07_Coroutines_Context/`

---

### Chapter 08: Kotlin Flow 数据流

**核心知识点**：

| 知识点 | LiveData/Callback 对比 | Kotlin Flow 特性 |
|--------|----------------------|-----------------|
| 冷流 vs 热流 | N/A | `flow { }` 冷流 vs `StateFlow`/`SharedFlow` 热流 |
| 背压处理 | N/A | `buffer`/`conflate`/`collectLatest` |
| 操作符 | Stream API | `map`/`filter`/`take`/`zip` 等 |
| 组合流 | N/A | `combine`/`merge`/`flatMapMerge` |
| 错误处理 | try-catch | `catch`/`onEach`/`retry` |
| 末端操作符 | N/A | `collect`/`toList`/`first`/`single` |
| 状态流 | LiveData 类似 | `StateFlow` 状态持有与订阅 |
| 共享流 | Bus 事件总线 | `SharedFlow` 多订阅者事件流 |

**需要掌握的内容**：
- Cold Flow（`flow { }`）vs Hot Flow（`StateFlow`/`SharedFlow`）的底层区别
- `StateFlow` vs `LiveData` 的使用场景对比
- `SharedFlow` 的 `replay` 配置与新订阅者补发
- Flow 的取消机制与 `cancellable` 操作符
- `collectLatest` 解决背压问题的原理
- `conflate` vs `buffer` vs `channel` 的选择

**文件夹**：`Chapter08_Flow/`

---

### Chapter 09: Kotlin 泛型深入与类型变体

**核心知识点**：

| 知识点 | 场景 | Kotlin 语法 |
|--------|------|-------------|
| 泛型约束 | 上界限制 | `<T : Comparable<T>>` |
| 多约束 | 多个条件 | `where T : A, T : B` |
| 协变 | 生产者安全 | `out T` / ` covariant` |
| 逆变 | 消费者安全 | `in T` / `contravariant` |
| 类型投影 | 数组协变 | `Array<out Any>` |
| 泛型函数 | 类型参数化 | `fun <T> foo(item: T)` |
| 泛型类 | 类型参数化 | `class Box<T>(val value: T)` |
| 星号投影 | 类型未知 | `Function<*, *>` |
| 泛型特化 | 特定类型 | `inline reified` |

**需要掌握的内容**：
- 协变（`out`）与逆变（`in`）的 PECS 原则（Producer-Extends, Consumer-Super）
- Kotlin 泛型型变的底层实现（类型擦除 vs 实化类型参数）
- `reified` 类型参数在运行时保留泛型信息
- 泛型约束与 `where` 子句的多约束场景
- 泛型擦除与 `typeOf` / `KType` 反射机制

**文件夹**：`Chapter09_Generics/`

---

### Chapter 10: Kotlin 扩展函数与属性底层原理

**核心知识点**：

| 知识点 | 说明 | 底层原理 |
|--------|------|----------|
| 扩展函数 | 为已有类添加方法 | 编译为静态方法，第一个参数为 receiver |
| 扩展属性 | 为已有类添加属性 | 编译为静态 getter/setter 方法 |
| 扩展声明位置 | 顶层 vs 成员内部 | 作用域决定可见性 |
| 可空接收者 | `Any?.toString()` | 对 null 调用时的特殊处理 |
| 泛型扩展 | `fun <T> T.foo()` | 类型参数作为 receiver |
| 扩展 vs 成员 | 同名优先级 | 成员方法优先于扩展函数 |
| 扩展与多态 | 动态分派 | 扩展函数静态分派（非虚调用） |

**需要掌握的内容**：
- 扩展函数的字节码生成原理（静态方法 + synthetic class）
- 扩展属性没有 backing field 的限制
- 扩展函数与成员函数同名时的解析规则
- 如何在 Java 中调用 Kotlin 扩展函数
- 扩展函数用于 DSL 构建的原理

**文件夹**：`Chapter10_Extension_Functions/`

---

### Chapter 11: Kotlin 委托与属性委托

**核心知识点**：

| 知识点 | 说明 | 代码示例 |
|--------|------|----------|
| 类委托 | 接口实现委托 | `class A(b: B) : I by b` |
| 属性委托 | getter/setter 逻辑抽离 | `val p: String by Delegate()` |
| by lazy | 惰性初始化 | `val p by lazy { ... }` |
| by map | Map 属性映射 | `val props by mapOf(...)` |
| by viewModels | ViewModel 委托 | `val vm by viewModels()` |
| by navArgs | Navigation 参数 | `val args by navArgs<Args>()` |
| ProvideDelegate | 自定义委托创建 | `operator fun provideDelegate` |
| 可观察属性 | 属性变更监听 | `Delegates.observable` |

**需要掌握的内容**：
- `ReadOnlyProperty` vs `ReadWriteProperty` 接口定义
- 委托属性的 `getValue`/`setValue` 操作符重载
- `lazy` 委托的线程安全模式（`LazyThreadSafetyMode`）
- `by viewModels()` 的 ViewModelStoreOwner 解析链
- 自定义 `ProvideDelegate` 实现更灵活的委托创建
- 委托实现类的存储位置（`$delegate` 字段）

**文件夹**：`Chapter11_Delegation/`

---

## 第三阶段：Jetpack Compose 基础

> **学习目标**：建立 Compose 声明式 UI 思维，掌握状态驱动的 UI 编程范式
>
> **建议时长**：3-4 周
>
> **学习方法**：对比 Android 传统 View 体系与 Vue 响应式 UI，理解重组原理

### Chapter 12: Compose 声明式 UI 核心心智模型

**核心知识点**：

| 知识点 | Android View 对比 | Vue 对比 | Compose 特性 |
|--------|-----------------|---------|--------------|
| UI 构建方式 | XML + findViewById | Template + 指令 | `@Composable` 函数 |
| 状态管理 | 手动更新 View | reactive data | `State<T>` 不可变对象 |
| 渲染触发 | 手动调用 invalidate | 响应式追踪 | 状态变化自动重组 |
| 布局描述 | ViewGroup + Measure/Layout | Flexbox | `Column`/`Row`/`Box` |
| 事件处理 | OnClickListener | @click | `onClick = { }` lambda |
| 生命周期 | onCreate/onDestroy | mounted/unmounted | Composition 入局/退局 |

**需要掌握的内容**：
- Compose 编译器插件如何将 `@Composable` 函数转换为 `Composer` 调用
- 重组（Recomposition）的触发条件与范围
- `remember` vs `rememberSaveable` 的状态持久化区别
- `derivedStateOf` 避免不必要的计算
- CompositionLocal 实现作用域数据传递
- 重组的智能优化（跳过未变化的 Composable）

**文件夹**：`Chapter12_Compose_Mental_Model/`

---

### Chapter 13: Compose 常用基础组件

**核心知识点**：

| 组件 | 主要参数 | 使用场景 |
|------|---------|----------|
| Text | text, style, color | 文本显示 |
| TextField | value, onValueChange, label | 用户输入 |
| Button | onClick, enabled, colors | 点击按钮 |
| IconButton | onClick, icon | 图标按钮 |
| Icon | imageVector, contentDescription | 图标展示 |
| Image | painter, contentDescription | 图片展示 |
| Surface | color, elevation, shape | 容器组件 |
| Box | contentAlignment, modifier | 绝对定位布局 |
| Card | elevation, shape, colors | 卡片容器 |
| Checkbox | checked, onCheckedChange | 多选框 |
| Switch | checked, onCheckedChange | 开关 |
| RadioButton | selected, onClick | 单选按钮 |
| ProgressIndicator | progress, color | 进度指示器 |
| CircularProgressIndicator | indeterminate | 环形加载 |
| LinearProgressIndicator | progress | 线性进度 |
| Divider | thickness, color | 分隔线 |
| Spacer | modifier | 占位间距 |

**需要掌握的内容**：
- Material Design 3 组件的默认样式与主题集成
- `Modifier` 链式调用与顺序重要性
- 组件的 `enabled` 状态与 `onClick` 事件处理
- `TextField` 的 `visualTransformation` 与键盘配置
- `Surface` 的 elevation 与阴影效果

**文件夹**：`Chapter13_Basic_Components/`

---

### Chapter 14: Compose 布局系统

**核心知识点**：

| 布局组件 | 对应 CSS/Flexbox | 说明 |
|---------|-----------------|------|
| Column | flex-direction: column | 垂直线性布局 |
| Row | flex-direction: row | 水平线性布局 |
| Box | position: relative + absolute | 层叠布局 |
| BoxWithConstraints | 约束布局 | 根据约束条件选择布局 |
| ConstraintLayout | ConstraintLayout | 复杂约束布局 |
| LazyColumn | RecyclerView/ListView | 高性能列表 |
| LazyRow | HorizontalRecyclerView | 水平列表 |
| LazyVerticalGrid | GridLayoutManager | 网格布局 |
| FlowRow/FlowColumn | flex-wrap: wrap | 流式布局 |
| ScrollableRow/LazyColumn | N/A | 滚动容器 |

**需要掌握的内容**：
- `Modifier` 在布局中的执行顺序（先修饰再布局）
- `Column`/`Row` 的 `verticalArrangement`/`horizontalAlignment`
- `Box` 的 `contentAlignment` 与子元素对齐
- `ConstraintLayout` 的 `createRefs` 与 `linkTo` 约束语法
- `LazyColumn` 的 item 类型化支持（header + item）
- 布局测量阶段 `MeasurePolicy` 的 `measure`/`layout` 回调

**文件夹**：`Chapter14_Layout_System/`

---

### Chapter 15: Compose 状态管理与 State Hoisting

**核心知识点**：

| 知识点 | 说明 | 代码模式 |
|--------|------|----------|
| mutableStateOf | 创建可观察状态 | `var count by mutableStateOf(0)` |
| remember | 状态持久化 | `remember { mutableStateOf(0) }` |
| rememberSaveable | 配置变更保存 | `rememberSaveable { mutableStateOf("") }` |
| State Hoisting | 状态提升模式 | `count, onCountChange` 参数 |
| collectAsState | Flow → State | `flow.collectAsState()` |
| produceState | 异步状态转换 | `produceState { value = fetch() }` |
| derivedStateOf | 派生状态 | `derivedStateOf { list.filter { } }` |
| snapshotFlow | State → Flow | `snapshotFlow { state.value }` |
| MutableState | 写入接口 | `var value by remember { mutableStateOf(0) }` |
| State<T> | 只读接口 | `val value: State<Int>` |

**需要掌握的内容**：
- Compose 状态驱动的底层原理（智能重组）
- `by` 委托 vs `.value` 访问的语法选择
- State Hoisting 的三条规则（单数据源、可替换、可测试）
- `collectAsState` 的 `started` 参数控制收集时机
- `derivedStateOf` vs `remember` 的性能差异场景
- 配置变更（如旋转屏幕）时的状态恢复

**文件夹**：`Chapter15_State_Management/`

---

### Chapter 16: Compose 副作用处理

**核心知识点**：

| API | 触发时机 | 使用场景 |
|-----|---------|----------|
| LaunchedEffect | Composable 入局 | 启动协程、收集 Flow |
| rememberCoroutineScope | onClick 等事件中 | 事件处理器启动协程 |
| DisposableEffect | 入局/退局 | 资源订阅/释放 |
| SideEffect | 每次重组后 | 与外部系统同步 |
| produceState | Composable 入局 | 异步加载到状态 |
| derivedStateOf | 依赖项变化 | 计算派生状态 |
| snapshotFlow | State 变化 | State → Flow 转换 |
| rememberUpdatedState | 回调捕获最新值 | 避免闭包陈旧 |

**需要掌握的内容**：
- `LaunchedEffect` 的键控机制与重新执行条件
- `DisposableEffect` 的 `onDispose` 清理逻辑
- `SideEffect` 的执行时机（重组提交后）
- `rememberUpdatedState` 解决 lambda 闭包陈旧问题
- 协程取消与 `yield` 在 Compose 中的配合
- 避免副作用导致的无限循环重组

**文件夹**：`Chapter16_Side_Effects/`

---

### Chapter 17: Compose 主题与样式

**核心知识点**：

| 知识点 | 说明 | 关键代码 |
|--------|------|----------|
| MaterialTheme | 主题入口 | `MaterialTheme(colors, typography, shapes)` |
| ColorScheme | 颜色系统 | lightColorScheme/darkColorScheme |
| Typography | 文字样式 | TextStyle 定义 |
| Shapes | 形状系统 | small/medium/large |
| darkColorScheme | 深色主题 | Material 3 动态配色 |
| dynamicColor | 动态配色 | Android 12+ 壁纸取色 |
| LocalContentColor | 局部内容色 | CompositionLocal |
| LocalTextStyle | 局部文字样式 | CompositionLocal |
| customColorScheme | 自定义颜色 | Material 3 扩展 |

**需要掌握的内容**：
- Material Design 3 的颜色角色体系（Primary/Secondary/Tertiary）
- `MaterialTheme` 的 `contentColor` 继承机制
- `Surface`/`Text` 如何响应主题颜色
- 深色模式的 `DarkTheme` 切换与 `uiMode` 配置
- Android 12 动态配色的 `dynamicColor` 启用
- 自定义 `CompositionLocal` 实现作用域主题覆盖

**文件夹**：`Chapter17_Theme_Styling/`

---

## 第四阶段：Jetpack Compose 进阶

> **学习目标**：掌握 Compose 高级特性，包括动画、手势、自定义组件
>
> **建议时长**：2-3 周

### Chapter 18: Compose 动画系统

**核心知识点**：

| 动画 API | 说明 | 适用场景 |
|---------|------|----------|
| animateContentSize | 自动尺寸动画 | 列表项展开/收起 |
| animateColorAsState | 颜色过渡动画 | 主题切换、状态变化 |
| animateFloatAsState | 数值动画 | Alpha、Scale、Offset |
| AnimatedVisibility | 显示/隐藏动画 | 页面切换、列表动画 |
| Crossfade | 交叉淡入淡出 | 页面切换 |
| AnimatedContent | 内容变化动画 | Tab 切换 |
| updateTransition | 显式过渡动画 | 复杂状态切换 |
| rememberInfiniteTransition | 无限循环动画 | Loading、骨架屏 |
| Animatable | 低层级动画控制 | 自定义动画曲线 |
| AnimationSpec | 动画规格定义 | spring/tween/snap |

**需要掌握的内容**：
- `animateFloatAsState` 的 `targetValueByState` 状态机模式
- `AnimatedVisibility` 的 `enterTransition`/`exitTransition`
- `Crossfade` vs `AnimatedContent` 的选择场景
- `rememberInfiniteTransition` 的 `animateFloat` 声明
- 动画性能优化：避免在动画中重组
- 自定义 `AnimationSpec` 实现特殊缓动曲线

**文件夹**：`Chapter18_Animation/`

---

### Chapter 19: Compose 手势与交互

**核心知识点**：

| 监听器 | 说明 | 使用场景 |
|--------|------|----------|
| clickable | 点击检测 | 按钮、列表项 |
| combinedClickable | 双击/长按 | 文件重命名、预览 |
| Draggable | 拖拽 | 滑动删除、排序 |
| swappable | 横向滑动 | SwipeRefreshLayout |
| transformable | 缩放/旋转 | 图片查看器 |
| panZoomable | 平移/缩放 | 地图、图表 |
| pointerInput | 低层级指针事件 | 自定义手势 |
| detectDragGestures | 拖拽检测 | 自定义拖拽 |
| detectTapGestures | 点击检测 | onDoubleTap 等 |
| detectTransformGestures | 变换手势 | 缩放+旋转 |

**需要掌握的内容**：
- `Modifier.pointerInput` 的 `awaitPointerEventScope`
- `dragAndDropSource`/`dragAndDropTarget` 拖放协议
- `SwipeToDismiss` 的方向与阈值配置
- 嵌套滚动的 `NestedScrollConnection` 实现
- `PullRefreshIndicator` 下拉刷新原理
- 手势识别器的顺序与互斥组

**文件夹**：`Chapter19_Gestures/`

---

### Chapter 20: Compose Navigation 导航

**核心知识点**：

| 概念 | 说明 | 代码示例 |
|------|------|----------|
| NavHost | 导航容器 | `NavHost(navController, startDestination)` |
| NavController | 导航控制 | `navController.navigate(Route)` |
| NavGraph | 导航图 | `navigation(startDestination, route)` |
| NavRoute | 路由定义 | `route = "detail/{id}"` |
| NavArgs | 类型安全参数 | `detailRoute.args.id` |
| navigate | 页面跳转 | `navigate("detail/123")` |
| popBackStack | 返回栈管理 | `popBackStack()` |
| NavHostController | NavController 子类 | Activity/Fragment 使用 |
| Dialog | 对话框路由 | `dialog("dialog_route")` |
| BottomSheet | 底部抽屉路由 | `bottomSheet("sheet_route")` |

**需要掌握的内容**：
- 类型安全参数传递的 `navArgs()` delegate
- 深层链接 `deepLinks` 配置与 Intent 处理
- 导航图的 `startDestination` 与返回栈初始化
- `navigateUp` vs `popBackStack` 的区别
- BottomSheet 与 Dialog 的路由封装
- 共享元素转场动画（SharedElementTransition）

**文件夹**：`Chapter20_Navigation/`

---

### Chapter 21: Compose 列表与 LazyColumn 性能优化

**核心知识点**：

| 优化点 | API | 说明 |
|--------|-----|------|
| itemKey | `LazyListScope.item(key)` | 稳定 key 避免重组 |
| contentType | `LazyListScope.item(contentType)` | 类型化 item 优化 |
| 重组范围 | 跳过机制 | 稳定类型+稳定 key |
| derivedStateOf | 列表搜索 | 过滤状态派生 |
| AsyncImage | Coil 集成 | 异步图片加载 |
| remember | 列表状态 | 记住滚动位置 |
| snapshotFlow | 滚动监听 | `LazyListState` 滚动位置 |
| itemsIndexed | 带索引遍历 | `itemsIndexed(items)` |
| Paging 3 | 分页加载 | `rememberPager` |

**需要掌握的内容**：
- `itemKey` 使用稳定 ID 避免列表项重组
- `contentType` 减少不同类型 item 的重组范围
- `LazyColumn` vs `LazyVerticalGrid` 的选择场景
- 下拉刷新 `PullToRefreshBox`（Material 3）
- 上拉加载更多的 `append`/`prepend` 回调
- `LazyListState` 记住滚动位置与平滑滚动

**文件夹**：`Chapter21_LazyColumn_Optimization/`

---

### Chapter 22: Compose 自定义组件与底层原理

**核心知识点**：

| 技术 | 说明 | 应用场景 |
|------|------|----------|
| custom Modifier | `Modifier.then`/`ModifierElement` | 复用修饰逻辑 |
| custom Layout | `Layout` composable | 自定义测量/布局 |
| custom Draw | `DrawScope` canvas | 自定义绘制 |
| GraphicsLayer | graphicsLayer modifier | 复杂变换动画 |
| InspectorInfo | 布局检查器集成 | 调试自定义组件 |
| composableFunctionId | 编译器内部 | 重组追踪 |
| Slot API | `Slotscape`/`Compositor` | 插槽模式 |

**需要掌握的内容**：
- `Modifier.Element` 接口实现自定义修饰符
- `Layout` composable 的 `measurePolicy` 与 `intrinsicMeasurements`
- `DrawScope` 的 canvas API（drawRect/drawCircle/drawPath）
- `graphicsLayer` 实现复杂 3D 变换
- 自定义手势与 `PointerInputScope` 集成
- Compose 编译器插件的 `@Composable` 注解处理

**文件夹**：`Chapter22_Custom_Components/`

---

## 第五阶段：Jetpack 全家桶整合

> **学习目标**：掌握 Compose 与 Jetpack 组件的整合最佳实践
>
> **建议时长**：3-4 周

### Chapter 23: ViewModel 与 MVVM 架构

**核心知识点**：

| 组件 | 说明 | Compose 集成 |
|------|------|-------------|
| ViewModel | 生命周期感知数据持有 | `viewModel()` |
| StateFlow | ViewModel → UI 状态 | `viewModelState.collectAsState()` |
| SavedStateHandle | 状态恢复 | `viewModel.savedStateHandle` |
| ViewModelProvider | 传统获取方式 | `viewModel()` |
| AndroidViewModel | Application 引用 | `viewModel()` |
| CreationExtras | ViewModel 工厂 | `viewModel(extra) |
| HiltViewModel | Hilt 集成 | `@HiltViewModel` |

**需要掌握的内容**：
- ViewModel 在 Compose 中的 `viewModel()` 获取方式
- ViewModel 协程作用域 `viewModelScope` 的使用
- `collectAsState` vs `collectAsStateWithLifecycle` 的选择
- `SavedStateHandle` 实现状态持久化
- ViewModel 与 SavedStateHandle 的测试
- MVVM 架构的 UI 状态设计模式

**文件夹**：`Chapter23_ViewModel_MVVM/`

---

### Chapter 24: Room 数据库与 Compose 整合

**核心知识点**：

| 组件 | 说明 | Compose 集成 |
|------|------|-------------|
| Entity | 数据实体 | `@Entity` |
| DAO | 数据访问对象 | `@Dao` |
| Database | 数据库抽象 | `@Database` |
| Room | SQLite ORM | `Room.databaseBuilder` |
| suspend | 挂起函数 | DAO 方法 |
| Flow | 响应式查询 | `@Query("SELECT * FROM ...") Flow<List>` |
| RoomCompiler | 注解处理器 | kapt/ksp |
| TypeConverter | 类型转换 | `@TypeConverters` |
| Migration | 数据库迁移 | `fallbackToDestructiveMigration` |
| withContext | 线程切换 | `withContext(Dispatchers.IO)` |

**需要掌握的内容**：
- Room 实体类与主键的 `@PrimaryKey` 配置
- DAO 的 `Flow` 返回值实现响应式数据更新
- Room + Hilt 的 `@Database` 依赖注入
- TypeConverter 处理复杂类型（Date/List/Enum）
- 数据库迁移策略 `autoMigrate` 与手动 Migration
- Room 调试：查看 `.db` 文件与 `sqlite3` 命令

**文件夹**：`Chapter24_Room/`

---

### Chapter 25: Hilt 依赖注入

**核心知识点**：

| 注解 | 说明 | 使用位置 |
|------|------|----------|
| @HiltAndroidApp | 应用入口 | Application 类 |
| @AndroidEntryPoint | Activity 注入 | Activity/Fragment |
| @Inject | 构造器注入 | 构造器参数 |
| @Binds | 接口绑定 | abstract function |
| @Provides | 模块提供 | @Module 类方法 |
| @Module | 模块定义 | @InstallIn |
| @InstallIn | 安装范围 | @Module |
| @Singleton | 单例作用域 | @Provides/@Binds |
| @ViewModelInject | ViewModel 注入 | ViewModel 构造器 |
| @HiltViewModel | ViewModel 标注 | ViewModel 类 |
| @EntryPoint | 非 Android 入口 | Service/Worker |
| @ AssistedInject | 延迟构造 | Factory 模式 |

**需要掌握的内容**：
- Hilt 的 `@HiltAndroidApp` 初始化流程
- `@AndroidEntryPoint` 对 Activity/Fragment 的字节码增强
- `@Binds` vs `@Provides` 的选择场景
- `@HiltViewModel` 与 `viewModel()` 的集成
- Hilt 模块的 `@InstallIn` 作用域（SingletonComponent/ViewModelComponent）
- 自定义 `EntryPoint` 访问 Hilt 容器

**文件夹**：`Chapter25_Hilt/`

---

### Chapter 26: Retrofit + OkHttp 网络请求

**核心知识点**：

| 组件 | 说明 | Compose 集成 |
|------|------|-------------|
| Retrofit | REST 客户端 | `@GET/@POST` |
| OkHttp | HTTP 客户端 | Interceptor/Logging |
| Kotlin Coroutines | 异步网络 | `suspend fun` |
| Converter | JSON 序列化 | Gson/Json/Moshi |
| Flow | 响应式请求 | `Flow<ApiResult<T>>` |
| sealed class | 统一错误处理 | `Result<T>/SealedResult` |
| interceptors | 拦截器 | Header/Auth/Retry |
| HttpLoggingInterceptor | 日志拦截 | Debug 构建启用 |
| suspendCatching | 异常包装 | `runCatching` |

**需要掌握的内容**：
- Retrofit 的 `@Path`/`@Query`/`@Body` 参数注解
- OkHttp Interceptor 实现 token 刷新逻辑
- Flow + Retrofit 的 `call.await()` 扩展
- sealed class/Result<T> 统一网络结果封装
- `collectAsState` 与 `Loading/Success/Error` 状态 UI
- 网络错误的 `HttpException`/`SocketTimeoutException` 处理

**文件夹**：`Chapter26_Networking/`

---

### Chapter 27: Coil 图片加载

**核心知识点**：

| 功能 | 说明 | 代码示例 |
|------|------|----------|
| AsyncImage | 主加载组件 | `AsyncImage(model, contentDescription)` |
| Coil-compose | Compose 集成 | `coil.compose` 依赖 |
| ImageLoader | 全局配置 | `ImageLoader.Builder` |
| rememberAsyncImagePainter | Painter 获取 | 自定义 painter |
| Crossfade | 淡入效果 | `crossfade(true)` |
| Transformations | 图片变换 | `circleCrop`/`roundedCorners` |
| Placeholder | 占位图 | `placeholder(R.drawable.)` |
| Error | 错误图 | `error(R.drawable.)` |
| Memory Cache | 内存缓存 | Coil 默认启用 |
| Disk Cache | 磁盘缓存 | DiskCacheStrategy |
| requestBuilder | 请求配置 | `.size(1080, 1080)` |

**需要掌握的内容**：
- `AsyncImage` 的 `model` 参数支持 URL/Resource/Drawable/ CoilRequest
- Coil 的 ImageLoader 全局配置与 Activity 级别覆盖
- `SubcomposeAsyncImage` 实现渐进式加载与占位
- 自定义 `Transformation` 实现圆角/模糊/滤镜
- Coil 的内存缓存 LRU 策略与磁盘缓存配置
- GIF 动图加载 `rememberAnimatedAsyncImagePainter`

**文件夹**：`Chapter27_Coil/`

---

## 第六阶段：企业级实战项目

> **学习目标**：综合运用所学知识，完成真实业务场景应用开发
>
> **建议时长**：4-6 周

### Project 01: TODO 清单应用

**项目目标**：完成一个支持增删改查、本地持久化、任务分类筛选的 TODO 应用

**技术栈**：
- Kotlin + Jetpack Compose
- MVVM 架构
- Room 数据库本地存储
- Hilt 依赖注入
- Material Design 3 主题

**功能模块**：

| 模块 | 功能点 |
|------|--------|
| 任务列表 | 展示所有任务、按状态筛选（全部/进行中/已完成） |
| 添加任务 | 任务标题、描述、优先级、截止日期 |
| 编辑任务 | 修改任务状态（完成/未完成） |
| 删除任务 | 左滑删除 + 确认对话框 |
| 任务分类 | 按优先级/日期筛选 |
| 数据持久化 | Room 数据库存储 |
| 状态恢复 | 配置变更（旋转屏幕）状态保持 |

**文件夹**：`Project01_TODO_App/`

---

### Project 02: WanAndroid 客户端

**项目目标**：完成 WanAndroid 开放 API 的官方客户端，覆盖网络请求、列表、导航、架构模式全场景

**技术栈**：
- Kotlin + Jetpack Compose
- MVVM/MVI 架构
- Retrofit + OkHttp 网络请求
- Room 数据库（收藏功能）
- Hilt 依赖注入
- Compose Navigation 路由管理
- Coil 图片加载
- Kotlin Coroutines + Flow

**功能模块**：

| 模块 | 功能点 |
|------|--------|
| 首页 | Banner 轮播 + 文章列表（分页加载） |
| 体系 | 知识体系树形分类导航 |
| 导航 | 常用网站导航列表 |
| 收藏 | 文章收藏/取消收藏（本地持久化） |
| 搜索 | 文章搜索 + 搜索历史 |
| 详情 | WebView 加载文章详情 |

**API 来源**：[WanAndroid Open API](https://www.wanandroid.com/blog/show/2)

**文件夹**：`Project02_WanAndroid/`

---

### Project 03: MVVM/MVI 通用项目模板

**项目目标**：构建一个可直接复用的 Compose 通用项目模板，支持二次开发

**技术特性**：

| 特性 | 说明 |
|------|------|
| 架构模式 | MVVM + MVI 双模式支持 |
| 状态管理 | StateFlow + UiState 密封类 |
| 依赖注入 | Hilt 模块化配置 |
| 网络层 | Retrofit + OkHttp + ApiResult 封装 |
| 本地存储 | Room + DataStore |
| 路由管理 | Compose Navigation 封装 |
| 主题系统 | Material 3 动态配色 |
| 动画系统 | 统一转场动画配置 |
| 列表组件 | LazyColumn 封装下拉刷新/上拉加载 |
| 错误处理 | 全局错误拦截 + Toast/Snackbar |
| 日志系统 | Logger 统一日志输出 |
| 工具类 | Extensions + Util 工具函数 |

**文件夹**：`Project03_Compose_Template/`

---

## 学习资源推荐

### 官方文档
| 资源 | 链接 | 说明 |
|------|------|------|
| Kotlin 官方文档 | https://kotlinlang.org/docs/home.html | 权威语法参考 |
| Jetpack Compose 文档 | https://developer.android.com/develop/compose | Android 官方教程 |
| Kotlin Coroutines 指南 | https://kotlinlang.org/docs/coroutines-overview.html | 协程完整指南 |
| Android Developers | https://developer.android.com/jetpack/compose | Compose 最新动态 |

### 开源项目参考
| 项目 | 链接 | 说明 |
|------|------|------|
| Jetpack Compose Samples | https://github.com/android/compose-samples | 官方示例项目 |
| Now in Android | https://github.com/android/nowinandroid | 完整应用示例 |
| RockCompose | https://github.com/holdMyTea/rockCompose | Compose 实战项目 |
| Awesome Compose | https://github.com/androidx/awesome-compose | Compose 资源集合 |

### 学习社区
| 社区 | 说明 |
|------|------|
| Kotlin 中文社区 | https://kotlinlang.org/community/ |
| Stack Overflow Kotlin | https://stackoverflow.com/questions/tagged/kotlin |
| Compose Discussion | https://discuss.kotlinlang.org/c/compose/25 |

---

## 学习计划执行建议

### 每日学习节奏
```
上午 (2h)  →  知识点理论学习 + 官方文档阅读
下午 (2h)  →  代码实战练习 + 官方示例运行
晚上 (1h)  →  总结笔记 + 疑难问题记录
```

### 章节学习流程
```
1. 预习阶段：通读官方文档对应章节，标记不理解的概念
2. 理论阶段：结合 Java/Vue 类比，理解底层原理
3. 实战阶段：按照文件夹分类，编写完整可运行代码
4. 复盘阶段：整理知识点思维导图，记录问题与解决方案
```

### 阶段验收标准
```
✅ 第一阶段完成标志：能熟练用 Kotlin 替代 Java 完成基础编码
✅ 第二阶段完成标志：能理解协程挂起原理，正确使用 Flow 进行数据流处理
✅ 第三阶段完成标志：能独立用 Compose 实现静态页面搭建
✅ 第四阶段完成标志：能实现复杂动画、手势交互、自定义组件
✅ 第五阶段完成标志：能独立搭建完整的 Compose + MVVM + Hilt 项目架构
✅ 第六阶段完成标志：能完成企业级应用开发，具备开源项目贡献能力
```

---

> **文档版本**：v1.0
>
> **最后更新**：2026-04-25
>
> **学习路线图会根据 Kotlin/Compose 最新版本持续更新**
