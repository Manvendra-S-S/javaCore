package com.pg.sports.reward.recursion.striver.linkedListAgain;

public class _6InsertTheHeadTheTailAtKth {
	int data;
	_6InsertTheHeadTheTailAtKth next;

	_6InsertTheHeadTheTailAtKth(int data, _6InsertTheHeadTheTailAtKth next) {
		this.data = data;
		this.next = next;
	}

	_6InsertTheHeadTheTailAtKth(int data) {
		this.data = data;
		this.next = null;
	}

	private static _6InsertTheHeadTheTailAtKth convertArrayToLL(int[] ar) {
		_6InsertTheHeadTheTailAtKth head = new _6InsertTheHeadTheTailAtKth(ar[0]);
		_6InsertTheHeadTheTailAtKth mover = head;
		for (int i = 1; i < ar.length; i++) {
			_6InsertTheHeadTheTailAtKth newNode = new _6InsertTheHeadTheTailAtKth(ar[i]);
			mover.next = newNode;
			mover = newNode;
		}
		return head;
	}

	private static _6InsertTheHeadTheTailAtKth addHead(int newHeadValue, _6InsertTheHeadTheTailAtKth head) {
		if(head == null) return new _6InsertTheHeadTheTailAtKth(newHeadValue);
		
		_6InsertTheHeadTheTailAtKth newHead = new _6InsertTheHeadTheTailAtKth(newHeadValue);
		newHead.next = head ;
		
		return newHead;
		
	}

	private static _6InsertTheHeadTheTailAtKth addTail(int newTailValue, _6InsertTheHeadTheTailAtKth head) {
		if(head == null) return new _6InsertTheHeadTheTailAtKth(newTailValue);
		_6InsertTheHeadTheTailAtKth saveHead = head;
		while(head!=null) {
			if(head.next ==null) {
				System.out.println("value inserted successfully");
				head.next = new _6InsertTheHeadTheTailAtKth(newTailValue);
				return saveHead;
			}
			head = head.next ;
		}
		
		return saveHead;
	}	
	

	private static _6InsertTheHeadTheTailAtKth insertAtKth(int value, int kth, _6InsertTheHeadTheTailAtKth head) {
		int flag = 0;
		_6InsertTheHeadTheTailAtKth originalHead = head;
		_6InsertTheHeadTheTailAtKth previous = head;
		while(head!=null) {
			flag++;
			if(flag==kth) {
				 _6InsertTheHeadTheTailAtKth nodeToInsert = new _6InsertTheHeadTheTailAtKth(value);
				previous.next = nodeToInsert;
				nodeToInsert.next = head;
				return originalHead;
			}
				previous = head;
				head = head.next;
		}
		return originalHead;
	}
	
	public static void main(String[] args) {
		int[] ar = { 3, 2, 1, 4 };
		_6InsertTheHeadTheTailAtKth head = convertArrayToLL(ar);
		_6InsertTheHeadTheTailAtKth originalHead = head; // never ever mess with the head
		_6InsertTheHeadTheTailAtKth newhead = addHead(5,head);
		while (newhead != null) {
			System.out.println(newhead.data);
			newhead = newhead.next;
		}
		_6InsertTheHeadTheTailAtKth originalHead2 = originalHead;
		_6InsertTheHeadTheTailAtKth newheadWithAddedTail  = addTail(5,originalHead);
		while (newheadWithAddedTail != null) {
			System.out.println(newheadWithAddedTail.data);
			newheadWithAddedTail = newheadWithAddedTail.next;
		}
		System.out.println();
		_6InsertTheHeadTheTailAtKth newheadWithInsertedAtKth =  insertAtKth(5,3,originalHead2);
		while (newheadWithInsertedAtKth != null) {
			System.out.println(newheadWithInsertedAtKth.data);
			newheadWithInsertedAtKth = newheadWithInsertedAtKth.next;
		}
	}
}