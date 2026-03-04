package RecurssionAndBasics;

public class ProbNum1 {
		static void meth(int n) {
			if(n==10) {
				return;
			}
			System.out.println(n);
			meth(n+1); // different memory location(ex n=1 next n=2 now 1 has one memory location 2 has another memory location
	//head recursion	
		}
		
		static void meth1(int n) {
			if(n>0) {
				System.out.println(n);
				meth(n-1);
				meth(n-1);//tree recursion
			}
		}
		public static void main(String[] args) {
			int n=1;
			System.out.println("by using recursion");
			meth(n);
			System.out.println("by using tree recursion");
			meth1(n);
			System.out.println("by using loop"); 
			while(n<=10) { // cant back tarck the n...loop has one memory location
				System.out.println(n);
				n++;
			}
		}

	}



