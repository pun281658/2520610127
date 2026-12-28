package com.example;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * Calculator 的 JUnit 5 单元测试
 */
class CalculatorTest {

    private final Calculator calculator = new Calculator();

    @Test
    @DisplayName("测试加法：2 + 3 = 5")
    void testAdd() {
        assertEquals(5, calculator.add(2, 3));
        assertEquals(0, calculator.add(-1, 1));
    }

    @Test
    @DisplayName("测试减法：3 - 2 = 1")
    void testSubtract() {
        assertEquals(1, calculator.subtract(3, 2));
        assertEquals(-2, calculator.subtract(1, 3));
    }

    @Test
    @DisplayName("测试乘法：4 * 5 = 20")
    void testMultiply() {
        assertEquals(20, calculator.multiply(4, 5));
        assertEquals(0, calculator.multiply(0, 100));
    }

    @Test
    @DisplayName("测试除法：10 / 2 = 5")
    void testDivide() {
        assertEquals(5, calculator.divide(10, 2));
    }

    @Test
    @DisplayName("除数为 0 时抛出 IllegalArgumentException")
    void testDivideByZero() {
        assertThrows(IllegalArgumentException.class, () -> calculator.divide(1, 0));
    }
}
