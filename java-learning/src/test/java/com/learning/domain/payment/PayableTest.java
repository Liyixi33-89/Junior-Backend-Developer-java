package com.learning.domain.payment;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class PayableTest {

    @Test
    @DisplayName("正金额有效")
    void positiveAmountIsValid() {
        assertTrue(Payable.isValidAmount(new BigDecimal("0.01")));
        assertTrue(Payable.isValidAmount(new BigDecimal("100")));
    }

    @Test
    @DisplayName("0 和负金额无效")
    void zeroAndNegativeAmountsAreInvalid() {
        assertFalse(Payable.isValidAmount(BigDecimal.ZERO));
        assertFalse(Payable.isValidAmount(new BigDecimal("-0.01")));
    }

    @Test
    @DisplayName("null 金额无效")
    void nullAmountIsInvalid() {
        assertFalse(Payable.isValidAmount(null));
    }

    @Test
    @DisplayName("不同精度表示的同一值判定一致")
    void scaleDoesNotChangeValidity() {
        assertTrue(Payable.isValidAmount(new BigDecimal("1.0")));
        assertTrue(Payable.isValidAmount(new BigDecimal("1.00")));
    }
}