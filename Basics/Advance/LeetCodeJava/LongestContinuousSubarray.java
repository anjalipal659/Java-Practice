package LeetCodeJava;

import java.util.*;

public class LongestContinuousSubarray {
    public static int longestSubarray(int[] nums, int limit) {
        TreeMap<Integer, Integer> map = new TreeMap<>();

        int left = 0;
        int answer = 0;

        for (int right = 0; right < nums.length; right++) {
            map.put(nums[right],
                map.getOrDefault(nums[right], 0) + 1);

            while ((long) map.lastKey() - map.firstKey() > limit) {
                int value = nums[left];

                map.put(value, map.get(value) - 1);

                if (map.get(value) == 0) {
                    map.remove(value);
                }

                left++;
            }

            answer = Math.max(answer, right - left + 1);
        }

        return answer;
    }

    public static void main(String[] args) {
        int[] nums = {8, 2, 4, 7};

        System.out.println(longestSubarray(nums, 4));
    }
}
