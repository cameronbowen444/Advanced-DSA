package com.cameron.assignment;

import java.util.Stack;
import java.util.Scanner;
public class Stacks {
	public static void main(String[] args) {

		String userInput;
		Scanner scnr = new Scanner(System.in);
		System.out.print("Enter four items, separated by a space: ");
		String[] items = new String[4]; // List of strings specified by the user
		// create an object of Stack class
		Stack<String> things = new Stack<String>();
		// Get user's strings:
		// YOUR CODE HERE:
	//	for loop to push all items onto Stack
	//	syntax is: things.push(name of item);
	//	}
		userInput = scnr.nextLine();
		items = userInput.split(" ");
		
		for (int i = 0; i < items.length; i++) {
			things.push(items[i]);
		}
		
		System.out.println("Stack: " + things);
		// pop element from top of stack
		// YOUR CODE HERE (use the pop syntax)
		things.pop();
		System.out.println("Stack after first item popped: " + things);
		
		// YOUR CODE HERE
		things.pop();
		System.out.println("Stack after second item popped: " + things);
	}
}
