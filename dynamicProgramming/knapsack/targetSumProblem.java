package com.takeyouforward.dynamicProgramming.knapsack;

public class targetSumProblem {
    static void main() {
        int[] arr = {1,1,2,3};
        int target = 1;
        System.out.println(targetSum(arr,target));
    }

    //using top down approach
    public static int targetSum(int[] arr, int target){
        int n = arr.length;
        int total = 0;
        for (int i : arr){
            total += i;
        }

        if (Math.abs(target) > total || (total - target) % 2 != 0){
            return 0;
        }

        int s2 = (total - target) / 2;
        return perfectSum(arr,s2, n);
    }

    private static int perfectSum(int[] arr, int sum, int n){
        int[][] dp = new int[n+1][sum+1];
        dp[0][0] = 1;

        for (int i = 1; i <= n; i++) {
            for (int j = 0; j <= sum; j++) {
                if (arr[i-1] <= j){
                    dp[i][j] = dp[i-1][j-arr[i-1]] + dp[i-1][j];
                } else {
                    dp[i][j] = dp[i-1][j];
                }
            }
        }
        return dp[n][sum];
    }
}
