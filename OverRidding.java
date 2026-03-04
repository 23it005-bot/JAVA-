package OopsPractice;
class oldNgp {

		void rules() {

			System.out.println("id mamdatory and timing upto 4 pm");

		}

	}

	class NewNgp extends oldNgp {

		void rules() {

			System.out.println("id mamdatory and timing upto 5 pm");

		}

	}

	public class OverRidding {

		public static void main(String[] args) {

			NewNgp ne=new NewNgp();

			ne.rules();

			oldNgp oe=new NewNgp(); // runtime polymorphism

			oe.rules();

			//to call parent

			oldNgp os=new oldNgp();

			os.rules();

		}
}


