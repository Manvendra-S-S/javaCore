package com.pg.sports.reward.recursion.striver.tree;

public class TreeNode2 {

	int val;
	TreeNode2 left;
	TreeNode2 right;

	public TreeNode2(int val)
	{
		this.val = val;
	}
	
	TreeNode2(int val,TreeNode2 right ,TreeNode2 left)
	{
		this.val = val;
		this.left=left;
		this.right=right;
	}

		public TreeNode2() {
	
	}
}
