package com.pg.sports.reward.recursion.striver.tree;

//Given the root of a binary tree, return the length of the diameter of the tree.
//The diameter of a binary tree is the length of the longest path between any two nodes in a tree. This path may or may not pass through the root.
//The length of a path between two nodes is represented by the number of edges between them.
//Input: root = [1,2]
//Output: 1
public class Q17MaxPathSumOfBinaryTree {
	public static void main(String[] args) {
	      // Create the root node
        TreeNode2 root = new TreeNode2(-2);

        // Create an unbalanced left subtree
        root.left = new TreeNode2(-1);
		//        TreeNode root = new TreeNode(-10);
//
//        // Create an unbalanced left subtree
//        root.left = new TreeNode(9);
//        root.right = new TreeNode(20);
//        root.right.left = new TreeNode(15);
//        root.right.right = new TreeNode(7);

        // Create a shallow right subtree
//        root.right = new Node(30);
		System.out.println( maxSum(root));
	}

	 public static int maxSum(TreeNode2 root) {
	        int[] max = new int[1];
	        max[0] = Integer.MIN_VALUE;
	         find(root , max);
	         return max[0];
	    }
	   static  int find(TreeNode2 root , int[] max){
	        if(root == null )  return 0;
	        int l = Math.max(0,find(root.left , max)); //very imp to return 0 incase of negative as we should not 
	        //consider negative in adding
	        int r = Math.max(0,find(root.right , max));
	       max[0] =  Math.max(max[0], l+r+root.val);        
	       System.out.println("max[0]:: "+max[0]+" root::"+root.val+" l::"+l +" r::"+r);
	       return  Math.max(l,r)+root.val;
	   }
}
