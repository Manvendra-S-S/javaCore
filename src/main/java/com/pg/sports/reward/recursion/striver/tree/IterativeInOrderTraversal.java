package com.pg.sports.reward.recursion.striver.tree;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Stack;

//Root left right
//time complecity  = O(N) as we are iterating through each node
//space complecity  = O(N) as we are iterating through each node
public class IterativeInOrderTraversal {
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
		Node node = root;
		List<Integer> list = new ArrayList<Integer>();
		Stack<Node> stack = new Stack<Node>();
		while(true){
			if(node!=null) {
				stack.push(node);
				node=node.left;
			}
			else {
				if(stack.isEmpty()) {
					break;
				}
				node = stack.pop();
				list.add(node.data);
				node = node.right;
			}
		}
		System.out.println(list.toString());
	}	
}
