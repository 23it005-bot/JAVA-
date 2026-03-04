package AccessSpecifier;
import Another.Package2Class;
class Another {
	
}

public class ProgramSpecifier {

	//default access specifier

	void mul(int n1,int n2) {   

		System.out.println(n1*n2);

	}

	//protected access specifier

	protected void sub(int n1,int n2) {

		System.out.println(n1-n2);

	}

	//private access specifer

	private void div(int n1,int n2) {

		System.out.println(n1/n2);

	}

	public static void main(String[] args) {

		ProgramSpecifier p1=new ProgramSpecifier();

		p1.mul(10,20);

		p1.sub(5,2);

		p1.div(5,2);

		

	}



}







