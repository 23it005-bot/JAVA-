package OopsPractice;
import java.util.*;
public class PracFour {
	int roll;
	String name;
	PracFour(){
		System.out.println("default constructor");
		}
	PracFour(int r,String n){
		roll=r;
		name=n;
		}
	PracFour(String n,int r){
		roll=r;
		name=n;
	}
	void disp() {
		System.out.println("Name:"+name+"  Roll:"+roll);
		}
	public static void main(String[] args) {
		PracFour O3=new PracFour("asswath",1);
		PracFour O1=new PracFour();
		PracFour O2=new PracFour();
		PracFour O4=new PracFour(2,"asswath");
		O2.disp();
		O1.disp();
		O3.disp();
		O4.disp();

		}
	}








