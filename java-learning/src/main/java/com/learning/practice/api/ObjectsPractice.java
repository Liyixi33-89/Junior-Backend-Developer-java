package com.learning.practice.api;

import java.util.Objects;

/**
 * Objects 工具类练习：空值判断、安全比较与安全转字符串。
 */
public class ObjectsPractice {

    public static void main(String[] args) {
        // 2. 定义 username = null
        String username = null;

        // 3. 定义 defaultUsername = "admin"
        String defaultUsername = "admin";

        // 4. 使用 Objects.isNull() 判断 username 是否为空
        // 5. 判断 defaultUsername 是否为空（与输出文案直接对应，无需取反）
        boolean usernameIsNull = Objects.isNull(username);

        // 6. 使用 Objects.equals() 比较两个字符串（null 安全）
        boolean sameUsername = Objects.equals(username, defaultUsername);

        // 7. 使用 Objects.toString() 获取安全的字符串结果
        String safeUsername = Objects.toString(username, "匿名用户");

        System.out.println("用户名是否为空：" + usernameIsNull);
        System.out.println("默认用户名是否为空：" + Objects.isNull(defaultUsername));
        System.out.println("用户名是否相同：" + sameUsername);
        System.out.println("安全用户名：" + safeUsername);
    }
}
