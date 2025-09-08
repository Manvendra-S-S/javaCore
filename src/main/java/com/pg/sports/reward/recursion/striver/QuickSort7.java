package com.pg.sports.reward.recursion.striver;

import java.util.Arrays;

public class QuickSort7 {

	public static void main(String[] args) {
//		int ar[]= {4,6,2,5,7,9,1,3};
		int ar[]= {9,8,7,6,5,4,3,2};
			quickSortRecursion(ar,0,ar.length-1);
			System.out.println(Arrays.toString(ar));
	}

	private static void quickSortRecursion(int[] ar, int low, int high) {
		if(low >= high)
			return;
		int pIndex = sort(ar,low,high);
//		System.out.println(Arrays.toString(ar) +" low "+low+" high"+high+" pIndex "+pIndex);
		quickSortRecursion(ar, low,pIndex-1);
		
		quickSortRecursion(ar, pIndex+1, high);
	}

	private static int sort(int[] ar, int low, int high) {
		int pivot =low;
		int i = low;
		int j = high;
//		System.out.println(Arrays.toString(ar) +" low "+low+" high"+high+" pivot "+pivot);
		while(i<j) {
			while( i<= high && ar[i]  <=  ar[pivot] ) {
				i++;	
			}
			while(j >  low && ar[j] >= ar[pivot]){
				j--;
			}	
			if(i < j) {
				swap(ar,i,j);
			}
			if(i > j) {
				swap(ar,pivot,j);
			}
		}
		return j;
	}

	private static void swap(int[] ar, int i, int j) {
		int temp = ar[i];
		ar[i ] = ar[j];
		ar[j] = temp ; 
	}
	
}
