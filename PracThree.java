package OopsPractice;
import java.util.*;
public class PracThree {
		int roll;
		String name;
		PracThree(){
			System.out.println("default constructor");
		}
		void disp() {
			System.out.println("Name:"+name+"  Roll:"+roll);
		}
		public static void main(String[] args) {
			PracThree O1=new PracThree();
			PracThree O2=new PracThree();
				O2.disp();
				O1.disp();
			}
		}





