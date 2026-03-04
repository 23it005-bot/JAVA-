package OopsPractice;
import java.util.Scanner;

public class Thiskeyword {
	int roll;            //instance variable
	String name;
	Thiskeyword() {
		System.out.println("Default constructor");
		}
	Thiskeyword (int roll,String name) {
		this();
		this.roll=roll;         //local variable
		this.name=name;          //this points to instance variable
		}
	void meth() {
		System.out.println(this);   //Constructor.Thiskeyword@27fa135a
		this.disp(this);  //invoke instance method

		}

	void disp(Thiskeyword i) {

		System.out.println(i);         //Constructor.Thiskeyword@27fa135a

		System.out.println(roll+" : "+name);   //1 : Alice

		}
	public static void main(String[] args) {
		Thiskeyword s1=new Thiskeyword(1,"Alice");

			//Thiskeyword s2=new Thiskeyword(2,"Alice");

			//System.out.println(s1);   //Constructor.Thiskeyword@27fa135a

			//s1.disp();

			//System.out.println(s2);     //Constructor.Thiskeyword@255316f2

			//s2.disp();
		System.out.println(s1);
		s1.meth();  //for meth method   1 : Alice

			



	}

	}


