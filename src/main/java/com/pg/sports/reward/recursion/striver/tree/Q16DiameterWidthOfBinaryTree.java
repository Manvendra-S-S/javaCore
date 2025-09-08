package com.pg.sports.reward.recursion.striver.tree;

//Given the root of a binary tree, return the length of the diameter of the tree.
//The diameter of a binary tree is the length of the longest path between any two nodes in a tree. This path may or may not pass through the root.
//The length of a path between two nodes is represented by the number of edges between them.
//Input: root = [1,2]
//Output: 1
public class Q16DiameterWidthOfBinaryTree {
	public static void main(String[] args) {
	      // Create the root node
        Node root = new Node(50);

        // Create an unbalanced left subtree
        root.left = new Node(70);
        root.left.left = new Node(80);
        root.left.left.left = new Node(90);
        root.left.left.left.left = new Node(100);

        // Create a shallow right subtree
        root.right = new Node(30);
  
		System.out.println(root);
	}

	 public int diameterOfBinaryTree(TreeNode root) {
	        int[] dia = new int[1];
	         find(root , dia);
	         return dia[0];
	    }
	 
	    int find(TreeNode root , int[] dia){
	        if(root == null)
	            return 0;

	        int l = find(root.left,dia);
	        int r = find(root.right,dia);

	        if(l+r > dia[0])
	            dia[0] = l + r ;

	        return 1+ Math.max(l,r);
	    }
}
