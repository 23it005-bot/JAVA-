package RecurssionAndBasics;

public class ProbNum4 {
	int fun(int n) {

			if(n>100) {

				return n-10;

			}

			return fun(fun(n+11));

		}

		public static void main(String[] args) {

			ProbNum4 n=new ProbNum4();

			int num=95;

			int res=n.fun(num);

			System.out.println("res: "+res);

		}

		}


