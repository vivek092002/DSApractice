package com.takeyouforward.dynamicProgramming.knapsack;

public class MinimumSubSetSumProblem {
    static void main() {
        int[] arr = {1,6,11,5};
        int totalSum = 0;
        for (int j : arr) {
            totalSum += j;
        }

//        System.out.println(minimumDiffRecursion(arr, arr.length, 0, totalSum));
        System.out.println(minDiff(arr));
    }

    //recursion method
    public static int minimumDiffRecursion(int[] arr, int n , int s1, int totalSum){
        if (n == 0){
            return Math.abs(totalSum - 2*s1);
        }

        int take = minimumDiffRecursion(arr, n - 1, s1 + arr[n-1], totalSum);
        int skip = minimumDiffRecursion(arr, n - 1, s1, totalSum);

        return Math.min(take, skip);
    }

    public static int minDiff(int[] arr){
        int n = arr.length;
        int range = 0;
        for (int i : arr){
            range += i;
        }

        int half = range / 2;
        boolean[][] dp = new boolean[n+1][half + 1];

        //Initialization of the array
        for (int i = 0; i <= n; i++) {
            for (int j = 0; j <= half; j++) {
                if (i == 0) dp[i][j] = false;
                if (j == 0) dp[i][j] = true;
            }
        }

        //filling the array
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= half; j++) {
                if (arr[i-1] <= j){
                    dp[i][j] = dp[i-1][j - arr[i-1]] || dp[i-1][j];
                } else {
                    dp[i][j] = dp[i-1][j];
                }
            }
        }

        //check for the last row
        for (int i = half; i >= 0 ; i--) {
            if (dp[n][i]){
                return range - 2*i;
            }
        }
        return range;
    }

}
