package com.cameron.project;

import java.util.Scanner;

public class IsListSorted {
	public static void main(String[] args) {
		Scanner scnr = new Scanner(System.in);
		int[] userValues = new int[20];   // List of integers from input

		// <your code here> declare variables
		int size;
		int left;
		int right;
		boolean sorted;

		System.out.print("Enter size of the array: ");
		size = scnr.nextInt();

		// Input list
		// <your code here> for loop to accept user input with prompt
		System.out.println("Enter " + size + " integers, separated by a space: ");
		for (int i = 0; i < size; i++) {
			userValues[i] = scnr.nextInt();
		}

		System.out.print("Enter start and end positions, separated by a space: ");
		left = scnr.nextInt(); // start position
		right = scnr.nextInt(); // end position

		sorted = true;
		
		// Check within range. Assume range is sorted.
		for (int i = left - 1; i < right - 1; i++) {
			if (userValues[i] > userValues[i + 1]) {
				sorted = false;
			}
		}
		// <your code here> for loop to determine if next element is less than previous element. If so, sorted is false
		
		
		if (sorted) {
			System.out.println("Sorted: yes");
		}
		else {
			System.out.println("Sorted: no");
		}
	}  
}
