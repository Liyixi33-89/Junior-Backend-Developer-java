# 学习进度

> 只记录真实完成情况。未验收的内容不要标记为完成。
> 本文件于 2026-12-27 按仓库实际代码状态对齐：以 `java-learning/` 中的练习文件为证据，未通过阶段验收的一律记为“进行中”。

## 当前状态

- 当前阶段：02｜集合、异常与 IO（集合部分进行中）
- 当前任务：集合练习，已完成 List 与 HashSet 去重（含 User 按 id 重写 equals/hashCode）；下一步补异常处理与文件 IO，并把用户管理改造成文件持久化版本
- 最近学习日期：2026-12-27（按最新提交 `ce584a7` 记录）
- 总体状态：进行中。阶段 00 已完成，阶段 01、02 练习已覆盖主要主题但尚未验收，阶段 03 以后未开始

## 阶段进度

| 阶段 | 状态 | 验收日期 | 证据/备注 |
|---|---|---|---|
| 00 环境与开发工具 | 已完成 | | `java-learning/` 为可构建的 Maven 项目（Java 17、JUnit 5 依赖已配置），仓库已用 Git 管理并推送到 GitHub；断点调试未留记录 |
| 01 Java 语法与面向对象 | 进行中（未验收） | | 练习覆盖：类与对象、继承与多态（Product/ElectronicProduct、Payment/Payable/Refundable）、常用 API（String、BigDecimal、日期时间、Random、包装类、Objects、Arrays、Math）、数组版与菜单版用户管理。尚缺：独立验收与测试证据 |
| 02 集合、异常与 IO | 进行中（未验收） | | 已覆盖集合：List 遍历与迭代器、HashSet 去重、equals/hashCode 重写。未见异常处理与文件 IO 练习，文件持久化版本未做 |
| 03 MySQL 与 JDBC | 未开始 | | |
| 04 HTTP 与 Spring Boot | 未开始 | | |
| 05 MyBatis 与后台业务 | 未开始 | | |
| 06 登录、权限与安全基础 | 未开始 | | |
| 07 测试与工程化交付 | 未开始 | | JUnit 5 依赖已在 `pom.xml` 中配置，但 `src/test` 下暂无测试代码 |
| 08 Redis 与消息队列概念 | 未开始 | | 选学/岗位相关 |

## 学习日志

### 2026-12-27
- 阶段/主题：02｜集合（HashSet 去重与 equals/hashCode）
- 完成内容：HashSet 对象去重练习；User 按 id 重写 equals/hashCode（提交 `ce584a7`）
- 证据：`java-learning/src/main/java/com/learning/HashSetObjectPractice.java`、`HashSetUserPractice.java`、`User.java`
- 遇到的问题：暂无记录
- 下一步：异常处理与文件 IO 练习；将用户管理升级为文件持久化版本；为阶段 01、02 补验收（独立编码 + 基础测试）

## 待解决问题

- [ ] 阶段 01、02 尚未验收：缺独立编码验收与测试证据，`src/test` 为空
- [ ] 异常处理与文件 IO 尚无练习，阶段 02 的文件持久化里程碑未达成
- [ ] 章节目录 `01`—`07` 与路线阶段 `00`—`08` 编号未对齐，章节 README 仍为占位内容
