package com.demo;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CalculatorTest {

    // STAGE 1: No assertion — 100% coverage, tests nothing
    @Test
    void testAdd() {
        Calculator calc = new Calculator();
        calc.add(2, 3);  // result is thrown away
    }

    @Test
    void testSubtract() {
        Calculator calc = new Calculator();
        calc.subtract(5, 3);  // result is thrown away
    }

    // STAGE 2: Proper assertions — uncomment to fix
    // Now if someone changes + to - in the source, the test fails.

//    @Test
//    void testAdd() {
//        Calculator calc = new Calculator();
//        assertEquals(5, calc.add(2, 3));
//    }
//
//    @Test
//    void testSubtract() {
//        Calculator calc = new Calculator();
//        assertEquals(2, calc.subtract(5, 3));
//    }
}
