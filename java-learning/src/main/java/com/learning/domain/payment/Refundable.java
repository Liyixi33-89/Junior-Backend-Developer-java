package com.learning.domain.payment;

import java.math.BigDecimal;

/**
 * 可退款接口：只有具备退款能力的支付方式才实现它。
 */
public interface Refundable {

    void refund(BigDecimal amount);
}
