package com.pg.sports.reward.recursion.revision;

import java.util.Arrays;

import org.springframework.beans.Mergeable;

public class Temp4 {
    public boolean canCross(int[] stones) {
    	int[] stones1 = {0,1,3,5,6,8,12,17};
        return dfs(stones, 0, 0);
    }

    private boolean dfs(int[] stones, int index, int jump) {
        // base case: if we reach the last stone
        if (index == stones.length - 1) return true;

        for (int next = index + 1; next < stones.length; next++) {
            int gap = stones[next] - stones[index];

            // valid jump conditions: gap should be jump-1, jump, or jump+1
            if (gap >= jump - 1 && gap <= jump + 1) {
                if (dfs(stones, next, gap)) return true;
            } else if (gap > jump + 1) {
                // no need to check further if gap too large
                break;
            }
        }

        return false;
    }
    
    public static void main(String[] args) {
    	int[] stones1 = {0,1,3,5,6,8,12,17};
    	Temp4 t = new Temp4();
    	 System.out.println(t.canCross(stones1));
	}
}
