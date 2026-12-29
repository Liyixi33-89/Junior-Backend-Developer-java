package com.learning.practice.io;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.Files;

/**
 * 缓冲字节流文件复制练习：使用 BufferedInputStream / BufferedOutputStream 复制文件。
 *
 * <p>读取之前创建的 data/files/source.bin，复制到 data/files/buffered-copy.bin，
 * 最后使用 Files.mismatch() 验证两个文件内容是否完全一致。</p>
 */
public class BufferedFileCopyPractice {

    public static void main(String[] args) {
        System.out.println("========== 缓冲字节流文件复制 ==========");
        System.out.println();

        // 1. 读取之前创建的 data/files/source.bin
        File sourceFile = new File("data/files/source.bin");
        File copyFile = new File("data/files/buffered-copy.bin");

        // 2. 使用 BufferedInputStream 读取（包装 FileInputStream）
        // 3. 使用 BufferedOutputStream 写入（包装 FileOutputStream）
        // 5. 使用 try-with-resources 管理资源
        try (BufferedInputStream inputStream = new BufferedInputStream(new FileInputStream(sourceFile));
             BufferedOutputStream outputStream = new BufferedOutputStream(new FileOutputStream(copyFile))) {

            // 4. 使用 byte[] buffer 批量复制
            byte[] buffer = new byte[1024];
            int length;
            while ((length = inputStream.read(buffer)) != -1) {
                outputStream.write(buffer, 0, length);
            }
            System.out.println("文件复制完成");
        } catch (IOException e) {
            // 6. 捕获 IOException
            System.out.println("文件复制失败：" + e.getMessage());
            return;
        }

        System.out.println();
        System.out.println("源文件大小：" + sourceFile.length() + " 字节");
        System.out.println("目标文件大小：" + copyFile.length() + " 字节");
        System.out.println();

        // 7. 使用 Files.mismatch() 验证两个文件内容是否完全一致
        // 返回第一个不一致字节的位置；完全一致返回 -1
        try {
            long mismatchPosition = Files.mismatch(sourceFile.toPath(), copyFile.toPath());
            if (mismatchPosition == -1) {
                System.out.println("文件内容验证：完全一致");
            } else {
                System.out.println("文件内容验证：不一致，第一个不同的字节位置为 " + mismatchPosition);
            }
        } catch (IOException e) {
            System.out.println("文件验证失败：" + e.getMessage());
        }
    }
}
