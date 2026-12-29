package com.learning.practice.oop;

import com.learning.domain.payment.AliPayment;
import com.learning.domain.payment.Payable;
import com.learning.domain.payment.Payment;
import com.learning.domain.payment.Refundable;
import com.learning.domain.payment.WeChatPayment;

import java.math.BigDecimal;

/**
 * 支付系统练习：BigDecimal 金额 + 抽象类 + 接口 + 默认方法 + 静态方法 + 多态。
 */
public class PaymentPractice {

    public static void main(String[] args) {
        WeChatPayment weChat = new WeChatPayment();
        AliPayment ali = new AliPayment();

        Payment[] payments = { weChat, ali };
        BigDecimal[] amounts = {
                new BigDecimal("100.00"),
                new BigDecimal("200.00")
        };

        System.out.println("========== 支付系统 ==========");
        System.out.println();

        int index = 0;
        for (Payment payment : payments) {
            BigDecimal amount = amounts[index++];
            payment.pay(amount);
            System.out.println();

            if (index < payments.length) {
                System.out.println("----------------------------");
                System.out.println();
            }
        }

        System.out.println("========== 退款测试 ==========");
        System.out.println();

        for (Payment payment : payments) {
            // 判断当前支付对象是否支持退款（用接口判断能力，而不是判断具体类名）
            if (payment instanceof Refundable) {
                Refundable refundable = (Refundable) payment;
                refundable.refund(new BigDecimal("50.00"));
            } else {
                System.out.println(payment.getPaymentName() + "不支持退款");
            }
        }

        System.out.println();
        System.out.println("========== 金额校验 ==========");
        System.out.println();
        System.out.println("金额是否合法：" + Payable.isValidAmount(new BigDecimal("100.00")));

        BigDecimal[] testAmounts = {
                new BigDecimal("100.00"),
                new BigDecimal("0.00"),
                new BigDecimal("-10.00"),
                null
        };

        for (BigDecimal amount : testAmounts) {
            System.out.println(
                    amount + " 是否合法：" + Payable.isValidAmount(amount)
            );
        }
    }
}
