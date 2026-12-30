package LeetCodeJava;

import java.util.*;

public class ReorderRoutes {
    public static int minReorder(
            int n, int[][] connections) {

        List<List<int[]>> graph = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            graph.add(new ArrayList<>());
        }

        for (int[] edge : connections) {
            int u = edge[0];
            int v = edge[1];

            graph.get(u).add(new int[]{v, 1});
            graph.get(v).add(new int[]{u, 0});
        }

        boolean[] visited = new boolean[n];
        Queue<Integer> queue = new LinkedList<>();

        queue.offer(0);
        visited[0] = true;

        int answer = 0;

        while (!queue.isEmpty()) {
            int current = queue.poll();

            for (int[] edge : graph.get(current)) {
                int next = edge[0];
                int cost = edge[1];

                if (!visited[next]) {
                    visited[next] = true;
                    answer += cost;
                    queue.offer(next);
                }
            }
        }

        return answer;
    }

    public static void main(String[] args) {
        int[][] connections = {
            {0, 1}, {1, 3}, {2, 3},
            {4, 0}, {4, 5}
        };

        System.out.println(
            minReorder(6, connections)
        );
    }
}