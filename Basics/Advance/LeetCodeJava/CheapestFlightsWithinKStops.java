package LeetCodeJava;


import java.util.Arrays;

public class CheapestFlightsWithinKStops {

    public static int findCheapestPrice(
            int n, int[][] flights,
            int src, int dst, int k) {

        int[] distance = new int[n];
        Arrays.fill(distance, Integer.MAX_VALUE);

        distance[src] = 0;

        for (int i = 0; i <= k; i++) {
            int[] temp = distance.clone();

            for (int[] flight : flights) {
                int from = flight[0];
                int to = flight[1];
                int price = flight[2];

                if (distance[from] != Integer.MAX_VALUE) {
                    temp[to] = Math.min(
                        temp[to], distance[from] + price
                    );
                }
            }

            distance = temp;
        }

        return distance[dst] == Integer.MAX_VALUE
                ? -1 : distance[dst];
    }

    public static void main(String[] args) {
        int[][] flights = {
            {0, 1, 100},
            {1, 2, 100},
            {0, 2, 500}
        };

        System.out.println(
            findCheapestPrice(3, flights, 0, 2, 1)
        );
    }
}
