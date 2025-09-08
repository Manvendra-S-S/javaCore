package com.pg.sports.reward.recursion.striver;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Q11UniqueSubSet {
	public static void main(String[] args) {
		List<List<Integer>> ansList = new ArrayList<List<Integer>>();
		List<List<Integer>> newList =	find(0,new int[] {1,2,2,2,3,3},new ArrayList<Integer>(),ansList);
		System.out.println(newList);
	}

	private static List<List<Integer>> find(int i , int[] ar, ArrayList<Integer> al, List<List<Integer>> ansList) {	
		ansList.add(new ArrayList<Integer>(al));
		
		for(int j=i;j<ar.length;j++){
			if(j>i && ar[j] == ar[j-1]) continue;
			al.add(ar[j]);
			find(j+1,ar,al,ansList);
			al.remove(al.size()-1);
		}
		return ansList;
	}
	
}
