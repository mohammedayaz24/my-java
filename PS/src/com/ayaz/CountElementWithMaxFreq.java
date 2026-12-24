package com.ayaz;

import java.util.HashMap;

public class CountElementWithMaxFreq {
    public static int maxFrequencyElements(int[] nums){
        HashMap<Integer,Integer> map = new HashMap<>();

        int maxFreq = 0;

        // to find the frequency of each number
        for(int num : nums){
            int count = map.getOrDefault(num,0)+1;
            map.put(num,count);
            maxFreq = Math.max(count,maxFreq);
        }

        int total = 0;
        for(int count : map.values()){
            if(count == maxFreq){
                total = total + count;
            }
        }
        return total;
    }


    public static void main(String[] args) {
        int[] nums = new int[]{1, 2, 2, 3, 1, 4};
        System.out.println(maxFrequencyElements(nums));

    }
}
