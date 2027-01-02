USE java_learning_stage03;

-- 06：对比 INNER JOIN 和 LEFT JOIN；思考哪条查询保留没有角色的 dave。
SELECT u.username, r.code AS role_code
FROM users AS u INNER JOIN roles AS r ON u.role_id = r.id
ORDER BY u.username;

SELECT u.username, r.code AS role_code
FROM users AS u LEFT JOIN roles AS r ON u.role_id = r.id
ORDER BY u.username;

-- COUNT(u.id) 不统计 LEFT JOIN 产生的 NULL，因而保留人数为 0 的 guest。
SELECT r.code, COUNT(u.id) AS user_count
FROM roles AS r LEFT JOIN users AS u ON u.role_id = r.id
GROUP BY r.id, r.code
ORDER BY r.code;

SELECT r.code, COUNT(u.id) AS user_count
FROM roles AS r LEFT JOIN users AS u ON u.role_id = r.id
GROUP BY r.id, r.code
HAVING COUNT(u.id) >= 2
ORDER BY user_count DESC, r.code;
