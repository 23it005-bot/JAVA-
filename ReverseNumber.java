package Looping;
import java.util.*;
public class ReverseNumber {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the number:");
		int n=sc.nextInt();
		int ans=0;
		int m=n;
		while(n>0) {
			int temp= n%10;
			ans=ans*10+temp;
			n=n/10;//neglate value
			
		}
		System.out.println(ans);
		if(ans==m) {
			System.out.println("palindrome");
		}
		else {
			System.out.println("not palindrome");
		}
		sc.close();
	}
}
	
		
		
