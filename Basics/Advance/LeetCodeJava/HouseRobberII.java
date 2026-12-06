package LeetCodeJava;

public class HouseRobberII {

    public static int rob(int[] nums) {
        int n = nums.length;

        if (n == 1) {
            return nums[0];
        }

        return Math.max(
            robLinear(nums, 0, n - 2),
            robLinear(nums, 1, n - 1)
        );
    }

    private static int robLinear(int[] nums, int start, int end) {
        int previous = 0;
        int current = 0;

        for (int i = start; i <= end; i++) {
            int take = previous + nums[i];
            int skip = current;

            int next = Math.max(take, skip);

            previous = current;
            current = next;
        }

        return current;
    }

    public static void main(String[] args) {
        int[] houses = {2, 3, 2};

        System.out.println(rob(houses));
    }
}