USE java_learning;

-- 02：创建 users 表。
CREATE TABLE IF NOT EXISTS users (
    id BIGINT NOT NULL AUTO_INCREMENT,
    username VARCHAR(50) NOT NULL,
    age INT NULL,
    email VARCHAR(100) NULL,
    PRIMARY KEY (id)
) ENGINE = InnoDB;

SHOW CREATE TABLE users;
