package OopsPractice;

public class OverLoading {
	int roll;            //instance variable
	String name;
	OverLoading() {
	System.out.println("default constructor");
	}OverLoading (int r,String n) {
	roll=r;         //local variable
	name=n;
	}OverLoading (String n,int r) {
	roll=r;
	name=n;
	}
	void disp() {
	System.out.println("Name: "+name+" Roll: "+roll);  
	//System.out.println("it is constructor");
	}
	public static void main(String[] args) {
	OverLoading  st2=new OverLoading (1,"Alice");
	OverLoading  st3=new OverLoading ("Bob",2);
	OverLoading  st1=new OverLoading ();
	st2.disp();
	st3.disp();



	//array of objects
	OverLoading [] st=new OverLoading [60];
	st[0]=new OverLoading();         //default constructor
	st[1]=new OverLoading(3,"Charlie");
	st[0].disp();              //Name: null Roll: 0
	st[1].disp();              //Name: Charlie Roll: 3


	for(OverLoading i:st) {
	//i.disp();  //null pointer exception  
	System.out.println(i); // i refers the object
	}
	}

}
