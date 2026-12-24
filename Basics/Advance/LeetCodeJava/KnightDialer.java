package LeetCodeJava;


public class KnightDialer {

    public static int knightDialer(int n) {
        int mod = 1_000_000_007;

        int[][] moves = {
            {4, 6},
            {6, 8},
            {7, 9},
            {4, 8},
            {0, 3, 9},
            {},
            {0, 1, 7},
            {2, 6},
            {1, 3},
            {2, 4}
        };

        long[] dp = new long[10];

        for (int i = 0; i < 10; i++) {
            dp[i] = 1;
        }

        for (int step = 2; step <= n; step++) {
            long[] next = new long[10];

            for (int digit = 0; digit < 10; digit++) {
                for (int destination : moves[digit]) {
                    next[destination] =
                        (next[destination] + dp[digit]) % mod;
                }
            }

            dp = next;
        }

        long result = 0;

        for (long count : dp) {
            result = (result + count) % mod;
        }

        return (int) result;
    }

    public static void main(String[] args) {
        System.out.println(knightDialer(3));
    }
}