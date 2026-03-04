package Looping;
import java.util.Scanner;
public class Prime {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the number:");
		int count =0;
		int n=sc.nextInt();
		System.out.println("factors of given number is:");
		for(int i=2;i<=n/2;i++) {//n/2 time complexity
			if(n%i==0) {
				count++;
			System.out.println(i+" ");
		}
	}
     if(count==0) {
    	 System.out.println("prime");
    	 
     }
     else
    	 System.out.println("not prime");
	}
}
