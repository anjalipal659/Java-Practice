package LeetCodeJava;

import java.util.*;

public class SmallestStringWithSwaps {
    static int[] parent;

    public static int find(int x) {
        if (parent[x] != x) {
            parent[x] = find(parent[x]);
        }
        return parent[x];
    }

    public static void union(int a, int b) {
        int rootA = find(a);
        int rootB = find(b);

        if (rootA != rootB) {
            parent[rootA] = rootB;
        }
    }

    public static String smallestStringWithSwaps(
            String s, List<List<Integer>> pairs) {

        int n = s.length();
        parent = new int[n];

        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        for (List<Integer> pair : pairs) {
            union(pair.get(0), pair.get(1));
        }

        Map<Integer, PriorityQueue<Character>> groups =
            new HashMap<>();

        for (int i = 0; i < n; i++) {
            int root = find(i);

            groups.computeIfAbsent(
                root, key -> new PriorityQueue<>()
            ).offer(s.charAt(i));
        }

        StringBuilder result = new StringBuilder();

        for (int i = 0; i < n; i++) {
            int root = find(i);
            result.append(groups.get(root).poll());
        }

        return result.toString();
    }

    public static void main(String[] args) {
        List<List<Integer>> pairs = new ArrayList<>();

        pairs.add(Arrays.asList(0, 3));
        pairs.add(Arrays.asList(1, 2));

        System.out.println(
            smallestStringWithSwaps("dcab", pairs)
        );
    }
}