USE java_learning_stage03;

-- 03：用唯一业务键标识初始数据；重跑时保留已有行，不覆盖修改。
START TRANSACTION;
INSERT INTO roles (code, display_name)
VALUES ('admin', '管理员'), ('member', '普通成员'), ('guest', '访客')
ON DUPLICATE KEY UPDATE code = roles.code;

-- 通过角色编码查 ID，不假设自增值永远从 1 开始。
INSERT INTO users (username, display_name, role_id)
VALUES ('alice', '爱丽丝', (SELECT id FROM roles WHERE code = 'admin')),
       ('bob', '鲍勃', (SELECT id FROM roles WHERE code = 'member')),
       ('carol', '卡萝尔', (SELECT id FROM roles WHERE code = 'member')),
       ('dave', '戴夫', NULL)
ON DUPLICATE KEY UPDATE username = users.username;
COMMIT;

SELECT code, display_name FROM roles ORDER BY code;
SELECT username, display_name FROM users ORDER BY username;
