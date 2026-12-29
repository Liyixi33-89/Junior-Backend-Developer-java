package com.learning.practice.api;

import java.util.Arrays;

/**
 * Arrays 工具类练习：价格排序、二分查找、复制与内容比较。
 */
public class ArraysProductPractice {

    public static void main(String[] args) {
        // 1. 创建商品价格数组
        double[] prices = { 199.0, 59.9, 399.0, 129.0, 89.9 };

        // 2. 输出原始价格
        System.out.println("原始价格：" + Arrays.toString(prices));

        // 3. 按升序排序（直接修改原数组）
        Arrays.sort(prices);

        // 4. 输出排序后的价格
        System.out.println("排序后价格：" + Arrays.toString(prices));

        // 5. 查找 129.0 的下标（二分查找要求数组已排序）
        int index = Arrays.binarySearch(prices, 129.0);
        System.out.println("129.0 所在下标：" + index);

        // 6. 复制价格数组
        double[] copiedPrices = Arrays.copyOf(prices, prices.length);
        System.out.println("复制后的价格：" + Arrays.toString(copiedPrices));

        // 7. 比较两个数组内容是否相同
        boolean same = Arrays.equals(prices, copiedPrices);
        System.out.println("两个数组是否相同：" + same);
    }
}
