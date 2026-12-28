package LeetCodeJava;

import java.util.*;

public class PossibleBipartition {
    public static boolean possibleBipartition(
            int n, int[][] dislikes) {

        List<List<Integer>> graph = new ArrayList<>();

        for (int i = 0; i <= n; i++) {
            graph.add(new ArrayList<>());
        }

        for (int[] pair : dislikes) {
            graph.get(pair[0]).add(pair[1]);
            graph.get(pair[1]).add(pair[0]);
        }

        int[] color = new int[n + 1];

        for (int i = 1; i <= n; i++) {
            if (color[i] != 0) continue;

            Queue<Integer> queue = new LinkedList<>();
            queue.offer(i);
            color[i] = 1;

            while (!queue.isEmpty()) {
                int current = queue.poll();

                for (int next : graph.get(current)) {
                    if (color[next] == 0) {
                        color[next] = -color[current];
                        queue.offer(next);
                    } else if (color[next] == color[current]) {
                        return false;
                    }
                }
            }
        }

        return true;
    }

    public static void main(String[] args) {
        int[][] dislikes = {
            {1, 2}, {1, 3}, {2, 4}
        };

        System.out.println(
            possibleBipartition(4, dislikes)
        );
    }
}