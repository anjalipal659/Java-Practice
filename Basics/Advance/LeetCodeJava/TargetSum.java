package LeetCodeJava;

public class TargetSum {

    public static int findTargetSumWays(int[] nums, int target) {
        int sum = 0;

        for (int num : nums) {
            sum += num;
        }

        if (target > sum || target < -sum) {
            return 0;
        }

        int offset = sum;
        int[] dp = new int[2 * sum + 1];

        dp[offset] = 1;

        for (int num : nums) {
            int[] next = new int[2 * sum + 1];

            for (int i = 0; i < dp.length; i++) {
                if (dp[i] != 0) {
                    next[i + num] += dp[i];
                    next[i - num] += dp[i];
                }
            }

            dp = next;
        }

        return dp[target + offset];
    }

    public static void main(String[] args) {
        int[] nums = {1, 1, 1, 1, 1};
        int target = 3;

        System.out.println(
            findTargetSumWays(nums, target)
        );
    }
}