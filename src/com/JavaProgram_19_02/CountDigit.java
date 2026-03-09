package com.JavaProgram_19_02;

public class CountDigit {

	//count number of digits in number
		public static void countDigitsInNumber(int number1) {
			int number = number1;
			int count = 0;
			while(number>0)			
			{
				number = number/10;
				count++;
			}
			System.out.println("Number of Digits: "+count);
		}
		
		//count even and odd digits in a number
	public static void countOddEvenDigitInNumber(int number1) {
		int number = number1;
		int Even_count = 0;
		int Odd_count = 0;
		while(number>0)
		{
			int remainder = number%10;
			if(remainder%2==0)
			{
				Even_count++;
			}else
			{
				Odd_count++;				
			}
			number = number/10;
		}
		System.out.println("total number of Even digits: "+Even_count);
		System.out.println("total number of Odd digits: "+ Odd_count);
	}
	
	//sum of digits in a number
		public static void sumOfDigitsInNumber(int number1) {
			int number = number1;
			int sum = 0;
			while(number>0) {
				int remainder = number%10;
				sum = sum+remainder;
				number = number/10;
			}
			System.out.println("Sum of Digits in a number: "+sum);
		}
}
