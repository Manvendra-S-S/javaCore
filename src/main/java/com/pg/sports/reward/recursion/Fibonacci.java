package com.pg.sports.reward.recursion;

public class Fibonacci {
	public static void main(String[] args) {
		System.out.print(0+","+1);
		fibo(5,1,1);
	}

	private static void fibo(int n, int b, int ne) {
		
		if(n==0)
			return ;
		
		System.out.print(","+ne);
		
		fibo(--n, ne, b+ne);
	
	}
}
