package LeetCodeJava;
public class KthSmallestElementBST {

    static class TreeNode {
        int val;
        TreeNode left, right;

        TreeNode(int val) {
            this.val = val;
        }
    }

    static int count;
    static int answer;

    public static int kthSmallest(TreeNode root, int k) {

        count = 0;
        answer = -1;

        inorder(root, k);

        return answer;
    }

    private static void inorder(TreeNode node, int k) {

        if (node == null || count >= k) {
            return;
        }

        inorder(node.left, k);

        count++;

        if (count == k) {
            answer = node.val;
            return;
        }

        inorder(node.right, k);
    }

    public static void main(String[] args) {

        TreeNode root = new TreeNode(3);

        root.left = new TreeNode(1);
        root.right = new TreeNode(4);
        root.left.right = new TreeNode(2);

        System.out.println(kthSmallest(root, 1));
    }
}
