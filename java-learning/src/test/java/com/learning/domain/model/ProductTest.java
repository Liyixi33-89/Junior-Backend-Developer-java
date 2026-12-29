package com.learning.domain.model;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class ProductTest {

    @Test
    @DisplayName("无参构造使用合法默认值")
    void defaultConstructorUsesValidDefaults() {
        Product product = new Product();

        assertEquals(1, product.getId());
        assertEquals("未命名商品", product.getName());
        assertEquals(0.0, product.getPrice());
    }

    @Test
    @DisplayName("价格等于 0 是合法下边界")
    void zeroPriceIsAllowed() {
        Product product = new Product(1, "键盘", 0.0);

        assertEquals(0.0, product.getPrice());
    }

    @Test
    @DisplayName("负价格应拒绝")
    void negativePriceIsRejected() {
        assertThrows(IllegalArgumentException.class,
                () -> new Product(1, "键盘", -0.01));
    }

    @Test
    @DisplayName("非有限价格应拒绝")
    void nonFinitePriceIsRejected() {
        Product product = new Product();

        assertThrows(IllegalArgumentException.class,
                () -> product.setPrice(Double.NaN));
        assertThrows(IllegalArgumentException.class,
                () -> product.setPrice(Double.POSITIVE_INFINITY));
    }

    @Test
    @DisplayName("非法 id 和名称应拒绝")
    void invalidIdAndNameAreRejected() {
        assertThrows(IllegalArgumentException.class,
                () -> new Product(0, "键盘", 10.0));
        assertThrows(IllegalArgumentException.class,
                () -> new Product(1, "   ", 10.0));
        assertThrows(IllegalArgumentException.class,
                () -> new Product(1, null, 10.0));
    }

    @Test
    @DisplayName("合法 setter 更新后字段生效")
    void settersUpdateFields() {
        Product product = new Product();

        product.setId(2);
        product.setName("鼠标");
        product.setPrice(59.9);

        assertEquals(2, product.getId());
        assertEquals("鼠标", product.getName());
        assertEquals(59.9, product.getPrice());
    }
}