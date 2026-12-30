package com.learning.practice.exception;

/**
 * 主动 throw IllegalArgumentException 完成用户年龄校验，并在 main 中捕获处理。
 */
public class UserAgeValidationPractice {

    public static void checkAge(int age) {
        if (age < 0) {
            throw new IllegalArgumentException("年龄不能小于0");
        }
        if (age > 150) {
            throw new IllegalArgumentException("年龄不能大于150");
        }
        System.out.println("年龄合法：" + age);
    }

    public static void main(String[] args) {
        System.out.println("========== 用户年龄校验 ==========");
        System.out.println();

        int[] testAges = {18, -5, 200};
        for (int age : testAges) {
            try {
                checkAge(age);
            } catch (IllegalArgumentException e) {
                System.out.println("年龄校验失败：" + e.getMessage());
            }
        }
    }
}
