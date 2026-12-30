package LeetCodeJava;

import java.util.*;

public class ShortestAlternatingPaths {
    public static int[] shortestAlternatingPaths(
            int n, int[][] redEdges, int[][] blueEdges) {

        List<List<Integer>>[] graph = new ArrayList[2];

        for (int color = 0; color < 2; color++) {
            graph[color] = new ArrayList<>();

            for (int i = 0; i < n; i++) {
                graph[color].add(new ArrayList<>());
            }
        }

        for (int[] edge : redEdges) {
            graph[0].get(edge[0]).add(edge[1]);
        }

        for (int[] edge : blueEdges) {
            graph[1].get(edge[0]).add(edge[1]);
        }

        int[][] distance = new int[n][2];

        for (int[] row : distance) {
            Arrays.fill(row, -1);
        }

        Queue<int[]> queue = new LinkedList<>();

        // 0 = last edge red, 1 = last edge blue
        queue.offer(new int[]{0, 0});
        queue.offer(new int[]{0, 1});

        distance[0][0] = 0;
        distance[0][1] = 0;

        while (!queue.isEmpty()) {
            int[] current = queue.poll();

            int node = current[0];
            int lastColor = current[1];

            int nextColor = 1 - lastColor;

            for (int next : graph[nextColor].get(node)) {
                if (distance[next][nextColor] == -1) {
                    distance[next][nextColor] =
                        distance[node][lastColor] + 1;

                    queue.offer(
                        new int[]{next, nextColor}
                    );
                }
            }
        }

        int[] answer = new int[n];

        for (int i = 0; i < n; i++) {
            int redDistance = distance[i][0];
            int blueDistance = distance[i][1];

            if (redDistance == -1) {
                answer[i] = blueDistance;
            } else if (blueDistance == -1) {
                answer[i] = redDistance;
            } else {
                answer[i] = Math.min(
                    redDistance, blueDistance
                );
            }
        }

        return answer;
    }

    public static void main(String[] args) {
        int[][] redEdges = {
            {0, 1}
        };

        int[][] blueEdges = {
            {1, 2}
        };

        System.out.println(
            Arrays.toString(
                shortestAlternatingPaths(
                    3, redEdges, blueEdges
                )
            )
        );
    }
}