-- 01：创建课程专用库；确认当前库名和字符集。
CREATE DATABASE IF NOT EXISTS java_learning_stage03 DEFAULT CHARACTER SET utf8mb4;
USE java_learning_stage03;
SELECT DATABASE() AS current_database;
SHOW CREATE DATABASE java_learning_stage03;
