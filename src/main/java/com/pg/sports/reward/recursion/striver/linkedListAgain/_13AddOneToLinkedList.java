package com.pg.sports.reward.recursion.striver.linkedListAgain;

public class _13AddOneToLinkedList {
	private static _7Add2Nums convertArrayToLL(int[] ar) {
		_7Add2Nums head = new _7Add2Nums(ar[0]);
		_7Add2Nums mover = head;
		for (int i = 1; i < ar.length; i++) {
			_7Add2Nums newNode = new _7Add2Nums(ar[i]);
			mover.next = newNode;
			mover = newNode;
		}
		return head;
	}
	private void mai() {
		int[] num1 = { 1,5,9};
		_7Add2Nums head1 = convertArrayToLL(num1);
		//reverse 
		//add 1 
		//form new
		//reverse
	}
	
}
