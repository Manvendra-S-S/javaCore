package com.pg.sports.reward.recursion.revision;
//ImpNote : Assuming ar[] doesn't have multiple duplicates , and is sorted 
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class SubsequencesTargetSum7OnlyOneSubsequence {
	private static int  target =2;
	public static void main(String[] args) {
		List<Integer> l = Arrays.asList(1,1,2);
		List<Integer> al = new ArrayList<Integer>();
		int sum = 0;
		f(0,al,l,sum);
	}

	private static boolean f(int i, List<Integer> al, List<Integer> l, int sum) {
		if (i >= l.size() ) {
			if (sum==target) {
				System.out.println(al);
				return true;
			}
			else 
				return false;
		}
		sum +=l.get(i);
		al.add(l.get(i));
		if (f(i + 1, al, l, sum)) {//as soon as we get first combination we are returning 
			return true;
		}
		sum -=al.remove(al.size()-1);
		if(f(i + 1, al, l,sum)) {
			return true;
		}
		return false;
	}
}
