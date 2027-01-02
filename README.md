# 01-初级后端工程师知识库（0—1.5 年）

> 主线：Java 基础 → 控制台应用 → 文件持久化 → 数据库应用 → HTTP 服务 → 后台业务闭环 → 工程化交付。
>
> 方法：项目驱动为主，AI Agent 辅助为辅。建议把主要精力放在理解、独立编码、调试和交付上；AI 用于讲解、任务拆解、反馈和验收，不代替学习者完成核心工作。

## 使用顺序

1. 阅读 `learning-roadmap.md`，了解阶段、必学/选学和学习顺序。
2. 阅读 `learning-rules.md`，明确每次学习的执行流程。
3. 阅读 `AGENTS.md`，让 Claude Code、Cursor 等工具遵循统一规则。
4. 按 `project/` 的需求持续演进同一个后台管理系统。
5. 在 `progress.md` 记录进度、验收证据和遗留问题。

## 目录结构

```text
01-初级后端工程师/
├── README.md
├── AGENTS.md
├── learning-roadmap.md
├── learning-rules.md
├── progress.md
├── glossary.md
├── 00-环境与开发工具/          # 对应路线阶段 00
│   └── README.md
├── 01-Java语法与面向对象/       # 对应路线阶段 01
│   └── README.md
├── 02-集合异常与IO/            # 对应路线阶段 02
│   └── README.md
├── 03-MySQL与JDBC/            # 对应路线阶段 03
│   ├── README.md
│   └── sql/                  # 建库、建表、初始化与分课 SQL
├── 04-HTTP与SpringBoot/       # 对应路线阶段 04
│   └── README.md
├── 05-MyBatis与后台业务/       # 对应路线阶段 05
│   └── README.md
├── 06-登录权限与安全/          # 对应路线阶段 06
│   └── README.md
├── 07-测试与工程化交付/         # 对应路线阶段 07
│   └── README.md
├── 08-缓存与中间件/            # 对应路线阶段 08（选修）
│   └── README.md
├── java-learning/          # Maven 练习工程（Java 17），阶段练习代码都在这里
│   ├── pom.xml
│   └── src/main/java/com/learning/
│       ├── domain/         # 共享模型与业务对象（model / payment）
│       ├── presentation/   # 控制台入口与用户管理程序
│       └── practice/       # 按知识领域划分的独立练习（含 exception / io / jdbc）
├── project/
│   ├── README.md
│   ├── requirements/
│   ├── milestones/
│   └── acceptance/
└── templates/
    ├── topic-template.md
    ├── task-template.md
    └── review-template.md
```

## 代码组织约定

`java-learning/src/main/java/com/learning/` 按职责分包，不要再往根包平铺文件：

| 包 | 职责 |
|---|---|
| `domain.model` | 共享业务模型（`User`、`Product`、`ElectronicProduct`） |
| `domain.payment` | 支付领域接口与实现（`Payable`、`Refundable`、`Payment`、`AliPayment`、`WeChatPayment`） |
| `presentation` | 可运行的控制台入口与用户管理程序 |
| `practice.basic` | 语法基础练习 |
| `practice.oop` | 面向对象练习 |
| `practice.api` | 常用 API 练习 |
| `practice.collection.{list,set,map}` | 集合练习，按 List / Set / Map 分开 |
| `practice.exception` / `practice.io` | 异常处理与文件读写练习 |
| `practice.jdbc` | MySQL 连接、参数化查询和用户 CRUD 练习 |

运行单个练习（编译后直接用类名指定入口）：

```powershell
cd java-learning
mvn -q compile
java -cp target/classes com.learning.presentation.Main
```

其他无外部运行时依赖的练习同理，例如 `java -cp target/classes com.learning.practice.collection.map.HashMapUserPractice`。JDBC 需要额外加载 MySQL 驱动，见[阶段 03 操作步骤](03-MySQL与JDBC/README.md)。

测试约定：

- 测试类命名 `XxxTest`，与源码包对应；断言覆盖正常、异常、边界三类场景。
- 运行 `mvn clean test` 执行全部测试。

## 编号约定

- 阶段编号以 `learning-roadmap.md` 为唯一标准：`00`—`08` 对应九个阶段目录。
- 每个阶段目录只放该阶段内容；章节 README 标题、验收口径与里程碑引用须与路线一致。
- `project/milestones/里程碑.md` 中的 `M0`—`M8` 与阶段 `00`—`08` 一一对应。

## 当前进度

- 阶段 00 环境与开发工具：已完成，`java-learning/` 为可构建的 Maven 项目（Java 17）。
- 阶段 01、02：已有面向对象、集合、异常与文件 IO 等练习，阶段验收仍待补。
- 当前学习：[阶段 03 MySQL 与 JDBC](03-MySQL与JDBC/README.md)，先完成分课 SQL，再练 JDBC，暂未验收。
- 详细状态、证据与待解决问题见[学习进度](progress.md)。

## 完成标准

“看过”不等于“掌握”。每个重要知识点应尽量做到：能解释、能独立练习、能用于项目、能处理常见错误，并通过阶段验收。
