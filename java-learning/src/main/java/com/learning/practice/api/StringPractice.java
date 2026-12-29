package com.learning.practice.api;

/**
 * String 常用方法练习：trim、toLowerCase、equals、StringBuilder、isEmpty/isBlank。
 */
public class StringPractice {

    public static void main(String[] args) {
        // 1. 去除首尾空格并转换为小写
        String rawUsername = "  Admin  ";
        String username = rawUsername.trim().toLowerCase();

        // 2. 使用 equals() 判断是否为 "admin"
        boolean isAdmin = username.equals("admin");

        // 3. 将邮箱转换为小写
        String email = "ADMIN@EXAMPLE.COM".toLowerCase();

        // 4. 使用 StringBuilder 拼接用户信息
        StringBuilder info = new StringBuilder();
        info.append("用户：").append(username)
                .append("，邮箱：").append(email);

        // 5. 使用 isEmpty() 和 isBlank() 判断空白字符串
        String blankText = "   ";

        System.out.println("用户名：" + username);
        System.out.println("是否为管理员用户名：" + isAdmin);
        System.out.println(info.toString());
        System.out.println("空白字符串是否为空：" + blankText.isEmpty());
        System.out.println("空白字符串是否只包含空白：" + blankText.isBlank());
    }
}
