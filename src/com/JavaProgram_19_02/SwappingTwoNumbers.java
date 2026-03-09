package com.JavaProgram_19_02;

public class SwappingTwoNumbers {
	public static void swappingTwoNumbers_ThirdVariable(int number1, int number2) {
		int a= number1;
		int b= number2;
		System.out.println("Before Swapping values are: "+a+"::"+b);
		int n = a;
		a=b;
		b=n;
		System.out.println("After Swapping values are: "+a+"::"+b);		
	}
	
	public static void swappingTwoNumbers_WithouThirdVariable(int number1, int number2) {
		int a= number1;
		int b= number2;
		System.out.println("Before Swapping values are: "+a+"::"+b);
		a=a+b;
		b=a-b;
		a=a-b;
		
		System.out.println("After Swapping values are: "+a+"::"+b);	
	}
	
	public static void swappingTwoNumbers_WithouThirdVariable2(int number1, int number2) {
		int a= number1;
		int b= number2;
		System.out.println("Before Swapping values are: "+a+"::"+b);
		a=a*b;
		b=a/b;
		a=a/b;
		
		System.out.println("After Swapping values are: "+a+"::"+b);	
	}
	
	public static void swappingTwoNumbers_InSingleLine(int number1, int number2) {
		int a= number1;
		int b= number2;
		System.out.println("Before Swapping values are: "+a+"::"+b);
		b=a+b - (a=b);
		System.out.println("After Swapping values are: "+a+"::"+b);	
	}

}
