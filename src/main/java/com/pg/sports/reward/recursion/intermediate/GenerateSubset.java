package com.pg.sports.reward.recursion.intermediate;

public class GenerateSubset {

	public static void main(String[] args) {
		String str = "ABC";
		fun(str,"", 0);
	}
	
	static void fun(String str , String curr , int index)
	{
		if(index== str.length())
		{
			System.out.println("completed :: str:"+str+" curr:"+curr+" index:"+index);
			System.out.println(curr);
			return;
		}
		System.out.println("//not taking "+" str:"+str+" curr:"+curr+" index:"+(index+1));
		fun(str,curr,index+1); //not taking 
		System.out.println("taking"+" str:"+str+" curr:"+curr+str.charAt(index)+" index:"+(index+1));
		fun(str,curr+str.charAt(index),index+1);
	}
}
