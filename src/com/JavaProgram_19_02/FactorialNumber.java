package com.JavaProgram_19_02;

public class FactorialNumber {

	public static void factorialNumber(int number1) {
		int number = number1;
		int factorial = 1;
		
		for(int i=1;i<=number;i++)
		{
			factorial = factorial*i;
		}
		
		System.out.println("The factorial of given number is: "+factorial);
	}
}
