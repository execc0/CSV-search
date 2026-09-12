package org.example.pattern;

public class NumberPatternChecker {

    public static boolean isNumeric(String s) {
        if (s.isEmpty()) return true;
        if (s.equals("\\N")) return true;

        int i = 0;
        if (s.charAt(0) == '-') i = 1;
        boolean seenDot = false;
        boolean seenDigit = false;
        for (; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c >= '0' && c <= '9') {
                seenDigit = true;
                continue;
            }
            if (c == '.' && !seenDot) {
                seenDot = true;
                continue;
            }
            return false;
        }
        return seenDigit;
    }

}
