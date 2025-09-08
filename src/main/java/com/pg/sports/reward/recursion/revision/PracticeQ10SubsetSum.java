package com.pg.sports.reward.recursion.revision;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
//IMPnote:assuming array has distict elements
public class PracticeQ10SubsetSum {
	public static void main(String[] args) {
		List<Integer> l = Arrays.asList(3,1,2);
		List<Integer> al = new ArrayList<Integer>();
		List<Integer> ans = new ArrayList<Integer>();
		f(0,al,l,0,ans);
		Collections.sort(ans);
		System.out.println(ans);
		
	}

	private static void f(int i, List<Integer> al, List<Integer> l,int sum,List<Integer> ans) {
		if (i >= l.size()) {
			ans.add(sum);
			return;
		}
		sum +=l.get(i);
		al.add(l.get(i));
		f(i + 1, al, l,sum,ans);
		sum -=l.get(i);
		al.remove(al.size()-1);
		f(i + 1, al, l,sum,ans);
	}
}
