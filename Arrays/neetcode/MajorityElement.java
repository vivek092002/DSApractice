package com.takeyouforward.Arrays.neetcode;

import java.util.HashMap;
import java.util.Map;

public class MajorityElement {
    public static void main(String[] args) {
        int[] nums = {5,5,1,1,1,5,5};
        System.out.println(majorityEle3(nums));
    }

    //using the nested loop
    //O(N^2) and O(1)
    public static int majorityEle(int[] nums){

        for (int i = 0; i < nums.length; i++) {
            int count = 0;
            for (int j = i; j < nums.length; j++) {
                if (nums[j] == nums[i]){
                    count++;
                }
            }

            if (count > nums.length / 2){
                return nums[i];
            }
        }
        return -1;
    }

    //using hashmap and counting the elements in O(1)
    //O(N) and O(N)
    public static int majorityEle2(int[] nums){
        Map<Integer, Integer> map = new HashMap<>();
        for (int num : nums){
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        //iterate through the array
        for (Map.Entry<Integer, Integer> entries : map.entrySet()){
            if (entries.getValue() > nums.length / 2){
                return entries.getKey();
            }
        }
        return -1;
    }

    //The Boyer-Moore algorithm works by maintaining a candidate and a count. When we see the candidate, we increment the count; otherwise, we decrement it. When the count reaches 0, we pick a new candidate. Since the majority element appears more than half the time, it will survive this elimination process and remain as the final candidate.
    public static int majorityEle3(int[] nums){
        int element = 0;
        int count = 0;
        for (int i = 0; i < nums.length; i++) {
            if (count == 0){
                element = nums[i];
                count++;
            } else if (element == nums[i]){
                count++;
            } else {
                count--;
            }
        }
        int count1 = 0;
        for (int i = 0; i < nums.length; i++) {
            if (element == nums[i]){
                count1++;
            }
        }
        if (count1 > nums.length/2){
            return element;
        }
        return -1;
    }
}
