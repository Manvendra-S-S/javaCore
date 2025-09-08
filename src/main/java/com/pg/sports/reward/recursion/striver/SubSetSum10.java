package com.pg.sports.reward.recursion.striver;

import java.util.ArrayList;
//Array has distinct elements given
public class SubSetSum10 {
	public static void main(String[] args) {
		find(0,new int[] {3,1,2},0,new ArrayList<Integer>());
	}
	private static void find(int i, int[] ar,int sum, ArrayList<Integer> al) {
		if(i>ar.length-1){
			System.out.println("subset :"+al+" sum : "+sum);
			return;
		}
		al.add(ar[i]);
		find(i+1,ar,sum+ar[i],al);
		al.remove(al.size()-1);
		find(i+1,ar,sum,al);
	}
}
