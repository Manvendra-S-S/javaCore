package com.pg.sports.reward.recursion.striver.linkedListAgain;

public class _9RemoveNthNode {
//	https://leetcode.com/problems/remove-nth-node-from-end-of-list/
	/**
	 * Definition for singly-linked list.
	 * public class ListNode {
	 *     int val;
	 *     ListNode next;
	 *     ListNode() {}
	 *     ListNode(int val) { this.val = val; }
	 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
	 * }
	 */
//	class Solution {
//	    public ListNode removeNthFromEnd(ListNode head, int n) {
//	        ListNode saveHead =head;
//	        ListNode slow= head;
//	        ListNode fast=head;
//	        int m = n;
//	        while(n>0){
//	            fast = fast.next;
//	            n--;
//	        }
//	        if(fast == null){
//	            return head.next;
//	        }
//	        while(fast!=null){
//	            if(fast.next==null){
//	                slow.next = slow.next.next;
//	                return head;
//	            }
//	            slow = slow.next;
//	            fast = fast.next;
//	        }
//	        return head;
//	    }
//	}
	
}
