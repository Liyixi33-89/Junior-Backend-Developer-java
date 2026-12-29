# 学习进度

> 只记录真实完成情况。未验收的内容不要标记为完成。
> 本文件于 2026-12-29 按仓库实际代码状态对齐：以 `java-learning/` 中的练习文件为证据，未通过阶段验收的一律记为“进行中”。

## 当前状态

- 当前阶段：02｜集合、异常与 IO（集合部分进行中）
- 当前任务：Map 练习进行中。已完成 List、HashSet 去重（含 User 按 id 重写 equals/hashCode）、HashMap 增删改查与三种遍历、HashMap 自定义对象 Key；正在学习 HashMap 底层结构；下一步补异常处理与文件 IO，并把用户管理改造成文件持久化版本
- 最近学习日期：2026-12-29（`HashMapObjectKeyPractice.java` 提交 `ff19df3`）
- 总体状态：进行中。阶段 00 已完成，阶段 01、02 练习已覆盖主要主题但尚未验收，阶段 03 以后未开始

## 阶段进度

| 阶段 | 状态 | 验收日期 | 证据/备注 |
|---|---|---|---|
| 00 环境与开发工具 | 已完成 | | `java-learning/` 为可构建的 Maven 项目（Java 17、JUnit 5 依赖已配置），仓库已用 Git 管理并推送到 GitHub；断点调试未留记录 |
| 01 Java 语法与面向对象 | 进行中（未验收） | | 练习覆盖：类与对象、继承与多态（Product/ElectronicProduct、Payment/Payable/Refundable）、常用 API（String、BigDecimal、日期时间、Random、包装类、Objects、Arrays、Math）、数组版与菜单版用户管理。尚缺：独立验收与测试证据 |
| 02 集合、异常与 IO | 进行中（未验收） | | 已覆盖集合：List 遍历与迭代器、HashSet 去重、equals/hashCode 重写、HashMap 增删改查与遍历、HashMap 自定义对象 Key。未见异常处理与文件 IO 练习，文件持久化版本未做 |
| 03 MySQL 与 JDBC | 未开始 | | |
| 04 HTTP 与 Spring Boot | 未开始 | | |
| 05 MyBatis 与后台业务 | 未开始 | | |
| 06 登录、权限与安全基础 | 未开始 | | |
| 07 测试与工程化交付 | 未开始 | | 已写首批 JUnit 5 测试（`UserTest`、`ProductTest`、`PayableTest`，共 14 个用例，`mvn test` 全绿）；阶段 07 本身尚未开始系统学习 |
| 08 Redis 与消息队列概念 | 未开始 | | 选学/岗位相关 |

## 学习日志

### 2026-12-29
- 阶段/主题：02｜集合（HashMap）
- 完成内容：HashMap 用户增删改查与三种遍历（提交 `4698b94`）；HashMap 自定义对象 Key（提交 `ff19df3`）
- 证据：`java-learning/src/main/java/com/learning/practice/collection/map/HashMapUserPractice.java`、`HashMapIterationPractice.java`、`HashMapObjectKeyPractice.java`
- 遇到的问题：暂无记录
- 下一步：HashMap 底层结构；异常处理与文件 IO

### 2026-12-27
- 阶段/主题：02｜集合（HashSet 去重与 equals/hashCode）
- 完成内容：HashSet 对象去重练习；User 按 id 重写 equals/hashCode（提交 `ce584a7`）
- 证据：`java-learning/src/main/java/com/learning/practice/collection/set/HashSetObjectPractice.java`、`HashSetUserPractice.java`、`domain/model/User.java`
- 遇到的问题：暂无记录
- 下一步：异常处理与文件 IO 练习；将用户管理升级为文件持久化版本；为阶段 01、02 补验收（独立编码 + 基础测试）

## 待解决问题

- [ ] 阶段 01、02 尚未验收：缺独立编码验收与测试证据
- [x] 建立首批 JUnit 5 测试：`UserTest`、`ProductTest`、`PayableTest`（14 用例，`mvn test` 通过）
- [ ] 异常处理与文件 IO 尚无练习，阶段 02 的文件持久化里程碑未达成
- [x] 阶段目录已按 `learning-roadmap.md` 统一为 `00-环境与开发工具` — `08-缓存与中间件`，章节 README 标题、验收口径与里程碑引用已对齐
- [x] 34 个 Java 源文件已拆分到子包：`domain.model` / `domain.payment` / `presentation` / `practice.{basic,oop,api,collection.{list,set,map}}`
- [ ] `Main.java` 仅作环境验证，与各练习类的 `main()` 并存，定位待明确
- [ ] `User.id` 当前为普通字段但无公开 setter，外部无法通过常规 API 修改；后续直接设计为不可变标识（`final` 字段或不可变 ID 类型），避免未来引入 setter 后破坏 HashMap Key 语义
