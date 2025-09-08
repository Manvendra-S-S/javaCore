package com.pg.sports.reward.recursion.striver.linkedListAgain;

public class _2ArrayToLL {
	int data;
	_2ArrayToLL next;
	_2ArrayToLL(int data, _2ArrayToLL next) {
		this.data = data;
		this.next = next;
	}
	_2ArrayToLL(int data) {
		this.data = data;
		this.next = null;
	}
	private static _2ArrayToLL convertArrayToLL(int[] ar) {
		_2ArrayToLL head = new _2ArrayToLL(ar[0]);
		_2ArrayToLL mover = head;
		for (int i = 1; i < ar.length; i++) {
			_2ArrayToLL newNode = new _2ArrayToLL(ar[i]);
			mover.next = newNode;
			mover = newNode;
		}
		return head;
	}

	public static void main(String[] args) {
		int[] ar = { 3, 2, 1, 4 };
		_2ArrayToLL head = convertArrayToLL(ar);
		_2ArrayToLL head2 = head; //never ever mess with the head 
		while (head2 !=null) {
			System.out.println(head2.data);
			head2 = head2.next;
		}
	}
}