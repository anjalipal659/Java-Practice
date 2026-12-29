package LeetCodeJava;

public class NetworkConnected {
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

    public static int makeConnected(
            int n, int[][] connections) {

        if (connections.length < n - 1) {
            return -1;
        }

        parent = new int[n];

        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        for (int[] connection : connections) {
            union(connection[0], connection[1]);
        }

        int components = 0;

        for (int i = 0; i < n; i++) {
            if (find(i) == i) {
                components++;
            }
        }

        return components - 1;
    }

    public static void main(String[] args) {
        int[][] connections = {
            {0, 1}, {0, 2}, {0, 3},
            {1, 2}, {1, 3}
        };

        System.out.println(
            makeConnected(6, connections)
        );
    }
}
