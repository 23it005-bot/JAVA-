package Looping;
import java.util.*;
public class Odd {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enetr the number:");
		int n = sc.nextInt();
		int i=1;
		int mul=1;
		while(i<n) {
			if(i%2!=0) {
				mul*=i;
				System.out.println(i +" ");
			}
			i++;
		}
		System.out.println("sum:"+mul);
		sc.close();
	}
	

}