package com.takeyouforward.Arrays.neetcode;

import java.util.Arrays;
import java.util.HashMap;

public class twoSum {
    public static void main(String[] args) {
        int[] nums = {3,4,5,6};
        int target = 7;
        System.out.println(Arrays.toString(sum(nums, target)));
        System.out.println(Arrays.toString(sum(nums, target)));
    }

    //using two loops
    //O(N^2) and O(1)
    public static int[] sum(int[] nums, int target){
        for (int i = 0; i < nums.length; i++) {
            for (int j = i+1; j < nums.length; j++) {
                if (nums[i] + nums[j] == target){
                    return new int[]{i , j};
                }
            }
        }
        return new int[]{-1, -1};
    }

    //using hash map
    public static int[] sum2(int[] nums, int target){
//        HashSet<Integer> set = new HashSet<>();
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            int diff = target - nums[i];
            if (map.containsKey((diff))){
                return new int[]{map.get(diff), i};
            }
            map.put(nums[i], i);
        }

        return new int[]{-1,-1};
    }
}
