package com.learning.practice.io;

import com.learning.domain.model.User;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * 用户文件解析练习：把 data/users/users.txt 中的文本数据解析成 User 对象。
 *
 * <p>每行格式：用户ID,姓名，例如 1001,张三。
 * 沿用已有的 com.learning.domain.model.User（构造器 User(int id, String name)）。</p>
 */
public class UserFileParserPractice {

    public static void main(String[] args) {
        System.out.println("========== 解析用户文件 ==========");
        System.out.println();

        File usersFile = new File("data/users/users.txt");
        List<User> users = new ArrayList<>();

        // 1. 使用 BufferedReader 读取 data/users/users.txt
        try (BufferedReader reader = new BufferedReader(new FileReader(usersFile))) {
            String line;
            while ((line = reader.readLine()) != null) {
                // 2. 每读取一行，使用 split(",") 拆分
                String[] parts = line.split(",");

                // 3. 使用 Integer.parseInt() 将用户 ID 转换成整数
                int id = Integer.parseInt(parts[0]);
                String name = parts[1];

                // 4. 创建 User 对象（沿用已有构造器）
                User user = new User(id, name);

                // 5. 将创建的对象添加到 List<User>
                users.add(user);
            }
        } catch (IOException e) {
            // 7. 捕获 IOException
            System.out.println("读取文件失败：" + e.getMessage());
        } catch (NumberFormatException e) {
            // 7. 捕获 NumberFormatException（ID 不是数字时 parseInt 抛出）
            System.out.println("用户 ID 格式错误：" + e.getMessage());
        }

        // 6. 最后遍历集合，打印所有用户信息
        for (User user : users) {
            System.out.println("用户ID：" + user.getId() + "，姓名：" + user.getName());
        }
        System.out.println();
        System.out.println("共解析到 " + users.size() + " 个用户");
    }
}
