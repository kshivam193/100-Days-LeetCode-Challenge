import java.util.*;

class Solution {
    int[][] dp;

    public int findTargetSumWays(int[] nums, int target) {
        dp = new int[nums.length][2001];

        for (int[] row : dp) {
            Arrays.fill(row, Integer.MIN_VALUE);
        }

        return solve(nums, 0, 0, target);
    }

    public int solve(int[] nums, int index, int sum, int target) {
        if (index == nums.length) {
            return sum == target ? 1 : 0;
        }

        if (dp[index][sum + 1000] != Integer.MIN_VALUE) {
            return dp[index][sum + 1000];
        }

        int plus = solve(nums, index + 1,
                         sum + nums[index], target);

        int minus = solve(nums, index + 1,
                          sum - nums[index], target);

        dp[index][sum + 1000] = plus + minus;

        return dp[index][sum + 1000];
    }
}
