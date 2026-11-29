package LeetCodeJava;


public class ReorderList {

    static class ListNode {

        int val;
        ListNode next;

        ListNode(int val) {
            this.val = val;
        }
    }

    public static void reorderList(ListNode head) {

        if (head == null || head.next == null) {
            return;
        }

        // Find the middle
        ListNode slow = head;
        ListNode fast = head;

        while (fast.next != null && fast.next.next != null) {

            slow = slow.next;
            fast = fast.next.next;
        }

        // Reverse second half
        ListNode second = slow.next;
        slow.next = null;

        ListNode previous = null;

        while (second != null) {

            ListNode nextNode = second.next;

            second.next = previous;

            previous = second;
            second = nextNode;
        }

        // Merge two halves
        ListNode first = head;
        second = previous;

        while (second != null) {

            ListNode firstNext = first.next;
            ListNode secondNext = second.next;

            first.next = second;
            second.next = firstNext;

            first = firstNext;
            second = secondNext;
        }
    }

    public static void main(String[] args) {

        ListNode head = new ListNode(1);

        head.next = new ListNode(2);
        head.next.next = new ListNode(3);
        head.next.next.next = new ListNode(4);

        reorderList(head);

        ListNode current = head;

        while (current != null) {

            System.out.print(current.val + " ");

            current = current.next;
        }
    }
}
