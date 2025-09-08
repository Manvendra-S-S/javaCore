package com.pg.sports.reward.javaeight.strem;

public class Employee2 {
	
	private int id;
	private long salary;
	
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public long getSalary() {
		return salary;
	}
	public void setSalary(long salary) {
		this.salary = salary;
	}
	@Override
	public String toString() {
		StringBuilder builder = new StringBuilder();
		builder.append("Employee2 [id=");
		builder.append(id);
		builder.append(", salary=");
		builder.append(salary);
		builder.append("]");
		return builder.toString();
	}
	public Employee2(int id, long salary) {
		super();
		this.id = id;
		this.salary = salary;
	}
	
	
	
}
