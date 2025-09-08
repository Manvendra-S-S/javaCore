package com.pg.sports.reward.recursion.striver;

import java.util.ArrayList;

public class Subsequences {
	
	public static void main(String[] args) {
		int[] ar= {3,1,4,2};
		ArrayList<Integer> al = new ArrayList<Integer>();
		sub(0,al,ar);	
	}
	
	private static void sub(int i, ArrayList<Integer> al,int[] ar) {
		if(i==ar.length){
			System.out.println(al.toString());
			return;
		}
		al.add(ar[i]);
		sub(i+1,al,ar);
		al.remove(al.size()-1);
		sub(i+1,al,ar);
	}
}
