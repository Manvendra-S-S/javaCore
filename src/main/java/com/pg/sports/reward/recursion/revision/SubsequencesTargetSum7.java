package com.pg.sports.reward.recursion.revision;
//ImpNote : Assuming ar[] doesn't have multiple duplicates , and is sorted 
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
//-------------------------------------------------------------------------------------------
//| Problem   | Trick to Remember                         				 |
//| --------------- | ------------------------------------------ 							 |
//| Print All    | No return value, just print                			 |
//| Count All  | Returns `int` count                       				 |
//| One Only  | Returns `boolean` to break recursion early   |
//--------------------------------------------------------------------------------------------

public class SubsequencesTargetSum7 {
	private static int target = 2;

	public static void main(String[] args) {
		List<Integer> l = Arrays.asList(1, 1, 2);
		List<Integer> al = new ArrayList<>();
		int sum = 0;
		f(0, al, l, sum);
	}

	private static void f(int i, List<Integer> al, List<Integer> l, int sum) {
		if (i >= l.size()) {
			if (sum == target) {
				System.out.println(al);
			}
			return;
		}
		if (l.get(i)<=target) {
			al.add(l.get(i));
			f(i + 1, al, l, sum + l.get(i));
			al.remove(al.size() - 1);
		}
		f(i + 1, al, l,sum);//NOTE : this call works as a loop , and makes sure every element is taken once but in forward direction
	}
}
