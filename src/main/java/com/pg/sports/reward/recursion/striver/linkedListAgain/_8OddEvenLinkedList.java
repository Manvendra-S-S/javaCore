package com.pg.sports.reward.recursion.striver.linkedListAgain;

import java.util.ArrayList;
import java.util.Iterator;

public class _8OddEvenLinkedList {
	int data;
	_8OddEvenLinkedList next;

	_8OddEvenLinkedList(int data, _8OddEvenLinkedList next) {
		this.data = data;
		this.next = next;
	}

	_8OddEvenLinkedList(int data) {
		this.data = data;
		this.next = null;
	}

	private static _8OddEvenLinkedList convertArrayToLL(int[] ar) {
		_8OddEvenLinkedList head = new _8OddEvenLinkedList(ar[0]);
		_8OddEvenLinkedList mover = head;
		for (int i = 1; i < ar.length; i++) {
			_8OddEvenLinkedList newNode = new _8OddEvenLinkedList(ar[i]);
			mover.next = newNode;
			mover = newNode;
		}
		return head;
	}

	private static ArrayList<Integer> convertLLtoAl(_8OddEvenLinkedList head) {
		ArrayList<Integer> arrayList = new ArrayList<Integer>();
		_8OddEvenLinkedList odd = head;
		_8OddEvenLinkedList even = head.next;
		while (odd != null) {// adding odd value in the list
			arrayList.add(odd.data);
			if (odd.next != null && odd.next.next != null) {
				odd = odd.next.next;
			} else
				break;
		}
		
		while(even != null) {
			arrayList.add(even.data);
			if (even.next != null && even.next.next != null) {
				even = even.next.next;
			} else
				break;
		}
			return arrayList;
	}

	public static void main(String[] args) {
		int[] num1 = { 1, 2, 3, 4, 5, 6 };
		_8OddEvenLinkedList head = convertArrayToLL(num1);
		ArrayList<Integer> al = convertLLtoAl(head);
		_8OddEvenLinkedList newHead = new _8OddEvenLinkedList(al.get(0));
		_8OddEvenLinkedList mover = newHead;
		for (int i = 1; i < al.size(); i++) {
			_8OddEvenLinkedList newNode = new _8OddEvenLinkedList(al.get(i));
			mover.next = newNode;
			mover = newNode;
			
		}
		
		while (newHead != null) {
			System.out.println(newHead.data);
			newHead = newHead.next;
		}
		
//		https://leetcode.com/problems/odd-even-linked-list/submissions/1708457986/
//		optimized solution 
//		class Solution {
//		    public ListNode oddEvenList(ListNode head) {
//		        if(head==null || head.next==null)
//		        {
//		            return head;
//		        }
//		        ListNode odd=head;
//		        ListNode even=head.next;
//		        ListNode evenHead=even;
//		        while(even!=null && even.next!=null)
//		        {
//		            odd.next=odd.next.next;
//		            odd=odd.next;
//		            even.next=even.next.next;
//		            even=even.next;
//		        }
//		        odd.next=evenHead;
//		        return head; 
//		    }
//		}
	}

}