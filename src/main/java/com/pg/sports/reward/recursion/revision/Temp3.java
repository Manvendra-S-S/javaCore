package com.pg.sports.reward.recursion.revision;

import java.util.Arrays;

import org.springframework.beans.Mergeable;

public class Temp3 {
	public boolean canCross(int[] stones) {
		int[] stones1 = { 0, 1, 3, 5, 6, 8, 12, 17 };
		return canCross(0, 0, stones1);
	}

	public boolean canCross(int jump, int index, int[] stones) {
		if (index >= stones.length - 1)
			return true;
		for (int next = index + 1; next < stones.length; next++) {//we are iterating for all the possible jumps
			int gap = stones[next] - stones[index];
			System.out.println("gap:" + gap + " stones[next]" + stones[next] + " stones[index]" + stones[index]);
			if (gap >= jump - 1 && gap <= jump + 1) {
				if(canCross(gap, next, stones))
					return true;
			}
			else if (gap > jump + 1) {
				System.out.println("not possible breaking");
				break;
			}
		}
		return false;
	}

	public static void main(String[] args) {
		int[] stones1 = { 0, 1, 3, 5, 6, 8, 12, 17 };
		Temp3 t = new Temp3();
		System.out.println(t.canCross(stones1));
	}
}