package com.sports.reward.streams;

import java.util.Arrays;
import java.util.List;

public class Employee4 {

	private int id ;
	private int salary;
	private String department;
	private String name;
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public int getSalary() {
		return salary;
	}
	public void setSalary(int salary) {
		this.salary = salary;
	}
	public String getDepartment() {
		return department;
	}
	public void setDepartment(String department) {
		this.department = department;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public Employee4(int id, int salary, String department, String name) {
		super();
		this.id = id;
		this.salary = salary;
		this.department = department;
		this.name = name;
	}
	
	 public static List<Employee4> getEmployees() {
	        return Arrays.asList(
	                new Employee4(1, 30000, "HR", "Alice"),
	                new Employee4(2, 40000, "Finance", "Bob"),
	                new Employee4(3, 25000, "HR", "Charlie"),
	                new Employee4(4, 60000, "IT", "David"),
	                new Employee4(5, 50000, "Finance", "Eve"),
	                new Employee4(6, 55000, "IT", "Frank"),
	                new Employee4(7, 45000, "HR", "Grace")
	        );
	    }
	@Override
	public String toString() {
		StringBuilder builder = new StringBuilder();
		builder.append("Employee4 [id=");
		builder.append(id);
		builder.append(", salary=");
		builder.append(salary);
		builder.append(", department=");
		builder.append(department);
		builder.append(", name=");
		builder.append(name);
		builder.append("]");
		return builder.toString();
	}
	
}
