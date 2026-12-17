package com.learning;

/**
 * 创建对象并调用 showInfo 输出商品信息。
 */
public class ProductObjectPractice {

    public static void main(String[] args) {
        Product keyboard = new Product(1001, "机械键盘", 299.0);
        Product mouse = new Product(1002, "无线鼠标", 89.0);

        System.out.println("========== 商品信息 ==========");
        keyboard.showInfo();
        System.out.println("==============================");
        mouse.showInfo();
    }
}
