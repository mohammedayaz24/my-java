package com.ayaz;

public class MaxSumSubarray {
    public static int sliding(int[] nums,int k){
        int maxWindowSum = 0;
        int low = 0;
        int high = k-1;
        int n = nums.length-1;

        for(int i = 0; i <= high; i++){
            maxWindowSum+=nums[i];
        }

        int result = Integer.MIN_VALUE;
        while(high<=n){
            result = Math.max(result,maxWindowSum);
            maxWindowSum = maxWindowSum - nums[low];
            low++;
            high++;

            if(high == n){
                break;
            }
            maxWindowSum = maxWindowSum + nums[high];

        }
        return result;

    }

    public static void main(String[] args) {
        int[] nums = {100,200,300,400};
        int k = 2;
        System.out.println(sliding(nums,k));

    }
}
