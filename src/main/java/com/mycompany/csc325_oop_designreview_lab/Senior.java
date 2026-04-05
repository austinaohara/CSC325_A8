package com.mycompany.csc325_oop_designreview_lab;

public class Senior extends Student {
	private static final int MIN_CREDITS = 85;

	public Senior(String name, int age, int credits) {
		super(name, age, Math.max(credits, MIN_CREDITS));
	}

	@Override
	public String toString() {
		return "Senior{name='" + getName() + "', age=" + getAge() + ", credits=" + getCredits() + ", gpa=" + getGpa() + "}";
	}
}
