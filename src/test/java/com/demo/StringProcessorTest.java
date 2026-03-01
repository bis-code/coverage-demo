package com.demo;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class StringProcessorTest {

    // This test covers all 3 branches but only checks one thing.
    // Coverage: 100%. But change any branch logic and it might still pass.

    @Test
    void testShortString() {
        StringProcessor processor = new StringProcessor();
        var result = processor.process("hello");
        assertTrue(result.isPresent());
    }

    @Test
    void testLongString() {
        StringProcessor processor = new StringProcessor();
        var result = processor.process("this is a longer string for sure");
        assertTrue(result.isPresent());
        // never checks that " -> this had more than 10 chars" was actually appended
    }

    @Test
    void testQuestionString() {
        StringProcessor processor = new StringProcessor();
        var result = processor.process("Why is this happening");
        assertTrue(result.isPresent());
        // never checks that the question suffix was added
    }

    @Test
    void testSecretString() {
        StringProcessor processor = new StringProcessor();
        var result = processor.process("contains <secret> code");
        assertTrue(result.isEmpty());
    }
}
