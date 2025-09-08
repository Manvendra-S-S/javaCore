package com.pg.sports.reward.recursion;

public class Palindrome {

	public static void main(String[] args) {
		String str = "MADAM";
		boolean isPalin = palin(str,0,str.length()-1);
		System.out.println(isPalin);
	}

	private static boolean palin(String str, int s, int e) {
		if (s > e)
			return true;
		else {
			if (str.charAt(s) == str.charAt(e))
				{
				return palin(str, ++s, --e);
				}
			else
				return false;
		}
	}
}
