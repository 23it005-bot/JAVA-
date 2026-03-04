package MethodsFunctions;
import java.util.*;
public class MethodTypes {
	//without return type without parameter
	void aravindh() {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the ele:");
		int n1=sc.nextInt();
		int n2=sc.nextInt();
		System.out.println("the sum:"+(n1+n2));
	}
	public static void main(String[] args) {
		MethodTypes ob=new MethodTypes();
		ob.aravindh(); //method calling
		System.out.println("method excuted");
		ob.aravindh();
		ob.aravindh();
		ob.aravindh();
		ob.aravindh();
		ob.aravindh();
	}

}
