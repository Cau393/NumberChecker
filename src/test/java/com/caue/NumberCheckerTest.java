package com.caue;

import org.junit.jupiter.api.Nested;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

class NumberCheckerTest {

    @Nested
    class isEvenTests {
        @ParameterizedTest
        @ValueSource(ints = {2, 4, 6, 8, 10})
        void testIsEvenRightValues(int number) {
            assertTrue(NumberChecker.isEven(number));
        }

        @ParameterizedTest
        @ValueSource(ints = {1, 3, 5, 7, 9})
        void testIsEvenWrongValues(int number) {
            assertFalse(NumberChecker.isEven(number));
        }
    }

    @Nested
    class isPrimeTests {
        @ParameterizedTest
        @ValueSource(ints = {2, 3, 5, 7, 11, 13})
        void testIsPrimeRightValues(int number) {
            assertTrue(NumberChecker.isPrime(number));
        }

        @ParameterizedTest
        @ValueSource(ints = {4, 6, 8, 9, 10})
        void testIsPrimeWrongValues(int number) {
            assertFalse(NumberChecker.isPrime(number));
        }
    }

    @Nested
    class isPositiveTests {
        @ParameterizedTest
        @ValueSource(ints = {1, 5, 100})
        void testIsPositiveRightValues(int number) {
            assertTrue(NumberChecker.isPositive(number));
        }

        @ParameterizedTest
        @ValueSource(ints = {-1, -5, -100, 0})
        void testIsPositiveWrongValues(int number) {
            assertFalse(NumberChecker.isPositive(number));
        }
    }
}