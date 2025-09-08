package com.pg.sports.reward.recursion.striver.linkedListAgain;

public class _15DetectLoopinLL {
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
		//Approach 1 brute force hashing : 
		//traverse a list put wholeNode to map 
		//if any Node repeats then true otherwise false
		//but using extra space 
		
//		Optimal approach *******beauty of observation
		//tortoise and hare method --> slow moves by one and fast moves by 2 -- so if there is any loop , distance will always decrease by one and they will collide 
	
//		https://leetcode.com/problems/linked-list-cycle/
		
	}
}
