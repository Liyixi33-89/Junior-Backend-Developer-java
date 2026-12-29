package com.learning.practice.exception;

/**
 * 自定义异常练习：校验用户年龄。
 *
 * <p>年龄小于 0 或大于 150 时，抛出 InvalidUserAgeException；
 * 年龄合法时，输出年龄。</p>
 */
public class CustomExceptionPractice {

    /**
     * 校验年龄是否合法。
     *
     * @param age 要校验的年龄
     * @throws InvalidUserAgeException 年龄小于 0 或大于 150 时抛出
     */
    public static void checkAge(int age) {
        if (age < 0) {
            throw new InvalidUserAgeException("年龄不能小于0");
        }
        if (age > 150) {
            throw new InvalidUserAgeException("年龄不能大于150");
        }
        System.out.println("年龄合法：" + age);
    }

    public static void main(String[] args) {
        int[] ages = {18, -5, 200};

        for (int age : ages) {
            try {
                checkAge(age);
            } catch (InvalidUserAgeException e) {
                System.out.println("年龄校验失败：" + e.getMessage());
            }
        }
    }
}
