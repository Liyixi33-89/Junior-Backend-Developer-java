USE java_learning;

-- 05：ORDER BY 排序练习

-- 1. 查询所有用户，按照年龄从小到大排序。
SELECT id, username, age, email FROM users
ORDER BY age ASC;

-- 2. 查询所有用户，按照年龄从大到小排序。
SELECT id, username, age, email FROM users
ORDER BY age DESC;

-- 3. 查询所有用户，先按照年龄降序，
--    年龄相同时按照 id 升序排序。
SELECT id, username, age, email FROM users
ORDER BY age DESC, id ASC;
