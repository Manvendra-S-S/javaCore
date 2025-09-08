package com.pg.sports.reward.recursion.revision;
//ImpNote : Assuming ar[] doesn't have multiple duplicates , and is sorted 
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class SubsequencesTargetSum7CountAll {
	private static int  target =2;
	public static void main(String[] args) {
		List<Integer> l = Arrays.asList(1,1,2);
		List<Integer> al = new ArrayList<Integer>();
		int sum = 0;
		System.out.println(f(0,al,l,sum));
	}

	private static int f(int i, List<Integer> al, List<Integer> l, int sum) {
		if (i >= l.size() ) {
			if (sum==target) {
				return 1;
			}
			else 
				return 0;
		}
		sum +=l.get(i);
		al.add(l.get(i));
		int left =  f(i + 1, al, l, sum) ;
		sum -=al.remove(al.size()-1);
		int r = f(i + 1, al, l,sum);  //NOTE : this call works as a loop , and makes sure every element is taken once but in forward direction
		return left+r;
	}
}
