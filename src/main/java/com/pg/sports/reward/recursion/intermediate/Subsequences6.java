package com.pg.sports.reward.recursion.intermediate;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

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
		al.remove(al.size()-1);
		f(i + 1, al, l);
	}
}
