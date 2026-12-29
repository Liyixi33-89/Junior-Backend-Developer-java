package com.learning.practice.io;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;

/**
 * FileReader 读取练习：读取用户管理系统保存的用户数据。
 *
 * <p>使用 BufferedReader 包装 FileReader，
 * 通过 readLine() 一行一行读取 data/users/users.txt。</p>
 */
public class FileReaderPractice {

    public static void main(String[] args) {
        System.out.println("========== FileReader 读取用户数据 ==========");
        System.out.println();

        // 1. 使用 File 定位 data/users/users.txt
        File usersFile = new File("data/users/users.txt");

        // 2. 使用 FileReader 创建字符输入流
        // 3. 使用 BufferedReader 包装 FileReader
        // 6. 使用 try-with-resources 自动关闭资源
        // 5. 统计读取到的用户数量
        int userCount = 0;

        try (BufferedReader reader = new BufferedReader(new FileReader(usersFile))) {
            String line;
            // 3. 使用 while 循环逐行读取，读到文件末尾 readLine() 返回 null
            while ((line = reader.readLine()) != null) {
                // 4. 输出每一行用户数据
                System.out.println(line);
                // 每读取一行，计数加 1
                userCount++;
            }
        } catch (IOException e) {
            // 7. 捕获 IOException（文件不存在也会抛 FileNotFoundException，它是 IOException 的子类）
            System.out.println("读取失败：" + e.getMessage());
        }

        System.out.println();
        System.out.println("共读取到 " + userCount + " 个用户");
    }
}
