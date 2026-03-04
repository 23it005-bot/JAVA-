package Basics;

import java.util.Scanner;

public class PrintStatement {
    int roll;
    String name;    
	public static void main(String[] args) {
		PrintStatement ob=new PrintStatement();
		PrintStatement ob1=new PrintStatement();
		ob1.name="asswath";
		ob1.roll=5;
		ob.name="archana";
		ob.roll=4;
		System.out.println(ob.name);
		System.out.println(ob1.name);
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the input:");
		int num1=sc.nextInt();
		System.out.println("the stored number");
}
}
