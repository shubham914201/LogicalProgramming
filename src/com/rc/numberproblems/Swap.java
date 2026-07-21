package com.rc.numberproblems;

public class Swap {
       public static void main(String[] args) {
		int a=10,b=5;
		System.out.println("before swaping: " +"a:"+a+" b:"+b);
		a=a+b;  //15;
		b=a-b;
		a=a-b;
		
		System.out.println("After swaping: a"+":"+a+" b:"+b);
	}
}  /* git checkout features/NumberProgram
git add src/com/rc/practice
git commit -m "Added practice programs"
git push origin features/NumberProgram*/
