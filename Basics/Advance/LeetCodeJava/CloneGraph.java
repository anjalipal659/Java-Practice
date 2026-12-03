package LeetCodeJava;


import java.util.*;

public class CloneGraph {

    static class Node {
        int val;
        List<Node> neighbors;

        Node(int val) {
            this.val = val;
            neighbors = new ArrayList<>();
        }
    }

    public static Node cloneGraph(Node node) {

        if (node == null) return null;

        Map<Node, Node> visited = new HashMap<>();

        return dfs(node, visited);
    }

    private static Node dfs(
            Node node, Map<Node, Node> visited) {

        if (visited.containsKey(node)) {
            return visited.get(node);
        }

        Node copy = new Node(node.val);

        visited.put(node, copy);

        for (Node neighbor : node.neighbors) {
            copy.neighbors.add(dfs(neighbor, visited));
        }

        return copy;
    }

    public static void main(String[] args) {

        Node first = new Node(1);
        Node second = new Node(2);
        Node third = new Node(3);
        Node fourth = new Node(4);

        first.neighbors.add(second);
        first.neighbors.add(fourth);

        second.neighbors.add(first);
        second.neighbors.add(third);

        third.neighbors.add(second);
        third.neighbors.add(fourth);

        fourth.neighbors.add(first);
        fourth.neighbors.add(third);

        Node cloned = cloneGraph(first);

        for (Node neighbor : cloned.neighbors) {
            System.out.print(neighbor.val + " ");
        }
    }
}
