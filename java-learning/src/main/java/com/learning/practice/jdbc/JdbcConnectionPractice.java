package com.learning.practice.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/** 第一步：使用环境变量提供凭据，并确认连接到了课程库。 */
public class JdbcConnectionPractice {

    private static final String DATABASE = "java_learning_stage03";
    private static final String DEFAULT_URL = "jdbc:mysql://127.0.0.1:3306/" + DATABASE;

    public static void main(String[] args) throws SQLException {
        try (Connection connection = openConnection()) {
            System.out.println("连接成功，当前数据库：" + connection.getCatalog());
        }
    }

    static Connection openConnection() throws SQLException {
        String url = System.getenv("JDBC_URL");
        Connection connection = DriverManager.getConnection(
                url == null || url.isBlank() ? DEFAULT_URL : url,
                requiredEnv("JDBC_USER"), requiredEnv("JDBC_PASSWORD"));
        try {
            if (!DATABASE.equals(connection.getCatalog())) {
                throw new SQLException("请选择课程专用数据库 " + DATABASE);
            }
            return connection;
        } catch (SQLException error) {
            try {
                connection.close();
            } catch (SQLException closeError) {
                error.addSuppressed(closeError);
            }
            throw error;
        }
    }

    private static String requiredEnv(String name) {
        String value = System.getenv(name);
        if (value == null || value.isBlank()) {
            throw new IllegalStateException("请设置环境变量 " + name);
        }
        return value;
    }
}
