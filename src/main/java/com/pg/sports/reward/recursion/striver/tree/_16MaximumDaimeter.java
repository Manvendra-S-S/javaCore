package com.pg.sports.reward.recursion.striver.tree;
public class _16MaximumDaimeter {

    // TreeNode definition
    static class TreeNode {
        int val;
        TreeNode left, right;
        TreeNode(int val) {
            this.val = val;
        }
    }

    // Method to calculate max depth
    public static int maxDepth(TreeNode root) {
        if (root == null) return 0;
        int left = maxDepth(root.left);
        int right = maxDepth(root.right);
        return 1 + Math.max(left, right);
    }

    // Main method to create tree and call maxDepth
    public static void main(String[] args) {
        /*
              1
             / \
            2   3
           / \
          4   5
        */
        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(2);
        root.right = new TreeNode(3);
        root.left.left = new TreeNode(4);
        root.left.right = new TreeNode(5);

        int depth = maxDepth(root);
        System.out.println("Maximum Depth of Tree: " + depth);
    }
}
