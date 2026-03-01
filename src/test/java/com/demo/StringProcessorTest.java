package com.demo;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class StringProcessorTest {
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
    }

    @Test
    void testQuestionString() {
        StringProcessor processor = new StringProcessor();
        var result = processor.process("Why is this happening");
        assertTrue(result.isPresent());
    }

    @Test
    void testSecretString() {
        StringProcessor processor = new StringProcessor();
        var result = processor.process("contains <secret> code");
        assertTrue(result.isEmpty());
    }
}
