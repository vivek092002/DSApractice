package com.takeyouforward.Arrays.neetcode;

import java.util.Arrays;

public class SortArray {
    public static void main(String[] args) {
        int[] nums = {10, 9, 1, 1, 1, 1, 2, 3, 1};
        System.out.println(Arrays.toString(sort(nums)));
    }

    //bubble sort
    public static int[] sort(int[] nums){
        for (int i = 0; i < nums.length; i++) {
            for (int j = i+1; j < nums.length; j++) {
                if (nums[i] > nums[j]){
                    int temp = nums[i];
                    nums[i] = nums[j];
                    nums[j] = temp;
                }
            }
        }
        return nums;
    }
}
