package LeetCodeJava;

import java.util.*;

public class FrequencyOfMostFrequentElement {
    public static int maxFrequency(int[] nums, int k) {
        Arrays.sort(nums);

        int left = 0;
        long sum = 0;
        int answer = 1;

        for (int right = 0; right < nums.length; right++) {
            sum += nums[right];

            while ((long) nums[right] * (right - left + 1)
                    - sum > k) {
                sum -= nums[left];
                left++;
            }

            answer = Math.max(answer, right - left + 1);
        }

        return answer;
    }

    public static void main(String[] args) {
        int[] nums = {1, 2, 4};

        System.out.println(maxFrequency(nums, 5));
    }
}