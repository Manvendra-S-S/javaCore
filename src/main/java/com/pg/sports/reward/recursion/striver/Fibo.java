package com.pg.sports.reward.recursion.striver;

public class Fibo {

	public static void main(String[] args) {
		int b = func(4);
		System.out.println(b);
	}

	private static int func(int i) {
		if( i <= 1)
		{
			return i;
		}
		
		System.out.println("last calling func(i-1) "+(i-1));
		int last =  func(i-1);
		System.out.println("secondlast calling func(i-2) "+(i-2));
		int secondlast	=  func(i-2);
		System.out.println("last+secondlast for "+ i +"="+(last+secondlast));
		return last+secondlast;
	}
}
