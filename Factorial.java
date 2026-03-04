package Looping;
import java.util.*;
public class Factorial {
	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter the num:");
		int fact=1;
		int n = sc.nextInt();
		for(int i=n;i>=1;i--) {
			System.out.println(fact+" * "+i);
			fact*=i;
			
		}
	    System.out.println("fact:"+fact);	
	}
}
