package com.pg.sports.reward.recursion;

public class ReverseArray {
	public static void main(String[] args) {
		int ar[] = {1,2,3,4};
		reverse(ar,0,ar.length-1);
		for (int i = 0; i < ar.length; i++) {
			System.out.print(ar[i]+" ");
		}
	}
	
	private static void reverse(int[] ar, int s, int e) {
		if(s>e)
			return;
		int temp = ar[s];
		ar[s] = ar[e];
		ar[e]=temp;
		reverse(ar,++s,--e);
	}
}
