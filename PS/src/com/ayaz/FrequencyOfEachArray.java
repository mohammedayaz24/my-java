package com.ayaz;

import java.util.HashMap;

public class FrequencyOfEachArray {
    public static HashMap<Integer, Integer> frequencyOfElement(int[] nums) {
        HashMap<Integer, Integer> map = new HashMap<>();

        for (int num : nums) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        return map;
    }

    public static void main(String[] args) {
        int[] nums = {1, 2, 3, 4, 7, 7, 1, 4, 4, 7, 7};
        System.out.println(frequencyOfElement(nums));
    }
}