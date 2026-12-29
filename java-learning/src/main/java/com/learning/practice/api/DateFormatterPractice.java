package com.learning.practice.api;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * 日期格式化与解析练习：订单创建时间格式化、字符串解析、日期加减。
 */
public class DateFormatterPractice {

    public static void main(String[] args) {
        // 1. 获取当前日期时间
        LocalDateTime now = LocalDateTime.now();

        // 2. 创建格式化器
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

        // 3. 格式化为字符串
        String formattedOrderTime = now.format(formatter);

        // 4. 创建日期字符串
        String dateText = "2026-12-24";

        // 5. 解析为 LocalDate（默认按 ISO yyyy-MM-dd 解析）
        LocalDate parsedDate = LocalDate.parse(dateText);

        // 6. 增加 30 天
        LocalDate after30Days = parsedDate.plusDays(30);

        // 7. 输出结果
        System.out.println("订单创建时间：" + formattedOrderTime);
        System.out.println("指定日期：" + parsedDate);
        System.out.println("30天后：" + after30Days);
    }
}
