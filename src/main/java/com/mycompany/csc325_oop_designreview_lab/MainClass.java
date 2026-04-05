/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.csc325_oop_designreview_lab;

import java.util.Scanner;

/**
 *
 * @author MoaathAlrajab
 */
public class MainClass {

	public static void main(String[] args) {
		// Creates a scanner to read GPA input.
		Scanner scanner = new Scanner(System.in);

		Student student = new Student("James", 20);

		Freshman freshman = new Freshman("James", 20, 12); // name, age, credits

		Senior senior = new Senior("John", 30, 90);

		System.out.print("Enter GPA for student: ");
		student.setGpa(scanner.nextDouble());

		System.out.print("Enter GPA for freshman: ");
		freshman.setGpa(scanner.nextDouble());

		System.out.print("Enter GPA for senior: ");
		senior.setGpa(scanner.nextDouble());

		// Prints each object after the GPA is updated.
		System.out.println(student);

		System.out.println(freshman);

		System.out.println(senior);

		scanner.close();
	}

}

