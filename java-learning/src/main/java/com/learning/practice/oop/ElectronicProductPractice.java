package com.learning.practice.oop;

import com.learning.domain.model.ElectronicProduct;

/**
 * 测试 ElectronicProduct 的构造、showInfo、Getter 与 Setter。
 */
public class ElectronicProductPractice {

    public static void main(String[] args) {
        ElectronicProduct keyboard = new ElectronicProduct(1001, "机械键盘", 299.0, 24);

        System.out.println("========== 修改前 ==========");
        keyboard.showInfo();

        int warranty = keyboard.getWarrantyMonths();
        System.out.println("当前保修期（Getter 获取）：" + warranty + " 个月");

        keyboard.setWarrantyMonths(36);

        System.out.println();
        System.out.println("========== 修改后 ==========");
        keyboard.showInfo();
    }
}
