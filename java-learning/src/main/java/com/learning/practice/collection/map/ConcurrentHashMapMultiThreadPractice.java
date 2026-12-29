package com.learning.practice.collection.map;

import java.util.concurrent.ConcurrentHashMap;

/**
 * 多线程并发写入 ConcurrentHashMap：10 个线程各写 1000 个不重复用户。
 */
public class ConcurrentHashMapMultiThreadPractice {

    private static final int THREAD_COUNT = 10;
    private static final int USERS_PER_THREAD = 1000;

    public static void main(String[] args) throws InterruptedException {
        System.out.println("========== ConcurrentHashMap 多线程写入练习 ==========");
        System.out.println();

        // 步骤 1：创建 ConcurrentHashMap
        ConcurrentHashMap<Integer, String> users = new ConcurrentHashMap<>();

        Thread[] threads = new Thread[THREAD_COUNT];
        System.out.println("线程数：" + THREAD_COUNT + "，每个线程写入：" + USERS_PER_THREAD + " 个用户");

        // 步骤 2~5：创建 10 个线程，每个线程用 for 循环 put 1000 个不重复 ID 的用户
        for (int i = 0; i < THREAD_COUNT; i++) {
            final int threadIndex = i; // Lambda 捕获的变量必须不可变
            threads[i] = new Thread(() -> {
                int startId = threadIndex * USERS_PER_THREAD + 1;
                for (int j = 0; j < USERS_PER_THREAD; j++) {
                    int userId = startId + j;
                    users.put(userId, "用户-" + userId);
                }
            }, "user-writer-" + i);
        }

        // 步骤 6：先启动全部线程，再统一等待（保证真正并发执行）
        for (Thread thread : threads) {
            thread.start();
        }
        System.out.println("已启动 " + THREAD_COUNT + " 个线程，等待全部执行结束...");

        for (Thread thread : threads) {
            thread.join();
        }
        System.out.println("所有线程执行完毕");
        System.out.println();

        // 步骤 7：输出最终 Map 的 size
        System.out.println("最终 Map 的 size：" + users.size());
        System.out.println("预期大小：" + (THREAD_COUNT * USERS_PER_THREAD));
        System.out.println("抽查：ID 1 → " + users.get(1) + "，ID 10000 → " + users.get(10000));
    }
}
