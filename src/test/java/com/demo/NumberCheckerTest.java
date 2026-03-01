package com.demo;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class NumberCheckerTest {

    // STAGE 1: "Bad" tests — 100% coverage, zero assertions
    // These execute every branch but never check the result.
    // Coverage report: 100%. Mutation score: 0%.

    @Test
    void testBiggerThanTen_withEleven() {
        NumberChecker checker = new NumberChecker();
        checker.isBiggerThanTen(11);  // calls it, never checks the result
    }

    @Test
    void testBiggerThanTen_withNine() {
        NumberChecker checker = new NumberChecker();
        checker.isBiggerThanTen(9);   // covers the else branch, still no assertion
    }

    // STAGE 2: "Better" tests — has assertions but misses the boundary
    // Uncomment these and comment out Stage 1 to show the improvement.
    // Coverage: 100%. Mutation score: ~75% (boundary mutant survives).

//    @Test
//    void testBiggerThanTen_withEleven() {
//        NumberChecker checker = new NumberChecker();
//        assertTrue(checker.isBiggerThanTen(11));
//    }
//
//    @Test
//    void testBiggerThanTen_withNine() {
//        NumberChecker checker = new NumberChecker();
//        assertFalse(checker.isBiggerThanTen(9));
//    }

    // STAGE 3: "Good" tests — catches the boundary
    // Uncomment these to show full mutation coverage.
    // Coverage: 100%. Mutation score: 100%.

//    @Test
//    void testBiggerThanTen_withEleven() {
//        NumberChecker checker = new NumberChecker();
//        assertTrue(checker.isBiggerThanTen(11));
//    }
//
//    @Test
//    void testBiggerThanTen_withNine() {
//        NumberChecker checker = new NumberChecker();
//        assertFalse(checker.isBiggerThanTen(9));
//    }
//
//    @Test
//    void testBiggerThanTen_withExactlyTen() {
//        NumberChecker checker = new NumberChecker();
//        assertTrue(checker.isBiggerThanTen(10));  // the boundary case
//    }
}
