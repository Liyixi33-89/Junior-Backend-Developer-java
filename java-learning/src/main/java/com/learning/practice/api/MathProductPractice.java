package com.learning.practice.api;

/**
 * Math 工具类练习：商品折扣计算。
 */
public class MathProductPractice {

    public static void main(String[] args) {
        // 1. 商品原价
        double price = 199.0;

        // 2. 折扣
        double discount = 0.85;

        // 3. 计算折后价格
        double finalPrice = price * discount;

        // 4. 四舍五入得到整数价格
        long roundedPrice = Math.round(finalPrice);

        // 5. 比较原价与折后价格
        double higherPrice = Math.max(price, finalPrice);

        // 6. 计算差额
        double difference = Math.abs(price - finalPrice);

        System.out.println("商品原价：" + price);
        System.out.println("折后价格：" + finalPrice);
        System.out.println("四舍五入后的价格：" + roundedPrice);
        System.out.println("较高价格：" + higherPrice);
        // double 是二进制浮点，直接打印差值会出现 29.849999999999994，
        // 用 %.2f 保留两位小数，得到用户友好的 29.85
        System.out.printf("价格差额：%.2f%n", difference);
    }
}
