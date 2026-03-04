package RecurssionAndBasics;
import java.util.*;
public class ProbNum5 {
public static void main(String[] args) {
			Scanner sc=new Scanner(System.in);
			int n=sc.nextInt();
			int r=1;
		 while(n>0) {
			 r=(n%2)+(r*10);
			 n=n/2;
			 
		 }
		 System.out.println(r);
		}

	}
	

