   package com.pg.sports.reward.recursion.striver.tree;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;
import java.util.PriorityQueue;
import java.util.TreeMap;
//public class Tuple{
//	TreeNode treeNode;
//	int row;
//	int column;
//	
//	 Tuple(TreeNode t , int x , int y) {
//		treeNode = t ;
//		 row = x;
//		 column = y;
//	}
//PriorityQueue is preferred because it handles ordering efficiently during the traversal process.
//Alternatives like List,ArrayList  or TreeSet can also work but may require additional steps (e.g., sorting) 
//or have limitations (e.g., duplicate handling).Additional overhead of sorting will be required 

//Key Benefits of Using ArrayDeque:
//Performance:
//Faster than LinkedList for offer() and poll() operations because it avoids the overhead of node-based memory allocation.
//More cache-friendly due to contiguous memory.
//Simplicity:
//Provides all the methods needed for queue operations (offer(), poll(), etc.).
//No Capacity Limits:
//Unlike Queue, which has implementations like PriorityQueue with size constraints, ArrayDeque automatically resizes its array as needed.
public class Q21VerticalView {
    public void verticalTraversal(TreeNode root) {
    	TreeMap<Integer, TreeMap<Integer, PriorityQueue<Integer>>> map  = new TreeMap<>();
    	Deque<Tuple> q = new ArrayDeque<>();
    	q.offer(new Tuple(root,0,0));
    	while(!q.isEmpty()) {
    		Tuple tuple = q.poll();
    		TreeNode node = tuple.treeNode;
    		int x = tuple.row;
    		int y = tuple.column;   		
    		if(!map.containsKey(x))
    			map.put(x,new TreeMap<>());
    		if(!map.get(x).containsKey(y))
    			map.get(x).put(y, new PriorityQueue<>());
    		
    		map.get(x).get(y).offer(node.val);
    		
    		if( node.left !=null ) {
    			q.offer(new Tuple(node.left, x-1,y+1));/////////////////////.
    		}
    		if(node.right != null) {
    			q.offer(new Tuple(node.right,x+1,y+1));
    		}
    	}    	
    	List<List<Integer>>  ans = new ArrayList<>();
    	for(   TreeMap<Integer, PriorityQueue<Integer>> ys  : map.values()) {
    		ArrayList<Integer> al = new ArrayList<>();
    		for(PriorityQueue<Integer> ansValues : ys.values()){
    			System.out.println(ansValues);
    			while(!ansValues.isEmpty()) {
    				al.add(ansValues.poll());
    			}
    		}
    		ans.add(al);
    	}
    	System.out.println(ans);
    	System.out.println(map);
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
        Q21VerticalView solution = new Q21VerticalView();
        // Get the Vertical traversal
         solution.verticalTraversal(root);
    }
}
