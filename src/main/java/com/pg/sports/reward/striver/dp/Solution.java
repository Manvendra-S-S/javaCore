package com.pg.sports.reward.striver.dp;

class Solution {
	public static void main(String[] args) {
		 int[] cost = {10,15,20};
		 System.out.println(minCostClimbingStairs(cost));
	}
	public static int minCostClimbingStairs(int[] cost) {
			return Math.min(f(0, cost), f(1, cost));
    }

    static int f(int i, int[] cost) {
        if (i >= cost.length) return 0;

        int oneStep = cost[i] + f(i + 1, cost);
        int twoSteps = cost[i] + f(i + 2, cost);

        return Math.min(oneStep, twoSteps);
    }
}