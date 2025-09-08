package com.pg.sports.reward.recursion.intermediate;

public class DecToBinary {
	public static void main(String[] args) {
		decToBin(35);
		int[] ar = {1,2,3};
		int length = ar.length;
	}
	
	private static void decToBin(int i) {
			if(i ==1)
			{
				System.out.print(i);
				return ;
			}
			
			decToBin(i/2);
			System.out.print(i%2);
			
		}
}
