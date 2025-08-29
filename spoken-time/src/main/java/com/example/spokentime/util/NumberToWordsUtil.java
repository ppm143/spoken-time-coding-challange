package com.example.spokentime.util;

import java.util.HashMap;
import java.util.Map;

public class NumberToWordsUtil {
    private static final Map<Integer, String> words = new HashMap<>();

    static {
        words.put(1, "one"); words.put(2, "two"); words.put(3, "three");
        words.put(4, "four"); words.put(5, "five"); words.put(6, "six");
        words.put(7, "seven"); words.put(8, "eight"); words.put(9, "nine");
        words.put(10, "ten"); words.put(11, "eleven"); words.put(12, "twelve");
        words.put(13, "thirteen"); words.put(14, "fourteen"); words.put(15, "quarter");
        words.put(16, "sixteen"); words.put(17, "seventeen"); words.put(18, "eighteen");
        words.put(19, "nineteen"); words.put(20, "twenty");
        words.put(21, "twenty-one"); words.put(22, "twenty-two"); words.put(23, "twenty-three");
        words.put(24, "twenty-four"); words.put(25, "twenty-five"); words.put(26, "twenty-six");
        words.put(27, "twenty-seven"); words.put(28, "twenty-eight"); words.put(29, "twenty-nine");
        words.put(30, "thirty");
    }

    public static String toWord(int num) {
        return words.containsKey(num) ? words.get(num) : String.valueOf(num);
    }
}
