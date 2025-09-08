package com.pg.sports.reward.recursion.striver;
import java.util.ArrayList;
public class TargetSumUniqueCombinationSortedArray_9 {
	public static void main(String[] args) {
		int ar[] = {1,1,1,2,2};
		ArrayList<Integer> al = new ArrayList<Integer>();
		find( 0 , 4 ,ar , al);	
	}
	//time complexity is exponential 2^t 
	private static void find(int i, int target, int[] ar, ArrayList<Integer> ds) {
		if(i > ar.length-1 || target <=0){
			if(target==0){
				System.out.println("Yes its a combination ::"+ds);
			}
			return;
		}
				for(int j = i ;  j<ar.length ; j++) { // 
						if(j > i && ar[j] ==ar[j-1]) continue; 		// will check new iteration for new value
						if(ar[j] >target  ) continue ;	//break also as it is sorted array
						ds.add(ar[j]);
						find(j+1, target-ar[j],ar,ds); 
						ds.remove(ds.size()-1); //removing last number for other combinations 
					}
		}
	}
