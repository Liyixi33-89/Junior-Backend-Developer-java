package com.learning.practice.jdbc;

import com.learning.domain.model.User;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Optional;

/** 第二步：按唯一用户名查询，复用已有的 User 模型。 */
public class JdbcQueryPractice {

    public static void main(String[] args) throws SQLException {
        String username = args.length == 0 ? "alice" : args[0];
        try (Connection connection = JdbcConnectionPractice.openConnection()) {
            Optional<User> result = findByUsername(connection, username);
            if (result.isPresent()) {
                User user = result.get();
                System.out.printf("id=%d, username=%s, name=%s%n", user.getId(), username, user.getName());
            } else {
                System.out.println("未找到用户：" + username);
            }
        }
    }

    static Optional<User> findByUsername(Connection connection, String username) throws SQLException {
        String sql = "SELECT id, display_name FROM users WHERE username = ?";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, username);
            try (ResultSet rows = statement.executeQuery()) {
                return rows.next()
                        ? Optional.of(new User(rows.getInt("id"), rows.getString("display_name")))
                        : Optional.empty();
            }
        }
    }
}
