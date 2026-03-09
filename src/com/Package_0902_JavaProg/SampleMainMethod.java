package com.Package_0902_JavaProg;

public class SampleMainMethod {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

        int a = 4;
        
        for(int i=0;i<=a;i++)
        {
            for(int j=a;j>=i;j--)
            {
                System.out.print("*");
            }
            System.out.println();
        }
	}

}
