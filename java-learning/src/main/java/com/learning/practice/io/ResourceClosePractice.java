package com.learning.practice.io;

/**
 * 资源关闭机制练习：通过自定义资源观察 try-with-resources 的关闭顺序。
 *
 * <p>内部类 DemoResource 实现 AutoCloseable，
 * 在 try-with-resources 中创建两个资源 A 和 B，观察关闭顺序。</p>
 */
public class ResourceClosePractice {

    /**
     * 自定义资源：实现 AutoCloseable 才能放进 try-with-resources 自动关闭。
     */
    static class DemoResource implements AutoCloseable {

        private final String name;

        /**
         * 构造方法接收资源名称，并打印资源创建信息。
         *
         * @param name 资源名称
         */
        public DemoResource(String name) {
            this.name = name;
            System.out.println("资源创建：" + name);
        }

        /**
         * try 代码块结束时由 JVM 自动调用，打印资源关闭信息。
         */
        @Override
        public void close() {
            System.out.println("资源关闭：" + name);
        }
    }

    public static void main(String[] args) {
        System.out.println("========== 资源关闭机制 ==========");
        System.out.println();

        // 使用 try-with-resources 创建两个资源：A 和 B
        try (DemoResource resourceA = new DemoResource("A");
             DemoResource resourceB = new DemoResource("B")) {

            // 在 try 代码块中打印业务操作信息
            System.out.println("正在使用资源 A 和 B 进行业务操作...");
        }
        // 离开 try 代码块后，资源按与创建相反的顺序自动关闭：先 B，后 A

        System.out.println();
        System.out.println("业务操作结束");
    }
}
