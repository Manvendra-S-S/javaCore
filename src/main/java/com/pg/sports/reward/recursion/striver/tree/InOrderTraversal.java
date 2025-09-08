package com.pg.sports.reward.recursion.striver.tree;

//left root right
//
public class InOrderTraversal {
	public static void main(String[] args) {
		Node root = new Node(1);
		root.left = new Node(2);
		root.right = new Node(3);

		root.left.left = new Node(4);
		root.left.right = new Node(5);

		root.left.right.left = new Node(8);

		root.right.left = new Node(6);
		root.right.left.left = new Node(7);
		root.right.left.right = new Node(9);

		root.right.left.right.right = new Node(10);
		
		printInorder(root);
	}

	private static void printInorder(Node root) {
		if(root == null)
			return;

		printInorder(root.left);
		System.out.println(root.data);
		printInorder(root.right);
	}
	
	
}
