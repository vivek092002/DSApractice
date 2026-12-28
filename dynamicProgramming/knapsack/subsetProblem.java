package com.takeyouforward.dynamicProgramming.knapsack;

public class subsetProblem {
    public static void main(String[] args) {
        int[] arr = {2,3,7,8,10};
        int sum = 11;
        System.out.println(subsetSum(arr,sum));
    }

    public static boolean subsetSum(int[] arr, int sum){
        int n = arr.length;
        boolean[][] dp = new boolean[n+1][sum+1];

        //this is the initialization
        for (int i = 0; i <= n; i++) {
            for (int j = 0; j <= sum; j++) {
                if (i == 0) dp[i][j] = false;
                if (j == 0) dp[i][j] = true;
            }
        }

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= sum; j++) {
                if (arr[i - 1] <= j ){
                    dp[i][j] = dp[i-1][j - arr[i-1]] || dp[i-1][j];
                } else {
                    dp[i][j] = dp[i-1][j];
                }
            }
        }
        return dp[n][sum];
    }
}

/*
## Subset Sum — Easy Revision Note

**Idea:** Pick some numbers from `arr[]` to hit `sum` (`true` / `false`).

**Just like 0/1 Knapsack:**
- For each number, you have **2 choices**: **take it** or **skip it**.
- Use **`||`** (OR) — if *either* choice works, the answer is `true`.

**Table Setup:**
- **Col 0 (`j == 0`) = `true`** → sum `0` is always possible (pick nothing).
- **Row 0 (`i == 0`) = `false`** → with `0` numbers, you can't make sum > `0`.
- **Corner `t[0][0]` = `true`** (set `j == 0` *after* `i == 0`).

**Formula:**
if (arr[i - 1] <= j)
    t[i][j] = t[i - 1][j - arr[i - 1]] || t[i - 1][j]; // take OR skip
else
    t[i][j] = t[i - 1][j]; // too big, skip

**Answer:** `t[n][sum]` | **Time & Space:** `O(n * sum)`

> **Note:** Think of `t[i][j]` as: *"Can the first `i` numbers make sum `j`?"*
> Watch out for `arr[i - 1]` (not `arr[i] - 1`).
* */