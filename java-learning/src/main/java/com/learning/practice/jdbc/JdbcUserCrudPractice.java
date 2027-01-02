package com.learning.practice.jdbc;

import com.learning.domain.model.User;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.UUID;

/** 第三步：演示 CRUD，所有写操作只针对本次生成的练习用户名，最终回滚。 */
public class JdbcUserCrudPractice {

    public static void main(String[] args) throws SQLException {
        String username = "jdbc_" + UUID.randomUUID();
        try (Connection connection = JdbcConnectionPractice.openConnection()) {
            connection.setAutoCommit(false);
            try {
                insert(connection, username, "JDBC 练习");
                verifyName(connection, username, "JDBC 练习");

                update(connection, username, "JDBC 练习（已修改）");
                verifyName(connection, username, "JDBC 练习（已修改）");

                delete(connection, username);
                if (JdbcQueryPractice.findByUsername(connection, username).isPresent()) {
                    throw new SQLException("删除后仍查到练习用户");
                }
            } catch (SQLException | RuntimeException error) {
                try {
                    connection.rollback();
                } catch (SQLException rollbackError) {
                    error.addSuppressed(rollbackError);
                }
                throw error;
            }
            connection.rollback();
            System.out.println("CRUD 演示通过，事务已回滚。");
        }
    }

    private static void insert(Connection connection, String username, String name) throws SQLException {
        try (PreparedStatement statement = connection.prepareStatement(
                "INSERT INTO users (username, display_name) VALUES (?, ?)")) {
            statement.setString(1, username);
            statement.setString(2, name);
            requireOneRow(statement.executeUpdate());
        }
    }

    private static void update(Connection connection, String username, String name) throws SQLException {
        try (PreparedStatement statement = connection.prepareStatement(
                "UPDATE users SET display_name = ? WHERE username = ?")) {
            statement.setString(1, name);
            statement.setString(2, username);
            requireOneRow(statement.executeUpdate());
        }
    }

    private static void delete(Connection connection, String username) throws SQLException {
        try (PreparedStatement statement = connection.prepareStatement("DELETE FROM users WHERE username = ?")) {
            statement.setString(1, username);
            requireOneRow(statement.executeUpdate());
        }
    }

    private static void requireOneRow(int rows) throws SQLException {
        if (rows != 1) {
            throw new SQLException("预期影响 1 行，实际影响 " + rows + " 行");
        }
    }

    private static void verifyName(Connection connection, String username, String expected) throws SQLException {
        User user = JdbcQueryPractice.findByUsername(connection, username)
                .orElseThrow(() -> new SQLException("未找到练习用户"));
        if (!expected.equals(user.getName())) {
            throw new SQLException("查询结果与预期不符");
        }
    }
}
