package com.pg.sports.reward.recursion.striver;
import java.util.ArrayList;
public class TargetSumTwo2 {
	public static void main(String[] args) {
		int[] ar = {1,2,1};
		ArrayList<Integer> al = new ArrayList<>();
		targetSum(0,al,ar,0);
	}
	private static boolean  targetSum(int i, ArrayList<Integer> al , int[] ar,int sum) {
		if(i == ar.length)
		{
			if(sum==2) {
				System.out.println(al.toString());
				return true;
			}
				return false;
		}
		al.add(ar[i]);
		sum += ar[i];
		if(targetSum(i+1,al,ar,sum)) return true;
		sum -= al.remove(al.size()-1);
		if(targetSum(i+1, al, ar,sum)) return true;
		
		return false;
	}
}
