package com.pg.sports.reward.comparable_comparator;

import java.util.Arrays;
import java.util.Comparator;

import com.pg.sports.reward.entity.Employee;

public class Comparable_Comparator {

	public static void main(String[] args) {
		
		Employee e1 = new Employee(42, "Z");
		Employee e2 = new Employee(2, "A");
		Employee e3 = new Employee(12, "X");
		Employee e4 = new Employee(22, "B");
		Employee em[] = {e1,e2,e3,e4};
		Arrays.sort(em);
		System.out.println("Sorted Employee  : "+Arrays.toString(em));
	
		Arrays.sort(em,Employee.nameComparator);
		System.out.println("Sorted Employee on name  : "+Arrays.toString(em));
		
	}
}
