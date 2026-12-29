package com.learning.presentation;

import java.util.InputMismatchException;
import java.util.Scanner;

/**
 * 数组版用户管理：按方法职责拆分，并演示基本类型值传递带来的设计问题。
 */
public class UserManagementArrayPractice {

    /** 添加结果：既要带回新的数量，也要告诉调用者成功与否及原因。 */
    public record AddResult(int newCount, boolean success, String message) {
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String[] users = new String[100];
        int userCount = 0;
        int choice;

        do {
            printMenu();
            System.out.print("请选择操作：");

            try {
                choice = scanner.nextInt();
            } catch (InputMismatchException e) {
                choice = -1;
                scanner.next(); // 清除非法输入，避免死循环
            }

            switch (choice) {
                case 1:
                    System.out.print("请输入用户名：");
                    String username = scanner.next();
                    AddResult result = addUser(users, userCount, username);
                    userCount = result.newCount(); // 关键：用返回值更新 main 里的数量
                    System.out.println(result.message());
                    break;
                case 2:
                    printUsers(users, userCount);
                    break;
                case 3:
                    System.out.print("请输入要查询的用户名：");
                    String target = scanner.next();
                    int index = findUser(users, userCount, target);
                    if (index >= 0) {
                        System.out.println("找到用户：[" + index + "] " + users[index]);
                    } else {
                        System.out.println("未找到用户：" + target);
                    }
                    break;
                case 4:
                    printUserCount(userCount);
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

    private static void printMenu() {
        System.out.println("========== 用户管理系统 ==========");
        System.out.println("1. 添加用户");
        System.out.println("2. 查询全部用户");
        System.out.println("3. 查询指定用户");
        System.out.println("4. 统计用户数量");
        System.out.println("5. 退出系统");
    }

    /**
     * 添加用户。
     * 注意：基本类型是值传递，userCount++ 改不到 main 里的变量，
     * 所以必须把新的数量通过返回值带回去。
     */
    public static AddResult addUser(String[] users, int userCount, String username) {
        if (username == null || username.isBlank()) {
            return new AddResult(userCount, false, "用户名不能为空");
        }
        if (userCount >= users.length) {
            return new AddResult(userCount, false, "用户数量已达上限，添加失败");
        }
        if (findUser(users, userCount, username) >= 0) {
            return new AddResult(userCount, false, "用户名已存在，添加失败");
        }
        users[userCount] = username;
        return new AddResult(userCount + 1, true, "添加用户成功");
    }

    /** 输出全部用户；没有用户时给出提示。 */
    public static void printUsers(String[] users, int userCount) {
        if (userCount == 0) {
            System.out.println("暂无用户");
            return;
        }
        for (int i = 0; i < userCount; i++) {
            System.out.println("[" + i + "] " + users[i]);
        }
    }

    /** 按用户名查找，返回下标；找不到返回 -1。 */
    public static int findUser(String[] users, int userCount, String username) {
        for (int i = 0; i < userCount; i++) {
            if (users[i].equals(username)) {
                return i;
            }
        }
        return -1;
    }

    /** 输出当前用户数量。 */
    public static void printUserCount(int userCount) {
        System.out.println("当前用户总数：" + userCount);
    }
}
