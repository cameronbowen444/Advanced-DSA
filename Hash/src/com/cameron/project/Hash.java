package com.cameron.project;

import java.util.HashMap;
import java.util.Scanner;

public class Hash {
	public static void main(String[] args) {
		// Decs and Inits
		Scanner scnr = new Scanner(System.in);
	    String studentName;
	    double studentGrade;
	    
	    //Hash Map
	    HashMap<String, Double> studentGrades = new HashMap<String, Double>();

		
		// Students's grades (pre-entered)
		studentGrades.put("Harry Rawlins", 84.3);
		studentGrades.put("Stephanie Kong", 91.0);
		studentGrades.put("Shailen Tennyson", 78.6);
		studentGrades.put("Quincy Wraight", 65.4);
		studentGrades.put("Janine Antinori", 98.2);
      
		
		// TODO: Read in new grade for a student, output initial 
		//       grade, replace with new grade in HashMap,
		//       output new grade
		
		
		System.out.println("Enter the student's name and grade (separated by a new line):");
		studentName = scnr.nextLine();   // read name
	    studentGrade = scnr.nextDouble(); // read new grade
		
	    // Output original grade
	    double originalGrade = studentGrades.get(studentName);
	    System.out.println(studentName + "'s original grade: " + originalGrade);

	    // Replace the new grade in the HashMap
	    studentGrades.put(studentName, studentGrade);

	    // Output new grade
			System.out.println(studentName + "'s new grade: " + studentGrades.get(studentName));



	}

}
