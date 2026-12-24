package com.ayaz;

import java.util.HashMap;

public class FirstUniqueCharInString {

    public static int UniqueChar(String s) {
        HashMap<Character, Integer> map = new HashMap<>();

        // find the freq of String
        for (char c : s.toCharArray()) {
            map.put(c, map.getOrDefault(c, 0) + 1);
        }

        // find the first unique char
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);

            if (map.get(c) == 1) {
                return i; // Return the index 'i', not the char 'c'
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        String s = "leetcode";
        System.out.println(UniqueChar(s)); // Prints 0
    }
}