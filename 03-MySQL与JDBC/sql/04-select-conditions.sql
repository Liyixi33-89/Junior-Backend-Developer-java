USE java_learning;

-- 04：WHERE 多条件查询练习

-- 1. AND：查询年龄大于等于 23 岁，并且邮箱不为空的用户。
SELECT id, username, age, email FROM users
WHERE age >= 23 AND email IS NOT NULL;

-- 2. OR：查询年龄小于 24 岁，或者年龄大于 28 岁的用户。
SELECT id, username, age, email FROM users
WHERE age < 24 OR age > 28;

-- 3. IN：查询年龄为 23 岁、25 岁的用户。
SELECT id, username, age, email FROM users
WHERE age IN (23, 25);

-- 4. LIKE：查询用户名以「李」开头的用户。
SELECT id, username, age, email FROM users
WHERE username LIKE '李%';
