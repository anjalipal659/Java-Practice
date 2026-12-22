package LeetCodeJava;


public class StockWithTransactionFee {

    public static int maxProfit(int[] prices, int fee) {
        int cash = 0;
        int hold = -prices[0];

        for (int i = 1; i < prices.length; i++) {
            int previousCash = cash;

            cash = Math.max(
                cash, hold + prices[i] - fee
            );

            hold = Math.max(
                hold, previousCash - prices[i]
            );
        }

        return cash;
    }

    public static void main(String[] args) {
        int[] prices = {1, 3, 2, 8, 4, 9};

        System.out.println(maxProfit(prices, 2));
    }
}
