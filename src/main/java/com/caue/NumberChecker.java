package com.caue;

public class NumberChecker {
    public static boolean isEven(int number) { return number % 2 == 0; }
    public static boolean isPrime(int number) {
        if (number < 2) return false;
        for (int i = 2; i <= Math.sqrt(number); i++) {
            if (number % i == 0) return false;
        }
        return true; }
    public static boolean isPositive(int number) { return number > 0; } }