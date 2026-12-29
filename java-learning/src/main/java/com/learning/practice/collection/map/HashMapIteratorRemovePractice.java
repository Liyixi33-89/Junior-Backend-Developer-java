package com.learning.practice.collection.map;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/**
 * 使用 keySet().iterator() 在遍历过程中安全删除停用用户。
 */
public class HashMapIteratorRemovePractice {

    public static void main(String[] args) {
        System.out.println("========== HashMap 迭代器删除练习 ==========");
        System.out.println();

        // 步骤 1~2：创建 Map 并添加 5 个用户（Value 为姓名）
        Map<Integer, String> users = new HashMap<>();
        users.put(1001, "张三");
        users.put(1002, "李四");
        users.put(1003, "王五");
        users.put(1004, "赵六");
        users.put(1005, "孙七");

        // 步骤 6：输出删除前的用户总数
        System.out.println("删除前用户总数：" + users.size());
        System.out.println();

        // 步骤 3~5、7：通过 keySet().iterator() 遍历并删除 1002、1004
        Iterator<Integer> iterator = users.keySet().iterator();
        while (iterator.hasNext()) {
            Integer userId = iterator.next();
            if (userId == 1002 || userId == 1004) {
                System.out.println("删除用户：" + userId);
                iterator.remove();
            }
        }

        // 步骤 8：输出删除后的用户总数
        System.out.println();
        System.out.println("删除后用户总数：" + users.size());

        // 步骤 9：输出剩余用户信息
        System.out.println();
        System.out.println("========== 剩余用户 ==========");
        for (Map.Entry<Integer, String> entry : users.entrySet()) {
            System.out.println(entry.getKey() + " → " + entry.getValue());
        }
    }
}
