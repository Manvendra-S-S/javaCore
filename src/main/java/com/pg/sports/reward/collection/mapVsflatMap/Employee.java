package com.pg.sports.reward.collection.mapVsflatMap;

import java.util.List;

public class Employee {
	private int id;
	private String name;
	private List<String> citiesWorkedin;
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public List<String> getCitiesWorkedin() {
		return citiesWorkedin;
	}
	public void setCitiesWorkedin(List<String> citiesWorkedin) {
		this.citiesWorkedin = citiesWorkedin;
	}
	@Override
	public String toString() {
		StringBuilder builder = new StringBuilder();
		builder.append("Employee [id=");
		builder.append(id);
		builder.append(", name=");
		builder.append(name);
		builder.append(", citiesWorkedin=");
		builder.append(citiesWorkedin);
		builder.append("]");
		return builder.toString();
	}
	public Employee(int id, String name, List<String> citiesWorkedin) {
		this.id = id;
		this.name = name;
		this.citiesWorkedin = citiesWorkedin;
	}
}
