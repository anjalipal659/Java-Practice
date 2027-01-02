package LeetCodeJava;

import java.util.*;

public class MaximumMovesInGrid {
    public static int maxMoves(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;

        int[][] dp = new int[m][n];

        int answer = 0;

        for (int col = n - 2; col >= 0; col--) {
            for (int row = 0; row < m; row++) {

                int[] directions = {-1, 0, 1};

                for (int direction : directions) {
                    int nextRow = row + direction;
                    int nextCol = col + 1;

                    if (nextRow >= 0 && nextRow < m
                            && grid[nextRow][nextCol] > grid[row][col]) {

                        dp[row][col] = Math.max(
                            dp[row][col],
                            1 + dp[nextRow][nextCol]
                        );
                    }
                }

                if (col == 0) {
                    answer = Math.max(answer, dp[row][col]);
                }
            }
        }

        return answer;
    }

    public static void main(String[] args) {
        int[][] grid = {
            {2, 4, 3, 5},
            {5, 4, 9, 3},
            {3, 4, 2, 11},
            {10, 9, 13, 15}
        };

        System.out.println(maxMoves(grid));
    }
}