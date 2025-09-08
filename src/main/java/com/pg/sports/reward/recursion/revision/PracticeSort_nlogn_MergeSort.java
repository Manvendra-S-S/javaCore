package com.pg.sports.reward.recursion.revision;

import java.util.ArrayList;
import java.util.Arrays;

public class PracticeSort_nlogn_MergeSort {

	public static void main(String[] args) {
		int[] ar = { 3, 2, 4, 1,2,5,13 };
		mergeSort(ar, 0, ar.length-1);
		System.out.println(Arrays.toString(ar));
	}

	private static void mergeSort(int[] ar, int low, int high) {
		if (low >= high)
			return;
		int mid = (low + high) / 2;
		mergeSort(ar, low, mid);
		mergeSort(ar, mid + 1, high);
		merge(ar, low, mid, high);
	}

	private static void merge(int[] ar, int low, int mid, int high) {
		int left = low; //pointer of first array
		int right = mid + 1; //pointer of second array
		ArrayList<Integer> al = new ArrayList<Integer>();
		while (left<=mid && right <= high) {
			if (ar[left] < ar[right]) {
				al.add(ar[left]);
				left++;
			} else {
				al.add(ar[right]);
				right++;
			} 
		}		
		while(left<=mid){
			al.add(ar[left]);
			left++;
		}
		while(right<=high){
			al.add(ar[right]);
			right++;
		}
		//transforming to real array 		
		for (int i = low; i <= high; i++) {
			ar[i] = al.get(i-low);
		}				
			return;
	}

}
