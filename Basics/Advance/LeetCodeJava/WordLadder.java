package LeetCodeJava;

import java.util.*;

public class WordLadder {
    public static int ladderLength(
        String beginWord, String endWord, List<String> wordList
    ) {
        Set<String> words = new HashSet<>(wordList);

        if (!words.contains(endWord)) {
            return 0;
        }

        Queue<String> queue = new LinkedList<>();
        queue.offer(beginWord);

        Set<String> visited = new HashSet<>();
        visited.add(beginWord);

        int level = 1;

        while (!queue.isEmpty()) {
            int size = queue.size();

            for (int i = 0; i < size; i++) {
                String current = queue.poll();

                if (current.equals(endWord)) {
                    return level;
                }

                char[] chars = current.toCharArray();

                for (int j = 0; j < chars.length; j++) {
                    char original = chars[j];

                    for (char ch = 'a'; ch <= 'z'; ch++) {
                        chars[j] = ch;
                        String next = new String(chars);

                        if (words.contains(next) && visited.add(next)) {
                            queue.offer(next);
                        }
                    }

                    chars[j] = original;
                }
            }

            level++;
        }

        return 0;
    }

    public static void main(String[] args) {
        List<String> words = Arrays.asList(
            "hot", "dot", "dog", "lot", "log", "cog"
        );

        System.out.println(
            ladderLength("hit", "cog", words)
        );
    }
}