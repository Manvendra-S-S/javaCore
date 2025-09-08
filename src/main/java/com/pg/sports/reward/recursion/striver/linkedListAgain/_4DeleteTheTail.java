package com.pg.sports.reward.recursion.striver.linkedListAgain;

public class _4DeleteTheTail {
	int data;
	_4DeleteTheTail next;

	_4DeleteTheTail(int data, _4DeleteTheTail next) {
		this.data = data;
		this.next = next;
	}

	_4DeleteTheTail(int data) {
		this.data = data;
		next = null;
	}

	private static _4DeleteTheTail convertArrayToLL(int[] ar) {
		_4DeleteTheTail head = new _4DeleteTheTail(ar[0]);
		_4DeleteTheTail mover = head;
		for (int i = 1; i < ar.length; i++) {
			_4DeleteTheTail newNode = new _4DeleteTheTail(ar[i]);
			mover.next = newNode;
			mover = newNode;
		}
		return head;
	}

	private static _4DeleteTheTail deleteTheTail(_4DeleteTheTail head) {
		if( head.next ==null) head = null;  //we are 
		while(head !=null) {
			if( head.next !=null && head.next.next==null  ){
				head.next =null;	
			}
			head = head.next;
		}
		return head;
	}

	public static void main(String[] args) {
//		int[] ar = { 3, 2, 1, 4 };
//		int[] ar = { 3, 2, 1, 4,5,6 };
		int[] ar = { 3};
		_4DeleteTheTail head = convertArrayToLL(ar);
		// delete the tail
		_4DeleteTheTail updatedHead = deleteTheTail(head);
		System.out.println("Old tail still exists ??");
		while (updatedHead != null) {
			System.out.println(updatedHead.data);
			updatedHead = updatedHead.next;
		} 
	}
}