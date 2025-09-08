package com.pg.sports.reward.recursion.striver.tree;

import java.util.*;



//-------- Main driver ----------
public class TopView {
	//-------- Node structure ----------
	 private static class TreeNode2 {
		int val;
		TreeNode2 left, right;
		TreeNode2(int val) {
			this.val = val;
		}
	}


	 private static class Tuple2{
		TreeNode2 node;
		int x;
		 Tuple2(TreeNode2 node ,int x) {
			this.node = node ;
			this.x = x;
		}
	}

	//-------- Utility to compute Top View ----------
	 private static class BinaryTreeViews {

		/**
		 * Returns a list of node values visible from the top view of the binary tree.
		 * BFS + first-entry-per-column map → O(N) time, O(N) space.
		 */
		public static List<Integer> topView(TreeNode2 root) {
			if (root == null)
				return Collections.emptyList();
			List<Integer> ans = new ArrayList<Integer>();
			TreeMap<Integer, Integer> map = new TreeMap<Integer, Integer>();
			Queue<Tuple2> q = new LinkedList<Tuple2>();
			q.offer(new Tuple2(root,0));
			while(!q.isEmpty()) {
				Tuple2 tuple = q.poll();
				TreeNode2 node = tuple.node;
				int x = tuple.x;
				if(map.get(x)==null) map.put(x, node.val);
				if(node.left!=null) q.offer(new Tuple2(node.left, x-1));
				if(node.right!=null) q.offer(new Tuple2(node.right, x+1));
			}
//			Collection<Integer> values = map.values();
			for(Integer values :map.values()) {
				ans.add(values);
			}
			return ans;
		}
	}
	public static void main(String[] args) {

		/*
		 * Construct sample tree: 1 / \ 2 3 \ / \ 4 5 6 \ 7 Expected top view: 2 1 3 6
		 */

		TreeNode2 root = new TreeNode2(1);
		root.left = new TreeNode2(2);
		root.right = new TreeNode2(3);

		root.left.right = new TreeNode2(4);
		root.right.left = new TreeNode2(5);
		root.right.right = new TreeNode2(6);
		root.right.left.right = new TreeNode2(7);

		List<Integer> top = BinaryTreeViews.topView(root);
		System.out.println("Top view: " + top); // prints: Top view: [2, 1, 3, 6]
	}
}
