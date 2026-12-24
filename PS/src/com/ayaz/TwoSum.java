import java.util.*;
import java.util.HashMap;

public class TwoSum {
    public static int[] twoSums(int[] nums, int target){
        HashMap<Integer,Integer> map = new HashMap<>();

        for(int i = 0; i<nums.length; i++){
            int req_num = target - nums[i];
            if(map.containsKey(req_num)){
                int[] arr = {map.get(req_num),i};
                return arr;
            }
            map.put(nums[i],i);
        }
        return null;
    }

    public static void main(String[] args) {
        int[] nums = {3,5,5,6,4};
        int target = 7;
        System.out.println(Arrays.toString(twoSums(nums, target)));
    }
}