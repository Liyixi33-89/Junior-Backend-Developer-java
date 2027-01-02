USE java_learning_stage03;

-- 05：先 SELECT 确认范围，再按唯一用户名修改和删除；本课最终回滚。
SELECT username, display_name FROM users WHERE username IN ('bob', 'dave') ORDER BY username;

START TRANSACTION;
UPDATE users SET display_name = '鲍勃（演示修改）' WHERE username = 'bob';
SELECT ROW_COUNT() AS updated_rows;
DELETE FROM users WHERE username = 'dave';
SELECT ROW_COUNT() AS deleted_rows;
SELECT username, display_name FROM users WHERE username IN ('bob', 'dave') ORDER BY username;
ROLLBACK;

SELECT username, display_name FROM users WHERE username IN ('bob', 'dave') ORDER BY username;
