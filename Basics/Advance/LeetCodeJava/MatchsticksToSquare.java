package LeetCodeJava;


import java.util.Arrays;

public class MatchsticksToSquare {

    public static boolean makesquare(int[] matchsticks) {
        int sum = 0;

        for (int stick : matchsticks) {
            sum += stick;
        }

        if (sum % 4 != 0) return false;

        Arrays.sort(matchsticks);

        int target = sum / 4;
        int n = matchsticks.length;

        if (matchsticks[n - 1] > target) return false;

        int[] sides = new int[4];

        return backtrack(matchsticks, n - 1, sides, target);
    }

    private static boolean backtrack(
            int[] sticks, int index, int[] sides, int target) {

        if (index < 0) {
            return sides[0] == target
                && sides[1] == target
                && sides[2] == target;
        }

        int current = sticks[index];

        for (int i = 0; i < 4; i++) {
            if (sides[i] + current > target) continue;

            sides[i] += current;

            if (backtrack(sticks, index - 1, sides, target)) {
                return true;
            }

            sides[i] -= current;

            if (sides[i] == 0) break;
        }

        return false;
    }

    public static void main(String[] args) {
        int[] sticks = {1, 1, 2, 2, 2};

        System.out.println(makesquare(sticks));
    }
}

