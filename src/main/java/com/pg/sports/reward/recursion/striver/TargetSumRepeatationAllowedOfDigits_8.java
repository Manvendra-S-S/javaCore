package com.pg.sports.reward.recursion.striver;

import java.util.ArrayList;

public class TargetSumRepeatationAllowedOfDigits_8 {
	public static void main(String[] args) {
		find(0, 7, new int[] { 2, 3, 4, 6 }, new ArrayList<Integer>());
	}

	// time complexity is exponential 2^t
	private static void find(int i, int target, int[] ar, ArrayList<Integer> ds) {
		if (i > ar.length - 1) {
			if (target == 0) {
				System.out.println("Yes its a combination ::" + ds);
			}
			return;
		}
		if (ar[i] <= target) {
			ds.add(ar[i]);
			find(i, target - ar[i], ar, ds);
			ds.remove(ds.size() - 1); // removing last number for other combinations
		}
		find(i + 1, target, ar, ds);
		return;
	}
}
