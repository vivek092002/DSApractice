package com.takeyouforward.dynamicProgramming.knapsack;

//wt  = [1, 3, 4, 5]
//val = [1, 4, 5, 7]
//W   = 7

import java.util.Arrays;

public class knapsackProblem {

    static int[][] dp;

    public static void main(String[] args) {
        int[] wt = {1, 3, 4, 5};
        int[] val = {1, 4, 5, 7};
        int weight = 7;
        int n = wt.length;

        //filling dp array
        dp = new int[n+1][weight+1];
        for (int[] rows: dp){
            Arrays.fill(rows, -1);
        }

        System.out.println(knapsack2(wt, val, weight, n));
    }

    //using proper recursion
    public static int knapsack(int[] wt, int[] val, int weight, int n){
        if (n == 0 || weight == 0){
            return 0;
        }
        if (wt[n-1] <= weight){
            return Math.max(val[n-1] + knapsack(wt, val, weight - wt[n-1], n-1), knapsack(wt, val, weight,n-1));
        } else {
            return knapsack(wt, val, weight, n-1);
        }
    }

    //using memoization
    public static int knapsack2(int[] wt, int[] val, int weight, int n){
        if (n == 0 || weight == 0){
            return 0; //this is the maximized profit
        }

        if (dp[n][weight] != -1){
            return dp[n][weight];
        }

        if (wt[n-1] <= weight){
            return dp[n][weight] = Math.max(val[n-1] + knapsack2(wt, val, weight - wt[n-1], n-1),
                    knapsack2(wt, val, weight, n-1));
        } else {
            return dp[n][weight] = knapsack2(wt, val, weight, n-1);
        }
    }
}
