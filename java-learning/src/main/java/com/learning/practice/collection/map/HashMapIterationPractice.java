package com.learning.practice.collection.map;

import java.util.HashMap;
import java.util.Map;

/**
 * HashMap 遍历练习：keySet()、values()、entrySet() 三种遍历方式。
 */
public class HashMapIterationPractice {

    public static void main(String[] args) {
        // 1. 创建 Map<Integer, String> 集合（HashMap 实现类）
        Map<Integer, String> users = new HashMap<>();

        // 2. 添加三个用户
        users.put(1001, "张三");
        users.put(1002, "李四");
        users.put(1003, "王五");

        // 3. 使用 keySet() 遍历，输出所有 ID
        //    keySet() 返回所有 Key 组成的 Set
        System.out.println("========== keySet() 遍历所有 ID ==========");
        for (Integer id : users.keySet()) {
            System.out.println(id);
        }

        // 4. 使用 values() 遍历，输出所有姓名
        //    values() 返回所有 Value 组成的 Collection
        System.out.println();
        System.out.println("========== values() 遍历所有姓名 ==========");
        for (String name : users.values()) {
            System.out.println(name);
        }

        // 5. 使用 entrySet() 遍历，输出 ID 和姓名
        //    entrySet() 返回所有键值对（Map.Entry）组成的 Set，
        //    每个 Entry 可以同时拿到 Key 和 Value
        System.out.println();
        System.out.println("========== entrySet() 遍历 ID 和姓名 ==========");
        for (Map.Entry<Integer, String> entry : users.entrySet()) {
            System.out.println(entry.getKey() + " → " + entry.getValue());
        }
    }
}
