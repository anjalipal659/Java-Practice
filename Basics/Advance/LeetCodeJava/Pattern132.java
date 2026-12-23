package LeetCodeJava;


import java.util.Stack;

public class Pattern132 {

    public static boolean find132pattern(int[] nums) {
        Stack<Integer> stack = new Stack<>();

        int middle = Integer.MIN_VALUE;

        for (int i = nums.length - 1; i >= 0; i--) {

            if (nums[i] < middle) {
                return true;
            }

            while (!stack.isEmpty()
                    && nums[i] > stack.peek()) {
                middle = stack.pop();
            }

            stack.push(nums[i]);
        }

        return false;
    }

    public static void main(String[] args) {
        int[] nums = {3, 1, 4, 2};

        System.out.println(find132pattern(nums));
    }
}
