package com.learning.practice.collection.map;

import java.util.HashMap;
import java.util.Map;

/**
 * HashMap put() 执行观察：新增与更新 Key 对 size 的影响。
 */
public class HashMapPutPractice {

    public static void main(String[] args) {
        // 1. 创建 HashMap<Integer, String>
        Map<Integer, String> users = new HashMap<>();

        // 2. 添加三个用户
        users.put(1001, "张三");
        users.put(1002, "李四");
        users.put(1003, "王五");

        // 3. 再次使用 Key 1001 更新用户名称
        System.out.println("========== HashMap put() 执行观察 ==========");
        System.out.println("添加用户数量：" + users.size());

        users.put(1001, "张三（已更新）");

        // 4. containsKey() 判断、5. 最终 size、6. 获取 Value
        System.out.println("更新 Key 1001 后数量：" + users.size());
        System.out.println("Key 1001 是否存在：" + users.containsKey(1001));
        System.out.println("Key 1001 对应用户：" + users.get(1001));
    }
}
