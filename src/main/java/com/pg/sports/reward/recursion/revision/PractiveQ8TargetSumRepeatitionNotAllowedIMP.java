package com.pg.sports.reward.recursion.revision;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

//only set is used + plus method call i+1 always
public class PractiveQ8TargetSumRepeatitionNotAllowedIMP {
	public static void main(String[] args) {
		 Set<List<Integer>> set = new HashSet<>();
		List<Integer> combination = new ArrayList<Integer>();
		findCombination(0, 4, new int[]{ 1, 1, 1, 2 , 2 }, combination,set);
		System.out.println("FInal unique combination and:"+set.toString() +"\n");
	}
	public static   void findCombination(int i, int target, int[] candidate, List<Integer> combination, Set<List<Integer>> hashSet) {
		if (i >= candidate.length) {
			if (target == 0) {
				hashSet.add(new ArrayList<Integer>(combination));
			}
			return ;
		}
		if (candidate[i] <= target ) {
			combination.add(candidate[i]);
			findCombination(i+1, target - candidate[i], candidate, combination, hashSet);
			combination.remove(combination.size()-1);
		}
			findCombination(i+1, target, candidate, combination, hashSet);//this statement works like a loop , which makes every element to be taken as starting point 
	}
}

//time complexity = O(2^n) * k(as we are transforming  to data structure) *log() due to set // remove this 
