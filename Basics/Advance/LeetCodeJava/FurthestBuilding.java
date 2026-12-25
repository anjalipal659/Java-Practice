package LeetCodeJava;

import java.util.*;

public class FurthestBuilding {
    public static int furthestBuilding(
            int[] heights, int bricks, int ladders) {

        PriorityQueue<Integer> climbs = new PriorityQueue<>();

        for (int i = 0; i < heights.length - 1; i++) {
            int diff = heights[i + 1] - heights[i];

            if (diff > 0) {
                climbs.offer(diff);
            }

            if (climbs.size() > ladders) {
                bricks -= climbs.poll();
            }

            if (bricks < 0) {
                return i;
            }
        }

        return heights.length - 1;
    }

    public static void main(String[] args) {
        int[] heights = {4, 2, 7, 6, 9, 14, 12};

        System.out.println(
            furthestBuilding(heights, 5, 1)
        );
    }
}