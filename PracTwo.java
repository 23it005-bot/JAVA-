package OopsPractice;
import java.util.*;
public class PracTwo {
	int roll;
	String name;
	PracTwo(int r,String n){
			roll=r;
			name=n;
	}
	void disp() {
		System.out.println("Name:"+name+"  Roll:"+roll);
	}
	public static void main(String[] args) {
		PracTwo O1=new PracTwo(5,"archana");
		PracTwo O2=new PracTwo(2,"akshaya");
			O2.disp();
			O1.disp();
		}
	}





