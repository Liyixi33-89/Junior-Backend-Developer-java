package com.learning.practice.exception;

import java.util.InputMismatchException;
import java.util.Scanner;

/**
 * 异常基础练习：使用 try-catch-finally 处理 Scanner.nextInt() 的输入类型错误。
 */
public class ExceptionBasicPractice {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        try {
            int age = scanner.nextInt();
            System.out.println("用户年龄：" + age);
        } catch (InputMismatchException e) {
            System.out.println("年龄必须是整数！");
        } finally {
            System.out.println("程序执行结束。");
            scanner.close();
        }
    }
}
