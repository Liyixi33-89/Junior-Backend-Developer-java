USE java_learning;

-- 06：LIMIT 分页练习

-- 1. LIMIT 2：查询前两条。
SELECT id, username, age, email FROM users
ORDER BY id ASC
LIMIT 2;

-- 2. LIMIT 2 OFFSET 2：跳过两条，再查询两条。
SELECT id, username, age, email FROM users
ORDER BY id ASC
LIMIT 2 OFFSET 2;

-- 3. LIMIT 2, 2：另一种分页写法（跳过 2 条，查询 2 条）。
SELECT id, username, age, email FROM users
ORDER BY id ASC
LIMIT 2, 2;

-- 4. 分页偏移量 = (页码 - 1) * 每页条数。
--    例如第 2 页、每页 2 条：偏移量 = (2 - 1) * 2 = 2。
SELECT id, username, age, email FROM users
ORDER BY id ASC
LIMIT 2 OFFSET 2;
