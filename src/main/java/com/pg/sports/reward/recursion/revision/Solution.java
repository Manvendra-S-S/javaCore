package com.pg.sports.reward.recursion.revision;

class Solution {
    public int[] productExceptSelf(int[] nums) {
     return f(0,nums,new int[nums.length]);   
    }

    public int[] f(int i,int[] nums , int[] ans){
        if(i==nums.length)
            return ans;
        int product = 1;
        for(int j=0;j<nums.length;j++){
            if(i != j){
                product *=nums[j];
            }
        }
        ans[i]=product;
        f(i+1,nums,ans);
        return ans;
    }
    public static void main(String[] args) {
    	Solution solution = new Solution();
    	int[] nums = {1,2,3,4};
    	int[] ans = solution.productExceptSelf(nums);
    	for (int i = 0; i < ans.length; i++) {
			System.out.println(i+":"+ans[i]);
		}
	}
}
