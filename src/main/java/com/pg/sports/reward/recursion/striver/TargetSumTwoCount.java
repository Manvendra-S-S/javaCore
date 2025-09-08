package com.pg.sports.reward.recursion.striver;
import java.util.ArrayList;
public class TargetSumTwoCount {
	public static void main(String[] args) {
		int[] ar = {1,2,1};
		ArrayList<Integer> al = new ArrayList<>();
		System.out.println(targetSum(0,al,ar,0));
	}
	private static int  targetSum(int i, ArrayList<Integer> al , int[] ar,int sum) {
		if(i == ar.length)
		{
			if(sum==2) {
			return 1;
			}
				return 0;
		}
		al.add(ar[i]);
		sum += ar[i];
		int targetSum1 = targetSum(i+1,al,ar,sum);
		sum -= al.remove(al.size()-1);
		int targetSum2 = targetSum(i+1, al, ar,sum) ;
		return targetSum1 + targetSum2;
	}
}
