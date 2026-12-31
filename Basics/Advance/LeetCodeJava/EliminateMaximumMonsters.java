package LeetCodeJava;

import java.util.*;

public class EliminateMaximumMonsters {
    public static int eliminateMaximum(
            int[] dist, int[] speed) {

        int n = dist.length;
        int[] arrivalTime = new int[n];

        for (int i = 0; i < n; i++) {
            arrivalTime[i] =
                (dist[i] + speed[i] - 1) / speed[i];
        }

        Arrays.sort(arrivalTime);

        for (int minute = 0; minute < n; minute++) {
            if (arrivalTime[minute] <= minute) {
                return minute;
            }
        }

        return n;
    }

    public static void main(String[] args) {
        int[] dist = {1, 3, 4};
        int[] speed = {1, 1, 1};

        System.out.println(
            eliminateMaximum(dist, speed)
        );
    }
}