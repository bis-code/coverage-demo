package com.demo;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class NumberCheckerTest {
    @Test
    void testBiggerThanTen_withEleven() {
        NumberChecker checker = new NumberChecker();
        assertTrue(checker.isBiggerThanTen(11));
    }

    @Test
    void testBiggerThanTen_withNine() {
        NumberChecker checker = new NumberChecker();
        assertFalse(checker.isBiggerThanTen(9));
    }
}
