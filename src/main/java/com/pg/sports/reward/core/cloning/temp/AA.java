package com.pg.sports.reward.core.cloning.temp;

public class AA implements Cloneable
{
	private String A;
	
	public String getA() {
		return A;
	}

	public void setA(String a) {
		A = a;
	}
	

	public Object clone() throws CloneNotSupportedException
	{
		return super.clone();//shalow copy
	}
	
}
