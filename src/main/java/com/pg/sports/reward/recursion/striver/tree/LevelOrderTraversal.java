package com.pg.sports.reward.recursion.striver.tree;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class LevelOrderTraversal {
	 // Function to print
    // the elements of a list
	  static void printList(List<Integer> list) {
	        // Iterate through the
	        // list and print each element
	        for (int num : list) {
	            System.out.print(num + " ");
	        }
	        System.out.println();
	    }

	    // Main function
//	    public static void main(String[] args) {
//	        // Creating a sample binary tree
//	        TreeNode2 root = new TreeNode2(1);
//	        root.left = new TreeNode2(2);
//	        root.right = new TreeNode2(3);
//	        root.left.left = new TreeNode2(4);
//	        root.left.right = new TreeNode2(5);
//	        root.right.right = new  TreeNode2();
//	        // Create an instance
//	        // of the Solution class
//	        // Perform level-order traversal
//	        List<List<Integer>> result = levelOrder(root);
//
//	        System.out.println("Level Order Traversal of Tree:");
//
//	        // Printing the level order traversal result
//	        for (List<Integer> level : result) {
//	            printList(level);
//	        }
//	    }
	    
	    // Function to perform level-order
	    // traversal of a binary tree
//	    public static List<List<Integer>> levelOrder(TreeNode2 root) {
//	        // Create a list of lists to store levels
//	        List<List<Integer>> ans = new ArrayList<>();
//	        if (root == null) {
//	            // If the tree is empty,
//	            // return an empty list
//	            return ans;
//	        }
//
//	        // Create a queue to store nodes
//	        // for level-order traversal
//	        Queue<TreeNode2> q = new LinkedList<>();
//	        // Push the root node to the queue
//	        q.add(root);
//
//	        while (!q.isEmpty()) {
//	            // Get the size of the current level
//	            int size = q.size();
//	            // Create a list to store
//	            // nodes at the current level
//	            List<Integer> level = new ArrayList<>();
//
//	            for (int i = 0; i < size; i++) {
//	                // Get the front node in the queue
//	                TreeNode2 node = q.poll();
//	                // Store the node value
//	                // in the current level list
//	                level.add(node.val);
//
//	                // Enqueue the child nodes if they exist
//	                if (node.left != null) {
//	                    q.add(node.left);
//	                }
//	                if (node.right != null) {
//	                    q.add(node.right);
//	                }
//	            }
//	            // Store the current level
//	            // in the answer list
//	            ans.add(level);
//	        }
//	        // Return the level-order
//	        // traversal of the tree
//	        return ans;
//	    }
}
