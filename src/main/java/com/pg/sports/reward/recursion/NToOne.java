package com.pg.sports.reward.recursion;

public class NToOne {
public static void main(String[] args) {
	print(1,5);
}

private static void print(int i, int j) {
		if(i>j)
			return ;
		System.out.print(i);
		print(++i,j);
	}
}
