package LeetCodeJava;

public class KRadiusSubarrayAverages {
    public static int[] getAverages(int[] nums, int k) {
        int n = nums.length;
        int[] answer = new int[n];

        java.util.Arrays.fill(answer, -1);

        if (k == 0) {
            return nums.clone();
        }

        int windowSize = 2 * k + 1;

        if (windowSize > n) {
            return answer;
        }

        long sum = 0;

        for (int i = 0; i < windowSize; i++) {
            sum += nums[i];
        }

        answer[k] = (int) (sum / windowSize);

        for (int i = windowSize; i < n; i++) {
            sum += nums[i];
            sum -= nums[i - windowSize];

            answer[i - k] = (int) (sum / windowSize);
        }

        return answer;
    }

    public static void main(String[] args) {
        int[] nums = {7, 4, 3, 9, 1, 8, 5, 2, 6};

        System.out.println(
            java.util.Arrays.toString(getAverages(nums, 1))
        );
    }
}