package com.rc.numberproblems;

import java.util.Scanner;

public class QueTwelve {
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	int n=sc.nextInt();
	for(int i=1;i<n;i++) {
		System.out.println("table of "+i+":");
	     for(int j=1;j<=10;j++) {
	    	 System.out.println(i+"*"+j+"="+i*j);
	     }
	     System.out.println();
	}
}
}
