package com.pg.sports.reward.recursion.revision;

import java.util.ArrayList;
import java.util.List;
//NOTE: all the statements written before the recursion call is real action which we want to perform 
//statements written after just value removal statement


public class PracticeQ12printAllPermutationsIMP {
	public static void main(String[] args) {
		ArrayList<Integer> ds = new ArrayList<Integer>();
		boolean[] map = new boolean[3];
		f(0, new int[] { 3,1,2,4 }, ds, map);
	}

	private static void f(int index, int[] ar, ArrayList<Integer> ds, boolean[] map) {
		if (ds.size() == ar.length) {
			System.out.println(ds);
			return;
		}

		for (int j = 0; j < map.length; j++) {
			if (!map[j]) {			
				ds.add(ar[j]);
				map[j] = true;
				f(index, ar, ds, map);
				map[j] = false;
				ds.remove(ds.size() - 1);
			}
		}
	}

}
