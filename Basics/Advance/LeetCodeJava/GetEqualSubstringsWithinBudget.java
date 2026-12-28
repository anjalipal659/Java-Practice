package LeetCodeJava;

public class GetEqualSubstringsWithinBudget {
    public static int equalSubstring(
            String s, String t, int maxCost) {

        int left = 0;
        int cost = 0;
        int answer = 0;

        for (int right = 0; right < s.length(); right++) {
            cost += Math.abs(s.charAt(right) - t.charAt(right));

            while (cost > maxCost) {
                cost -= Math.abs(
                    s.charAt(left) - t.charAt(left)
                );
                left++;
            }

            answer = Math.max(answer, right - left + 1);
        }

        return answer;
    }

    public static void main(String[] args) {
        System.out.println(
            equalSubstring("abcd", "bcdf", 3)
        );
    }
}