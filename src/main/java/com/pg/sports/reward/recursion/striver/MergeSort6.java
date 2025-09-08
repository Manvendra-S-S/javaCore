package com.pg.sports.reward.recursion.striver;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

public class MergeSort6 {

	public static void main(String[] args) {
		int[] ar = {101,10,2,3,4,2,44,5,6};
		mergeSort(ar,0,ar.length-1);
		
		System.out.println(Arrays.toString(ar));
	
	}
		public static void  mergeSort(int[] ar,int low , int high)
		{
			 if(low >= high) return;
			 int mid = (low+high)/2;
			 mergeSort(ar,low,mid);
			 mergeSort(ar,mid+1,high);
			 merge(ar, low, mid, high);
		}
	
	private static void merge(int[] ar,int low ,int mid, int high) {
		int left = low;
		int right = mid+1;
		ArrayList<Integer> al = new ArrayList<Integer>();
		System.out.println("left "+left+" r "+(right)+" h "+high);
		
		while(left <= mid && right <= high ) {
				if(ar[left] <= ar[right])
				{
					al.add(ar[left]);
					++left;
				}
				else
				{
					al.add(ar[right]);
					++right;
				}
			}
			while(left <= mid  ) {		
						al.add(ar[left]);
						++left;
			}
			while(right <= high ) {
					al.add(ar[right]);
					++right;
			}		
			
			for(int i = low ;i<= high;i++)
			{
				ar[i] = al.get(i-low);
			}

	}
	
}
