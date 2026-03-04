package ArrayPractice;
import java.util.*;
public class LeftRotate {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.println("enter the size: ");

		int n = sc.nextInt();

		int arr[]= new int[n];

		System.out.println("enter the elements: ");

		for(int i=0;i<n;i++) {

			arr[i]=sc.nextInt();

		}

		System.out.println("enter the rotation: ");

		int rotate=sc.nextInt();

		while(rotate>0) {

			int temp= arr[0];

		    for(int i=1;i<n-1;i++) {

		    	arr[i-1]=arr[i];

		}

		arr[n-1]=temp;

		rotate--;

		}

		for(int i : arr) {

		System.out.print(i+" ");

		}

	}

}




