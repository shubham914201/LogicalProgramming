package com.rc.numberproblems;

import java.util.Scanner;

public class QueTwo {
    public static void main(String[] args) {
//		Scanner sc=new Scanner(System.in);
//		System.out.println("enter the number");
//		int n=sc.nextInt();
		for(int i=1;i<=100;i++) {
			 int sum=1;
		for(int j=2;j<=i/2;j++) {
			if(i%j==0) {
				sum+=j;
			}
		}
		
		if(sum==i) {
			System.out.println(i);	
		}
	}
}
}
