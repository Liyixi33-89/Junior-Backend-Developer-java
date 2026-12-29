package com.learning.practice.basic;

import com.learning.domain.model.User;

/**
 * 用户基础信息练习：保存用户基本信息，并提供年龄、余额的计算与判断。
 */
public class UserInfoPractice {

    private String username;
    private int age;
    private double height;   // 单位：厘米
    private double balance;  // 单位：元

    public UserInfoPractice(String username, int age, double height, double balance) {
        this.username = username;
        this.age = age;
        this.height = height;
        this.balance = balance;
    }

    /** 计算用户明年的年龄 */
    public int getNextYearAge() {
        return age + 1;
    }

    /** 计算账户余额增加 100 元后的金额 */
    public double getBalanceAfterIncrease() {
        return balance + 100;
    }

    /** 判断是否成年：18 岁及以上 */
    public boolean isAdult() {
        return age >= 18;
    }

    /** 判断账户余额是否大于 1000 元 */
    public boolean isBalanceOverThousand() {
        return balance > 1000;
    }

    /** 综合判断：是否成年且账户余额大于 1000 */
    public boolean isAdultAndBalanceOverThousand() {
        return isAdult() && isBalanceOverThousand();
    }

    public static void main(String[] args) {
        UserInfoPractice user = new UserInfoPractice("zhangsan", 20, 175.5, 1200.50);

        System.out.println("========== 用户信息 ==========");
        System.out.println("用户名：" + user.username);
        System.out.println("年龄：" + user.age);
        System.out.println("身高：" + user.height);
        System.out.println("账户余额：" + user.balance);

        System.out.println();

        System.out.println("========== 数据计算 ==========");
        System.out.println("明年年龄：" + user.getNextYearAge());
        System.out.println("增加后的余额：" + user.getBalanceAfterIncrease());
        System.out.println("是否成年：" + user.isAdult());
        System.out.println("余额是否大于1000：" + user.isBalanceOverThousand());
        System.out.println("是否满足综合条件：" + user.isAdultAndBalanceOverThousand());
    }
}
