package com.pg.sports.reward.equals_hashcode;

import java.util.Arrays;

import com.pg.sports.reward.collection.mapVsflatMap.Employee;
import com.pg.sports.reward.entity.EmployeeTemp;

public class MainTemp {

	public static void main(String[] args) {
		
		EmployeeTemp e1 = new EmployeeTemp(1, "A");
		EmployeeTemp e2 = new EmployeeTemp(1, "A");
		System.out.println("Shallow comparision ::"+(e1 == e2));
		System.out.println("Deep comparision ::"+(e1 .equals(e2)));

		
		EmployeeTemp e3 = new EmployeeTemp(3, "c");
		EmployeeTemp e4 = new EmployeeTemp(4, "d");
		EmployeeTemp e5 = new EmployeeTemp(2, "b");
		EmployeeTemp[] ar = {e1,e3,e4,e5}; 
//		Arrays.sort(ar);
//		System.out.println(Arrays.toString(ar));
		Arrays.sort(ar,EmployeeTemp.byName);
		System.out.println(Arrays.toString(ar));
	}
}
