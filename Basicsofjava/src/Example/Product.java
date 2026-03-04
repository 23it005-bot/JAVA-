package Example;
import java.util.*;
public class Product {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enetr the number:");
		int n=sc.nextInt();
		int pro=1;
		while(n>0) {
			int temp= n%10;
			pro=pro*temp;
			n=n/10;
			
			}
		
		System.out.println(pro);
		sc.close();
	}
}
	
		
		
