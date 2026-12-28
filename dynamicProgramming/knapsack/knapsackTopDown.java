package com.takeyouforward.dynamicProgramming.knapsack;


public class knapsackTopDown {
    public static void main(String[] args) {
        int[] wt = {1, 3, 4, 5};
        int[] val = {1, 4, 5, 7};
        int weight = 7;

        int n = wt.length;

        System.out.println(knapsackTopDownApproach(wt, val, weight, n));
    }

    public static int knapsackTopDownApproach(int[] wt, int[] val, int weight, int n){
        int[][] t = new int[n+1][weight+1];

        //changing the base condition of the recursive sol to initialization of the top down
        for (int i = 0; i <= n; i++) {
            for (int j = 0; j <= weight; j++) {
                if (i == 0 || j == 0){
                    t[i][j] = 0;
                }
            }
        }

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= weight; j++) {
                if (wt[i-1] <= j){
                    t[i][j] = Math.max(val[i-1] + t[i-1][j - wt[i-1]],
                            t[i-1][j]);
                } else {
                    t[i][j] = t[i-1][j];
                }
            }
        }
        return t[n][weight];
    }
}
