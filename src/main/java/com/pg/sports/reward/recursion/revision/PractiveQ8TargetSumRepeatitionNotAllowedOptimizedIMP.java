package com.pg.sports.reward.recursion.revision;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class PractiveQ8TargetSumRepeatitionNotAllowedOptimizedIMP {
	//main question is no susbset with same values should be allowed to do recursion 
	public static void main(String[] args) {
		List<List<Integer>> ans = new ArrayList<>();
		List<Integer> combination = new ArrayList<>();
		findCombination(0, 4, new int[]{ 1, 1, 1, 2 , 2 }, combination, ans);
		System.out.println("Final combination and:"+ans.toString());
	}
	public static   void findCombination(int i, int target, int[] candidate, List<Integer> combination,	List<List<Integer>> ans) {
			if (target == 0) {
				ans.add(new ArrayList<>(combination));//O(k)
				return ;
			}
		
		for (int j = i; j < candidate.length; j++) {	//this insures every element is picked up as first element atleast once 
			 if(j>i  && candidate[j - 1] == candidate[j]) continue; //j>i very very imp check to accept first element , if combination has [1] then for {1,1} 
			if( candidate[j]>target)	break;	// as all the values on the right will be greater then the left , so if current values is bigger all other values also will be ,hence				 
					combination.add(candidate[j]);//
					findCombination(j + 1, target - candidate[j], candidate, combination, ans);
					combination.remove(combination.size() - 1);
		}
   }
}
//*log() due to set removed this 
//time complexity = O(2^n) * k(as we are transforming  to data structure) 

//line 23 if(j>i  && candidate[j - 1] == candidate[j]) continue;  only is the start statement , it helps in deducing recursions we can avoid hence optimizing 