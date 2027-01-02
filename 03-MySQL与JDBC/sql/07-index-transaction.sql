USE java_learning_stage03;

-- 07：观察复合索引；对比按前导列 role_id 和仅按 display_name 查找。
SHOW INDEX FROM users;
SET @member_role_id = (SELECT id FROM roles WHERE code = 'member');
EXPLAIN SELECT username FROM users WHERE role_id = @member_role_id ORDER BY display_name;
EXPLAIN SELECT username FROM users WHERE display_name = '鲍勃';
-- 小表可能选择全表扫描；记录 possible_keys 和 key，不要求强制使用索引。

-- 两次修改放进同一个事务：提交会保留两项，本课使用 ROLLBACK 撤销两项。
SELECT username, display_name FROM users WHERE username IN ('alice', 'carol') ORDER BY username;
START TRANSACTION;
UPDATE users SET display_name = '爱丽丝（事务演示）' WHERE username = 'alice';
UPDATE users SET display_name = '卡萝尔（事务演示）' WHERE username = 'carol';
SELECT username, display_name FROM users WHERE username IN ('alice', 'carol') ORDER BY username;
ROLLBACK;
SELECT username, display_name FROM users WHERE username IN ('alice', 'carol') ORDER BY username;
