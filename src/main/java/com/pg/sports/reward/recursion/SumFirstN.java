package com.pg.sports.reward.recursion;

public class SumFirstN {
	public static void main(String[] args) {
		int sum =	sumFirstN(5);
		System.out.println(sum);
	}

	private static int sumFirstN(int i) {
		if(i==0)
		return 0;
		
		return i+sumFirstN(--i);
	}
}
