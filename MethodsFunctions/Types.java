package MethodsFunctions;
import java.util.*;
public class Types {
		// static scanner sc=new Scanner(System.in) // can access from main,any method

		void Ak() { //without return type without parameter

			Scanner sc = new Scanner(System.in);

			System.out.println("enter two inputs: ");

			int n1=sc.nextInt();

			int n2=sc.nextInt();

			System.out.println("the sum: "+(n1+n2));

		}

		//without return type with parameter

		void Alice(float n1,float n2) {

			float res=n1*n2;

			System.out.println("the result is: "+res);

		}

		

		//with return type with parameter

		int Bob(int n1,int n2,int n3) {  //local variable can't access out of the method

			int sub=n1-n2-n3;

			return sub;

			

		}

		

		//with return type without parameter

		    int  Charlie()	 {

			int d1=10;

			int d2=5;

			return d1/d2;

		}

		public static void main(String[] args) {

			Types ob=new Types();

			ob.Ak();              //method calling

			//System.out.println("method executed");

			//ob.Ak();

			float f1=1.0f;            //again need to create scanner for user input

			ob.Alice(2, f1);//passing parameter  //2*f1 f1=2

			float f=ob.Bob(25,5,10);   //line 20 will return a value so that value is stored in float f 

		    System.out.println("the difference: "+f);

		    System.out.println(ob.Charlie());

		}

	}

