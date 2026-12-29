package com.learning.practice.io;

import java.io.File;
import java.io.IOException;

/**
 * File 文件操作练习：为用户管理系统创建数据目录和数据文件。
 *
 * <p>1. 创建数据目录 data/users（多级目录用 mkdirs()）；
 * 2. 在该目录下创建 users.txt；
 * 3. 输出文件名称、绝对路径、是否为文件、文件大小。</p>
 */
public class FilePractice {

    public static void main(String[] args) {
        System.out.println("========== Java File 文件操作 ==========");
        System.out.println();

        // 1. 创建 File 对象，路径为 data/users（相对路径，相对于程序运行目录）
        File dataDir = new File("data/users");

        // 2. 判断目录是否存在
        System.out.println("数据目录是否存在：" + dataDir.exists());

        // 3. 如果不存在，使用 mkdirs() 创建多级目录
        if (!dataDir.exists()) {
            boolean created = dataDir.mkdirs();
            System.out.println("数据目录创建成功：" + created);
        }
        System.out.println();

        // 4. 在该目录下创建 users.txt
        File usersFile = new File(dataDir, "users.txt");

        // 5. 判断 users.txt 是否存在
        System.out.println("用户文件是否存在：" + usersFile.exists());

        // 7. 使用 try-catch 处理 IOException（createNewFile 是受检异常，必须处理）
        if (!usersFile.exists()) {
            try {
                boolean created = usersFile.createNewFile();
                System.out.println("用户文件创建成功：" + created);
            } catch (IOException e) {
                System.out.println("用户文件创建失败：" + e.getMessage());
            }
        }
        System.out.println();

        // 6. 输出文件名称、绝对路径、是否为文件、文件大小
        System.out.println("文件名称：" + usersFile.getName());
        System.out.println("绝对路径：" + usersFile.getAbsolutePath());
        System.out.println("是否为文件：" + usersFile.isFile());
        System.out.println("文件大小：" + usersFile.length());
    }
}
