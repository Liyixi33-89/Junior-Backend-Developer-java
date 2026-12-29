package com.learning.practice.collection.map;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Function;

/**
 * 使用 computeIfAbsent 实现线程安全的缓存初始化，避免同一个 Key 重复初始化。
 */
public class ConcurrentHashMapComputePractice {

    public static void main(String[] args) {
        System.out.println("========== ConcurrentHashMap 缓存初始化练习 ==========");
        System.out.println();

        // 任务 1：创建缓存
        ConcurrentHashMap<Integer, String> userCache = new ConcurrentHashMap<>();

        // 任务 2：使用 AtomicInteger 统计真正执行初始化函数的次数
        AtomicInteger initCount = new AtomicInteger(0);

        // 任务 3：初始化函数（模拟从数据库加载用户信息）
        Function<Integer, String> initUser = key -> {
            initCount.incrementAndGet();
            System.out.println("初始化用户：" + key);
            return "用户-" + key;
        };

        // 任务 4：重复查询同一个 Key 1001，初始化只执行一次
        System.out.println("第一次查询：" + userCache.computeIfAbsent(1001, initUser));
        System.out.println("第二次查询：" + userCache.computeIfAbsent(1001, initUser));
        System.out.println("第三次查询：" + userCache.computeIfAbsent(1001, initUser));

        // 任务 5：查询不同用户，各自初始化一次
        System.out.println();
        System.out.println("查询用户 1002：" + userCache.computeIfAbsent(1002, initUser));

        System.out.println();
        System.out.println("查询用户 1003：" + userCache.computeIfAbsent(1003, initUser));

        // 任务 6：输出最终结果
        System.out.println();
        System.out.println("========== 缓存统计 ==========");
        System.out.println("缓存数量：" + userCache.size());
        System.out.println("初始化次数：" + initCount.get());
    }
}
