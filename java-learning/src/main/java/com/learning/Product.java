package com.learning;

/**
 * 商品：封装编号、名称、价格三个属性，并提供展示方法。
 */
public class Product {

    private int id;
    private String name;
    private double price;

    public Product(int id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    /** 输出商品信息 */
    public void showInfo() {
        System.out.println("商品编号：" + id);
        System.out.println("商品名称：" + name);
        System.out.println("商品价格：" + price);
    }
}
