package com.rc.numberproblems;

import java.util.Scanner;

public class QueEleven {
	
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		int n=sc.nextInt(); int temp=n;
		int sum=0;
				while(n>0) {
					int d=n%10;
					sum=sum+getfact(d);
					n=n/10;
				}
				
				if(sum==temp) {
					System.out.println(temp+" is a strong no");
				}else {
					System.out.println(temp+" is a strong no");
				}
				
	}
	
	public static int getfact(int n) {
		int fact=1;
		while(n>0) {
			fact*=n;
			n--;
		}
		return fact;
	}
}
