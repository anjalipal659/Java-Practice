package LeetCodeJava;

import java.util.*;

public class OptimalPartitionOfString {
    public static int partitionString(String s) {
        Set<Character> set = new HashSet<>();

        int count = 1;

        for (char ch : s.toCharArray()) {
            if (set.contains(ch)) {
                count++;
                set.clear();
            }

            set.add(ch);
        }

        return count;
    }

    public static void main(String[] args) {
        System.out.println(
            partitionString("abacaba")
        );
    }
}