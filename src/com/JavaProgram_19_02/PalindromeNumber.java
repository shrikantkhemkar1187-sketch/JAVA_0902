package com.JavaProgram_19_02;

public class PalindromeNumber {

	public static void palindromeNumber(int number1) {
		int number = number1;
		int reverse = 0;
		while (number1!=0) {
			reverse = reverse*10 + number1%10;
			number1 = number1/10;
		}
		if(number==reverse) {
			System.out.println(number +" is palindrome number");
		}else
		{
			System.out.println(number + " is not palindrome number");
		}
	}
}
