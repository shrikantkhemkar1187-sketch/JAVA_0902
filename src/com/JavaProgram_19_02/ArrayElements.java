package com.JavaProgram_19_02;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;

public class ArrayElements {

	//sum of array
	public static void sumOfArrayElements(int a[]) {
		int abc[] = a;
		int sum = 0;

		for (int i = 0; i <= abc.length - 1; i++) {
			sum = sum + abc[i];
		}

		System.out.println("The sum of Array Elements are: " + sum);
	}
	//odd and even number from array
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
	//check two arrays are equal
	public static void findArraysAreEqual(int a[], int b[]) {
		int abc[] = a;
		int pqr[] = b;
		boolean status = Arrays.equals(abc, pqr);

		if (status == true) {
			System.out.println("Arrays are equals.");
		} else {
			System.out.println("Arrays are NOT equals");
		}
	}
	//check two array are equal, using for loop
	public static void findArraysAreEqualUsingForLoop(int a[], int b[]) {
		int abc[] = a;
		int pqr[] = b;
		boolean status = true;

		if (abc.length == pqr.length) {
			for (int i = 0; i <= abc.length - 1; i++) {
				if (abc[i] != pqr[i]) {
					status = false;
				}
			}

			if (status == true) {
				System.out.println("Arrays are equal.");
			} else {
				System.out.println("Arrays are NOT equal");
			}
		} else {
			System.out.println("Length of Arrays are not equal.");
		}

	}
	//find max and min from given array
	public static void findMaxAndMinNumberFromArray(int a[])
	{
		int abc[] = a;
		int max = abc[0];
		int min = abc[0];
		
		for(int i = 1 ;i < abc.length;i++)
		{
			if(abc[i]>max)
			{
				max =abc[i];
			}
			if(abc[i]<min)
			{
				min = abc[i];
			}
			
			System.out.println("Max number from array: "+max);
			System.out.println("Min number from array: "+min);
		}
	}
	//find the duplicate elements from array
	public static void findDuplicateFromGivenArray(int a[])
	{
		int abc[] = a;
		boolean status = false;
		
		for(int i=0;i<abc.length;i++)
		{
			for(int j=i+1;j<abc.length;j++)
			{
				if(abc[i]==abc[j])
				{
					System.out.println("Duplicate elements are found: "+abc[i]);
					status = true;
				}
			}
		}
		if(status == false)
		{
			System.out.println("No Duplicate elements are found.");
		}
	
	}
	//find duplicate using HashSet
	public static void findDuplicateFromArrayUsingHashSet(int a[])
	{
		int abc[] = a;
		boolean status = false;
		
		HashSet <Integer> hs = new HashSet<>();
		
		for(int i:abc)
		{
			if(hs.add(i)==false)
			{
				System.out.println("Duplicate Elemnets are found: "+i);
				status = true;
			}
		}
		if(status == false)
		{
			System.out.println("NO Duplicate elements are found: ");
		}
	}
	//search element in array
	public static void searchElementInArray(int a[], int req_ele)
	{
		int abc[] =a;
		int element = req_ele;
		boolean status = false;
		
		for(int i=0;i<abc.length;i++)
		{
			if(element == abc[i])
			{
				System.out.println("Required Element is found at: "+i);
				status = true;
			}			
		}
		if(status == false)
		{
			System.out.println("Required element is not found in given array");
		}
	}
	//sort the given array
	public static void sortTheGivenArray(int a[]) {
		int abc[] = a;
	
		System.out.println("Before sort, Array is: "+Arrays.toString(abc));
		
		for(int i=0;i<abc.length-1;i++)
		{
			for(int j=0;j<abc.length-1;j++)
			{
				if(abc[j]>abc[j=1])
				{
					int swap = abc[j];
					abc[j]= abc[j+1];
					abc[j+1] = swap;
				}
			}
		}
		System.out.println("After sort, Array is: "+Arrays.toString(abc));		
	}
	//sort the array elements using built in methods
	//parallelSort method
	public static void sortTheGivenArrayUsingBuiltInMethodParallelSort(int a[])
	{
		int abc[] = a;
		System.out.println("Before sort:  "+Arrays.toString(abc));
		Arrays.parallelSort(abc);
		System.out.println("Before sort:   "+Arrays.toString(abc));
		
	}
	//sort method
	public static void sortTheGivenArrayUsingBuiltInMethodSort(int a[])
	{
		int abc[] = a;
		System.out.println("Before sort:  "+Arrays.toString(abc));
		Arrays.sort(abc);
		System.out.println("Before sort:   "+Arrays.toString(abc));
		
	}
	//sort with Collections.reverseOrder() method
	public static void sortInReverseOrderUsingCollectionsMethod(Integer a[]) {
		Integer abc[] = a;
		System.out.println("Before sort:  "+Arrays.toString(abc));
		Arrays.sort(abc,Collections.reverseOrder());
		System.out.println("Before sort:   "+Arrays.toString(abc));
		
	}
	
}
