package com.pg.sports.reward.designPattern.creational;

public class _2BuilderPattern_User {
	private String firstName;
	private String lastName;
	private _2BuilderPattern_User(Builder b){
		this.firstName = b.firstName;
		this.lastName = b.lastName;
	}
	
	@Override
	public String toString() {
		return "FirstName::"+this.firstName+" LastName::"+this.lastName;
	}
	public static class Builder{
		private String firstName;
		private String lastName;
		public Builder(String fn) {
			this.firstName = fn;
		}
		public Builder setLastName(String lastName)
		{
			this.lastName = lastName;
			return this;
		}
		
		public _2BuilderPattern_User build()
		{
			return new _2BuilderPattern_User(this);
		}	
	} 
}
