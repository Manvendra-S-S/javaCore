package com.pg.sports.reward.recursion.striver;

import java.util.ArrayList;
import java.util.List;

public class PractiveQ8TargetSumRepeatitionAllowed {
	public static void main(String[] args) {
		int ar[] = { 2, 3, 4, 7 };
		List<List<Integer>> ans = new ArrayList<List<Integer>>();
		List<Integer> combination = new ArrayList<Integer>();
		findCombination(0, 7, ar, combination, ans);
		System.out.println("FInal combination and:"+ans.toString());
	}
	public static   void findCombination(int i, int target, int[] candidate, List<Integer> combination,	List<List<Integer>> ans) {
		if (i >= candidate.length) {
			if (target == 0) {
				ans.add(new ArrayList<Integer>(combination));
			}
			return ;
		}
		if (candidate[i] <= target) {
			combination.add(candidate[i]);
			findCombination(i, target - candidate[i], candidate, combination, ans);
			combination.remove(combination.size()-1);
		}
			findCombination(i+1, target, candidate, combination, ans);
	}
}
