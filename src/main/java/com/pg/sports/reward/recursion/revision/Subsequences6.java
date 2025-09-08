package com.pg.sports.reward.recursion.revision;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
//ImpNote : Array has distinct elements
public class Subsequences6 {
	public static void main(String[] args) {
		List<Integer> l = Arrays.asList(3,1,2);
		List<Integer> al = new ArrayList<Integer>();
		f(0,al,l);
	}

	private static void f(int i, List<Integer> al, List<Integer> l) {
		if (i >= l.size()) {
			System.out.println(al);
			return;
		}
		al.add(l.get(i));
		f(i + 1, al, l);
		al.remove(al.size()-1);//NOTE : this call works as a loop , and makes sure every element is taken once but in forward direction 
		f(i + 1, al, l); 
	}
}
