package LeetCodeJava;


public class MinimumFallingPathSum {

    public static int minFallingPathSum(int[][] matrix) {
        int n = matrix.length;

        int[][] dp = new int[n][n];

        for (int j = 0; j < n; j++) {
            dp[0][j] = matrix[0][j];
        }

        for (int i = 1; i < n; i++) {
            for (int j = 0; j < n; j++) {

                int min = dp[i - 1][j];

                if (j > 0) {
                    min = Math.min(min, dp[i - 1][j - 1]);
                }

                if (j < n - 1) {
                    min = Math.min(min, dp[i - 1][j + 1]);
                }

                dp[i][j] = matrix[i][j] + min;
            }
        }

        int result = Integer.MAX_VALUE;

        for (int j = 0; j < n; j++) {
            result = Math.min(result, dp[n - 1][j]);
        }

        return result;
    }

    public static void main(String[] args) {
        int[][] matrix = {
            {2, 1, 3},
            {6, 5, 4},
            {7, 8, 9}
        };

        System.out.println(minFallingPathSum(matrix));
    }
}
