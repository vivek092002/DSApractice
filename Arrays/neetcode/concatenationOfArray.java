package com.takeyouforward.Arrays.neetcode;

import java.util.Arrays;

public class concatenationOfArray {
    public static void main(String[] args) {
        int[] nums = {1,4,1,2};
        System.out.println(Arrays.toString(getConcatenation(nums)));
        System.out.println(Arrays.toString(getConcatenation2(nums)));
    }

    //two pass
    public static int[] getConcatenation(int[] arr){
        int[] res = new int[2*arr.length];
        for (int i = 0; i < arr.length; i++) {
            res[i] = arr[i];
        }
        int temp = 0;
        for (int i = arr.length; i < 2 * arr.length; i++) {
            res[i] = arr[temp++];
        }

        return res;
    }

    //one pass
    public static int[] getConcatenation2(int[] arr){
        int[] res = new int[2 * arr.length];
        for (int i = 0; i < arr.length; i++) {
            res[i] = res[arr.length+i] = arr[i];
        }
        return res;
    }
}
