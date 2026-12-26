package LeetCodeJava;

import java.util.*;

public class OpenTheLock {
    public static int openLock(
            String[] deadends, String target) {

        Set<String> dead = new HashSet<>(
            Arrays.asList(deadends)
        );

        if (dead.contains("0000")) return -1;
        if (target.equals("0000")) return 0;

        Queue<String> queue = new LinkedList<>();
        Set<String> visited = new HashSet<>();

        queue.offer("0000");
        visited.add("0000");

        int steps = 0;

        while (!queue.isEmpty()) {
            int size = queue.size();
            steps++;

            for (int i = 0; i < size; i++) {
                String current = queue.poll();

                for (int j = 0; j < 4; j++) {
                    for (int move : new int[]{-1, 1}) {
                        char[] chars = current.toCharArray();

                        int digit = chars[j] - '0';
                        digit = (digit + move + 10) % 10;
                        chars[j] = (char) ('0' + digit);

                        String next = new String(chars);

                        if (next.equals(target)) return steps;

                        if (!dead.contains(next)
                                && visited.add(next)) {
                            queue.offer(next);
                        }
                    }
                }
            }
        }

        return -1;
    }

    public static void main(String[] args) {
        String[] deadends = {
            "0201", "0101", "0102", "1212", "2002"
        };

        System.out.println(
            openLock(deadends, "0202")
        );
    }
}