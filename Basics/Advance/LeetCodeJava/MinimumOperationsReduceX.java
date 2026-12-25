package LeetCodeJava;

import java.util.*;

public class MinimumOperationsReduceX {
    public static int minOperations(int[] nums, int x) {
        int total = 0;
        for (int num : nums) total += num;

        int target = total - x;
        if (target == 0) return nums.length;

        int left = 0, sum = 0, maxLength = -1;

        for (int right = 0; right < nums.length; right++) {
            sum += nums[right];

            while (left <= right && sum > target) {
                sum -= nums[left++];
            }

            if (sum == target) {
                maxLength = Math.max(maxLength, right - left + 1);
            }
        }

        return maxLength == -1 ? -1 : nums.length - maxLength;
    }

    public static void main(String[] args) {
        int[] nums = {1, 1, 4, 2, 3};
        System.out.println(minOperations(nums, 5));
    }
}