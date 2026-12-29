package com.learning.practice.collection.map;

import java.util.HashMap;
import java.util.Map;

/**
 * 红黑树树化实践：初始容量 64 + 10 个全部映射到同一桶的 Key。
 */
public class HashMapTreeifyPractice {

    public static void main(String[] args) {
        // 1. 创建 HashMap<Integer, String>，初始容量 64（达到 MIN_TREEIFY_CAPACITY）
        Map<Integer, String> users = new HashMap<>(64);

        // 2. 10 个不同的 Integer Key：1 + 64*k，按容量 64 计算全部落到下标 1
        int[] keys = { 1, 65, 129, 193, 257, 321, 385, 449, 513, 577 };

        // 3~4. 逐个插入，每插入一个打印当前 size
        System.out.println("========== 逐个插入 ==========");
        for (int key : keys) {
            users.put(key, "用户" + key);
            System.out.println("插入 Key " + key + " 后 size：" + users.size());
        }

        // 5. 打印每个 Key 的 hashCode 和按容量 64 计算的桶索引
        int capacity = 64;
        System.out.println();
        System.out.println("========== hashCode 与桶索引 ==========");
        for (int key : keys) {
            int hashCode = Integer.valueOf(key).hashCode();
            int index = hashCode & (capacity - 1);
            System.out.println("Key " + key + " hashCode：" + hashCode + "，桶索引：" + index);
        }

        // 6~7. 查询
        System.out.println();
        System.out.println("========== 查询 ==========");
        System.out.println("查询 Key 1：" + users.get(1));
        System.out.println("查询 Key 257：" + users.get(257));
        System.out.println("查询 Key 577：" + users.get(577));
        System.out.println("查询不存在的 Key 9999：" + users.get(9999));

        /*
         * 8. 为什么第 9 个冲突节点会触发树化判断？
         *
         * JDK 8 HashMap.putVal() 在遍历桶内链表准备尾插新节点时：
         *
         *   for (int binCount = 0; ; ++binCount) {
         *       if ((e = p.next) == null) {
         *           p.next = newNode(hash, key, value, null);
         *           if (binCount >= TREEIFY_THRESHOLD - 1) // 7
         *               treeifyBin(tab, hash);
         *           break;
         *       }
         *       ...
         *   }
         *
         * binCount 从 0 开始计的是"新节点之前的已有节点数"：
         *   - 桶里已有 1 个节点时插入第 2 个：binCount = 0
         *   - 桶里已有 7 个节点时插入第 8 个：binCount = 6（还不判断树化）
         *   - 桶里已有 8 个节点时插入第 9 个：binCount = 7 >= 8 - 1 → 调用 treeifyBin()
         *
         * 也就是说，TREEIFY_THRESHOLD = 8 表示"桶内节点数达到 8 时开始考虑树化"，
         * 而触发判断发生在往这个已有 8 个节点的桶里再插入第 9 个节点的时候。
         *
         * 要区分两个不同的概念：
         *   (1) treeifyBin() 被调用 = 进入树化判断（binCount >= 7 时触发）；
         *   (2) treeifyBin() 执行树化 = 真正把桶内链表转换成红黑树 TreeNode，
         *       前提是 tab.length >= MIN_TREEIFY_CAPACITY(64)；
         *       若容量不足 64，treeifyBin() 只会调用 resize() 扩容，不树化。
         *
         * 本例初始容量设为 64，且 10 远小于扩容阈值 64 * 0.75 = 48，
         * 不会触发整体扩容，容量条件满足，因此第 9 个节点插入时
         * 不仅进入 treeifyBin()，还会真正执行树化。
         * 若容量仍是默认的 16，就只会扩容而不树化。
         *
         * 在 JDK 21 下可用反射查看 table[1] 的节点类型来验证：
         * 插入 8 个时是 HashMap.Node，插入第 9 个之后变成 HashMap.TreeNode。
         */
    }
}
