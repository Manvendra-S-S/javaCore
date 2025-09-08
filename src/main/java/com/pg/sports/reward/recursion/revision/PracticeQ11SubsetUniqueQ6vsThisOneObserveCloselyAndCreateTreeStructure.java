package com.pg.sports.reward.recursion.revision;

import java.util.ArrayList;
import java.util.List;
//IMPNote:assuming array has repetitive elements
public class PracticeQ11SubsetUniqueQ6vsThisOneObserveCloselyAndCreateTreeStructure {
	public static void main(String[] args) {
		ArrayList<Integer> ds = new ArrayList<Integer>();
		List<List<Integer>> ans = new ArrayList<>();	
		f(0,new int[] {1,2,2,2,3,3},ds,ans);
		System.out.println(ans);
	}

	private static void f(int index, int[] ar, ArrayList<Integer> ds, List<List<Integer>> ans) {
		ans.add(new ArrayList<Integer>(ds));	
		for (int j = index; j < ar.length; j++) {
			if(j > index && ar[j]==ar[j-1]) continue;	// start statement
			ds.add(ar[j]);
			f(j+1, ar, ds, ans);
			ds.remove(ds.size()-1);
		}		
	}
	
}
