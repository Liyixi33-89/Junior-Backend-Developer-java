package com.learning;

/**
 * 可支付接口：定义支付能力、默认凭证输出与金额校验工具。
 */
public interface Payable {

    /** 支付抽象方法，由实现类提供具体支付逻辑。 */
    void pay(double amount);

    /** 默认方法：打印支付凭证，实现类可直接复用。 */
    default void printReceipt(double amount) {
        System.out.println("支付成功，金额：" + amount);
    }

    /** 静态方法：校验金额是否大于 0 且为有限数值。 */
    static boolean isValidAmount(double amount) {
        return amount > 0 && Double.isFinite(amount);
    }
}
