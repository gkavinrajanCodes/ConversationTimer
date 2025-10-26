package com.conversationalist.timer.utils;

public class ValidationUtil {
    public static boolean validateUsername(String username) {
        return username != null && !username.trim().isEmpty() && username.length() >= 3;
    }

    public static boolean validateDuration(int minutes) {
        return minutes > 0 && minutes <= 120;
    }

    public static boolean validateInput(String input) {
        return input != null && !input.trim().isEmpty();
    }
}