package com.learning.domain.payment;

import java.math.BigDecimal;
import java.util.Objects;

/**
 * 可支付接口：定义支付能力、默认凭证输出与金额校验工具。
 */
public interface Payable {

    /** 支付抽象方法，由实现类提供具体支付逻辑。 */
    void pay(BigDecimal amount);

    /** 默认方法：打印支付凭证，实现类可直接复用。 */
    default void printReceipt(BigDecimal amount) {
        System.out.println("支付成功，金额：" + amount);
    }

    /** 静态方法：校验金额非 null 且大于 0。 */
    static boolean isValidAmount(BigDecimal amount) {
        return Objects.nonNull(amount)
                && amount.compareTo(BigDecimal.ZERO) > 0;
    }
}
