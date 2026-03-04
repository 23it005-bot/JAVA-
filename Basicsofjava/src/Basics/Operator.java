package Basics;
import java.util.Scanner;
public class Operator {
	public static void main(String[] args) {
		System.out.println(5/2);
		System.out.println(5%2);
		System.out.println(5.2/2);
		System.out.println(5/2.5);
		System.out.println(5.6+2);
		System.out.println(25868/100);
		System.out.println(25868/1000);
		int num=10;
		System.out.println(num++>10 && num<11);
		System.out.println(num);
		int num1=10;
		System.out.println(num1++>10 || num1<11);
		int num2=10;
		System.out.println(++num2>10 || num2<11 && ++num2<10);//sort circuting happens
		System.out.println(num2);
		int num3=10;
		System.out.println(num3++<10 && num3<11 || ++num3>10);//sort circuting doesnt
		System.out.println(num3);
		int num4=3;
		System.out.println(num4<<3);
		int num5=3;
		System.out.println(~num5);
		int num6=-3;
		System.out.println(~num6);
		int num7=-11;
		System.out.println(num7>>3);
		int num8=10;
		int res=(num8%2==0)? num8++:num8;
		System.out.println(res);
		
	}

}
