package com.learning.practice.api;

import java.util.Random;

/**
 * Random 练习：指定范围随机整数与连续随机。
 */
public class RandomPractice {

    public static void main(String[] args) {
        // 1. 创建 Random 对象
        Random random = new Random();

        // 2. 生成 1～100 的随机整数（nextInt(100) 得到 0～99，再 +1）
        int random100 = random.nextInt(100) + 1;

        // 3. 生成 1～10 的随机整数
        int random10 = random.nextInt(10) + 1;

        // 4. 输出两次随机结果
        System.out.println("1～100 的随机整数：" + random100);
        System.out.println("1～10 的随机整数：" + random10);

        // 5. 连续生成三个随机数，观察每次运行是否变化
        System.out.println();
        System.out.println("连续生成三个随机数：");
        for (int i = 1; i <= 3; i++) {
            System.out.println("第 " + i + " 个：" + (random.nextInt(100) + 1));
        }
    }
}
