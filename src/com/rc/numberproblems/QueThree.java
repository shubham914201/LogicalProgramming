package com.rc.numberproblems;

import java.util.Scanner;

public class QueThree {
     public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();  int cnt=0;
//		if(n==2) {
//			System.out.println(n+" is a prime");
//		}
		for(int i=2;i<=n/2;i++) {
			if(n%i==0) {
				cnt++;
			}
		}
		if(cnt==0) {
			System.out.println(n+" is a prime");
		}else {
			System.out.println(n+" is not a prime");
		}
	}
}
