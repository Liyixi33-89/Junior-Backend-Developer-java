package com.learning.domain.payment;

import java.math.BigDecimal;

/**
 * 支付宝支付：继承 Payment，不支持退款。
 */
public class AliPayment extends Payment {

    public AliPayment() {
        super("支付宝");
    }

    @Override
    public void pay(BigDecimal amount) {
        if (!Payable.isValidAmount(amount)) {
            throw new IllegalArgumentException("支付金额不合法");
        }
        printPaymentInfo(amount); // 复用父类统一输出支付方式与金额
        printReceipt(amount);     // 调用 Payable 接口的默认方法
    }
}
