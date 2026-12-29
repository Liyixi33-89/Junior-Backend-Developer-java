package com.learning.domain.model;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class UserTest {

    @Test
    @DisplayName("同一 id 的不同对象相等")
    void usersWithSameIdAreEqual() {
        User a = new User(1, "张三");
        User b = new User(1, "李四");

        assertEquals(a, b);
        assertTrue(a.equals(b));
    }

    @Test
    @DisplayName("equals 相等时 hashCode 必须相等")
    void equalUsersHaveSameHashCode() {
        User a = new User(1, "张三");
        User b = new User(1, "李四");

        assertEquals(a.hashCode(), b.hashCode());
    }

    @Test
    @DisplayName("id 不同则不相等")
    void usersWithDifferentIdAreNotEqual() {
        User a = new User(1, "张三");
        User b = new User(2, "张三");

        assertNotEquals(a, b);
    }

    @Test
    @DisplayName("与自身、null 和无关类型比较的边界")
    void equalityBoundaries() {
        User a = new User(1, "张三");

        assertEquals(a, a);
        assertNotEquals(a, null);
        assertNotEquals(a, "not a user");
    }
}