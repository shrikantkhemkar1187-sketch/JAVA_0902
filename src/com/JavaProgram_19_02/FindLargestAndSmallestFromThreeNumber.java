package com.JavaProgram_19_02;

public class FindLargestAndSmallestFromThreeNumber {
	// find largest of 3 numbers;
	public static void largestOfThreeNumber(int number1, int number2, int number3) {
		int a = number1;
		int b = number2;
		int c = number3;

		if (a > b && a > c) {
			System.out.println(a + " is largest number");
		} else if (b > a && b > c) {
			System.out.println(b + " is largest number");
		} else {
			System.out.println(c + " is largest number");
		}
	}

	// largest number from three using Ternary operator in java
	public static void largestNumberUsingTernaryOperator(int number1, int number2, int number3) {
		int a = number1;
		int b = number2;
		int c = number3;

		int large1 = a > b ? a : b;
		int large2 = c > large1 ? c : large1;

		System.out.println(large2 + " is largest number");
	}

	// find smallest of 3 numbers;
	public static void smallestOfThreeNumber(int number1, int number2, int number3) {
		int a = number1;
		int b = number2;
		int c = number3;

		if (a < b && a < c) {
			System.out.println(a + " is smallest number");
		} else if (b < a && b < c) {
			System.out.println(b + " is smallest number");
		} else {
			System.out.println(c + " is smallest number");
		}
	}

	// smallest number from three using Ternary operator in java
	public static void smallestNumberUsingTernaryOperator(int number1, int number2, int number3) {
		int a = number1;
		int b = number2;
		int c = number3;
		int small1 = a < b ? a : b;
		int small2 = c < small1 ? c : small1;
		System.out.println(small2 + " is smallest number");
	}

}
