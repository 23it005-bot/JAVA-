package OopsPractice;
import java.util.*;
public class ThisPrac {
	   int roll;
	   String name;
	   ThisPrac (){//parameterised constructor
		   System.out.println("Default constructor");
	   }
	   ThisPrac (int roll,String name){//parameterised constructor
		   this.roll=roll;
		   this.name=name;
	   }
	//   Constructor(String n,int r){//parameterised constructor
//		   roll=r;
//		   name=n;
	//   }
	   void meth() {
			this.disp();
		  }
	  void disp() {
		  System.out.println(name+" "+roll);
	  }
	  
	   public static void main(String[] args) {
		   ThisPrac  s=new ThisPrac (45,"dev");
		  s.disp();
	}
	}



