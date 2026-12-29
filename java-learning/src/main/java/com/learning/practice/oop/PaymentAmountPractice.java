package com.learning.practice.oop;

import java.math.BigDecimal;

/**
 * 支付金额模型小任务：BigDecimal 计算、compareTo 校验与 scale 校验。
 * 本练习只做计算与校验，暂不修改已有的支付类。
 */
public class PaymentAmountPractice {

    public static void main(String[] args) {
        // 任务 1：定义订单金额（字符串构造，不使用 double）
        BigDecimal price = new BigDecimal("199.99");
        BigDecimal discount = new BigDecimal("30.00");

        // 任务 2：计算实际支付金额
        BigDecimal amount = price.subtract(discount);

        // 任务 3：使用 compareTo() 校验金额大于 0（已排除 <= 0 的情况）
        boolean isValidAmount = amount.compareTo(BigDecimal.ZERO) > 0;

        // 任务 4：校验当前表示的 scale 是否为 2（人民币支付本次业务约束）。
        // 注意：scale() 检查的是"表示精度"，不是数值本身能否精确到两位小数：
        // "100.00" → 2，"100.0" → 1，"100" → 0。
        // 若业务要求统一成两位小数，可用 amount.setScale(2, RoundingMode.UNNECESSARY)
        // 做无舍入规范化：能转则得到两位，不能则抛 ArithmeticException。
        boolean hasTwoDecimals = amount.scale() == 2;

        // 任务 5：输出计算结果
        System.out.println("订单原价：" + price);
        System.out.println("优惠金额：" + discount);
        System.out.println("实际支付金额：" + amount);
        System.out.println("支付金额是否合法：" + isValidAmount);
        System.out.println("金额是否为两位小数：" + hasTwoDecimals);
    }
}
