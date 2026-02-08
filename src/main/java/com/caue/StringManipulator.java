package com.caue;

public class StringManipulator {
    public static String repeat(String str , int times) {
        return str.repeat(times);
    }

    public static String truncate(String str , int maxLength) {
        if (str.length() <= maxLength) {
            return str;
        }
        return str.substring(0 , maxLength) + "...";
    }

    public static boolean startsWith(String str , String prefix) {
        return str.startsWith(prefix);
    }
}
