package com.learning.practice.collection.list;

import com.learning.domain.model.User;

import java.util.ArrayList;
import java.util.List;

/**
 * List 集合练习：用户增删改查，对比数组版用户管理。
 */
public class ListUserPractice {

    public static void main(String[] args) {
        // 1. 创建 List<String> 用户集合
        List<String> users = new ArrayList<>();

        // 2. 添加三个用户
        users.add("张三");
        users.add("李四");
        users.add("王五");

        // 3. 输出用户总数；4. 输出第一个用户
        System.out.println("========== 用户管理 ==========");
        System.out.println("用户总数：" + users.size());
        System.out.println("第一个用户：" + users.get(0));

        // 5. 将第二个用户修改为赵六
        System.out.println();
        System.out.println("========== 修改用户 ==========");
        users.set(1, "赵六");
        System.out.println("修改后的第二个用户：" + users.get(1));

        // 6. 删除第三个用户
        System.out.println();
        System.out.println("========== 删除用户 ==========");
        users.remove(2);
        System.out.println("删除后的用户总数：" + users.size());

        // 7. 判断集合是否包含赵六
        System.out.println();
        System.out.println("========== 查询用户 ==========");
        System.out.println("是否包含赵六：" + users.contains("赵六"));

        // 8. 增强 for 循环遍历剩余用户
        System.out.println();
        System.out.println("========== 用户列表 ==========");
        for (String user : users) {
            System.out.println(user);
        }
    }
}
