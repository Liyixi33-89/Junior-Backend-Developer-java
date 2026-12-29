package com.learning.domain.payment;

import java.math.BigDecimal;

/**
 * 微信支付：继承 Payment，并具备退款能力。
 */
public class WeChatPayment extends Payment implements Refundable {

    public WeChatPayment() {
        super("微信支付");
    }

    @Override
    public void pay(BigDecimal amount) {
        if (!Payable.isValidAmount(amount)) {
            throw new IllegalArgumentException("支付金额不合法");
        }
        printPaymentInfo(amount); // 复用父类统一输出支付方式与金额
        printReceipt(amount);     // 调用 Payable 接口的默认方法
    }

    @Override
    public void refund(BigDecimal amount) {
        if (!Payable.isValidAmount(amount)) {
            throw new IllegalArgumentException("退款金额不合法");
        }
        System.out.println("微信退款：" + amount);
    }
}
