package com.dsbigdata;

import java.util.HashMap;
import java.util.Map;

public class StringProcessor {

    // 字符串反转，禁止使用StringBuilder reverse()
    public String reverseString(String str) {
        if (str == null || str.length() <= 1) {
            return str;
        }
        char[] chars = str.toCharArray();
        int left = 0;
        int right = chars.length - 1;
        while (left < right) {
            char temp = chars[left];
            chars[left] = chars[right];
            chars[right] = temp;
            left++;
            right--;
        }
        return new String(chars);
    }

    // 统计字符频率，返回Map<Character,Integer>
    public Map<Character, Integer> countCharacterFrequency(String str) {
        Map<Character, Integer> map = new HashMap<>();
        if (str == null || str.length() == 0) {
            return map;
        }
        char[] chars = str.toCharArray();
        for (char c : chars) {
            map.put(c, map.getOrDefault(c, 0) + 1);
        }
        return map;
    }
}