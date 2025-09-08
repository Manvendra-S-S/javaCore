package com.pg.sports.reward.recursion.striver;

import java.io.PrintStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Q13PrintAllPermutations2 {
    public  List<List<Integer>> find(int index , int[] ar , List<List<Integer>> ans ){
        if(index == ar.length){
        	List<Integer> al = new ArrayList<Integer>();
        	for(int i=0;i<ar.length;i++){
        		al.add(ar[i]);
        	}
//        	System.out.println("Adding to ans "+al);
        	ans.add(new ArrayList<Integer>(al));
        	return ans;
            }
        for(int i=index;i<ar.length;i++){
        	swap(i,index,ar);
//        	System.out.println("index:"+index+",i:"+i+",form here "+Arrays.toString(ar));
        	find(index+1,ar,ans);
        }
        return ans;
    }
    private void swap(int i, int index, int[] ar) {
		int temp = ar[i] ;
		ar[i] = ar[index];
		ar[index] = temp;
	}
	public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        return find(0,nums,ans);  
    }
	
	public static void main(String[] args) {
		Q13PrintAllPermutations2 printStream = new Q13PrintAllPermutations2();
		System.out.println(printStream.permute(new int[] {1,2,3}));
	}
	
}

