package com.learning.presentation;

import java.util.InputMismatchException;
import java.util.Scanner;

/**
 * 用户管理菜单练习：Scanner 输入 + do-while 循环 + switch 分支。
 */
public class UserManagementMenuPractice {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int choice;

        do {
            System.out.println("========== 用户管理系统 ==========");
            System.out.println("1. 添加用户");
            System.out.println("2. 查询用户");
            System.out.println("3. 修改用户");
            System.out.println("4. 删除用户");
            System.out.println("5. 退出系统");
            System.out.print("请选择操作：");

            try {
                choice = scanner.nextInt();
            } catch (InputMismatchException e) {
                choice = -1;
                scanner.next(); // 清除非法输入，避免死循环
            }

            switch (choice) {
                case 1:
                    System.out.println("添加用户成功");
                    break;
                case 2:
                    System.out.println("查询用户成功");
                    break;
                case 3:
                    System.out.println("修改用户成功");
                    break;
                case 4:
                    System.out.println("删除用户成功");
                    break;
                case 5:
                    System.out.println("欢迎下次使用！");
                    break;
                default:
                    System.out.println("无效操作，请重新输入！");
                    break;
            }
            System.out.println();
        } while (choice != 5);

        scanner.close();
    }
}
