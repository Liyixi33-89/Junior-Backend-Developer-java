package com.learning.practice.api;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

/**
 * java.time 日期时间 API 练习。
 */
public class DateTimePractice {

    public static void main(String[] args) {
        // 1. 获取当前日期
        LocalDate today = LocalDate.now();

        // 2. 获取当前时间
        LocalTime currentTime = LocalTime.now();

        // 3. 获取当前日期时间
        LocalDateTime now = LocalDateTime.now();

        // 4. 创建指定日期：2026 年 12 月 24 日
        LocalDate specifiedDate = LocalDate.of(2026, 12, 24);

        // 5. 计算该日期 7 天之后的日期
        LocalDate afterSevenDays = specifiedDate.plusDays(7);

        // 6. 输出指定日期的年份、月份和日期
        System.out.println("当前日期：" + today);
        System.out.println("当前时间：" + currentTime);
        System.out.println("当前日期时间：" + now);
        System.out.println("指定日期：" + specifiedDate);
        System.out.println("7 天之后：" + afterSevenDays);
        System.out.println("指定日期的年份：" + specifiedDate.getYear());
        System.out.println("指定日期的月份：" + specifiedDate.getMonthValue());
        System.out.println("指定日期的日期：" + specifiedDate.getDayOfMonth());
    }
}
