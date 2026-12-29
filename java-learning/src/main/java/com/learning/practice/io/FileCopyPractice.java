package com.learning.practice.io;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

/**
 * 字节流文件复制练习：使用 FileInputStream / FileOutputStream 复制二进制文件。
 *
 * <p>1. 在 data/files 目录下创建源文件 source.bin 并写入一组字节数据；
 * 2. 使用 byte[] buffer 批量读写，复制到 copy.bin；
 * 3. 比较源文件和复制文件的大小验证复制结果。</p>
 */
public class FileCopyPractice {

    public static void main(String[] args) {
        System.out.println("========== 字节流文件复制 ==========");
        System.out.println();

        // 1. 创建 data/files 目录
        File filesDir = new File("data/files");
        if (!filesDir.exists()) {
            filesDir.mkdirs();
        }

        File sourceFile = new File(filesDir, "source.bin");
        File copyFile = new File(filesDir, "copy.bin");

        // 2. 使用 FileOutputStream 创建源文件，写入一组字节数据
        // 文件创建使用独立的 try-with-resources 代码块
        byte[] data = {
                10, 20, 30, 40, 50,
                60, 70, 80, 90, 100
        };

        try (FileOutputStream outputStream = new FileOutputStream(sourceFile)) {
            // 3. 向文件写入字节数据
            outputStream.write(data);
            System.out.println("源文件创建成功");
        } catch (IOException e) {
            System.out.println("源文件创建失败：" + e.getMessage());
            return;
        }

        // 4. 使用 FileInputStream 读取 source.bin
        // 5. 使用 FileOutputStream 将内容复制到 copy.bin
        // 文件复制使用独立的 try-with-resources 代码块，两个流一起自动关闭
        try (FileInputStream inputStream = new FileInputStream(sourceFile);
             FileOutputStream outputStream = new FileOutputStream(copyFile)) {

            // 6. 使用 byte[] buffer 批量读写
            byte[] buffer = new byte[1024];
            int length;
            // read 返回本次实际读取的字节数，读到文件末尾返回 -1
            while ((length = inputStream.read(buffer)) != -1) {
                // 只写入本次实际读取到的 length 个字节，避免写入 buffer 中的残留数据
                outputStream.write(buffer, 0, length);
            }
            System.out.println("文件复制完成");
        } catch (IOException e) {
            // 8. 捕获 IOException
            System.out.println("文件复制失败：" + e.getMessage());
            return;
        }

        System.out.println();

        // 9. 比较源文件和复制文件的大小
        long sourceSize = sourceFile.length();
        long copySize = copyFile.length();
        System.out.println("源文件大小：" + sourceSize + " 字节");
        System.out.println("目标文件大小：" + copySize + " 字节");
        System.out.println();
        System.out.println("文件复制验证：" + (sourceSize == copySize ? "通过" : "失败"));
    }
}
