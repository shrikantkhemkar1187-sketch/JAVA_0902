package com.JavaProgram_19_02;

public class FibonacciSeries {
	//fibonacci series
			public static void fibonacciSeries(int number1) {
				int number = number1;
				int n1 = 0;
				int n2 = 1;
				int sum = 0;
				for(int i=2;i<number;i++) {
					sum = n1+n2;
					System.out.print(" "+sum);
					n1=n2;
					n2=sum;
				}
			}
}
