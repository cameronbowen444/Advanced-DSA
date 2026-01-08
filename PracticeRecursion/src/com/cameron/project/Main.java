package com.cameron.project;

public class Main {

	public static void main(String[] args) {
		int[] arr = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
		long[] arr2 = new long[10];
		
//		System.out.println(factorial(5));
//		System.out.println(fib(5));
		System.out.println(sum(arr, (arr.length - 1)));
//		reverseArr(arr, 0, 4);
		
//		for (int i : arr) {
//			System.out.print(i + " ");
//		}
		
		
		System.out.println(power(5, 3));
		System.out.println(binarySum(arr, 0, 9));
		arr2 = fibonacciGood(10);
		
		for (long i : arr2) {
			System.out.print(i + " ");
		}

	}
	
	public static int factorial(int n) {
		if (n == 1) {
			return 1;
		}
		System.out.println(n);
		return n * factorial(n - 1);
	}

	public static int fib(int n) {
		if (n == 0 || n == 1) {
			return 1;
		}
		return fib(n - 1) + fib(n - 2);
	}
	
	public static int sum(int nums[], int n) {
		if (n == 0) {
			return 0;
		}
		return sum(nums, n - 1) + nums[n - 1];
	}
	
	public static void reverseArr(int[] arr, int l, int h) {
		if (l <= h) {
			int temp = arr[l];
			arr[l] = arr[h];
			arr[h] = temp;
			reverseArr(arr, l + 1, h - 1);
		}
	}
	
	public static int power(int x, int n) {
		if (n == 0) {
			return 1;
		}
		return x * power(x, n - 1);
	}
	
	/** Returns the sum of subarray data[low] through data[high] inclusive. */
	public static int binarySum(int[] data, int low, int high) {
	    if (low > high)                 // zero elements in subarray
	        return 0;
	    else if (low == high)           // one element in subarray
	        return data[low];
	    else {
	        int mid = (low + high) / 2;
	        return binarySum(data, low, mid) + binarySum(data, mid+1, high);
	    }
	}
	
	/** Returns array containing the pair of Fibonacci numbers, F(n) and F(n-1). */
	public static long[] fibonacciGood(int n) {
	    if (n <= 1) {
	        long[] answer = {n, 0};
	        return answer;
	    } else {
	        long[] temp = fibonacciGood(n - 1);            // returns { F(n-1), F(n-2) }
	        long[] answer = {temp[0] + temp[1], temp[0]};  // we want { F(n), F(n-1) }
	        return answer;
	    }
	}


}
