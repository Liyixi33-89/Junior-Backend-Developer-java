# 02｜集合、异常与 IO

## 必学
- 集合框架：List、Set、Map 的常用实现与选择
- 集合遍历：for-each、Iterator、entrySet；遍历中删除元素的注意点
- equals / hashCode 契约：自定义对象作为 Set 元素、Map Key 的前提
- HashMap 基础：put/get/remove、扩容与查找的基本原理
- 泛型：泛型类/方法、通配符基础
- 异常处理：异常体系、try-catch-finally、try-with-resources、自定义异常
- 文件 IO：文件读写、字符流与字节流、资源关闭
- 日期时间 API：LocalDate、LocalDateTime、格式化与解析

## 选学
- NIO 深入、序列化机制细节、集合性能对比

## 实践验收
程序重启后数据仍可读取；能处理文件不存在、输入格式错误和重复数据。

## 关联里程碑
M2（v0.3）：集合优化、异常处理、文件持久化 → 见 `project/milestones/里程碑.md`

## 练习入口
- `java-learning/src/main/java/com/learning/` 下的集合类练习（List/HashSet/HashMap）