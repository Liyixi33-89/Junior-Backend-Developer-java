package com.learning.practice.collection.map;

import java.util.HashMap;
import java.util.Map;

/**
 * HashMap 哈希冲突观察：两个不同的 Key 计算出相同的桶下标。
 */
public class HashMapCollisionPractice {

    /** 简化 Key：hashCode 直接返回 id，equals 按 id 判等。 */
    public static class CollisionKey {
        private final int id;

        public CollisionKey(int id) {
            this.id = id;
        }

        public int getId() {
            return id;
        }

        @Override
        public int hashCode() {
            return id;
        }

        @Override
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof CollisionKey)) {
                return false;
            }
            return this.id == ((CollisionKey) obj).id;
        }
    }

    public static void main(String[] args) {
        // 1. 创建 HashMap<CollisionKey, String>
        Map<CollisionKey, String> users = new HashMap<>();

        // 2. 创建两个 Key，id 分别为 1 和 17
        CollisionKey keyA = new CollisionKey(1);
        CollisionKey keyB = new CollisionKey(17);

        // 3. 添加两个用户
        users.put(keyA, "张三");
        users.put(keyB, "李四");

        // 6. 按容量 16 计算桶下标：index = hashCode & (16 - 1)
        int capacity = 16;
        int indexA = keyA.hashCode() & (capacity - 1);
        int indexB = keyB.hashCode() & (capacity - 1);

        // 4~8. 输出结果
        System.out.println("Key A hashCode：" + keyA.hashCode());
        System.out.println("Key B hashCode：" + keyB.hashCode());
        System.out.println("两个 Key 是否相等：" + keyA.equals(keyB));
        System.out.println("Key A 数组索引：" + indexA);
        System.out.println("Key B 数组索引：" + indexB);
        System.out.println("Map size：" + users.size());
        System.out.println("Key A 对应用户：" + users.get(keyA));
        System.out.println("Key B 对应用户：" + users.get(keyB));
    }
}
