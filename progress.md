# 学习进度

> 只记录真实完成情况。未验收的内容不要标记为完成。
> 以练习文件、提交和运行结果为证据；当前在学阶段不等于前序阶段已经验收。

## 当前状态

- 当前阶段：03｜MySQL 与 JDBC（学习者已开始 MySQL 命令行练习，未验收）
- 当前任务：从阶段 03 的建库、建表和初始化脚本开始，保留实际运行结果，再完成 JDBC 练习。
- 最近阶段 02 的练习提交：2026-12-30（`ebd5cf7`，异常基础与用户年龄校验）。
- 总体状态：阶段 00 已完成；阶段 01、02 已有练习但尚未验收；阶段 03 进行中；阶段 04 以后未开始。

## 阶段进度

| 阶段 | 状态 | 验收日期 | 证据/备注 |
|---|---|---|---|
| 00 环境与开发工具 | 已完成 | | `java-learning/` 为可构建的 Maven 项目（Java 17、JUnit 5 依赖已配置），仓库已用 Git 管理并推送到 GitHub；断点调试未留记录 |
| 01 Java 语法与面向对象 | 进行中（未验收） | | 练习覆盖：类与对象、继承与多态（Product/ElectronicProduct、Payment/Payable/Refundable）、常用 API（String、BigDecimal、日期时间、Random、包装类、Objects、Arrays、Math）、数组版与菜单版用户管理。尚缺：独立验收与测试证据 |
| 02 集合、异常与 IO | 已有练习（未验收） | | 已有 List、Set、Map、异常基础与自定义异常练习；已有文件写入、字符流、字节流与资源关闭练习。控制台文件持久化与重启复读仍缺验收证据 |
| 03 MySQL 与 JDBC | 进行中（未验收） | | [分课 SQL 与 JDBC 操作指南](03-MySQL与JDBC/README.md)；独立运行、控制台接入和重启验证待记录 |
| 04 HTTP 与 Spring Boot | 未开始 | | |
| 05 MyBatis 与后台业务 | 未开始 | | |
| 06 登录、权限与安全基础 | 未开始 | | |
| 07 测试与工程化交付 | 未开始 | | 已写首批 JUnit 5 测试（`UserTest`、`ProductTest`、`PayableTest`，共 14 个用例，`mvn test` 全绿）；阶段 07 本身尚未开始系统学习 |
| 08 Redis 与消息队列概念 | 未开始 | | 选学/岗位相关 |

## 学习日志

### 2027-01-02｜阶段 03 练习材料与工程验证

- 在现有 Maven 工程中新增 JDBC 练习入口，并提供 01–07 分课 SQL 和可复现步骤。
- `mvn -B clean test`（JDK 21，目标 Java 17）：现有 14 个单测通过。单测本身不连 MySQL。
- 独立临时 MySQL 8.4.9 实例：运行 01–07；重跑 01–03 后仍为 3 个角色、4 个用户；重复用户名和不存在的角色分别被唯一键和外键拒绝；05、07 回滚后初始行不变；JDBC 连接、查询命中/未命中和 CRUD 演示通过。未使用用户已有的 MySQL 数据库。
- 待学习者独立复现并记录结果；原控制台项目的 JDBC 接入与重启持久化仍待完成，阶段 03 未验收。

### 2026-12-30｜阶段 02 练习提交补记

- 文件 IO：文件创建与写入（`458ee0d`）、字符流（`abd1c04`）、字节流（`35e3c21`）、多资源逆序关闭（`9a79687`）。
- 异常：自定义异常（`fd1faae`）、异常基础与用户年龄校验（`ebd5cf7`）。
- 上述记录只确认练习存在，不代表文件持久化里程碑或阶段 02 已验收。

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
- [ ] 阶段 02 的控制台文件持久化待补验收：重启后仍能读取，且能处理文件不存在、格式错误和重复数据
- [ ] 阶段 03 待补验收：分课 SQL 的实际结果、参数化 CRUD、事务回滚和 JDBC 持久化重启复查
- [x] 阶段目录已按 `learning-roadmap.md` 统一为 `00-环境与开发工具` — `08-缓存与中间件`，章节 README 标题、验收口径与里程碑引用已对齐
- [x] 34 个 Java 源文件已拆分到子包：`domain.model` / `domain.payment` / `presentation` / `practice.{basic,oop,api,collection.{list,set,map}}`
- [ ] `Main.java` 仅作环境验证，与各练习类的 `main()` 并存，定位待明确
- [ ] `User.id` 当前为普通字段但无公开 setter，外部无法通过常规 API 修改；后续直接设计为不可变标识（`final` 字段或不可变 ID 类型），避免未来引入 setter 后破坏 HashMap Key 语义
