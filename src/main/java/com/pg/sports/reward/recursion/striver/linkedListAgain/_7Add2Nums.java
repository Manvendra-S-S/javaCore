package com.pg.sports.reward.recursion.striver.linkedListAgain;

public class _7Add2Nums {
	int data;
	_7Add2Nums next;

	_7Add2Nums(int data, _7Add2Nums next) {
		this.data = data;
		this.next = next;
	}

	_7Add2Nums(int data) {
		this.data = data;
		this.next = null;
	}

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

	private static _7Add2Nums add(_7Add2Nums head1, _7Add2Nums head2) {
		_7Add2Nums head = new _7Add2Nums(-1);
		_7Add2Nums mover = head;
		int carry = -1;
		while (!(head1 == null && head2 == null)) {

			int data1 = 0, data2 = 0, sum = 0;

			if (head1 != null) {
				data1 = head1.data;  //9 , 9
				head1 = head1.next;
			}
			if (head2 != null) { //null
				data2 = head2.data; //9 , 
				head2 = head2.next;
			}
			sum = data1 + data2; //9+9=18     9+1=10
			if(carry != -1)
				sum = sum+carry;
				
			System.out.println("data1:"+data1+" carry:"+carry+" data2:"+data2+" sum::"+sum);
			if ((sum + "").length() > 1) {
				carry = sum/10; //8  0
			} else {
				carry = -1;
			}
			System.out.println("carry::"+carry);
			if ((sum + "").length() > 1) {
				sum = sum%10; //1  1
			}
			_7Add2Nums newNode = new _7Add2Nums(sum%10); //1  1
			mover.next = newNode; 
			mover = newNode;
		}
		
		if(carry !=-1) {
			_7Add2Nums _7Add2Nums = new _7Add2Nums(carry);
			mover.next = _7Add2Nums;
			mover = _7Add2Nums;
		}
			
		return head;
	}

	public static void main(String[] args) {
		int[] num1 = { 3, 5 };
		int[] num2 = { 4,5,9,9};
		_7Add2Nums head1 = convertArrayToLL(num1);
		_7Add2Nums head2 = convertArrayToLL(num2);
		_7Add2Nums oldHead1 = head1; // never ever mess with the head
		_7Add2Nums oldHead2 = head2; // never ever mess with the head
		_7Add2Nums head3 = add(head1, head2);
		while (head3 != null) {
			System.out.println(head3.data);
			head3 = head3.next;
		}
	}
}