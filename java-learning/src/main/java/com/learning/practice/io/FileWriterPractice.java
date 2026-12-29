package com.learning.practice.io;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

/**
 * FileWriter 写入练习：保存用户管理系统中的用户数据。
 *
 * <p>1. 第一轮使用覆盖模式写入三条用户数据；
 * 2. 再使用追加模式增加第四条用户数据；
 * 3. 使用 try-with-resources 自动关闭资源。</p>
 */
public class FileWriterPractice {

    public static void main(String[] args) {
        System.out.println("========== FileWriter 写入用户数据 ==========");
        System.out.println();

        // 1. 使用 File 定位之前创建的 data/users/users.txt
        File usersFile = new File("data/users/users.txt");

        // 4. 第一轮使用覆盖模式（append 参数不传或传 false）
        // 3. 使用 try-with-resources 自动关闭资源
        try (FileWriter writer = new FileWriter(usersFile)) {
            // 2. 写入三条用户数据，每条一行
            writer.write("1001,张三\n");
            writer.write("1002,李四\n");
            writer.write("1003,王五\n");
            System.out.println("覆盖模式写入完成：3 条用户数据");
        } catch (IOException e) {
            // 6. 捕获 IOException
            System.out.println("写入失败：" + e.getMessage());
        }

        // 5. 再使用追加模式（append 传 true）增加第四条用户数据
        try (FileWriter writer = new FileWriter(usersFile, true)) {
            writer.write("1004,赵六\n");
            System.out.println("追加模式写入完成：1 条用户数据");
        } catch (IOException e) {
            System.out.println("追加写入失败：" + e.getMessage());
        }

        System.out.println();
        System.out.println("文件路径：" + usersFile.getAbsolutePath());
        System.out.println("文件大小：" + usersFile.length() + " 字节");
    }
}
