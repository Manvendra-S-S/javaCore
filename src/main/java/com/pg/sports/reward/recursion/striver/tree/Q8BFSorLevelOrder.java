package com.pg.sports.reward.recursion.striver.tree;

import java.util.*;

public class Q8BFSorLevelOrder {

	public static class TreeNode {
		int val;
		TreeNode left, right;

		TreeNode(int val) {
			this.val = val;
		}
	}

	public static List<List<Integer>> levelOrder(TreeNode root) {
		List<List<Integer>> result = new ArrayList<>();
		if (root == null)
			return result;
		Queue<TreeNode> q = new LinkedList<>();
		q.offer(root);

		while (!q.isEmpty()) {
			int size = q.size();
			List<Integer> row = new ArrayList();
			for (int i = 0; i < size; i++) {
				TreeNode node = q.poll();
				row.add(node.val);
				if (node.left != null) {
					q.offer(node.left);
				}
				if (node.right != null) {
					q.offer(node.right);
				}
			}
			result.add(row);
		}
		return result;
	}

	public static void main(String[] args) {
		// Creating tree from image:
		// 1
		// / \
		// 2 3
		// / \ / \
		// 4 5 6 7

		TreeNode root = new TreeNode(1);
		root.left = new TreeNode(2);
		root.right = new TreeNode(3);
		root.left.left = new TreeNode(4);
		root.left.right = new TreeNode(5);
		root.right.left = new TreeNode(6);
		root.right.right = new TreeNode(7);

		List<List<Integer>> result = levelOrder(root);
		System.out.println("Level Order Traversal:");
		for (List<Integer> level : result) {
			System.out.println(level);
		}
	}
}
