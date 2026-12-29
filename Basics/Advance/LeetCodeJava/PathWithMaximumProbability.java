package LeetCodeJava;

import java.util.*;

public class PathWithMaximumProbability {
    public static double maxProbability(
            int n, int[][] edges, double[] succProb,
            int start, int end) {

        List<List<double[]>> graph = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            graph.add(new ArrayList<>());
        }

        for (int i = 0; i < edges.length; i++) {
            int u = edges[i][0];
            int v = edges[i][1];

            graph.get(u).add(new double[]{v, succProb[i]});
            graph.get(v).add(new double[]{u, succProb[i]});
        }

        double[] probability = new double[n];
        probability[start] = 1.0;

        PriorityQueue<double[]> pq = new PriorityQueue<>(
            (a, b) -> Double.compare(b[1], a[1])
        );

        pq.offer(new double[]{start, 1.0});

        while (!pq.isEmpty()) {
            double[] current = pq.poll();

            int node = (int) current[0];
            double prob = current[1];

            if (node == end) return prob;

            if (prob < probability[node]) continue;

            for (double[] next : graph.get(node)) {
                int neighbour = (int) next[0];
                double newProb = prob * next[1];

                if (newProb > probability[neighbour]) {
                    probability[neighbour] = newProb;
                    pq.offer(new double[]{
                        neighbour, newProb
                    });
                }
            }
        }

        return 0.0;
    }

    public static void main(String[] args) {
        int[][] edges = {
            {0, 1}, {1, 2}, {0, 2}
        };

        double[] probabilities = {0.5, 0.5, 0.2};

        System.out.println(
            maxProbability(3, edges, probabilities, 0, 2)
        );
    }
}