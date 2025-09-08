package com.pg.sports.reward.recursion.revision;

import java.util.ArrayList;
import java.util.List;
//ImpNote : Assuming ar[] doesn't have multiple duplicates , and is sorted 
public class PractiveQ8TargetSumRepeatitionAllowedIMP {
	public static void main(String[] args) {
		int[] ar = { 2, 3, 4, 7 };
		List<List<Integer>> ans = new ArrayList<>();
		List<Integer> combination = new ArrayList<>();
		findCombination(0, 7, ar, combination, ans);
		System.out.println("FInal combination and:"+ans.toString());
	}
	public static   void findCombination(int i, int target, int[] candidate, List<Integer> combination,	List<List<Integer>> ans) {
		if (i >= candidate.length) {
			if (target == 0) {
				ans.add(new ArrayList<>(combination));
			}
			return ;
		}
		if (candidate[i] <= target) {
			combination.add(candidate[i]);
			findCombination(i, target - candidate[i], candidate, combination, ans);//this statement helps in creating every permutation with itself calling itself unless condition breaks
			combination.remove(combination.size()-1);
		}
			findCombination(i+1, target, candidate, combination, ans);//this statement works like a loop , which makes every element to be taken as starting point 
	}
}
