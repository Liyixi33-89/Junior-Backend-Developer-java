package com.learning.practice.exception;

/**
 * 自定义异常：用户年龄不合法时抛出。
 *
 * <p>继承 RuntimeException，属于运行时异常（非受检异常），
 * 调用方可以选择捕获处理，也可以不捕获。</p>
 */
public class InvalidUserAgeException extends RuntimeException {

    /**
     * 创建一个带错误信息的年龄异常。
     *
     * @param message 异常信息，之后可以通过 getMessage() 取出
     */
    public InvalidUserAgeException(String message) {
        // 把 message 交给父类 RuntimeException 保存
        super(message);
    }
}
