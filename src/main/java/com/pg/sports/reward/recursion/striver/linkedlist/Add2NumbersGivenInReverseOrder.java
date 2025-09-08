package com.pg.sports.reward.recursion.striver.linkedlist;

import org.springframework.util.SystemPropertyUtils;

public class Add2NumbersGivenInReverseOrder {
	
	// Definition for singly-linked list.
	class ListNode {
	    int val;
	    ListNode next;

	    ListNode() {}
	    ListNode(int val) { this.val = val; }
	    ListNode(int val, ListNode next) { this.val = val; this.next = next; }
	}
	
	  public static void main(String[] args) {
		  Add2NumbersGivenInReverseOrder solution = new Add2NumbersGivenInReverseOrder();

	        // Example 1: l1 = [2,4,3], l2 = [5,6,4]
	        ListNode l1 = solution.createLinkedList(new int[] {2, 4, 3});
	        ListNode l2 = solution.createLinkedList(new int[] {5, 6, 4});
	        ListNode result = solution.addTwoNumbers(l1, l2);
	        solution.printLinkedList(result); // Output: 7 -> 0 -> 8

	        // Example 2: l1 = [0], l2 = [0]
	        l1 = solution.createLinkedList(new int[] {0});
	        l2 = solution.createLinkedList(new int[] {0});
	        result = solution.addTwoNumbers(l1, l2);
	        solution.printLinkedList(result); // Output: 0

	        // Example 3: l1 = [9,9,9,9,9,9,9], l2 = [9,9,9,9]
	        l1 = solution.createLinkedList(new int[] {9, 9, 9, 9, 9, 9, 9});
	        l2 = solution.createLinkedList(new int[] {9, 9, 9, 9});
	        result = solution.addTwoNumbers(l1, l2);
	        solution.printLinkedList(result); // Output: 8 -> 9 -> 9 -> 9 -> 0 -> 0 -> 0 -> 1
	  
	        // Example 3: l1 = [9,9,9,9,9,9,9], l2 = [9,9,9,9]
	        l1 = solution.createLinkedList(new int[] {9});
	        l2 = solution.createLinkedList(new int[] {9});
	        result = solution.addTwoNumbers(l1, l2);
	        solution.printLinkedList(result); // Output: 8 -> 9 -> 9 -> 9 -> 0 -> 0 -> 0 -> 1
	  
	  }

	private void printLinkedList(ListNode head) {
	  while (head != null) {
          System.out.print(head.val);
          if (head.next != null) System.out.print(" -> ");
          head = head.next;
      }
      System.out.println();
	}
	
	private ListNode addTwoNumbers(ListNode l1, ListNode l2) {
		int sum = 0;
		int carry = 0;
		ListNode temp = new ListNode();
		ListNode current = temp ; 
		
		while( l1!= null || l2 != null || carry >0) {
			sum = carry;
		
			if( l1 != null ) {
				sum += l1.val;
				l1 = l1.next;
			}
			
			if( l2 !=null ) {
				sum += l2.val;
				l2 = l2.next;
			}
			
			carry = sum/10;				
			current.next = new ListNode(sum%10);
			current = current.next;
				
		}
		return temp.next;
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
