package Basics;
import java.util.Scanner;
public class Statement {
	int num=10;//instance
	void meth() {
		System.out.println(++num);
	}
	public static void main(String[] args) {
		Statement s1=new Statement();
		Statement s2=new Statement();
		Statement s3=new Statement();
		s1.meth();
		s2.meth();
		s3.meth();
	}
	static {
		System.out.println("static");
	}
}
