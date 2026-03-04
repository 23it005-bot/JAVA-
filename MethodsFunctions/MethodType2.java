package MethodsFunctions;
import java.util.*;
public class MethodType2 {
		//without return type without parameter
		void aravindh() {
			Scanner sc=new Scanner(System.in);
			System.out.println("enter the ele:");
			int n1=sc.nextInt();
			int n2=sc.nextInt();
			System.out.println("the sum:"+(n1+n2));
		}
		//without return type with parameter
		void guruRam(float n1,float n2) {
			float res=n1*n2;
			System.out.println("the product:"+res);
		}
		
         		
		public static void main(String[] args) {
			MethodType2 ob=new MethodType2();
			ob.aravindh();//method calling
			float f1=5.00f;
			ob.guruRam(2,f1);

	}


}
