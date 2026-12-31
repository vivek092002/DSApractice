package com.takeyouforward.dynamicProgramming.knapsack;

import java.util.Arrays;

public class countSubsetsWithGivenSumProblem {
    static void main() {
        int[] arr = {2,3,5,6,8,10};
        int sum = 10;
        int n = arr.length;
        int[][] dp = new int[n + 1][sum + 1];
        for (int[] row : dp) {
            Arrays.fill(row, -1);
        }
        System.out.println(countMemo(arr, sum, arr.length, dp));
    }

    //brute force using recursion
    public static int countSubsetsSum(int[] arr, int sum, int i){
        //base case
        if (sum == 0) return 1;
        if (i == 0) return 0;

        if (arr[i-1] <= sum){
            int notTake = countSubsetsSum(arr, sum, i - 1);
            int take = countSubsetsSum(arr, sum - arr[i-1], i - 1);
            return take + notTake;
        } else {
            return countSubsetsSum(arr, sum, i - 1);
        }
    }


    public static int countMemo(int[] arr, int sum, int n, int[][] dp) {
        if (n == 0) {
            if (sum == 0) {
                return 1;  // Hit the exact target! That's 1 valid way.
            } else {
                return 0;  // Still need more sum, but no numbers left! 0 ways.
            }
        }

        if (dp[n][sum] != -1) {
            return dp[n][sum];
        }

        if (arr[n - 1] <= sum) {
            int take = countMemo(arr, sum - arr[n - 1], n - 1, dp);
            int skip = countMemo(arr, sum, n - 1, dp);
            return dp[n][sum] = take + skip;
        } else {
            return dp[n][sum] = countMemo(arr, sum, n - 1, dp);
        }
    }

//    public static int countTopDown(int[] arr, int sum){
//        int n = arr.length;
//        int[][] dp = new int[n+1][sum+1];
//
//        dp[0][0] = 1;
//        for (int i = 1; i <= n; i++) {
//            for (int j = 0; j <= sum; j++) {
//
//            }
//        }
//    }

}
