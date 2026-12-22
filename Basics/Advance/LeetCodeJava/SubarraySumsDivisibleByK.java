package LeetCodeJava;



public class SubarraySumsDivisibleByK {

    public static int subarraysDivByK(int[] nums, int k) {
        int[] remainderCount = new int[k];

        remainderCount[0] = 1;

        int sum = 0;
        int result = 0;

        for (int num : nums) {
            sum += num;

            int remainder = ((sum % k) + k) % k;

            result += remainderCount[remainder];

            remainderCount[remainder]++;
        }

        return result;
    }

    public static void main(String[] args) {
        int[] nums = {4, 5, 0, -2, -3, 1};

        System.out.println(subarraysDivByK(nums, 5));
    }
}
