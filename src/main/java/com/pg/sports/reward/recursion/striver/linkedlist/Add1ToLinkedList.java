package com.pg.sports.reward.recursion.striver.linkedlist;

import java.util.List;

import org.springframework.util.SystemPropertyUtils;

public class Add1ToLinkedList {
	
	// Definition for singly-linked list.
	public static class ListNode {
	    int val;
	    ListNode next;

	    ListNode() {}
	    public ListNode(int val) { this.val = val; }
	    public ListNode(int val, ListNode next) { this.val = val; this.next = next; }
	}
	
	  public static void main(String[] args) {
		  Add1ToLinkedList solution = new Add1ToLinkedList();

	    ListNode head = solution.createLinkedList(new int[] {9, 9, 9, 0});
	    head = func(head);  //O(N) time complexity and O(N) space complexity 
	    printLinkedList(head);
	  
	  }

	private static ListNode func(ListNode head) {
	    	int carry = helper(head);
	    	if(carry == 1) {
	    		ListNode newHead = new ListNode(1);
	    		newHead.next = head;
	    		return newHead;
	    	}
	    	return head;
	}
	
	private static int  helper(ListNode head) {
		int carry=1;
		if(head.next!=null)
			 carry = helper(head.next);
		 head.val = head.val+carry;
		if( head.val > 9) {
			head.val = 0;
			return 1;
		}
		return 0;
	}

	private static void printLinkedList(ListNode head) {
	  while (head != null) {
          System.out.print(head.val);
          if (head.next != null) System.out.print(" -> ");
          head = head.next;
      }
      System.out.println();
	}
	private ListNode createLinkedList(int[] arr) {
		   ListNode dummy = new ListNode();
	        ListNode current = dummy;
	        for (int num : arr) {
	            current.next = new ListNode(num);
	            current = current.next;
	        }
	        return dummy.next;
	}
	
}
