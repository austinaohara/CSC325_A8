/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.csc325_oop_designreview_lab;

/**
 *
 * @author MoaathAlrajab
 */
public class Student extends Human {
	// Stores the student's address.
	private String address;
	// Stores the student's GPA.
	private double gpa;
	// Stores the student's completed credits.
	private int credits;

	// Creates a student with a name and age.
	public Student(String name, int age) {
		super(name, (short) age);
	}

	// Creates a student with a name, age, and credits.
	public Student(String name, int age, int credits) {
		super(name, (short) age);
		this.credits = credits;
	}

	@Override
	// Returns the student's address.
	public String getAddress() {
		return address;
	}

	@Override
	// Updates the student's address.
	public void setAddress(String address) {
		this.address = address;
	}

	// Returns the student's GPA.
	public double getGpa() {
		return gpa;
	}

	// Updates the student's GPA.
	public void setGpa(double gpa) {
		this.gpa = gpa;
	}

	// Returns the student's credits.
	public int getCredits() {
		return credits;
	}

	// Updates the student's credits.
	public void setCredits(int credits) {
		this.credits = credits;
	}

	@Override
	public String toString() {
		return "Student{name='" + getName() + "', age=" + getAge() + ", credits=" + credits + ", gpa=" + gpa + "}";
	}
}
