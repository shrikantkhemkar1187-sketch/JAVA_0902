package com.JavaProgram_19_02;

public class ReverseNumber {

	public static void reverseNumber(int number1) {
		System.out.println("Given number is: "+number1);
		int rev = 0;
		while(number1!=0) {
			rev = rev*10 + number1%10;
			number1 = number1/10;
		}
		System.out.println("Reverse number is: "+rev);
	}
	
	public static void reverseNumber_StringBuffer(int number1) {
		String number = String.valueOf(number1);
		StringBuffer sb = new StringBuffer(number);
		StringBuffer reverse = sb.reverse();
		System.out.println("Reverse number is: "+reverse);
		
	}
	
	public static void reverseNumber_StringBuilder(int number1) {
		String number = String.valueOf(number1);
		StringBuilder sb = new StringBuilder(number);
		StringBuilder reverse = sb.reverse();
		System.out.println("Reverse number is: "+reverse);
		
	}
}
