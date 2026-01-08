package com.cameron.project;

import java.util.InputMismatchException;
import java.util.Scanner;

public class NumbersReversed {
	
	public static void main(String[] args) {
		
		Scanner scnr = new Scanner(System.in);

		
		// List of numElement integers specified by the user:
		int[] userList = new int[20];   

		
		// Number of integers in user's list:
		int numElements = 0;                
		boolean isProper = false; //Incorrect types or format check
		boolean lessThan20 = false; //Checks if less than 20 elements
		
		
		// checking if incorrect type (string, double, etc...)
		while (!isProper && !lessThan20) {
			try {
				System.out.println("Enter list elements, beginning with the number of elements, separated by space: ");
				
				numElements = scnr.nextInt();   
				for (int i = 0; i < numElements; i++) {
					userList[i] = scnr.nextInt();
				}
				if (numElements > 20) {
					lessThan20 = false;
					System.out.println("Must be less than or equal to 20!");
					
				} else {
					isProper = true;
					lessThan20 = true;
				}
			} catch (InputMismatchException | ArrayIndexOutOfBoundsException e) {
				isProper = false;
				System.out.println("please try again, invalid input!");
				scnr.nextLine();
			}
		}
		
		
		// OUTPUT NUMBERS IN REVERSE
		for (int i = numElements - 1; i >= 0; i--) {
			if (i == 0) {
				System.out.print(userList[i]);
			} else {
				System.out.print(userList[i] + ", ");
			}
		}
		System.out.println();
		
		
		
		
		
		// JUST SAID OUTPUT IN REVERSE BUT IF MANIPULATION OF ORIGINAL
//		for (int i = 0; i < numElements / 2; i++) {
//			int temp = userList[i];
//			userList[i] = userList[numElements - i - 1];
//			userList[numElements - i - 1] = temp;
//		}
//		for (int i = 0; i < numElements; i++) {
//			if (i == numElements - 1) {
//				System.out.print(userList[i]);
//			} else {
//				System.out.print(userList[i] + ", ");
//			}
//		}
	   
	}
	

}

