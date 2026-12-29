package com.learning.practice.collection.map;

import java.util.concurrent.ConcurrentHashMap;

/**
 * 线程安全用户缓存练习：ConcurrentHashMap 基本 CRUD、null 限制与 putIfAbsent。
 */
public class ConcurrentHashMapPractice {

    public static void main(String[] args) {
        System.out.println("========== ConcurrentHashMap 线程安全缓存练习 ==========");
        System.out.println();

        // 步骤 1：创建 ConcurrentHashMap
        ConcurrentHashMap<Integer, String> users = new ConcurrentHashMap<>();

        // 步骤 2：添加三个用户
        users.put(1001, "张三");
        users.put(1002, "李四");
        users.put(1003, "王五");
        System.out.println("添加用户后：" + users);

        // 步骤 3：查询用户 1002
        System.out.println("查询用户 1002：" + users.get(1002));

        // 步骤 4：更新用户 1002 的姓名（put 覆盖已有 Key 时返回旧值）
        System.out.println("更新用户 1002，put 返回旧值：" + users.put(1002, "李四（已更新）"));
        System.out.println("更新后用户 1002：" + users.get(1002));

        // 步骤 5：删除用户 1003
        System.out.println("删除用户 1003，remove 返回：" + users.remove(1003));

        // 步骤 6：检查用户 1003 是否存在
        System.out.println("用户 1003 是否存在：" + users.containsKey(1003));

        // 步骤 7：输出最终用户数量
        System.out.println("最终用户数量：" + users.size());

        // 步骤 8~9：尝试添加 null Key 和 null Value
        System.out.println();
        System.out.println("========== null Key / null Value 检查 ==========");
        try {
            users.put(null, "空 Key");
        } catch (NullPointerException e) {
            System.out.println("put(null, \"空 Key\") 抛出：" + e.getClass().getSimpleName()
                    + " —— ConcurrentHashMap 不允许 null Key");
        }
        try {
            users.put(1004, null);
        } catch (NullPointerException e) {
            System.out.println("put(1004, null) 抛出：" + e.getClass().getSimpleName()
                    + " —— ConcurrentHashMap 不允许 null Value");
        }
        System.out.println("两次异常后用户数量仍为：" + users.size());

        // 扩展：putIfAbsent 原子操作
        System.out.println();
        System.out.println("========== putIfAbsent 演示 ==========");
        System.out.println("putIfAbsent(1001, \"张三（不会覆盖）\") 返回："
                + users.putIfAbsent(1001, "张三（不会覆盖）"));
        System.out.println("用户 1001 当前值：" + users.get(1001));
        System.out.println("用户数量仍为：" + users.size());
    }
}
