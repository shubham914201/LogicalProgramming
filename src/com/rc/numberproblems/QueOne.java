package com.rc.numberproblems;
import java.util.Scanner;
public class QueOne {
     public static void main(String[] args) {
    	 Scanner sc=new Scanner(System.in);
    	 System.out.println("enter the n value: ");
    	 int n=sc.nextInt();
    	 int sum=0;
    	 for(int i=1;i<=n;i++) {
    		 sum+=i;
    	 }
    	 System.out.println("The sum of n natural nos: "+sum);
	}
}
