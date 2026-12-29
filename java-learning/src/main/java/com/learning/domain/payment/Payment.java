package com.learning.domain.payment;

import java.math.BigDecimal;

/**
 * 支付抽象类：封装所有支付方式共有的名称与信息展示，pay 留给子类实现。
 */
public abstract class Payment implements Payable {

    private String paymentName;

    public Payment(String paymentName) {
        this.paymentName = paymentName;
    }

    public String getPaymentName() {
        return paymentName;
    }

    /** 统一输出支付方式与金额；金额合法性由 Payable.isValidAmount 校验。 */
    public void printPaymentInfo(BigDecimal amount) {
        if (!Payable.isValidAmount(amount)) {
            throw new IllegalArgumentException("支付金额不合法");
        }
        System.out.println("支付方式：" + paymentName);
        System.out.println("支付金额：" + amount);
    }

    /** 抽象类可以不实现接口方法，由子类强制实现。 */
    @Override
    public abstract void pay(BigDecimal amount);
}
