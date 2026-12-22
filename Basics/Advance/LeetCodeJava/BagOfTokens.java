package LeetCodeJava;


import java.util.Arrays;

public class BagOfTokens {

    public static int bagOfTokensScore(int[] tokens, int power) {
        Arrays.sort(tokens);

        int left = 0;
        int right = tokens.length - 1;

        int score = 0;
        int maxScore = 0;

        while (left <= right) {

            if (power >= tokens[left]) {
                power -= tokens[left++];
                score++;

                maxScore = Math.max(maxScore, score);

            } else if (score > 0 && left < right) {
                power += tokens[right--];
                score--;

            } else {
                break;
            }
        }

        return maxScore;
    }

    public static void main(String[] args) {
        int[] tokens = {100, 200, 300, 400};

        System.out.println(bagOfTokensScore(tokens, 200));
    }
}
