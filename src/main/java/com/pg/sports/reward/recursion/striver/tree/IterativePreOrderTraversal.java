package com.pg.sports.reward.recursion.striver.tree;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

import org.springframework.beans.factory.ListableBeanFactory;

//Root left right
public class IterativePreOrderTraversal {
	public static void main(String[] args) {
		Node root = new Node(1);
		root.left = new Node(2);
		root.right = new Node(7);
		root.left.left = new Node(3);
		root.left.right = new Node(4);
		root.left.right.left = new Node(5);
		root.left.right.right = new Node(6);
		printInorder(root);
	}

	private static void printInorder(Node root) {
		if(root == null)
			return;
		List<Integer> list = new ArrayList<>();
		Stack<Node> st = new Stack<>();
		st.push(root);
				while(!st.isEmpty()) {
					Node node = st.pop();
					list.add(node.data);
					
					if(node.right!=null)
						st.push(node.right);
					
					if(node.left!=null)
						st.push(node.left);
				}				
				System.out.println(list);
	}	 
}
