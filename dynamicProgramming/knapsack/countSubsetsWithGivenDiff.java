package com.takeyouforward.dynamicProgramming.knapsack;

public class countSubsetsWithGivenDiff {
    static void main() {
        int[] arr = {1,1,2,3};
        int diff = 1;
        System.out.println(countSubsets(arr,diff));
    }

    public static int countSubsets(int[] arr, int diff){
        int total = 0;
        for (int i : arr){
            total += i;
        }

        //edge case
        if (diff > total || (total + diff) < 0 || (total + diff) % 2 != 0){
            return 0;
        }

        int temp = (total + diff) / 2;
        return perfectSum(arr, temp);
    }

    private static int perfectSum(int[] arr, int temp){
        int n = arr.length;
        int[][] dp = new int[n+1][temp+1];

        dp[0][0] = 1;
        for (int i = 1; i <= n; i++) {
            for (int j = 0; j <= temp; j++) {
                if (arr[i-1] <= j){
                    dp[i][j] = dp[i-1][j-arr[i-1]] + dp[i-1][j];
                } else {
                    dp[i][j] = dp[i-1][j];
                }
            }
        }
        return dp[n][temp];
    }
}
