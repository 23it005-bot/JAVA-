package Looping;
import java.util.*;
public class SumOfDigit {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enetr the number:");
		int n=sc.nextInt();
		int sum=0;
		while(n>0) {
			int temp= n%10;
			sum=sum+temp;
			n=n/10;
			if(n==0 && sum>9) {//single digit sum(10=1+0)
				n=sum;
				sum=0;
			}
		}
		System.out.println(sum);
		sc.close();
	}
}
	
		
		
