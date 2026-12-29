package com.learning.practice.collection.list;

import com.learning.domain.model.User;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/**
 * List 遍历与 Iterator 练习：第一步先完成普通 for 遍历。
 */
public class ListIteratorPractice {

    public static void main(String[] args) {
        // 1. 创建 List<String> 集合
        List<String> users = new ArrayList<>();

        // 2. 添加四个用户
        users.add("张三");
        users.add("李四");
        users.add("王五");
        users.add("赵六");

        // 3. 普通 for 循环遍历；4. 输出序号和姓名（序号从 1 开始）
        System.out.println("========== 普通 for 遍历 ==========");
        for (int i = 0; i < users.size(); i++) {
            System.out.println((i + 1) + ". " + users.get(i));
        }

        // 第二步：增强 for 遍历（不需要序号）
        System.out.println();
        System.out.println("========== 增强 for 遍历 ==========");
        for (String user : users) {
            System.out.println(user);
        }

        // 第三步：用 Iterator 安全删除李四，再遍历确认
        System.out.println();
        System.out.println("========== Iterator 删除 ==========");
        Iterator<String> iterator = users.iterator();
        while (iterator.hasNext()) {
            String user = iterator.next();
            if ("李四".equals(user)) {
                iterator.remove(); // 必须用迭代器自身的 remove，不能用 users.remove(user)
            }
        }

        for (String user : users) {
            System.out.println(user);
        }
    }
}
