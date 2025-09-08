package com.pg.sports.reward.recursion.striver.linkedListAgain;

public class _1Node {

	int data;
	_1Node next;

	_1Node(int data , _1Node next){
		this.data = data;
		this.next = next;
	}
	
	_1Node(int data){
		this.data=data;
		next=null;
	}
	
	public static void main(String[] args) {
		_1Node head = new _1Node(1);
		_1Node mover = head;
		System.out.println(head.data);
		System.out.println(mover.data);
	}
}	
