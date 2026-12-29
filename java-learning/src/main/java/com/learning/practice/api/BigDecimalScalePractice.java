package com.learning.practice.api;

import java.math.BigDecimal;
import java.math.RoundingMode;

/**
 * BigDecimal 精度与比较练习：setScale、compareTo/equals、带舍入的除法。
 */
public class BigDecimalScalePractice {

    public static void main(String[] args) {
        // 1. 商品价格
        BigDecimal price = new BigDecimal("199.99");

        // 2. 优惠金额
        BigDecimal discount = new BigDecimal("30.00");

        // 3. 计算优惠后的金额
        BigDecimal afterDiscount = price.subtract(discount);

        // 4. 保留两位小数（四舍五入）
        BigDecimal finalAmount = afterDiscount.setScale(2, RoundingMode.HALF_UP);

        // 5. 创建两个数值相同但精度不同的 BigDecimal
        BigDecimal a = new BigDecimal("100.00");
        BigDecimal b = new BigDecimal("100.0");

        // 6. 分别用 compareTo 和 equals 比较
        int compareResult = a.compareTo(b);
        boolean equalsResult = a.equals(b);

        // 7. 计算 10 / 3，保留两位小数，HALF_UP
        BigDecimal quotient = new BigDecimal("10")
                .divide(new BigDecimal("3"), 2, RoundingMode.HALF_UP);

        System.out.println("优惠后金额：" + finalAmount);
        System.out.println("compareTo 比较结果：" + compareResult);
        System.out.println("equals 比较结果：" + equalsResult);
        System.out.println("10 除以 3：" + quotient);
    }
}
