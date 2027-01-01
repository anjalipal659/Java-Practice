package LeetCodeJava;

import java.util.*;

public class EqualRowColumnPairs {
    public static int equalPairs(int[][] grid) {
        int n = grid.length;

        Map<String, Integer> map = new HashMap<>();

        for (int[] row : grid) {
            String key = Arrays.toString(row);
            map.put(key, map.getOrDefault(key, 0) + 1);
        }

        int answer = 0;

        for (int col = 0; col < n; col++) {
            StringBuilder key = new StringBuilder();

            for (int row = 0; row < n; row++) {
                key.append(grid[row][col]).append(",");
            }

            answer += map.getOrDefault(key.toString(), 0);
        }

        return answer;
    }

    public static void main(String[] args) {
        int[][] grid = {
            {3, 2, 1},
            {1, 7, 6},
            {2, 7, 7}
        };

        System.out.println(equalPairs(grid));
    }
}