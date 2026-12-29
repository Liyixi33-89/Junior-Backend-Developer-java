package com.learning.practice.collection.map;

import java.util.HashMap;
import java.util.Map;

/**
 * HashMap remove() 练习：返回值语义与 null Value 的歧义。
 */
public class HashMapRemovePractice {

    public static void main(String[] args) {
        System.out.println("========== HashMap 删除练习 ==========");
        System.out.println();

        // 步骤 1：创建 HashMap
        Map<Integer, String> users = new HashMap<>();
        System.out.println("初始 size：" + users.size());

        // 步骤 2：添加 3 个用户
        users.put(1001, "张三");
        users.put(1002, "李四");
        users.put(1003, "王五");
        System.out.println("添加用户后 size：" + users.size());

        // 步骤 3~5：删除 Key 1002
        System.out.println();
        System.out.println("删除 Key 1002，返回：" + users.remove(1002));
        System.out.println("查询 Key 1002：" + users.get(1002));
        System.out.println("删除后 size：" + users.size());

        // 步骤 6~7：删除不存在的 Key 9999
        System.out.println();
        System.out.println("删除不存在的 Key 9999，返回：" + users.remove(9999));
        System.out.println("当前 size：" + users.size());

        // 步骤 8~10：添加 Value 为 null 的 Key 1004，再删除
        System.out.println();
        users.put(1004, null);
        System.out.println("添加 null Value 后 size：" + users.size());
        System.out.println("删除 null Value 对应的 Key，返回：" + users.remove(1004));
        System.out.println("Key 1004 是否存在：" + users.containsKey(1004));
        System.out.println("最终 size：" + users.size());
    }
}
