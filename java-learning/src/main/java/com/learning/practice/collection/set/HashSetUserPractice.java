package com.learning.practice.collection.set;

import com.learning.domain.model.User;

import java.util.HashSet;
import java.util.Set;

/**
 * HashSet 练习：第一步，添加用户并观察自动去重。
 */
public class HashSetUserPractice {

    public static void main(String[] args) {
        // 1. 创建 Set<String> 集合（HashSet 实现类）
        Set<String> users = new HashSet<>();

        // 2. 添加五个用户名（含重复）
        users.add("张三");
        users.add("李四");
        users.add("张三");
        users.add("王五");
        users.add("李四");

        // 3. 输出元素数量与全部用户
        System.out.println("========== HashSet 用户去重 ==========");
        System.out.println("用户总数：" + users.size());
        System.out.println("全部用户：" + users);

        // 第二步：使用增强 for 遍历
        System.out.println();
        System.out.println("========== 增强 for 遍历 ==========");
        for (String user : users) {
            System.out.println(user);
        }

        // 第三步：add 返回值、contains 查询、remove 删除
        System.out.println();
        System.out.println("========== 添加结果 ==========");
        boolean added = users.add("王五");
        boolean duplicateAdded = users.add("张三");
        System.out.println("再次添加王五是否成功：" + added);
        System.out.println("再次添加张三是否成功：" + duplicateAdded);

        System.out.println();
        System.out.println("========== 查询用户 ==========");
        boolean exists = users.contains("张三");
        System.out.println("是否包含张三：" + exists);

        System.out.println();
        System.out.println("========== 删除用户 ==========");
        boolean removed = users.remove("李四");
        System.out.println("李四是否删除成功：" + removed);
        System.out.println("删除后用户总数：" + users.size());
    }
}
