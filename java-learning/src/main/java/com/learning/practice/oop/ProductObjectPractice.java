package com.learning.practice.oop;

import com.learning.domain.model.Product;

/**
 * 演示三种构造方法、Getter/Setter，以及非法价格被拒绝后原值保持不变。
 */
public class ProductObjectPractice {

    public static void main(String[] args) {
        Product p1 = new Product();
        Product p2 = new Product("无线鼠标");
        Product p3 = new Product(1001, "机械键盘", 299.0);

        System.out.println("========== 三种构造方法 ==========");
        System.out.println("无参构造：" + info(p1));
        System.out.println("单参构造：" + info(p2));
        System.out.println("三参构造：" + info(p3));

        System.out.println();
        System.out.println("========== 修改价格 ==========");
        System.out.println("修改前价格：" + p3.getPrice());

        p3.setPrice(199.0);
        System.out.println("修改后价格：" + p3.getPrice());

        double illegalPrice = -50.0;
        System.out.println("尝试设置负数价格：" + illegalPrice);
        try {
            p3.setPrice(illegalPrice);
        } catch (IllegalArgumentException e) {
            System.out.println("非法修改被拒绝：" + e.getMessage());
        }
        System.out.println("再次输出价格：" + p3.getPrice());
    }

    /** 用 Getter 拼接商品信息，避免直接访问 private 字段。 */
    private static String info(Product product) {
        return "商品编号=" + product.getId()
                + ", 商品名称=" + product.getName()
                + ", 商品价格=" + product.getPrice();
    }
}
