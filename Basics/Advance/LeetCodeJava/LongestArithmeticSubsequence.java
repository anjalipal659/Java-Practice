package LeetCodeJava;


import java.util.*;

public class LongestArithmeticSubsequence {

    public static int longestArithSeqLength(int[] nums) {
        int n = nums.length;

        Map<Integer, Integer>[] dp = new HashMap[n];

        for (int i = 0; i < n; i++) {
            dp[i] = new HashMap<>();
        }

        int result = 2;

        for (int i = 1; i < n; i++) {
            for (int j = 0; j < i; j++) {

                int difference = nums[i] - nums[j];

                int length = dp[j].getOrDefault(
                    difference, 1
                ) + 1;

                dp[i].put(
                    difference,
                    Math.max(
                        dp[i].getOrDefault(difference, 0),
                        length
                    )
                );

                result = Math.max(result, length);
            }
        }

        return result;
    }

    public static void main(String[] args) {
        int[] nums = {3, 6, 9, 12};

        System.out.println(longestArithSeqLength(nums));
    }
}
