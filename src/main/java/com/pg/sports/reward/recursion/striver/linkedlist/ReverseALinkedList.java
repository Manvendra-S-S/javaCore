package com.pg.sports.reward.recursion.striver.linkedlist;

import java.util.List;

import org.springframework.util.SystemPropertyUtils;

public class ReverseALinkedList {
	
	// Definition for singly-linked list.
	public static class ListNode {
	    int val;
	    ListNode next;

	    ListNode() {this.val = 0; this.next = null;}
	    public ListNode(int val) { this.val = val; }
	    public ListNode(int val, ListNode next) { this.val = val; this.next = next; }
	}
	
	  public static void main(String[] args) {
		  ReverseALinkedList solution = new ReverseALinkedList();
	    ListNode head = solution.createLinkedList(new int[] {9, 9, 9, 0});
	    head = reverse(head);  //O(N) time complexity and O(N) space complexity 
	    printLinkedList(head);
	  
	  }


	private static ListNode reverse(ListNode head) {
			if(head == null || head.next == null)
				return head;
			
			ListNode newHead = reverse(head.next);
			ListNode front = head.next;
			front.next=head;
			head.next = null;
			return newHead;
			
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
