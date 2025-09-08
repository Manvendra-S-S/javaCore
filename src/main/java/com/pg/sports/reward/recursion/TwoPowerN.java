package com.pg.sports.reward.recursion;

public class TwoPowerN {

	public static void main(String[] args) {
		System.out.println(power(2,5));
	}

	private static Double power(int i, int j) {
		if(j==0)
			return 1d;	
		
		if(j<0)
			return 1/(power(i,-j)); // Imp
		
		return i*(power(i,--j));
	}
}
