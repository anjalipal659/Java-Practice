package LeetCodeJava;


import java.util.Arrays;

public class RedundantConnection {

    static int[] parent;

    public static int find(int x) {
        if (parent[x] != x) {
            parent[x] = find(parent[x]);
        }

        return parent[x];
    }

    public static int[] findRedundantConnection(int[][] edges) {
        parent = new int[edges.length + 1];

        for (int i = 0; i < parent.length; i++) {
            parent[i] = i;
        }

        for (int[] edge : edges) {
            int root1 = find(edge[0]);
            int root2 = find(edge[1]);

            if (root1 == root2) {
                return edge;
            }

            parent[root1] = root2;
        }

        return new int[0];
    }

    public static void main(String[] args) {
        int[][] edges = {
            {1, 2},
            {1, 3},
            {2, 3}
        };

        System.out.println(
            Arrays.toString(findRedundantConnection(edges))
        );
    }
}
