package LeetCodeJava;


import java.util.*;

public class MinimumHeightTrees {
    public static List<Integer> findMinHeightTrees(
            int n, int[][] edges) {

        if (n == 1) {
            return Collections.singletonList(0);
        }

        List<Set<Integer>> graph = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            graph.add(new HashSet<>());
        }

        for (int[] edge : edges) {
            graph.get(edge[0]).add(edge[1]);
            graph.get(edge[1]).add(edge[0]);
        }

        List<Integer> leaves = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            if (graph.get(i).size() == 1) {
                leaves.add(i);
            }
        }

        int remaining = n;

        while (remaining > 2) {
            remaining -= leaves.size();

            List<Integer> newLeaves = new ArrayList<>();

            for (int leaf : leaves) {
                int neighbor = graph.get(leaf).iterator().next();

                graph.get(neighbor).remove(leaf);
                graph.get(leaf).clear();

                if (graph.get(neighbor).size() == 1) {
                    newLeaves.add(neighbor);
                }
            }

            leaves = newLeaves;
        }

        return leaves;
    }

    public static void main(String[] args) {
        int n = 4;

        int[][] edges = {
            {1, 0},
            {1, 2},
            {1, 3}
        };

        System.out.println(findMinHeightTrees(n, edges));
    }
}
