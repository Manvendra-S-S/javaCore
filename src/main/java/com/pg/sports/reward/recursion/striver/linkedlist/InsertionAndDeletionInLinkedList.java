package com.pg.sports.reward.recursion.striver.linkedlist;


public class InsertionAndDeletionInLinkedList {
	public static Node convert(int[] ar) {
		Node head = new Node(ar[0]);
		Node mover = head;
		for (int i = 1; i < ar.length; i++) {
			Node temp = new Node(ar[i]);
			mover.next = temp;
			mover = temp;
		}
		return head;
	}
	
	public static void printList(Node head){
		Node temp = head ;
		while(temp!=null) {
			System.out.print(temp.data+" ");
			temp = temp.next;
		}
	}
	
	public static void main(String[] args) {
		int[] arr = { 2, 5, 8, 7 };
		// Creating a new Node with the value from the array
		Node head = new Node(arr[0]);
		// Printing the data stored in the Node
		System.out.println(head.data);
		head  = convert(arr);		 
		 printList(head);
	}	
}