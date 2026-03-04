package RecurssionAndBasics;

public class TryCatchProb {
	public static void main(String[] args) {

		try {

			int arr[]=new int[5];

			arr[10]=5;

		}

		catch(ArrayIndexOutOfBoundsException e) {

			System.out.println("its array error");

			return;

		}

		catch(StringIndexOutOfBoundsException e) {

			System.out.println("its string error");

			return;

		}

		catch(ArithmeticException e) {

			System.out.println("its arithmetic exception");

			return;

		}

		finally {

		System.out.println("program after handling exception");

	}

	}

}
