package com.pg.sports.reward.recursion.striver.linkedListAgain;

public class _3DeleteTheHead {
	int data;
	_3DeleteTheHead next;

	_3DeleteTheHead(int data, _3DeleteTheHead next) {
		this.data = data;
		this.next = next;
	}

	_3DeleteTheHead(int data) {
		this.data = data;
		next = null;
	}

	private static _3DeleteTheHead convertArrayToLL(int[] ar) {
		_3DeleteTheHead head = new _3DeleteTheHead(ar[0]);
		_3DeleteTheHead mover = head;
		for (int i = 1; i < ar.length; i++) {
			_3DeleteTheHead newNode = new _3DeleteTheHead(ar[i]);
			mover.next = newNode;
			mover = newNode;
		}
		return head;
	}

	private static _3DeleteTheHead deleteHead(_3DeleteTheHead head) {
		if (head == null)
			return head;
		_3DeleteTheHead newHead = head.next;
		head.next = null;
		return newHead;
	}

	public static void main(String[] args) {
		int[] ar = { 3, 2, 1, 4 };
		_3DeleteTheHead head = convertArrayToLL(ar);
		_3DeleteTheHead oldHead = head; // never ever mess with the head
		// delete the head
		_3DeleteTheHead newhead = deleteHead(head);
		while (newhead != null) {
			System.out.println(newhead.data);
			newhead = newhead.next;
		}
		System.out.println("Old head still exists ??");
		while (oldHead != null) {
			System.out.println(oldHead.data);
			oldHead = oldHead.next;
		}
		 //if whole list prints that means that means head is still connected which is not in our case 
	}
	
}