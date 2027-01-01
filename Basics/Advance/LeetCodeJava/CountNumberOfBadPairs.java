package LeetCodeJava;

import java.util.*;

public class CountNumberOfBadPairs {
    public static long countBadPairs(int[] nums) {
        Map<Integer, Integer> map = new HashMap<>();

        long goodPairs = 0;
        int n = nums.length;

        for (int i = 0; i < n; i++) {
            int key = nums[i] - i;

            goodPairs += map.getOrDefault(key, 0);

            map.put(key, map.getOrDefault(key, 0) + 1);
        }

        long totalPairs = (long) n * (n - 1) / 2;

        return totalPairs - goodPairs;
    }

    public static void main(String[] args) {
        int[] nums = {4, 1, 3, 3};

        System.out.println(countBadPairs(nums));
    }
}