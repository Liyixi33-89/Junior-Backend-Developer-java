package com.learning.domain.model;

/**
 * 电子商品：继承 Product，增加保修期属性。
 */
public class ElectronicProduct extends Product {

    private int warrantyMonths;

    public ElectronicProduct(int id, String name, double price, int warrantyMonths) {
        super(id, name, price);
        setWarrantyMonths(warrantyMonths); // 复用 setter 的校验逻辑
    }

    public int getWarrantyMonths() {
        return warrantyMonths;
    }

    public void setWarrantyMonths(int warrantyMonths) {
        if (warrantyMonths < 0) {
            throw new IllegalArgumentException("保修期不能小于 0，当前值：" + warrantyMonths);
        }
        this.warrantyMonths = warrantyMonths;
    }

    @Override
    public void showInfo() {
        super.showInfo();
        System.out.println("保修期：" + warrantyMonths + " 个月");
    }
}
