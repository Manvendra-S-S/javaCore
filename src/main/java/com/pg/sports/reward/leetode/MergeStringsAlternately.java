package com.pg.sports.reward.leetode;

public class MergeStringsAlternately {
	public static void main(String[] args) {
		
//		System.out.pr	intln(gcdOfStrings());
//			}
    // Helper function to compute the GCD of two numbers
//    private static int gcd(int a, int b) {
//        return b == 0 ? a : gcd(b, a % b);
	}
    
    public String gcdOfStrings(String str1, String str2) {
        if(!(str1 + str2).equals(str2 + str1)){
            return "";
    }
        int d =  gcd(str1.length() , str2.length());
        return str1.substring(0,d);
    }
    int gcd(int a ,int b ){
        return b==0?b:gcd(b,a%b);
    }

}
