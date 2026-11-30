package LeetCodeJava;


import java.util.PriorityQueue;
import java.util.Collections;

class MedianFinder {

    private PriorityQueue<Integer> small;
    private PriorityQueue<Integer> large;

    public MedianFinder() {

        small = new PriorityQueue<>(
                Collections.reverseOrder()
        );

        large = new PriorityQueue<>();
    }

    public void addNum(int num) {

        small.offer(num);

        large.offer(small.poll());

        if (small.size() < large.size()) {
            small.offer(large.poll());
        }
    }

    public double findMedian() {

        if (small.size() > large.size()) {
            return small.peek();
        }

        return (small.peek() + (double) large.peek()) / 2.0;
    }

    public static void main(String[] args) {

        MedianFinder finder = new MedianFinder();

        finder.addNum(1);
        finder.addNum(2);

        System.out.println(finder.findMedian());

        finder.addNum(3);

        System.out.println(finder.findMedian());
    }
}
