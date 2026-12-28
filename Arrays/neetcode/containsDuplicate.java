package com.takeyouforward.Arrays.neetcode;

import java.util.HashSet;
import java.util.Set;

public class containsDuplicate {
    public static void main(String[] args) {
        int[] nums = {1,2,3,3};
        System.out.println(hasDuplicate(nums));
        System.out.println(hasDuplicates(nums));
    }

    //brute force
    //O(n ^ 2) and O(1)
    public static boolean hasDuplicate(int[] nums){
        for (int i = 0; i < nums.length; i++) {
            for (int j = i+1; j < nums.length; j++) {
                if (nums[i] == nums[j]){
                    return true;
                }
            }
        }
        return false;
    }

    //second way is sorting and find the same adjacent element

    //using hash set
    //O(n) and O(n)
    public static boolean hasDuplicates(int[] nums){
        Set<Integer> set = new HashSet<>();
        for (int num : nums){
            if (set.contains(num)){
                return true;
            }
            set.add(num);
        }
        return false;
    }
}
