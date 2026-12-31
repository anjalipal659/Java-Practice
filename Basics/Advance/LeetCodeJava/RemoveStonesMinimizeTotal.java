package LeetCodeJava;

import java.util.*;

public class RemoveStonesMinimizeTotal {
    public static int minStoneSum(int[] piles, int k) {
        PriorityQueue<Integer> maxHeap =
            new PriorityQueue<>(Collections.reverseOrder());

        int total = 0;

        for (int pile : piles) {
            maxHeap.offer(pile);
            total += pile;
        }

        for (int i = 0; i < k; i++) {
            int largest = maxHeap.poll();

            int remaining = largest - largest / 2;

            total -= largest - remaining;

            maxHeap.offer(remaining);
        }

        return total;
    }

    public static void main(String[] args) {
        int[] piles = {5, 4, 9};

        System.out.println(
            minStoneSum(piles, 2)
        );
    }
}