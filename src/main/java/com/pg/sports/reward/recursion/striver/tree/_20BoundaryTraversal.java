package com.pg.sports.reward.recursion.striver.tree;

import java.util.ArrayList;
import java.util.List;

public class _20BoundaryTraversal {

	static class TreeNode {
		int val;
		TreeNode left, right;

		TreeNode(int val) {
			this.val = val;
		}
	}

	public static void main(String[] args) {
		// Constructing the tree from image:
		TreeNode root = new TreeNode(1);
		root.left = new TreeNode(2);
		root.right = new TreeNode(7);

		root.left.left = new TreeNode(3);
		root.left.left.left = new TreeNode(4);
		root.left.left.left.left = new TreeNode(5);
		root.left.left.left.right = new TreeNode(6);
		root.right.right = new TreeNode(8);
		root.right.right.right = new TreeNode(9);
		root.right.right.right.left = new TreeNode(10);
		root.right.right.right.right = new TreeNode(11);

		// From here, you can call boundary traversal logic
		// Example:
		TreeNode left = root.left;
		List<Integer> lb = left(left);
		TreeNode right = root.right;
		List<Integer> ln = leaves(root);
		List<Integer> rb = right(right);
		System.out.println(root.val + lb.toString() 
		+ ln.toString() 
		+ rb.toString());
	}

	static ArrayList<Integer> l = new ArrayList<Integer>();

	public static List<Integer> left(TreeNode root) {
		if (root == null)
			return l;
		// take out left values excluding leaves
		if (!(root.left == null && root.right == null))
			l.add(root.val);
		left(root.left);
		left(root.right);
		return l;
	}

	static ArrayList<Integer> leaves = new ArrayList<Integer>();
	public static List<Integer> leaves(TreeNode root) {
		if (root == null)
			return leaves;
		// take out left values excluding leaves
		if ((root.left == null && root.right == null))
			leaves.add(root.val);
		leaves(root.left);
		leaves(root.right);
		return leaves;
	}

	static ArrayList<Integer> r = new ArrayList<Integer>();
	public static List<Integer> right(TreeNode root) {
		if (root == null)
			return r;
		// take out left values excluding leaves
		if (!(root.left == null && root.right == null))
			r.add(0,root.val);
		right(root.right);
		right(root.left);
		return r;
	}
}
