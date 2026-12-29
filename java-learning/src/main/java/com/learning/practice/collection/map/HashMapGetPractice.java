package com.learning.practice.collection.map;

import java.util.HashMap;
import java.util.Map;

/**
 * HashMap get() 执行观察：区分"Key 不存在"与"Key 存在但 Value 为 null"。
 */
public class HashMapGetPractice {

    public static void main(String[] args) {
        // 1. 创建 HashMap<Integer, String>
        Map<Integer, String> users = new HashMap<>();

        // 2. 添加三个用户
        users.put(1001, "张三");
        users.put(1002, "李四");
        users.put(1003, "王五");

        // 3~5. 查询存在的 Key、不存在的 Key，并用 containsKey 判断
        System.out.println("========== HashMap get() 执行观察 ==========");
        System.out.println("查询 Key 1002：" + users.get(1002));
        System.out.println("查询 Key 9999：" + users.get(9999));
        System.out.println("Key 9999 是否存在：" + users.containsKey(9999));

        // 6~7. 添加一个 Value 为 null 的 Key，再分别用 get 和 containsKey 验证
        users.put(1004, null);
        System.out.println("查询 Key 1004：" + users.get(1004));
        System.out.println("Key 1004 是否存在：" + users.containsKey(1004));
    }
}
