package com.learning;

/**
 * 支付系统练习：抽象类 + 接口 + 默认方法 + 静态方法 + 多态。
 */
public class PaymentPractice {

    public static void main(String[] args) {
        WeChatPayment weChat = new WeChatPayment();
        AliPayment ali = new AliPayment();

        Payment[] payments = { weChat, ali };
        double[] amounts = { 100.0, 200.0 };

        System.out.println("========== 支付系统 ==========");
        System.out.println();

        int index = 0;
        for (Payment payment : payments) {
            double amount = amounts[index++];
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
                refundable.refund(50.0);
            } else {
                System.out.println(payment.getPaymentName() + "不支持退款");
            }
        }

        System.out.println();
        System.out.println("========== 金额校验 ==========");
        System.out.println();
        System.out.println("金额是否合法：" + Payable.isValidAmount(100.0));

        double[] testAmounts = {
                100.0,
                0.0,
                -10.0,
                Double.NaN,
                Double.POSITIVE_INFINITY
        };

        for (double amount : testAmounts) {
            System.out.println(
                    amount + " 是否合法：" + Payable.isValidAmount(amount)
            );
        }
    }
}
