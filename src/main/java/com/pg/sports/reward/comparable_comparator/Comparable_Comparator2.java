package com.pg.sports.reward.comparable_comparator;

import java.util.Arrays;
import java.util.Comparator;

import com.pg.sports.reward.entity.Employee;
import com.pg.sports.reward.entity.Employee2;

public class Comparable_Comparator2 {

	public static void main(String[] args) {
		
		Employee2 e1 = new Employee2(42, "A");
		Employee2 e2 = new Employee2(2, "D");
		Employee2 e3 = new Employee2(12, "B");
		Employee2 e4 = new Employee2(22, "X");
		Employee2 em[] = {e1,e2,e3,e4};
		Arrays.sort(em);
		System.out.println(Arrays.toString(em));
		
		Arrays.sort(em,Employee2.sortByName);
		System.out.println(Arrays.toString(em));
		
		Arrays.sort(em,Employee2.sortByNameDesc);
		System.out.println(Arrays.toString(em));
	}
}
