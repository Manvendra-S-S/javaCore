package com.pg.sports.reward.java8.default_StaticMethods;

import java.util.Comparator;

import com.pg.sports.reward.entity.Employee2;

public class DefaultImpl implements Default,Default2 {

	@Override
	public void method() {
		System.out.println("Hi");
		
	}
	
	@Override
	public void method2() {
		Default.super.method2(); //resolving diamond problem 
	}
	
	public static void methodReferencing() {
		System.out.println("method referencing ");
	}

	public static void main(String[] args) {
		DefaultImpl d = new DefaultImpl();
		d.method2();
		Default.utilityMethod(); //callog static method via Interface.staticMethodName

		Default functionalInterface = DefaultImpl::methodReferencing;
		functionalInterface.method();
		
	}
	public static Comparator<Employee2> byName = new Comparator<Employee2>() {
		public int compare(Employee2 o1, Employee2 o2) {
			return o1.getId()-o2.getId();
		};
	};
	
	
}
