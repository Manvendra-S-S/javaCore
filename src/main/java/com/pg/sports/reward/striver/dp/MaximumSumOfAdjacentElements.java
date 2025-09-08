package com.pg.sports.reward.striver.dp;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.stream.Stream;

public class MaximumSumOfAdjacentElements {
	public static void main(String[] args) {
		
		
//		int[] ar = {-3,-2,9};
		int[] ar = {2,1,4,9};
		
		 for (int i = 0; i < ar.length; i++) {
			if(ar[i]<0)
				ar[i]=0;
		}
		 ArrayList<Integer> al = new ArrayList<Integer>();
		 if(ar.length==1) al.add(ar[0]);
		 if(ar.length==2) {al.add(ar[0]);al.add(ar[1]);}
		  al = f(0,2,ar,new ArrayList<>());
		 System.out.println(al.toString());
		 if(al.size()>0)
		 System.out.println(al.stream().max(Comparator.naturalOrder()).get());
	}
	
public static ArrayList<Integer>	f(int i,int j,int[] ar, ArrayList<Integer> al) {
	if(i >=ar.length-2) {
		return al;
	}
	if(j <= ar.length-1)
	{
		al.add(ar[i]+ar[j]);
		f(i, j+1, ar, al);
	}
	
	else {
		f(i+1, i+3, ar, al);
	} 
		
	
	return al;
	}
	
}
