package com.pg.sports.reward.recursion.striver.linkedlist;

//Values  are not stored in contiguous location 

//Where to use :  stacks and queues  , real-life : browser , whenever we click on something , then again click on something , then press back 
//in those scenarios we use linked-list as back will take you step by step to each page you clicked 

//	Imagine you are given a task where you have to maintain a data entry of cars entering a parking lot.
//	Since the number of cars entering will be different and may change daily, constructing a fixed-sized data structure like an array might not be helpful. This is when linked lists come into the picture, which allows us to add and remove cars easily. Unlike arrays, linked lists have a variable size and can be modified to our needs.

//class Node {
//int data; // the data value
//Node next; // the reference to the next Node in the linked list
//// Constructors
//Node(int data1, Node next1) {
//	this.data = data1; // Initialize data with the provided value
//	this.next = next1; // Initialize next with the provided reference
//}
//Node(int data1) {
//	this.data = data1; // Initialize data with the provided value
//	this.next = null; // Initialize next as null since it's the end of the list
//}
//}
public class LinkedListIntroduction {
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