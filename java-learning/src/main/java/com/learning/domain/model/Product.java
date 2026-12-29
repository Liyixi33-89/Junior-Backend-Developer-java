package com.learning.domain.model;

/**
 * 商品：封装编号、名称、价格三个属性，所有写入入口都做校验。
 */
public class Product {

    private int id;
    private String name;
    private double price;

    /** 无参构造：使用合法的默认值，保证对象创建出来就满足条件。 */
    public Product() {
        this(1, "未命名商品", 0.0);
    }

    /** 只有名称的构造：id 和 price 使用默认值。 */
    public Product(String name) {
        this(1, name, 0.0);
    }

    /** 完整构造：通过 setter 复用校验逻辑，避免重复判断。 */
    public Product(int id, String name, double price) {
        setId(id);
        setName(name);
        setPrice(price);
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        if (id <= 0) {
            throw new IllegalArgumentException("id 必须大于 0，当前值：" + id);
        }
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("name 不能为空或纯空格");
        }
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        if (price < 0 || !Double.isFinite(price)) {
            throw new IllegalArgumentException(
                    "price 必须是大于或等于 0 的有限数值，当前值：" + price
            );
        }

        this.price = price;
    }

    /** 输出商品信息 */
    public void showInfo() {
        System.out.println("商品编号：" + id);
        System.out.println("商品名称：" + name);
        System.out.println("商品价格：" + price);
    }
}
