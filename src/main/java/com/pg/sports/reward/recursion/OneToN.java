package com.pg.sports.reward.recursion;

public class OneToN {

	public static void main(String[] args) {
		int n = 5;
		
		int print = print(n);
		System.out.println(print);
	}
	
	public static  int  print(int n )
	{
		if(n==0) 
			return n ;
		
		return print(n-1);
		
	}	
}
