-- 01：创建课程专用库；确认当前库名和字符集。
CREATE DATABASE IF NOT EXISTS java_learning
    DEFAULT CHARACTER SET utf8mb4
    DEFAULT COLLATE utf8mb4_0900_ai_ci;
USE java_learning;
SELECT DATABASE() AS current_database;
SHOW CREATE DATABASE java_learning;
