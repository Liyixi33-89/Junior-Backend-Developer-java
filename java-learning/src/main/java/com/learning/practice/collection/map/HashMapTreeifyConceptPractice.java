package com.learning.practice.collection.map;

import java.util.HashMap;
import java.util.Map;

/**
 * 红黑树树化条件的概念练习：10 个 Key 不等于发生树化。
 */
public class HashMapTreeifyConceptPractice {

    public static void main(String[] args) {
        // 1. 创建 HashMap<Integer, String>
        Map<Integer, String> users = new HashMap<>();

        // 2. 创建 10 个不同的 Integer Key。
        //    刻意选成 1, 17, 33, ... 145：它们按容量 16 计算时都映射到下标 1，
        //    属于"同一桶内冲突"的极端情况，便于讨论树化条件。
        int[] keys = { 1, 17, 33, 49, 65, 81, 97, 113, 129, 145 };
        for (int key : keys) {
            users.put(key, "用户" + key);
        }

        // 3. 观察 Map 的 size
        System.out.println("Map size：" + users.size());

        // 4. 使用 get() 查询其中几个 Key
        System.out.println("查询 Key 1：" + users.get(1));
        System.out.println("查询 Key 65：" + users.get(65));
        System.out.println("查询 Key 145：" + users.get(145));
        System.out.println("查询不存在的 Key 9999：" + users.get(9999));

        /*
         * 5. 为什么仅仅创建 10 个 Key，不能证明发生了红黑树树化？
         *
         * HashMap 的树化（把桶内链表转成 TreeNode 红黑树）必须同时满足两个条件：
         *   (1) 某个桶中的链表长度 >= TREEIFY_THRESHOLD（8）；
         *   (2) 数组容量 >= MIN_TREEIFY_CAPACITY（64）。
         *
         * 本例中：
         *   - 默认构造的 HashMap 初始容量为 16，扩容阈值 = 16 * 0.75 = 12；
         *   - 只放 10 个元素不会触发扩容，容量仍是 16 < 64；
         *   - 因此即便上面 10 个 key 全部落在下标 1（单桶链表长度 10 >= 8），
         *     HashMap 也不会树化——容量不足 64 时优先扩容而不是树化；
         *   - 如果 10 个 key 是连续的 1~10，它们分散在不同桶里，
         *     连"单桶 >= 8"这个条件都不满足。
         *
         * 结论：创建 10 个 Key 只能说明 size = 10，无法推断桶内结构。
         * 要真正确认是否树化，需要用反射查看 table[i] 的节点类型是否为 TreeNode，
         * 或在调试器中观察桶内链表/树结构。
         */
    }
}
