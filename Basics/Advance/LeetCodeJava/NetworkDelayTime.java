package LeetCodeJava;


import java.util.*;

public class NetworkDelayTime {

    public static int networkDelayTime(
            int[][] times, int n, int k) {

        List<int[]>[] graph = new ArrayList[n + 1];

        for (int i = 1; i <= n; i++) {
            graph[i] = new ArrayList<>();
        }

        for (int[] edge : times) {
            graph[edge[0]].add(
                new int[]{edge[1], edge[2]}
            );
        }

        int[] distance = new int[n + 1];
        Arrays.fill(distance, Integer.MAX_VALUE);

        PriorityQueue<int[]> pq = new PriorityQueue<>(
            (a, b) -> Integer.compare(a[1], b[1])
        );

        distance[k] = 0;
        pq.offer(new int[]{k, 0});

        while (!pq.isEmpty()) {
            int[] current = pq.poll();

            int node = current[0];
            int dist = current[1];

            if (dist > distance[node]) continue;

            for (int[] neighbor : graph[node]) {
                int next = neighbor[0];
                int newDist = dist + neighbor[1];

                if (newDist < distance[next]) {
                    distance[next] = newDist;
                    pq.offer(new int[]{next, newDist});
                }
            }
        }

        int answer = 0;

        for (int i = 1; i <= n; i++) {
            if (distance[i] == Integer.MAX_VALUE) {
                return -1;
            }

            answer = Math.max(answer, distance[i]);
        }

        return answer;
    }

    public static void main(String[] args) {
        int[][] times = {
            {2, 1, 1},
            {2, 3, 1},
            {3, 4, 1}
        };

        System.out.println(networkDelayTime(times, 4, 2));
    }
}
