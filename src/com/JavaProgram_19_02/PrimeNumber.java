package com.JavaProgram_19_02;

public class PrimeNumber {

	
	public static void primeNumber (int number1) {
		int number = number1;
		int count =0;
		
		if(number>1) {
			
			for(int i=1;i<=number;i++) {
				if(number%i==0) {
					count++;
				}
				if(count == 2) {
					System.out.println("The given number is prime number: "+number);
				}else
				{
					System.out.println("The number is not a prime number: "+number);
				}
			}
			
		}else
		{
			System.out.println("The given number is less than 1, Not a Prime number. "+number);
		}
	}
	
	public static void findTheTotalPrimeNumbers(int number1)
	{
		for(int i=1;i<=number1;i++)
		{
			int number = i;
			int count = 0;
		
		for(int j=1;j<=number;j++)
		{
			if(number%j==0)
			{
				count++;
			}			
		}
		if(count == 2)
		{
			System.out.println(count);
		}
	}
	}
}
