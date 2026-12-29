package com.learning.practice.api;

import java.math.BigDecimal;

/**
 * BigDecimal 练习：精确计算商品折扣与优惠金额。
 */
public class BigDecimalPractice {

    public static void main(String[] args) {
        // 2. 原价（用字符串构造，避免 double 精度误差）
        BigDecimal price = new BigDecimal("199.00");

        // 3. 折扣
        BigDecimal discount = new BigDecimal("0.85");

        // 4. 计算折后价格
        BigDecimal finalPrice = price.multiply(discount);

        // 5. 计算优惠金额
        BigDecimal saving = price.subtract(finalPrice);

        // 6. 输出
        System.out.println("商品原价：" + price);
        System.out.println("商品折扣：" + discount);
        System.out.println("折后价格：" + finalPrice);
        System.out.println("优惠金额：" + saving);
    }
}
