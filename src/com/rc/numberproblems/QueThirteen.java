package com.rc.numberproblems;

import java.util.Scanner;

public class QueThirteen {
	
	   public static int fact(int n) {
		   if(n==0) {
			   return 1;
		   }
		   
		   return n*fact(n-1);
	   }
        public static void main(String[] args) {
			Scanner sc=new Scanner(System.in);
			
		    int n=sc.nextInt();
		    for(int i=1;i<n;i++) {
		    System.out.println( "The fact of "+i+":"+fact(i));
		    }
		}
}
