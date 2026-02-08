package com.caue;

import org.junit.jupiter.api.Nested;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

class StringManipulatorTest {
    @Nested
    public class repeatTests {
        @ParameterizedTest
        @CsvSource({ "ha, 3, hahaha", "test, 2, testtest", "a, 5, aaaaa" })
        void testRepeat(String input, int times, String expected) {
            assertEquals(expected, StringManipulator.repeat(input, times));
        }
    }

    @Nested
    public class truncateTests {
        @ParameterizedTest
        @CsvSource({"hello world, 5, hello...", "test, 10, test", "long string here, 8, ong str..."})
        void testTruncate(String input, int maxLength, String expected) {
            assertEquals(expected, StringManipulator.truncate(input, maxLength));
        }
    }

    @Nested
    public class startsWithTests {
        @ParameterizedTest
        @CsvSource({"hello, he, true", "world, wo, true", "test, ex, false"})
        void testStartsWith(String input, String start, boolean expected) {
            assertEquals(expected, StringManipulator.startsWith(input, start));
        }
    }

}