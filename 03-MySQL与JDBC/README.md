# 03｜MySQL 与 JDBC

## 必学
- 数据库、表、行、列、主键和关系
- SQL：SELECT、INSERT、UPDATE、DELETE；WHERE、ORDER BY、GROUP BY、HAVING、JOIN、聚合函数
- 分页、约束、索引基础、事务 ACID 概念
- JDBC 连接、PreparedStatement、ResultSet、资源关闭

## 选学
- EXPLAIN 深入、锁机制深入、存储过程、数据库调优

## SQL 课时：从控制台用户管理到关系表

本阶段用 `users` 和 `roles` 练习一对多关系：用户可没有角色，同一角色可分给多个用户。前置知识是 Java 类与对象、异常处理及 `try-with-resources`。

| 课时 | 学习任务 | 初始数据上的预期结果（不是验收记录） |
|---|---|---|
| [01 建库](sql/01-create-database.sql) | 建立课程专用库，查看当前数据库和字符集 | `java_learning_stage03`、`utf8mb4` |
| [02 建表](sql/02-create-tables.sql) | 指出主键、唯一键、可空外键和一对多关系 | 两张 InnoDB 表；`users.role_id` 引用 `roles.id` |
| [03 初始化](sql/03-insert-data.sql) | 先插角色再插用户；重跑，观察为什么不会重复插入 | 3 个角色、4 个用户；已有的练习行不会被覆盖 |
| [04 基础查询](sql/04-select-query.sql) | 使用 `WHERE`、`IS NULL`、`ORDER BY` 与 `LIMIT/OFFSET` | 查到 `alice`；未分配角色的是 `dave`；两页各两行 |
| [05 修改与删除](sql/05-update-delete.sql) | 修改前先查询，核对影响行数，并在事务结束后复查 | 修改、删除各影响 1 行；回滚后 `bob` 名称恢复，`dave` 仍在 |
| [06 进阶查询](sql/06-advanced-query.sql) | 比较两种 `JOIN`，用 `GROUP BY`、`COUNT`、`HAVING` 统计人数 | `LEFT JOIN` 保留 `dave`；`guest` 为 0 人；只有 `member` 至少 2 人 |
| [07 索引与事务](sql/07-index-transaction.sql) | 比较两个 `EXPLAIN`；观察同一事务内的两项修改 | 能指出候选索引和实际索引；两项修改在回滚后均恢复 |

### 在 Windows MySQL 命令行运行

用有建库、建表及写入权限的账号做初始化。只在本机课程专用库运行；如果已经有同名库，先确认它是本课程的练习库，不要把脚本导入其他项目。脚本不删除库或表，也不会修改已有的表定义（已有结构不一致时，先核对再继续）。

在仓库根目录打开 PowerShell，再启动 MySQL。若之前从别的位置打开了 MySQL 黑色窗口，先用 `exit` 退出，再按此步骤启动，确保 `SOURCE` 能找到相对路径。

```powershell
Set-Location '.\03-MySQL与JDBC'
mysql --default-character-set=utf8mb4 -h 127.0.0.1 -u '你的建库账号' -p
```

把 `你的建库账号` 换成实际账号。登录后，在 `mysql>` 里逐条运行，先检查本课输出和报错再进入下一课：

```sql
SOURCE sql/01-create-database.sql
SOURCE sql/02-create-tables.sql
SOURCE sql/03-insert-data.sql
SOURCE sql/04-select-query.sql
SOURCE sql/05-update-delete.sql
SOURCE sql/06-advanced-query.sql
SOURCE sql/07-index-transaction.sql
```

遇到错误先停止，不要跳到下一课；如果事务仍在进行，先执行 `ROLLBACK;`。05、07 的数据改动默认回滚；回滚不保证回收已经分配的自增编号。第 07 课无需改动索引，观察第 02 课创建的复合索引即可；小表选择全表扫描也是正常结果。

## JDBC：沿用已有 Maven 工程

先完成 SQL 01–03，再使用 IDE 或 PowerShell 按顺序运行三个入口。建议使用非 `root` 的练习账户，由管理员授予该库的 `SELECT`、`INSERT`、`UPDATE`、`DELETE` 权限；JDBC 练习不需要建库权限。不要将密码写入代码、命令参数、Git 或学习记录。

在仓库根目录打开 PowerShell 7.2 或更新版本：

```powershell
Set-Location '.\java-learning'
$env:JDBC_USER = Read-Host 'JDBC 练习账号'
$env:JDBC_PASSWORD = Read-Host 'JDBC 练习密码' -MaskInput
# 默认连接 jdbc:mysql://127.0.0.1:3306/java_learning_stage03；非默认端口可用 JDBC_URL 指定。
mvn compile org.apache.maven.plugins:maven-dependency-plugin:3.9.0:copy-dependencies '-DincludeScope=runtime'
```

Maven 成功后再运行；在 IDE 中执行时，分别在运行配置中设置环境变量（不要共享含密码的配置）：

```powershell
$cp = 'target/classes;target/dependency/*'
java -cp $cp com.learning.practice.jdbc.JdbcConnectionPractice
java -cp $cp com.learning.practice.jdbc.JdbcQueryPractice alice
java -cp $cp com.learning.practice.jdbc.JdbcQueryPractice missing_user
java -cp $cp com.learning.practice.jdbc.JdbcUserCrudPractice
Remove-Item Env:JDBC_PASSWORD
```

- [连接练习](../java-learning/src/main/java/com/learning/practice/jdbc/JdbcConnectionPractice.java)：预期显示课程库名；试一次缺少环境变量，观察报错。
- [查询练习](../java-learning/src/main/java/com/learning/practice/jdbc/JdbcQueryPractice.java)：应查到 `alice`，对不存在的用户名提示未找到。独立练习：增加按角色编码查询用户列表的入口，不拼接输入到 SQL。
- [CRUD 练习](../java-learning/src/main/java/com/learning/practice/jdbc/JdbcUserCrudPractice.java)：验证新增、查询、修改、删除，最终回滚；不改已有用户。独立练习：在原控制台程序接入 JDBC 并区分提交与回滚，不能把此回滚演示当作持久化完成。

## 实践验收与 Git 记录

- [ ] 独立复现两张表及其关系；给出 04–07 的查询、改删和回滚结果。
- [ ] 能解释参数绑定、影响行数、自动关资源、索引与事务；能验证正常查询、不存在用户、重复用户名和不存在角色的外键约束。
- [ ] 原控制台用户管理接入 JDBC：提交新增或修改后，退出并重启程序仍能读到数据；验证一次回滚没有留下修改。
- [ ] 在 [学习进度](../progress.md) 中记录日期、命令与实际结果、遗留问题；检查 Git 暂存区不含凭据或真实数据后再提交。练习代码存在或 Maven 测试通过，不等于个人通过阶段验收。

## 关联里程碑
M3（v0.4）：MySQL 表结构、JDBC 持久化 → 见[项目里程碑](../project/milestones/里程碑.md)。
