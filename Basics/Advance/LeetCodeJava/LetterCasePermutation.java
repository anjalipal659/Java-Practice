package LeetCodeJava;


import java.util.*;

public class LetterCasePermutation {

    public static List<String> letterCasePermutation(String s) {
        List<String> result = new ArrayList<>();

        backtrack(s.toCharArray(), 0, result);

        return result;
    }

    private static void backtrack(
            char[] chars, int index, List<String> result) {

        if (index == chars.length) {
            result.add(new String(chars));
            return;
        }

        if (Character.isLetter(chars[index])) {
            chars[index] = Character.toLowerCase(chars[index]);
            backtrack(chars, index + 1, result);

            chars[index] = Character.toUpperCase(chars[index]);
            backtrack(chars, index + 1, result);

            chars[index] = Character.toLowerCase(chars[index]);
        } else {
            backtrack(chars, index + 1, result);
        }
    }

    public static void main(String[] args) {
        System.out.println(
            letterCasePermutation("a1b2")
        );
    }
}

