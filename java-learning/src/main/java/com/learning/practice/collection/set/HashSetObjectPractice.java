package com.learning.practice.collection.set;

import com.learning.domain.model.User;

import java.util.HashSet;
import java.util.Set;

/**
 * 验证按 id 判定的 HashSet<User> 去重行为。
 */
public class HashSetObjectPractice {

    public static void main(String[] args) {
        User user1 = new User(1, "张三");
        User user2 = new User(1, "李四");
        User user3 = new User(2, "王五");

        Set<User> users = new HashSet<>();

        boolean added1 = users.add(user1);
        boolean added2 = users.add(user2);
        boolean added3 = users.add(user3);

        System.out.println("添加 user1 是否成功：" + added1);
        System.out.println("添加 user2 是否成功：" + added2);
        System.out.println("添加 user3 是否成功：" + added3);
        System.out.println("集合 size：" + users.size());

        System.out.println();
        for (User user : users) {
            System.out.println(user.getId() + " - " + user.getName());
        }
    }
}
