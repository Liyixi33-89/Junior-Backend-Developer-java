package com.learning.practice.api;

/**
 * 包装类练习：字符串转数字、自动装箱/拆箱、null 判空。
 */
public class WrapperPractice {

    public static void main(String[] args) {
        // 1. String 类型变量
        String ageText = "25";

        // 2. 使用 Integer.parseInt() 转换为 int
        int parsedAge = Integer.parseInt(ageText);

        // 3. Integer 类型变量接收转换结果（自动装箱：int → Integer）
        Integer userAge = parsedAge;

        // 4. 自动拆箱为 int（Integer → int），再计算明年年龄
        int ageValue = userAge;
        int nextAge = ageValue + 1;

        // 5. 输出用户年龄和下一年的年龄
        System.out.println("用户年龄：" + userAge);
        System.out.println("明年年龄：" + nextAge);

        // 6. null 的 Integer：先判空，避免自动拆箱时抛出 NullPointerException
        Integer missingAge = null;
        if (missingAge != null) {
            System.out.println("填写年龄：" + missingAge);
        } else {
            System.out.println("未填写年龄");
        }
    }
}
