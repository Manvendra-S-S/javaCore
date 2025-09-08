package com.pg.sports.reward.recursion.striver.tree;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

import org.springframework.beans.factory.ListableBeanFactory;

//Root left right
public class IterativePostOrderTraversal {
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
		List<Integer> list = new ArrayList<Integer>();
		Stack<Node> st = new Stack<>();
		st.push(root);
				while(!st.isEmpty()) {
					Node node = st.pop();
					list.add(0,node.data);
					
					if(node.left!=null)
						st.push(node.left);
					
					if(node.right!=null)
						st.push(node.right);	
				}				
				System.out.println(list);
	}	
	
//	Iterative Steps:
//		Push 1 (root) to the stack.
//
//		Pop 1, add it to the front of the result → result = [1].
//		Push its left (2) and right (7) children.
//
//		Stack: [2, 7]
//
//		Pop 7, add it to the front → result = [7, 1].
//
//		Stack: [2]
//
//		Pop 2, add it to the front → result = [2, 7, 1].
//		Push its left (3) and right (4) children.
//
//		Stack: [3, 4]
//
//		Pop 4, add it to the front → result = [4, 2, 7, 1].
//		Push its left (5) and right (6) children.
//
//		Stack: [3, 5, 6]
//
//		Pop 6, add it to the front → result = [6, 4, 2, 7, 1].
//
//		Stack: [3, 5]
//
//		Pop 5, add it to the front → result = [5, 6, 4, 2, 7, 1].
//
//		Stack: [3]
//
//		Pop 3, add it to the front → result = [3, 5, 6, 4, 2, 7, 1].
//
//		Stack: [] (empty)
//

}
