package com.pg.sports.reward.recursion.striver;

import java.util.ArrayList;

public class Q12PrintAllPermutations {

	public static void main(String[] args) {
		find(new int[] {1,2,3},new ArrayList<Integer>(),new boolean[3]);
	}

	private static void find( int[] ar, ArrayList<Integer> al, boolean[] map) {  //O(n!)  as we are going to generate n! numbers
		if(al.size()>=ar.length){
			System.out.println(al);
			return;
		}
		for(int i=0 ; i <ar.length ; i++) { //for every permutation we are runnin loop  so n! ( combinations) * (n) ,
			if (!map[i]) {
				map[i] = true;
				al.add(ar[i]);
				find(ar, al, map);
				al.remove(al.size() - 1);
				map[i] = false;
			}
		}
	}
	
}
