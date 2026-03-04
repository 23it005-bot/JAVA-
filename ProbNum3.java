package RecurssionAndBasics;

public class ProbNum3 {
	int fact(int n) {
		if(n==1) {
			return 1;
		}
		return n*fact(n-1);
	}
	public static void main(String[] args) {
		ProbNum3 p=new ProbNum3();
		int num=5;
		int res=p.fact(num);
		System.out.println("factorial:"+res);
		
	}
}
