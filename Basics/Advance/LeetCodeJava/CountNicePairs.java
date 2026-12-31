package LeetCodeJava;

import java.util.*;

public class CountNicePairs {
    private static final int MOD = 1_000_000_007;

    public static int reverse(int num) {
        int result = 0;

        while (num > 0) {
            result = result * 10 + num % 10;
            num /= 10;
        }

        return result;
    }

    public static int countNicePairs(int[] nums) {
        Map<Integer, Integer> map = new HashMap<>();

        long answer = 0;

        for (int num : nums) {
            int key = num - reverse(num);

            int previousCount = map.getOrDefault(key, 0);

            answer = (answer + previousCount) % MOD;

            map.put(key, previousCount + 1);
        }

        return (int) answer;
    }

    public static void main(String[] args) {
        int[] nums = {42, 11, 1, 97};

        System.out.println(countNicePairs(nums));
    }
}