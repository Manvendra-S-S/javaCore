package com.pg.sports.reward.recursion.striver.tree;

//diff of any left SUBTREE and right subtreee should not be >1
//time complecity  = O(N) as we are iterating through each node
//space complecity  = O(N) as we are iterating through each node
public class Q15BalancedBinaryTree {
	public static void main(String[] args) {
	      // Create the root node
        Node root = new Node(50);

        // Create an unbalanced left subtree
        root.left = new Node(70);
        root.left.left = new Node(80);
        root.left.left.left = new Node(90);
        root.left.left.left.left = new Node(100);

        // Create a shallow right subtree
        root.right = new Node(30);
        
		System.out.println(printDepth(root));
	}

	private static int printDepth(Node root) {
		
		if(root == null)
			return 0;
		System.out.println(root.data +"going left" );
		int l = printDepth(root.left);
		System.out.println(l+" left subtree value " );
		if(l==-1) { 
		System.out.println("Returning coz :: "+l+" left subtree value " );
		return -1;
		}
		System.out.println(root.data  +"going right" );
		int r = printDepth(root.right);
		if(r==-1) {
			System.out.println("Returning coz :: "+root.data  +"right subtree value " );
			return -1;
		}
		
		if( Math.abs(l-r) > 1 )
			return -1;
		
		return 1+Math.max(l, r);
	}
}
