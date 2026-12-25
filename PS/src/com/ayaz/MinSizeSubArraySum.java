package com.ayaz;

public class MinSizeSubArraySum {
    public static int minsub(int[] nums ,int target) {
        int low = 0;
        int high = 0;
        int result = Integer.MAX_VALUE;
        int n = nums.length-1;
        int sum = 0;

        while(high<=n){
            sum = sum + nums[high];

            while(sum >= target){
                int len = high - low + 1;
                result = Math.min(result,len);
                sum = sum - nums[low];
                low++;
            }
            high++;
        }
        return result;
    }
    public static void main(String[] args) {
        int[] nums = {1,2,4,4};
        int target = 4;
        System.out.println(minsub(nums,target));

    }
}
