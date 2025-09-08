package com.pg.sports.reward.recursion.striver.tree;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.TreeMap;


public class Q23BottomView {
    public void verticalTraversal(TreeNode root) {
    	TreeMap<Integer, TreeMap<Integer, PriorityQueue<Integer>>> map  = new TreeMap<>();
    	Queue<Tuple> q = new LinkedList<>();
    	q.offer(new Tuple(root,0,0));
    	while(!q.isEmpty()) {
    		Tuple tuple = q.poll();
    		TreeNode node = tuple.treeNode;
    		int x = tuple.row;
    		int y = tuple.column;
    		
    		if(!map.containsKey(x))
    			map.put(x,new TreeMap<Integer,PriorityQueue<Integer>>());
    		if(!map.get(x).containsKey(y))
    			map.get(x).put(y, new PriorityQueue<Integer>());
    		
    		map.get(x).get(y).offer(node.val);
    		
    		if( node.left !=null ) {
    			q.offer(new Tuple(node.left, x-1,y+1));
    		}
    		if(node.right != null) {
    			q.offer(new Tuple(node.right,x+1,y+1));
    		}
    	}
		List<List<Integer>> ans = new ArrayList<List<Integer>>();
		for (TreeMap<Integer, PriorityQueue<Integer>> ys : map.values()) {
			ArrayList<Integer> al = new ArrayList<Integer>();
			int last = Integer.MIN_VALUE;
			for (PriorityQueue<Integer> nodes : ys.values()) {
				while (!nodes.isEmpty()) {
					last = nodes.poll();
				}
			}
			al.add(last);
			ans.add(al);
		}
		System.out.println(ans);
	}

 
    public static void main(String[] args) {
        // Creating a sample binary tree
    	TreeNode root = new TreeNode(1);
        root.left = new TreeNode(2);
        root.left.left = new TreeNode(4);
        root.left.right = new TreeNode(10);
        root.left.left.right = new TreeNode(5);
        root.left.left.right.right = new TreeNode(6);
        root.right = new TreeNode(3);
        root.right.right = new TreeNode(10);
        root.right.left = new TreeNode(9);

        Q23BottomView solution = new Q23BottomView();

        // Get the Vertical traversal
         solution.verticalTraversal(root);

    }
}
