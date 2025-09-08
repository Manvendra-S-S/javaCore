package com.pg.sports.reward.recursion.striver.tree;
public class _17MaximumPathSum {

    // TreeNode definition
    static class TreeNode {
        int val;
        TreeNode left, right;
        TreeNode(int val) {
            this.val = val;
        }
    }
    static int maxSum = Integer.MIN_VALUE;

    public static int maxGain(TreeNode root) {
        if (root == null) return 0;      
        int left  = Math.max(maxGain(root.left),0);//this is taking single element as individual sum
        int right = Math.max(maxGain(root.right),0);//this is taking single element as individual sum
        int newSum = root.val + left + right ;
        maxSum = Math.max(maxSum, newSum);
        return root.val + Math.max(left, right);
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
        int leftSum =0;
        int rightSum=0;
        int rootValue = 0;
        maxGain(root);
        System.out.println("Maximum sum of Tree: " + maxSum);
    }
}
