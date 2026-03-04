package RecurssionAndBasics;

public class ProbNum2 {
		static void meth(int n) {
			if(n>0) {
				meth(n-2);
				System.out.println(n);
			}
		}
		public static void main(String[] args) {
			int n=10;
			System.out.println("by using recursion");
			meth((n%2==0)?--n:n);//odd or even
			System.out.println("method terminate");
		}
	}



