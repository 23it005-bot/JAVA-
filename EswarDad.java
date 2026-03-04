package OopsPractice;
public class EswarDad {
	public static void main(String[] args) {
		Eswar es=new Eswar();
		es.phone();
		es.dadphone();
		
		Dad d=new Dad();
		d.dadphone();
		
	}
}
class Dad  {
	long dadph=899931l;
	void dadphone() {
		System.out.println("its dads phone");
	}
}
class Eswar extends Dad {
	long ph=1234569l;
	void phone() {
		System.out.println("its eswarss phone");
	}
}