package LeetCodeJava;


import java.util.*;

public class OnlineStockSpan {

    private Stack<int[]> stack;

    public OnlineStockSpan() {
        stack = new Stack<>();
    }

    public int next(int price) {
        int span = 1;

        while (!stack.isEmpty()
                && stack.peek()[0] <= price) {
            span += stack.pop()[1];
        }

        stack.push(new int[]{price, span});

        return span;
    }

    public static void main(String[] args) {
        OnlineStockSpan stock = new OnlineStockSpan();

        int[] prices = {100, 80, 60, 70, 60, 75, 85};

        for (int price : prices) {
            System.out.print(stock.next(price) + " ");
        }
    }
}

