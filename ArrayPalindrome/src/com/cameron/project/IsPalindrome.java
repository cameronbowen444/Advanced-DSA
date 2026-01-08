package com.cameron.project;

import java.util.Scanner;
import  java.util.InputMismatchException;
public class IsPalindrome {

	public static void main(String[] args) {
		
		Scanner scnr = new Scanner(System.in);
		int[] userValues = new int[20];   // List of integers from input
		
		try {
			System.out.println("Enter number of integers (maximum 20):");
			int size = scnr.nextInt();
			if (size > 20) {
				System.out.println("Number of integers cannot exceed 20");
			    return;  // exit main
			}
			
			System.out.println("Enter each integer separated by a space:");
			for (int i = 0; i < size; i++) {
				userValues[i] = scnr.nextInt();
			}
			
			palindromeCheck(userValues, size);
		} catch (InputMismatchException e) {
			System.out.println("Not a valid input, try again!"); //exit main
		}
		
	}
	
	public static void palindromeCheck(int[] arr, int size) {
		int i = 0;
		int j = size - 1;
		while (i < j) {
			if (arr[i] != arr[j]) {
				System.out.println("Integer string is not a palindrome");
				return;
			}
			i++;
			j--;
		}
		System.out.println("Integer string is a palindrome");
	}
	
}
