package com.learning.practice.oop;

import com.learning.domain.model.Product;
import com.learning.domain.model.ElectronicProduct;

/**
 * 多态练习：父类数组存放不同子类对象，用 instanceof 保护向下转型。
 */
public class ProductPolymorphismPractice {

    public static void main(String[] args) {
        // 任务 1：创建商品数组
        Product[] products = new Product[3];

        // 任务 2：添加三种商品对象
        products[0] = new Product(1001, "办公椅", 499.0);
        products[1] = new ElectronicProduct(1002, "机械键盘", 299.0, 24);
        products[2] = new ElectronicProduct(1003, "无线鼠标", 99.0, 12);

        // 任务 3：增强 for 循环遍历，调用 showInfo()
        System.out.println("========== 商品列表 ==========");
        System.out.println();

        for (int i = 0; i < products.length; i++) {
            Product product = products[i];
            product.showInfo();
            System.out.println();

            // 任务 4：instanceof 判断后向下转型。
            // 这里的第二次输出专门用于演示：通过父类引用转型后能拿到子类独有属性。
            // showInfo() 里的保修期是展示信息，这里的是转型取值演示，用途不同。
            if (product instanceof ElectronicProduct) {
                ElectronicProduct electronic = (ElectronicProduct) product;
                System.out.println("电子商品保修期：" + electronic.getWarrantyMonths() + " 个月");
                System.out.println();
            }

            // 用下标判断是否为最后一个元素，比比较对象引用更直观
            if (i < products.length - 1) {
                System.out.println("----------");
                System.out.println();
            }
        }

        // 任务 5：普通商品向下转型前先用 instanceof 保护
        System.out.println("========== 类型判断测试 ==========");
        System.out.println();

        Product ordinary = products[0];
        if (ordinary instanceof ElectronicProduct) {
            ElectronicProduct electronic = (ElectronicProduct) ordinary;
            System.out.println("电子商品保修期：" + electronic.getWarrantyMonths() + " 个月");
        } else {
            System.out.println(ordinary.getName() + "不是电子商品，跳过向下转型。");
        }
    }
}
