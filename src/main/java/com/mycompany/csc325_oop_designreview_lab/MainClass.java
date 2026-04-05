/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.csc325_oop_designreview_lab;

/**
 *
 * @author MoaathAlrajab
 */
public class MainClass {

	public static void main(String[] args) {
		// Done 5: Fixed the variable naming error.

		// Done 6: Fixed the constructor use for Student.

		// Done 7: Created Freshman and Senior classes.

		// ToDo 8: The senior class should have a minimum of 85 credits

		// ToDo 9: Add a toString method for the Student class
		// ToDo 10: Add a toString method for the Freshman class

		Student student = new Student("James", 20);
		// ToDo 11: Add a toString method for the Senior class

		Freshman freshman = new Freshman("James", 20, 12); // name, age, credits

		Senior senior = new Senior("John", 30, 90);

		// ToDo 12: Set the gpa of the student using the scanner and user
		// 			input and then print the output.

		System.out.println(student);

		System.out.println(freshman);

		System.out.println(senior);

		// ToDo 13: add comments and explain your code

	}

}

