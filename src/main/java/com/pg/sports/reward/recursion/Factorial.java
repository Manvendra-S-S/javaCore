package com.pg.sports.reward.recursion;

public class Factorial {
	public static void main(String[] args) {

		int fibo = fibo(5);
		System.out.println(fibo);
	}

private static int fibo(int n) {
	
	if(n==1)
		return 1;
	
	return n*fibo(n-1);
	
	}
}
