package com.rc.numberproblems;

import java.util.Scanner;

public class QueSix {
      public static void main(String[] args) {
    	  Scanner sc=new Scanner(System.in);
    	  System.out.println("first ip");
		  int i=sc.nextInt(); 
		  System.out.println("second ip");
		  int n=sc.nextInt();
		  
	     for(i=1;i<=100;i++) {
	    	 int cnt=0;//0 100
	    	 if(i==1) {
	    		 break;
	    	 }
	    	 for(int j=2;j<=i/2;j++) {   //1/2
	    		 
	    		 if(i%j==0) {
	    			 cnt++;
	    		 }
	    	 }
	    	 if(cnt==0) {
	    		 System.out.print(i+" ");
	    	 }
	     }
	}
}
