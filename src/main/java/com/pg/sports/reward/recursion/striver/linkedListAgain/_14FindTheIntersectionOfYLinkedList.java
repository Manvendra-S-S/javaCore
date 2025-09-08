package com.pg.sports.reward.recursion.striver.linkedListAgain;

public class _14FindTheIntersectionOfYLinkedList {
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
		//Approach 1 brute force : 
		//traverse a list put values to stack(FIFO) and then compare with other list while traversing but 
		//you'll be taking extra space of that data structure
		
		//Approach 2 is take diff in length of both list O(m) + O(n) //consider m is bigger list
		//start longer list by skipping extra starting elemnts O(m-n)
		//compare and get to the point O(n)
		//total time complexity is O(m + n + m -n + n) = O(2m + n)
		
		//Approach 3 and best one
		//traverse both the list together
		//once any list reaches end try to start to traverse to next linked list *******beauty of observation
		//if both becomes same at some point(Intersection) or reaches null(No intersection)
		
//		https://leetcode.com/problems/intersection-of-two-linked-lists/
	}
}
