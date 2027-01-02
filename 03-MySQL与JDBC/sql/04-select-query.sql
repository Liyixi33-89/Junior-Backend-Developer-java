USE java_learning_stage03;

-- 04：练习列选择、精确匹配、NULL、排序与分页。
SELECT id, username, display_name FROM users WHERE username = 'alice';
SELECT username FROM users WHERE role_id IS NULL ORDER BY username;

-- 使用唯一键排序，使翻页顺序确定。比较第一页与第二页。
SELECT username FROM users ORDER BY username LIMIT 2 OFFSET 0;
SELECT username FROM users ORDER BY username LIMIT 2 OFFSET 2;
