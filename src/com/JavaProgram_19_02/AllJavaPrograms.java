package com.JavaProgram_19_02;


import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

public class AllJavaPrograms {

	public static void main(String[] args) {
		// find the 'a' char occurrences in given string
//		AllJavaPrograms.charOccurrences("java programming java oops");

		// find the 'a' char occurrences in given string using for loop
//		AllJavaPrograms.charOccurrences2("java programming java oops");

		// swapping two numbers using third variable
//		AllJavaPrograms.swappingTwoNumbers_ThirdVariable(25,50);

		// swapping two number without third variable
//		AllJavaPrograms.swappingTwoNumbers_WithouThirdVariable(15, 60);

		// swapping two numbers without third variable method 2
//		AllJavaPrograms.swappingTwoNumbers_WithouThirdVariable2(11, 25);

		// swapping two numbers using Single line
//		AllJavaPrograms.swappingTwoNumbers_InSingleLine(45,87);

		// reverse number using while loop
//		AllJavaPrograms.reverseNumber(1234);

		// reverse number using StringBuffer
//		AllJavaPrograms.reverseNumber_StringBuffer(5847);

		// reverse number using StringBuilder
//		AllJavaPrograms.reverseNumber_StringBuilder(98574);

		// reverse string using for loop, string concatenation, length method and
		// charAt() method
//		AllJavaPrograms.reverseString("Shrikant Vinayak Khemkar");

		// reverse string using Array
//		AllJavaPrograms.reverseString_ArrayMethod("Shrikant Vinayak Khemkar");

		// reverse String using StringBuffer
//		AllJavaPrograms.reverseString_StringBuffer("Shrikant");

		// reverse String using StringBuilder
//		AllJavaPrograms.reverseString_StringBuilder("Shrikant");

		// palindrome number
//		AllJavaPrograms.palindromeNumber(1233421);

		// palindrome string
//		AllJavaPrograms.palindromeString("sir");

		// Number of digits in number
//		AllJavaPrograms.countDigitsInNumber(1234567891);

		// count odd and even from a number
//		AllJavaPrograms.countOddEvenDigitInNumber(1234567);

		// count sum of digits in a number
//		AllJavaPrograms.sumOfDigitsInNumber(1234);

		// largest of three numbers
//		AllJavaPrograms.largestOfThreeNumber(174, 27, 144);

		// largest number from three using Ternary operator in java
//		AllJavaPrograms.largestNumberUsingTernaryOperator(144, 188, 19);

		// smallest number from three using Ternary operator in java
//		AllJavaPrograms.smallestNumberUsingTernaryOperator(25, 14, 6);

		// fibonacci series
//		AllJavaPrograms.fibonacciSeries(10);

		// prime number
//		AllJavaPrograms.primeNumber(7);

		// find total prime number from given list 1,2,3,5,7,11,13
//		AllJavaPrograms.findTheTotalPrimeNumbers(15);

		// find factorial of given number 120
//		AllJavaPrograms.factorialNumber(5);

		// sum of Array Elements
//		int a[] = {1,2,3,4};
//		AllJavaPrograms.sumOfArrayElements(a);

		// find the odd and even from Array
//		int a[] = {1,2,3,4,5,6};
//		AllJavaPrograms.oddAndEvenFromArrayElements(a);

		// find Arrays are equal or not, using equals method
//		int a[] = {5,27,81};
//		int b[] = {5,27,81};
//		AllJavaPrograms.findArraysAreEqualUsingEqualsMethod(a, b);

		// find Arrays are equal or not, using for loop
//		int a[] = { 1, 2, 3, 4, 5 };
//		int b[] = { 1, 2, 3, 4 };
//		AllJavaPrograms.findArraysAreEqualOrNotUsingForLoop(a, b);

		// find missing number in Array
//		int a[] = {1,2,3,4,6,7,8,9};
//		AllJavaPrograms.findMissingNumberInArray(a, 1, 9);

		// find Max and Min number from Array
//		int a[] = {2,5,8,5,2,6,9,5,47,8,5,47};
//		AllJavaPrograms.findMaxAndMinValueFromArray(a);

		// find duplicate elements in Array
//		int a[]= {1,2,3,3,4,5,6,7,8,9,7};
//		AllJavaPrograms.findDuplicateElementsFromArray(a);

		// find duplicate elements from Array using HashSet
//		int a[]= {1,2,3,3,4,5,6,7,8,9,7};
//		AllJavaPrograms.findDuplicateUsingHashSetfromArray(a);

		// find element in given array
//		int a[]= {1,2,3,3,4,5,6,7,8,9,7};
//		int element = 7;
//		AllJavaPrograms.serachElementInArray(a, element);

		// sort the given array
//		int a[] = {4,5,8,7,1,2,3,9,6};
//		AllJavaPrograms.sortTheGivenArray(a);

		// sort the array using built-in methods
//		int a[] = {4,5,8,7,1,2,3,9,6};
//		Integer a[] = {4,5,8,7,1,2,3,9,6};		//for Collection.reverseOrder(), we didnt use primitive data type
//		AllJavaPrograms.sortTheArrayUsingBuiltInMethod(a);

		// remove Special char from String
//		String a = "@#$$shri%*(*ka!@#n@!%^^***t";
//		AllJavaPrograms.removeTheSpecialCharFromString(a);

		// remove white spaces
//		String a = "Shrikant     Vinayak            Khemkar";
//		AllJavaPrograms.removeWhiteSpacesInString(a);

		// count the words in String
//		String a = "Shrikant Vinayak Khemkar";	//3
//		String a = "Shrikant";					//1
//		AllJavaPrograms.countTheWordsInString(a);

		// reverse each word in string, using for each loop
//		String a = "Shrikant Vinayak Khemkar";
//		AllJavaPrograms.reverseEachWordInString(a);

		// reverse each word in string using two for loop
//		String a = "Shrikant Vinayak Khemkar";
//		AllJavaPrograms.reverseEachWordUsingForLoop(a);
		
		//count the word occurrence in string
//		String a = "My name is shrikant mY org Name name is wishtree my my";
//		AllJavaPrograms.countNumberOfDuplicateWordsInString(a);
		
		//count occurrence of char from string
//		String a = "javav";
//		AllJavaPrograms.findOccurrenceOfCharFromString(a);
		
		//alphabeticPatternLogic
//		int a = 65;
//		AllJavaPrograms.alphabeticPatternLogic(a);
		
//		//star pyramid pattern
//		int a = 4;
//		AllJavaPrograms.starPyramidPattern(a);
		
		//start pattern logic
//		int a = 4;
//		AllJavaPrograms.startPatternLogic(a);
		
		//start pattern logic
//		int a= 4;
//		AllJavaPrograms.startPatternLogic2(a);
		
		//star pattern logic
//		int a = 4;
//		AllJavaPrograms.starPatternLogic3(a);
		
		//star pattern logic 4
//		int a = 4;
//		AllJavaPrograms.starPatternLogic4(a);
		
		//find occurrence of char in string
//		String a = "Hello";
//		AllJavaPrograms.findOccurrenceOfEachCharacter1(a);
		
		//firstNonRepeatedChar
//		String a = "AAHCDBA";
//		AllJavaPrograms.firstNonRepeatedChar(a);
		
//		firstNonRepetedchar   Using  Map
		String a = "AACDBAFG";
		AllJavaPrograms.firstNonRepetedcharUsingMap(a);
		
		//sortStringChar
//		String a = "AACDBAFGGFAACDBAFGGF";
//		AllJavaPrograms.sortStringCharAlphabeticalOrder(a);
		
		//sortStringUsing sort method
//		String a = "AACDBAFGGFAACDBAFGGF";
//		AllJavaPrograms.sortStringUsingSortMethod(a);
		
	}

//	charOccurrence:
	public static void charOccurrences(String value) {
		// Char occurrences
		String a = value;

		int l1 = a.length();
		int l2 = a.replace("a", "").length();
		int count = l1 - l2;
		System.out.println("Number of Occurrene of given char is: " + count);
	}

	public static void charOccurrences2(String value) {
		String str = value;
		int count = 0;
		for (int i = 0; i < str.length(); i++) {
			if (str.charAt(i) == 'a') {
				count++;
			}
		}
		System.out.println("total count of a = " + count);
	}

//	swappingVariables:
	public static void swappingTwoNumbers_ThirdVariable(int number1, int number2) {
		int a = number1;
		int b = number2;
		System.out.println("Before Swapping values are: " + a + "::" + b);
		int n = a;
		a = b;
		b = n;
		System.out.println("After Swapping values are: " + a + "::" + b);
	}

	public static void swappingTwoNumbers_WithouThirdVariable(int number1, int number2) {
		int a = number1;
		int b = number2;
		System.out.println("Before Swapping values are: " + a + "::" + b);
		a = a + b;
		b = a - b;
		a = a - b;

		System.out.println("After Swapping values are: " + a + "::" + b);
	}

	public static void swappingTwoNumbers_WithouThirdVariable2(int number1, int number2) {
		int a = number1;
		int b = number2;
		System.out.println("Before Swapping values are: " + a + "::" + b);
		a = a * b;
		b = a / b;
		a = a / b;

		System.out.println("After Swapping values are: " + a + "::" + b);
	}

	public static void swappingTwoNumbers_InSingleLine(int number1, int number2) {
		int a = number1;
		int b = number2;
		System.out.println("Before Swapping values are: " + a + "::" + b);
		b = a + b - (a = b);
		System.out.println("After Swapping values are: " + a + "::" + b);
	}

//	reverse Number:
	public static void reverseNumber(int number1) {
		System.out.println("Given number is: " + number1);
		int rev = 0;
		while (number1 != 0) {
			rev = rev * 10 + number1 % 10;
			number1 = number1 / 10;
		}
		System.out.println("Reverse number is: " + rev);
	}

	public static void reverseNumber_StringBuffer(int number1) {
		String number = String.valueOf(number1);
		StringBuffer sb = new StringBuffer(number);
		StringBuffer reverse = sb.reverse();
		System.out.println("Reverse number is: " + reverse);

	}

	public static void reverseNumber_StringBuilder(int number1) {
		String number = String.valueOf(number1);
		StringBuilder sb = new StringBuilder(number);
		StringBuilder reverse = sb.reverse();
		System.out.println("Reverse number is: " + reverse);

	}

//	reverse String:
	public static void reverseString(String value) {
		String text = value;
		String reverse = "";
		for (int i = text.length() - 1; i >= 0; i--) {
			reverse = reverse + text.charAt(i);
		}
		System.out.println("Reverse string is: " + reverse);
	}

	public static void reverseString_ArrayMethod(String value) {
		String text = value;
		String reverse = "";
		char[] abc = text.toCharArray();
		for (int i = abc.length - 1; i >= 0; i--) {
			reverse = reverse + abc[i];
		}
		System.out.println(reverse);
	}

	public static void reverseString_StringBuffer(String value) {
		String text = value;
		StringBuffer sbf = new StringBuffer(text);
		StringBuffer reverse = sbf.reverse();
		System.out.println(reverse);
	}

	public static void reverseString_StringBuilder(String value) {
		String text = value;
		StringBuilder stb = new StringBuilder(text);
		StringBuilder reverse = stb.reverse();
		System.out.println(reverse);
	}

//	Palindrome number
	public static void palindromeNumber(int number1) {
		int number = number1;
		int reverse = 0;
		while (number1 != 0) {
			reverse = reverse * 10 + number1 % 10;
			number1 = number1 / 10;
		}
		if (number == reverse) {
			System.out.println(number + " is palindrome number");
		} else {
			System.out.println(number + " is not palindrome number");
		}
	}

//	Palindrome String
	public static void palindromeString(String value) {
		String text = value;
		String reverse = "";
		for (int i = text.length() - 1; i >= 0; i--) {
			reverse = reverse + text.charAt(i);
		}

		if (text.equals(reverse)) {
			System.out.println(text + " is palindrome String");
		} else {
			System.out.println(text + " is not palindrome String");
		}
	}

	// count number of digits in number
	public static void countDigitsInNumber(int number1) {
		int number = number1;
		int count = 0;
		while (number > 0) {
			number = number / 10;
			count++;
		}
		System.out.println("Number of Digits: " + count);
	}

	// count even and odd digits in a number
	public static void countOddEvenDigitInNumber(int number1) {
		int number = number1;
		int Even_count = 0;
		int Odd_count = 0;
		while (number > 0) {
			int remainder = number % 10;
			if (remainder % 2 == 0) {
				Even_count++;
			} else {
				Odd_count++;

			}
			number = number / 10;
		}
		System.out.println("total number of Even digits: " + Even_count);
		System.out.println("total number of Odd digits: " + Odd_count);
	}

	// count sum of digits in a number
	public static void sumOfDigitsInNumber(int number1) {
		int number = number1;
		int sum = 0;
		while (number > 0) {
			int remainder = number % 10;
			sum = sum + remainder;
			number = number / 10;
		}
		System.out.println("Sum of Digits in a number: " + sum);
	}

	// find largest of 3 numbers;
	public static void largestOfThreeNumber(int number1, int number2, int number3) {
		int a = number1;
		int b = number2;
		int c = number3;

		if (a > b && a > c) {
			System.out.println(a + " is largets number");
		} else if (b > a && b > c) {
			System.out.println(b + " is largest number");
		} else {
			System.out.println(c + " is largest number");
		}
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
//			int small1 = a < b ? a : b;
//			int small2 = c < small1 ? c : small1;
//			System.out.println(small2 + " is smallest number");
		// or
		int small = c < (a < b ? a : b) ? c : (a < b ? a : c);
		System.out.println(small + " is smallest number");

	}

	// fibonacci series
	public static void fibonacciSeries(int number1) {
		int number = number1;
		int n1 = 0;
		int n2 = 1;
		int sum = 0;
		for (int i = 2; i < number; i++) {
			sum = n1 + n2;
			System.out.print(" " + sum);
			n1 = n2;
			n2 = sum;
		}
	}

	// prime number
	// check the given number is prime or not
	public static void primeNumber(int number1) {
		int number = number1;
		int count = 0;

		if (number > 1) {
			for (int i = 1; i <= number; i++) {

				if (number % i == 0) {
					count++;
				}
			}

			if (count == 2) {
				System.out.println("The given number is prime number: " + number);
			} else {
				System.out.println("The number is not prime number.");
			}

		} else {
			System.out.println("The given number is less that 1, Not prime number.");
		}
	}

	// find the all prime number from given list
	public static void findTheTotalPrimeNumbers(int number1) {
		for (int i = 1; i <= number1; i++) {
			int number = i;
			int count = 0;

			for (int j = 1; j <= number; j++) {
				if (number % j == 0) {
					count++;
				}
			}
			if (count == 2) {
				System.out.println("Prime number: " + number);
			}
		}
	}

	// Factorial number
	public static void factorialNumber(int number1) {
		int number = number1;
		int factorial = 1;

		for (int i = 1; i <= number; i++) {
			factorial = factorial * i;
		}

		System.out.println("The factorial of given number is: " + factorial);
	}

	// SumOfArrayElements
	public static void sumOfArrayElements(int a[]) {
		int abc[] = a;
		int sum = 0;

		for (int i = 0; i <= abc.length - 1; i++) {
			sum = sum + abc[i];
		}

		System.out.println("the sum of all Array elements are: " + sum);
	}

	// print Odd and Event from Array elemets
	public static void oddAndEvenFromArrayElements(int a[]) {
		int abc[] = a;

		for (int i = 0; i <= abc.length - 1; i++) {
			if (abc[i] % 2 == 0) {
				System.out.println("The number is Even: " + abc[i]);
			}

			if (abc[i] % 2 != 0) {
				System.out.println("The number is Odd: " + abc[i]);
			}
		}
	}

	// find two arrays are equal, (using equals method)
	public static void findArraysAreEqualUsingEqualsMethod(int a[], int b[]) {
		int abc[] = a;
		int pqr[] = b;

		boolean status = Arrays.equals(abc, pqr);
		if (status == true) {
			System.out.println("Arrays are Equal.");
		} else {
			System.out.println("Arrays are not equal");
		}

	}

	// find two Arrays are equal or not, using for loop
	public static void findArraysAreEqualOrNotUsingForLoop(int a[], int[] b) {
		int abc[] = a;
		int pqr[] = b;
		boolean status = true;

		if (abc.length == pqr.length) {

			for (int i = 0; i < abc.length; i++) {
				if (abc[i] == pqr[i]) {
					status = true;
				} else {
					status = false;
				}
			}
			if (status == true) {
				System.out.println("The Arrays are equals.");
			} else {
				System.out.println("The Arrays are NOT equals.");
			}

		} else {
			System.out.println("the lenght of two Arrays are not equal So, Arrays are not equal");
		}

	}

	// find missing number in Array
	public static void findMissingNumberInArray(int a[], int first, int last) {
		int abc[] = a;
		int sum1 = 0;
		int sum2 = 0;

		// for all elements in Array
		for (int i = 0; i < abc.length; i++) {
			sum1 = sum1 + abc[i];

		}
		// for all elements in Range
		for (int i = first; i <= last; i++) {
			sum2 = sum2 + i;
		}

		System.out.println("Missing number is: " + (sum2 - sum1));
	}

	// find max and min value from Array
	public static void findMaxAndMinValueFromArray(int a[]) {
		int abc[] = a;
		int max = abc[0];
		int min = abc[0];

		for (int i = 1; i < abc.length; i++) {

			if (abc[i] > max) {
				max = abc[i];
			}
			if (abc[i] < min) {
				min = abc[i];
			}
		}
		System.out.println("Maxmium number from Array: " + max);
		System.out.println("Minimum number from Array: " + min);
	}

	// find duplicate elements from Array
	public static void findDuplicateElementsFromArray(int a[]) {
		int abc[] = a;
		boolean status = false;
		for (int i = 0; i < abc.length; i++) {
			for (int j = i + 1; j < abc.length; j++) {
				if (abc[i] == abc[j]) {
					System.out.println("Duplicate Elements found: " + abc[i]);
					status = true;
				}
			}
		}
		if (status == false) {
			System.out.println("No Duplicate elements found in given Array");

		}
	}

	// find duplicate using HashSet
	public static void findDuplicateUsingHashSetfromArray(int a[]) {
		int abc[] = a;
		boolean status = false;
		HashSet<Integer> hs = new HashSet<>();

		for (int i : abc) {
			if (hs.add(i) == false) {
				System.out.println("Duplicate elements found: " + i);
				status = true;
			}
		}
		if (status == false) {
			System.out.println("No Duplicates elements are found.");
		}
	}

	// search element in array
	public static void serachElementInArray(int a[], int req_Ele) {
		int abc[] = a;
		int element = req_Ele;
		boolean status = false;

		for (int i = 0; i < abc.length; i++) {
			if (element == abc[i]) {
				System.out.println("Element is found at: " + i);
				status = true;
			}
		}
		if (status == false) {
			System.out.println("NO match found in given array");
		}
	}

	// sort the given array
	public static void sortTheGivenArray(int a[]) {
		int abc[] = a;
		System.out.println("Before sort, Array is: " + Arrays.toString(abc));

		for (int i = 0; i < abc.length - 1; i++) {
			for (int j = 0; j < abc.length - 1; j++) {
				if (abc[j] > abc[j + 1]) {
					int swap = abc[j];
					abc[j] = abc[j + 1];
					abc[j + 1] = swap;
				}
			}
		}
		System.out.println("After sort, Array is: " + Arrays.toString(abc));
	}

	// sort the array using built-in method
	public static void sortTheArrayUsingBuiltInMethod(Integer a[]) {
//		int abc[] = a;
		Integer abc[] = a; // for using Collection.reverseOrder() method, primitive data type is not
							// supported

//		System.out.println("Before sort... "+Arrays.toString(abc));
//		Arrays.parallelSort(abc);
//		System.out.println("After sort... "+Arrays.toString(abc));

//		System.out.println("Before sort... "+Arrays.toString(abc));
//		Arrays.sort(abc);
//		System.out.println("After sort... "+Arrays.toString(abc));

		System.out.println("Before sort... " + Arrays.toString(abc));
		Arrays.sort(abc); // Ascending order
		System.out.println("After sort.... " + Arrays.toString(abc));
		Arrays.sort(abc, Collections.reverseOrder()); // reverse order
		System.out.println("After sort.... " + Arrays.toString(abc));
	}

	// remove the special chars from string
	public static void removeTheSpecialCharFromString(String a) {
		String abc = a;
		System.out.println("String with Special char:  " + abc);
		abc = abc.replaceAll("[^a-zA-Z0-9]", "");
		System.out.println("String with Special char:  " + abc);

	}

	// remove white spaces in String
	public static void removeWhiteSpacesInString(String a) {
		String abc = a;
		System.out.println("Before removing white spaces:  " + abc);
		abc = abc.replaceAll("\\s", "");
		System.out.println("After removing white spaces:   " + abc);

	}

	// count the words in a String
	public static void countTheWordsInString(String a) {
		String abc = a;
		int count = 1; // minimum value of words in string is one
		for (int i = 0; i < abc.length() - 1; i++) {
			if ((abc.charAt(i) == ' ') && (abc.charAt(i + 1) != ' ')) {
				count++;
			}
		}
		System.out.println("The words in String:  " + count);
	}

	// reverse each word in String
	public static void reverseEachWordInString(String a) {
		String abc = a;
		String pqr[] = abc.split(" ");
		String revString = "";

		for (String w : pqr) {
			String revWords = "";

			for (int i = w.length() - 1; i >= 0; i--) {
				revWords = revWords + w.charAt(i);
			}
			revString = revString + revWords + " ";
		}
		System.out.println(revString);
	}

	// reverse each word using two for loop, not enhanced for loop
	public static void reverseEachWordUsingForLoop(String a) {
		String abc = a;
		String pqr[] = abc.split(" ");
		String revString = "";

		for (int i = 0; i < pqr.length; i++) {
			String revWords = pqr[i]; // IMP step, it stores the all words, where i is the word position,

			for (int j = revWords.length() - 1; j >= 0; j--) {
				revString = revString + revWords.charAt(j);

			}
			revString += " "; // it will add the
		}
		System.out.println(revString);
	}
	
	//Count number of duplicate words in String
	public static void countNumberOfDuplicateWordsInString(String a) {
		String abc = a.toLowerCase();
		String pqr[] = abc.split(" ");
		Map<String , Integer> map = new HashMap<>();
		for(String word:pqr)
		{
			if(map.containsKey(word))
			{
				map.put(word, map.get(word)+1);
			}else
			{
				map.put(word, 1);
			}
		}
		Set<String> set = map.keySet();
		for(String word:set)
		{
			if(map.get(word)>1)
			{
				System.out.println(word+"::"+map.get(word));
			}
		}
	} 
	// find occurrence of char in String
		public static void findOccurrenceOfCharFromString(String a)
		{
			String abc =a;
			char pqr[] = abc.toCharArray();
			Map<Character, Integer> map = new HashMap<>();
			for(char c:pqr)
			{
				if(map.containsKey(c)) 
				{					
				map.put(c, map.get(c)+1);
					}else
			{
				map.put(c, 1);
			}
			}
				
			Set<Character> set = map.keySet();
			for(char C:set)
			{
				if(map.get(C)>1)
				{
					System.out.println(C+"  ::  "+map.get(C));
				}
			}
			
		}

	//Alphabetic Pattern Logic
	public static void alphabeticPatternLogic(int a) {
		int alpha = a;	//ASCII, A=65	char 'A' for number 65
		
		for(int i=0;i<=5;i++)	// for iterate rows
		{
			for(int j=0;j<=i;j++) // for iterate columns, dependent on i
			{
				System.out.print((char)(alpha+j) + " ");	//type cast, convert number to char
			}
			System.out.println(); //for new line
		}
	}
	
	//Star Pyramid Pattern Logic
	public static void starPyramidPattern(int a)
	{
		int abc = a;
		for(int i=1;i<=abc;i++)
		{
			for(int j=abc-1;j>=i;j--)
			{
				System.out.print(" ");
			}
			
			for(int k=1;k<=i;k++)
			{
				System.out.print(" *");
			}
			
			System.out.println();
		}
	}
	
	//star pattern login 1
	public static void startPatternLogic1(int a) {
		int abc = a;
		for(int i=1;i<=abc;i++)
		{
			for(int j=abc-1;j>=i;j--)
			{
				System.out.print(" ");
			}
			for(int k=1;k<=i;k++)
			{
				System.out.print("*");
			}
			System.out.println();
		}
	}
	
	//start pattern logic 2
	public static void startPatternLogic2(int a) {
		int abc = a;
		for(int i=0;i<=abc;i++)
		{
			for(int j=0;j<=i;j++)
			{
				System.out.print("*");
			}	
			
			System.out.println();
		}
	}
	
	public static void starPatternLogic3(int a) {
		int abc = a;
		for(int i=0;i<=abc;i++)			
		{
			for(int j=abc-i;j>=0;j--)
			{
				System.out.print(" ");
			}
			for(int k=0;k<=i;k++)
			{
				System.out.print("*");
			}
			System.out.println();
		}
	}
	
	//star pattern logic 4
	public static void starPatternLogic4(int a) {
		int abc = a;
		for(int i=0;i<=abc;i++)			
		{
			for(int j=abc-i;j>=0;j--)
			{
				System.out.print(" ");
			}
			for(int k=0;k<=i;k++)
			{
				System.out.print("*");
			}
						
			System.out.println();
		}
		
	}
	//star pattern logic 5
	public static void starPatternLogic5(int a) {
		int abc = a;
		for(int i=0;i<=abc;i++)			
		{
			for(int j=abc-i;j>=0;j--)
			{
				System.out.print(" ");
			}
			for(int k=0;k<=i*2;k++)
			{
				System.out.print("*");
			}
						
			System.out.println();
		}
	}
	
	//star pattern logic 6
	public static void starPatternLogic6(int a) {
		int abc = a;
		for(int i=0;i<=abc;i++)			
		{
			for(int j=abc-i;j>=0;j--)
			{
				System.out.print(" ");
			}
			for(int k=0;k<=i*2;k++)
			{
				System.out.print("*");
			}
						
			System.out.println();
		}
		for(int i=abc-1;i>=0;i--)			
		{
			for(int j=0;j<=abc-i;j++)
			{
				System.out.print(" ");
			}
			for(int k=i*2;k>=0;k--)
			{
				System.out.print("*");
			}
						
			System.out.println();
		}
	}
	
	//Find Occurrence Of Each Character
	public static void findOccurrenceOfEachCharacter1(String a ) {
		String abc = a;
		
		Map<Character, Integer> map = new HashMap<>();
		char[] pqr = abc.toCharArray();
		for(char ch:pqr)
		{
			if(map.containsKey(ch))
			{
				map.put(ch, map.get(ch)+1);
			}else
			{
				map.put(ch, 1);
			}
		}
		System.out.println(map);
	}
	
	//first non repeated char from string;
	public static void firstNonRepeatedChar(String a)
	{
		String abc = a;
		
//		char[] pqr = abc.toCharArray();
		for(int i = 0;i <abc.length();i++)
		{
			boolean status = true;
			for(int j=0;j<abc.length();j++)
			{
				if(i !=j && abc.charAt(i)==abc.charAt(j))
				{
					status = false;
					break;
				}
				
			}
			if(status)
			{
				System.out.println("The first non Repeated char is: " + abc.charAt(i));
				break;
			}
		}
		
		
	}
	
	//firstNonRepetedcharUsingMap
	public static void firstNonRepetedcharUsingMap(String a)
	{
		String abc = a;
		char pqr[] = abc.toCharArray();
//		System.out.println(pqr);
//		System.out.println("After sort: ");
//		Arrays.sort(pqr);
		Map<Character, Integer> map = new HashMap<>();
		
		for(char ch:pqr)
		{
			if(map.containsKey(ch))
			{
				map.put(ch, map.get(ch)+1);
			}else
			{
				map.put(ch, 1);
				
			}
			
		}
		System.out.println(pqr);
		System.out.println(map);
			
		for(Entry<Character, Integer> entrySet: map.entrySet())
		{
			if(entrySet.getValue()==1)
			{
				System.out.println(entrySet.getKey());
				break;
			}
		}
		
	}
	
	//	Sort String Characters In Alphabetical Order
	public static void sortStringCharAlphabeticalOrder(String a) {
		String abc = a;
		char pqr[] = abc.toCharArray();
		System.out.println(pqr);
		char t;
		for(int i=0;i<pqr.length;i++)
		{
			for(int j=i+1;j<pqr.length;j++)
			{
				if(pqr[i]>pqr[j])
				{
					t = pqr[i];
					pqr[i]= pqr[j];
					pqr[j] = t;
				}
			}
		}
		System.out.println(pqr);
//		System.out.println(new String (pqr));
	}
	
	//	Sort String Characters In Alphabetical Order using sort method
	public static void sortStringUsingSortMethod(String a) {
		String abc = a;
		char [] pqr = abc.toCharArray();
		System.out.println(pqr);
		System.out.println("AFter sort");
		Arrays.sort(pqr);
		System.out.println(pqr);
	}

	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
