package com.takeyouforward.Arrays.neetcode;

import java.util.Arrays;

public class validAnagram {
    public static void main(String[] args) {
        String s = "racecar";
        String t = "carrace";
        System.out.println(isAnagram(s,t));
        System.out.println(isAnagram2(s,t));
    }

    //using sorting method
    //O(mlogm + nlogn) and O(m+n)
    public static boolean isAnagram(String s, String t){
        if (s.length() != t.length()){
            return false;
        }

        char[] temp1 = s.toCharArray();
        char[] temp2 = t.toCharArray();
        Arrays.sort(temp1);
        Arrays.sort(temp2);
        return Arrays.equals(temp1, temp2);
    }

    //using hash table
    //O(n+m) and O(1)
    public static boolean isAnagram2(String s, String t){
        if (s.length() != t.length()){
            return false;
        }
        int[] hash = new int[26];
        for (int i = 0; i < s.length(); i++) {
            hash[s.charAt(i) - 'a']++;
            hash[t.charAt(i) - 'a']--;
        }

        for (int val : hash){
            if (val != 0){
                return false;
            }
        }
        return true;
    }
}
