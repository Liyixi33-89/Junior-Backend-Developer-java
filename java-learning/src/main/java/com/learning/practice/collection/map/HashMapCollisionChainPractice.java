package com.learning.practice.collection.map;

import java.util.HashMap;
import java.util.Map;

/**
 * 哈希冲突链上的更新与查询：验证 HashMap 按 equals/hashCode 而非对象地址识别 Key。
 */
public class HashMapCollisionChainPractice {

    public static void main(String[] args) {
        // 步骤 1：创建 HashMap
        Map<HashMapCollisionPractice.CollisionKey, String> users = new HashMap<>();
        System.out.println("========== HashMap 冲突链更新与查询 ==========");
        System.out.println("步骤1 创建后 size：" + users.size());

        // 步骤 2：添加 Key(1) → 张三
        users.put(new HashMapCollisionPractice.CollisionKey(1), "张三");
        System.out.println("步骤2 添加 Key(1) 后 size：" + users.size());

        // 步骤 3：添加 Key(17) → 李四（与 Key(1) 冲突，同桶下标 1）
        users.put(new HashMapCollisionPractice.CollisionKey(17), "李四");
        System.out.println("步骤3 添加 Key(17) 后 size：" + users.size());

        // 步骤 4：用全新的 CollisionKey(17) 对象更新 Value
        users.put(new HashMapCollisionPractice.CollisionKey(17), "李四（更新）");
        System.out.println("步骤4 用新对象 Key(17) 更新后 size：" + users.size());

        // 步骤 5~7：查询
        System.out.println("步骤5 查询 Key(1)：" + users.get(new HashMapCollisionPractice.CollisionKey(1)));
        System.out.println("步骤6 查询 Key(17)：" + users.get(new HashMapCollisionPractice.CollisionKey(17)));
        System.out.println("步骤7 查询 Key(33)：" + users.get(new HashMapCollisionPractice.CollisionKey(33)));

        // 索引验证：按容量 16 计算，1、17、33 都落到下标 1
        System.out.println();
        System.out.println("索引检查（容量 16）："
                + "Key(1)=" + (1 & 15)
                + ", Key(17)=" + (17 & 15)
                + ", Key(33)=" + (33 & 15));
    }
}
