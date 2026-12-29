package com.learning.practice.collection.map;

import com.learning.domain.model.User;

import java.util.HashMap;
import java.util.Map;

/**
 * HashMap 使用自定义对象作为 Key 的练习。
 * User 按 id 判等，因此 id 相同的 user1 与 user2 会被视为同一个 Key。
 */
public class HashMapObjectKeyPractice {

    public static void main(String[] args) {
        // 1. 创建 Map<User, String>
        Map<User, String> map = new HashMap<>();

        // 2. 创建三个 User 对象（与上一个练习一致）
        User user1 = new User(1, "张三");
        User user2 = new User(1, "李四");
        User user3 = new User(2, "王五");

        // 3. 三次 put
        map.put(user1, "用户一");
        map.put(user2, "用户二");
        map.put(user3, "用户三");

        // 4. 输出 Map 的 size
        System.out.println("Map 的 size：" + map.size());

        // 5. 使用 entrySet() 遍历
        System.out.println();
        System.out.println("========== entrySet 遍历 ==========");
        for (Map.Entry<User, String> entry : map.entrySet()) {
            User key = entry.getKey();
            System.out.println(key.getId() + " - " + key.getName() + " → " + entry.getValue());
        }

        // 6. 使用 map.get(user1) 查询 Value
        System.out.println();
        System.out.println("map.get(user1)：" + map.get(user1));
    }
}
