package com.pg.sports.reward.recursion.striver.linkedListAgain;

public class _5DeleteTheKthElement {
	int data;
	_5DeleteTheKthElement next;

	_5DeleteTheKthElement(int data, _5DeleteTheKthElement next) {
		this.data = data;
		this.next = next;
	}

	_5DeleteTheKthElement(int data) {
		this.data = data;
		next = null;
	}

	private static _5DeleteTheKthElement convertArrayToLL(int[] ar) {
		_5DeleteTheKthElement head = new _5DeleteTheKthElement(ar[0]);
		_5DeleteTheKthElement mover = head;
		for (int i = 1; i < ar.length; i++) {
			_5DeleteTheKthElement newNode = new _5DeleteTheKthElement(ar[i]);
			mover.next = newNode;
			mover = newNode;
		}
		return head;
	}

	private static _5DeleteTheKthElement deleteTheKthElement(_5DeleteTheKthElement head, int k) {
		int flag = 0;
		if(k==1) {
			return head.next;
		}
			
		_5DeleteTheKthElement previousNode = head;
		_5DeleteTheKthElement saveHead = head;
		while (head != null) {
			flag++;
			if (flag == k) {
				previousNode.next = head.next;
			} else {
				previousNode = head;
				head = head.next;
			}
		}
		return saveHead;
	}

	public static void main(String[] args) {
//		int[] ar = { 3, 2, 1, 4 };
		int[] ar = { 3, 2, 1, 4, 5, 6 };
//		int[] ar = { 3};
		_5DeleteTheKthElement head = convertArrayToLL(ar);
		_5DeleteTheKthElement saveHead = head;
		int length = 0;
		while (head != null) {
			length++;
			head = head.next;
		}
		int k = 2;
		if (k > length)
			System.out.println("Invalid Kth value");
		else {
			_5DeleteTheKthElement updatedHead = deleteTheKthElement(saveHead, 1);
			while (updatedHead != null) {
				System.out.println(updatedHead.data);
				updatedHead = updatedHead.next;
			}
		}
	}
}