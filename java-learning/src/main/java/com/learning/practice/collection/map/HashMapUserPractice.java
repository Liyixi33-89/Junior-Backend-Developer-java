package com.learning.practice.collection.map;

import com.learning.domain.model.User;

import java.util.HashMap;
import java.util.Map;

/**
 * HashMap 练习：添加、查询、修改、删除用户，以及 getOrDefault() 兜底查询。
 */
public class HashMapUserPractice {

    public static void main(String[] args) {
        // 1. 创建 Map<Integer, String> 集合（HashMap 实现类）
        //    key 是用户 ID，value 是用户名
        Map<Integer, String> users = new HashMap<>();

        // 2. 添加三个用户
        users.put(1001, "张三");
        users.put(1002, "李四");
        users.put(1003, "王五");

        // 3. 使用 get() 查询 ID 为 1002 的用户
        System.out.println("========== 查询用户 ==========");
        String user = users.get(1002);
        System.out.println("ID 为 1002 的用户：" + user);

        // 4. 使用 containsKey() 判断用户是否存在
        System.out.println();
        System.out.println("========== 判断用户是否存在 ==========");
        boolean exists1001 = users.containsKey(1001);
        boolean exists9999 = users.containsKey(9999);
        System.out.println("ID 为 1001 的用户是否存在：" + exists1001);
        System.out.println("ID 为 9999 的用户是否存在：" + exists9999);

        // 5. 使用 size() 输出用户总数
        System.out.println();
        System.out.println("========== 用户总数 ==========");
        System.out.println("用户总数：" + users.size());

        // 第二步：修改用户
        // put() 不只是添加数据，它还会返回该 Key 原来关联的 Value；
        // 如果原来没有这个 Key，则返回 null。
        // 再次添加 ID 为 1001 的用户，姓名改为赵六，旧值张三会被覆盖
        System.out.println();
        System.out.println("========== 修改用户 ==========");
        String oldUser = users.put(1001, "赵六");
        System.out.println("原来的用户名：" + oldUser);
        System.out.println("修改后的用户名：" + users.get(1001));
        System.out.println("用户总数：" + users.size());

        // 第三步：删除用户
        // remove() 返回被删除的 Value；如果 Key 不存在，则返回 null
        System.out.println();
        System.out.println("========== 删除用户 ==========");
        String removedUser = users.remove(1002);
        System.out.println("删除前的用户名：" + removedUser);
        System.out.println("删除后的用户总数：" + users.size());

        // 第四步：getOrDefault() 查询不存在的用户
        // Key 不存在时返回指定的默认值，而不是 null
        System.out.println();
        System.out.println("========== 查询不存在的用户 ==========");
        String unknownUser = users.getOrDefault(9999, "未知用户");
        System.out.println("ID 为 9999 的用户：" + unknownUser);
    }
}
