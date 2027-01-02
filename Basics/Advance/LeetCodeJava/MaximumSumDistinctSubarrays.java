package LeetCodeJava;

import java.util.*;

public class MaximumSumDistinctSubarrays {
    public static long maximumSubarraySum(int[] nums, int k) {
        Map<Integer, Integer> map = new HashMap<>();

        long sum = 0;
        long answer = 0;

        int left = 0;

        for (int right = 0; right < nums.length; right++) {
            sum += nums[right];

            map.put(nums[right],
                map.getOrDefault(nums[right], 0) + 1);

            while (right - left + 1 > k) {
                int value = nums[left];

                sum -= value;

                map.put(value, map.get(value) - 1);

                if (map.get(value) == 0) {
                    map.remove(value);
                }

                left++;
            }

            if (right - left + 1 == k && map.size() == k) {
                answer = Math.max(answer, sum);
            }
        }

        return answer;
    }

    public static void main(String[] args) {
        int[] nums = {1, 5, 4, 2, 9, 9, 9};

        System.out.println(maximumSubarraySum(nums, 3));
    }
}