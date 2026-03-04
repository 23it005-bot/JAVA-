package OopsPractice;
abstract class Hotel{
	Hotel(){
		System.out.println("hotel constructor");
	}
	abstract void sambar();
	void dosa() {
		System.out.println("dosa in front of visitors");
	}}
	abstract class Kitchen extends Hotel{
		Kitchen(){
			System.out.println("kitchen constructor");
		}
		abstract void sambarPodi();
		void sambar() {
			System.out.println("cooking special sambar");
		}}
	
		class Home extends Kitchen{
			Home(){
				System.out.println("Home con");
			}
			void sambarPodi() {
				System.out.println("sambar podi special");
			}
		}
		public class Apstract {
			public static void main(String[] args) {
				Hotel h=new Home();
				h.sambar();
			}
		
		}
	

