package com.takeyouforward.Arrays.neetcode;

import java.util.Arrays;
import java.util.Scanner;

public class longestCommonPrefix {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] str = {"bat", "bag", "bank", "band"};
        System.out.println(longestPrefix(str));
        System.out.println(longestPrefix2(str));
        sc.close();
    }

    //using sorting and comparing the last two words
    //O(n*mlogm) and O(1)
    public static String longestPrefix(String[] strs){
        if (strs.length == 1){
            return strs[0];
        }

        Arrays.sort(strs);
        //then compare the first and last element
        int min = Math.min(strs[0].length(), strs[strs.length - 1].length());
        for (int i = 0; i < min; i++) {
            if (strs[0].charAt(i) != strs[strs.length-1].charAt(i)){
                return strs[0].substring(0, i);
            }
        }

        return strs[0];
    }

    //for optimizing we will use vertical scan which means checking col
    public static String longestPrefix2(String[] strs){
        if (strs.length == 0){
            return "";
        }
        if (strs.length == 1){
            return strs[0];
        }

        //traverse character by character
        for (int i = 0; i < strs[0].length(); i++) {
            char ch = strs[0].charAt(i);
            for (int j = 1; j < strs.length; j++) {
                // If the current string ends or characters do not match, return prefix
                if (i == strs[j].length() || strs[j].charAt(i) != ch){
                    return strs[0].substring(0,i);
                }
            }
        }
        return strs[0];
    }
}
