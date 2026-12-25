package LeetCodeJava;

public class CarPooling {
    public static boolean carPooling(int[][] trips, int capacity) {
        int[] changes = new int[1001];

        for (int[] trip : trips) {
            int passengers = trip[0];
            int start = trip[1];
            int end = trip[2];

            changes[start] += passengers;
            changes[end] -= passengers;
        }

        int current = 0;

        for (int change : changes) {
            current += change;

            if (current > capacity) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {
        int[][] trips = {
            {2, 1, 5},
            {3, 3, 7}
        };

        System.out.println(carPooling(trips, 4));
    }
}