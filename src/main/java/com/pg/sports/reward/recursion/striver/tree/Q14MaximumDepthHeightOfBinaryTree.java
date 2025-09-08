package com.pg.sports.reward.recursion.striver.tree;

public class Q14MaximumDepthHeightOfBinaryTree {
	public static void main(String[] args) {
		Node root = new Node(1);
		root.left = new Node(2);
		root.left.left = new Node(3);
		root.right = new Node(4);
//		root.right = new Node(7);
//		root.left.left = new Node(3);
//		root.left.right = new Node(4);
//		root.left.right.left = new Node(5);
//		root.left.right.right = new Node(6);
		System.out.println(printDepth(root));
	}

	private static int printDepth(Node root) {
		
		if(root == null)
			return 0;
		
		int l = printDepth(root.left);
		int r = printDepth(root.right);
		
		return 1+Math.max(l, r);
	}
}
