package LeetCodeJava;


import java.util.Arrays;

public class SingleNumberIII {

    public static int[] singleNumber(int[] nums) {
        int xor = 0;

        for (int num : nums) {
            xor ^= num;
        }

        int bit = xor & -xor;

        int first = 0;
        int second = 0;

        for (int num : nums) {
            if ((num & bit) == 0) {
                first ^= num;
            } else {
                second ^= num;
            }
        }

        return new int[]{first, second};
    }

    public static void main(String[] args) {
        int[] nums = {1, 2, 1, 3, 2, 5};

        System.out.println(Arrays.toString(singleNumber(nums)));
    }
}
