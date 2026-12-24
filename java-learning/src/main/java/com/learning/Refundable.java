package com.learning;

/**
 * 可退款接口：只有具备退款能力的支付方式才实现它。
 */
public interface Refundable {

    void refund(double amount);
}
