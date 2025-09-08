package com.pg.sports.reward.recursion.striver.tree;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

import org.springframework.beans.factory.ListableBeanFactory;

//Root left right
public class Q24LeftView {
	public static void main(String[] args) {
		TreeNode root = new TreeNode(1);
		root.left = new TreeNode(2);
		root.right = new TreeNode(7);
		root.left.left = new TreeNode(3);
		root.left.right = new TreeNode(4);
		root.left.right.left = new TreeNode(5);
		root.left.right.right = new TreeNode(6);
		System.out.println(leftView(root,new ArrayList<Integer>(), 0));
	}

	private static List<Integer> leftView(TreeNode root, ArrayList<Integer> ans , int currentLevel ) {
		if(root == null)
			return ans;
		
		if(ans.size() == currentLevel ) //Trick condition
			ans.add(root.val);
		
		leftView(root.left, ans, currentLevel+1);
		leftView(root.right, ans, currentLevel+1);
				return ans ;
	}	
}
