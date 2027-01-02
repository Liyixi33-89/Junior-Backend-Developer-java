USE java_learning;

-- 03：users 表增删改查。

-- 1. INSERT：插入赵六、张三、李四、王五
INSERT INTO users (username, age, email) VALUES
    ('赵六', 30, 'zhaoliu@example.com'),
    ('张三', 22, 'zhangsan@example.com'),
    ('李四', 25, 'lisi@example.com'),
    ('王五', 28, 'wangwu@example.com');

-- 2. SELECT：查询全部用户
SELECT id, username, age, email FROM users;

-- 3. SELECT + WHERE：查询年龄大于 25 的用户
SELECT id, username, age, email FROM users WHERE age > 25;

-- 4. UPDATE：修改李四的邮箱
UPDATE users SET email = 'lisi_new@example.com' WHERE username = '李四';

-- 5. UPDATE：修改张三的年龄
UPDATE users SET age = 23 WHERE username = '张三';

-- 6. DELETE：删除王五
DELETE FROM users WHERE username = '王五';

-- 7. SELECT：最后查询剩余用户
SELECT id, username, age, email FROM users;
