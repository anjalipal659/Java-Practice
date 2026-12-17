package LeetCodeJava;


import java.util.*;

public class ReorganizeString {

    public static String reorganizeString(String s) {
        int[] freq = new int[26];

        for (char ch : s.toCharArray()) {
            freq[ch - 'a']++;
        }

        PriorityQueue<Character> pq = new PriorityQueue<>(
            (a, b) -> freq[b - 'a'] - freq[a - 'a']
        );

        for (int i = 0; i < 26; i++) {
            if (freq[i] > 0) {
                pq.offer((char) ('a' + i));
            }
        }

        StringBuilder result = new StringBuilder();

        char previous = '#';
        int previousCount = 0;

        while (!pq.isEmpty()) {
            char current = pq.poll();

            result.append(current);
            freq[current - 'a']--;

            if (previousCount > 0) {
                pq.offer(previous);
            }

            previous = current;
            previousCount = freq[current - 'a'];
        }

        return result.length() == s.length()
                ? result.toString() : "";
    }

    public static void main(String[] args) {
        String s = "aab";

        System.out.println(reorganizeString(s));
    }
}
