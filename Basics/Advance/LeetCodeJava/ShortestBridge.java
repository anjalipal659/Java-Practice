package LeetCodeJava;

import java.util.*;

public class ShortestBridge {

    static int[][] directions = {
        {-1, 0}, {1, 0}, {0, -1}, {0, 1}
    };

    static Queue<int[]> queue = new LinkedList<>();

    public static int shortestBridge(int[][] grid) {
        int n = grid.length;
        boolean found = false;

        for (int i = 0; i < n && !found; i++) {
            for (int j = 0; j < n && !found; j++) {
                if (grid[i][j] == 1) {
                    dfs(grid, i, j);
                    found = true;
                }
            }
        }

        int steps = 0;

        while (!queue.isEmpty()) {
            int size = queue.size();

            for (int i = 0; i < size; i++) {
                int[] cell = queue.poll();

                for (int[] d : directions) {
                    int r = cell[0] + d[0];
                    int c = cell[1] + d[1];

                    if (r < 0 || r >= n || c < 0 || c >= n
                            || grid[r][c] == 2) {
                        continue;
                    }

                    if (grid[r][c] == 1) {
                        return steps;
                    }

                    grid[r][c] = 2;
                    queue.offer(new int[]{r, c});
                }
            }

            steps++;
        }

        return -1;
    }

    private static void dfs(int[][] grid, int r, int c) {
        int n = grid.length;

        if (r < 0 || r >= n || c < 0 || c >= n
                || grid[r][c] != 1) {
            return;
        }

        grid[r][c] = 2;
        queue.offer(new int[]{r, c});

        for (int[] d : directions) {
            dfs(grid, r + d[0], c + d[1]);
        }
    }

    public static void main(String[] args) {
        int[][] grid = {
            {0, 1},
            {1, 0}
        };

        System.out.println(shortestBridge(grid));
    }
}
