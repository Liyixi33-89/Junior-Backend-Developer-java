package com.learning.practice.collection.map;

import java.util.HashMap;
import java.util.Map;

/**
 * HashMap 扩容观察：默认容量 16、负载因子 0.75，阈值 12；
 * 第 13 个元素插入时触发扩容，更新已有 key 不影响 size。
 */
public class HashMapResizePractice {

    public static void main(String[] args) {
        // 1. 创建 HashMap<Integer, String>
        Map<Integer, String> users = new HashMap<>();

        // 2. 连续添加 12 个用户，Key 从 1 到 12
        for (int i = 1; i <= 12; i++) {
            users.put(i, "用户" + i);
        }

        // 3. 打印当前 size
        System.out.println("添加 12 个用户后 size：" + users.size());

        // 4. 添加第 13 个用户（超过阈值 12，触发扩容）
        users.put(13, "用户13");

        // 5. 再次打印 size
        System.out.println("添加第 13 个用户后 size：" + users.size());

        // 6. 更新 Key 为 1 的用户名称，再打印 size
        users.put(1, "用户一（已更新）");
        System.out.println("更新 Key 为 1 的用户后 size：" + users.size());
        System.out.println("Key 为 1 的用户名称：" + users.get(1));
    }
}
