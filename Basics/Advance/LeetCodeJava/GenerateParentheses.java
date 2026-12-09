package LeetCodeJava;

import java.util.*;

public class GenerateParentheses {
    public static List<String> generateParenthesis(int n) {
        List<String> result = new ArrayList<>();
        generate("", 0, 0, n, result);
        return result;
    }

    private static void generate(String current, int open,
                                 int close, int n,
                                 List<String> result) {
        if (current.length() == 2 * n) {
            result.add(current);
            return;
        }

        if (open < n) {
            generate(current + "(", open + 1, close, n, result);
        }

        if (close < open) {
            generate(current + ")", open, close + 1, n, result);
        }
    }

    public static void main(String[] args) {
        System.out.println(generateParenthesis(3));
    }
}