package LeetCodeJava;


public class FlattenBinaryTreeToLinkedList {

    static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode(int val) {
            this.val = val;
        }
    }

    public static void flatten(TreeNode root) {

        TreeNode current = root;

        while (current != null) {

            if (current.left != null) {

                TreeNode previous = current.left;

                while (previous.right != null) {
                    previous = previous.right;
                }

                previous.right = current.right;

                current.right = current.left;

                current.left = null;
            }

            current = current.right;
        }
    }

    public static void main(String[] args) {

        TreeNode root = new TreeNode(1);

        root.left = new TreeNode(2);
        root.right = new TreeNode(5);

        root.left.left = new TreeNode(3);
        root.left.right = new TreeNode(4);

        root.right.right = new TreeNode(6);

        flatten(root);

        while (root != null) {

            System.out.print(root.val + " ");

            root = root.right;
        }
    }
}
