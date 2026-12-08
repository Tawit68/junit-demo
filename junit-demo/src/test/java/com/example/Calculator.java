package com.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CalculatorTest {
    @Test
    void testAdd() {
        // Arrange: เตรียมข้อมูลและ object
        Calculator calculator = new Calculator();
        // Act: เรียกใช้งาน
        int result = calculator.add(5, 3);
        // Assert: ตรวจสอบผล
        assertEquals(8, result);
    }
}
