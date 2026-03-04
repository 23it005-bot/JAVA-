package ArrayPractice;
import java.util.*;
public class DuplicateEle {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the size od array:");
		int n=sc.nextInt();
		int arr[]=new int[n];
		for(int i=0;i<n;i++) {
			arr[i]=sc.nextInt();
			sc.close();
		}
		Arrays.sort(arr);
		for(int i : arr) {
			System.out.println(i+" ");
		}
		if(arr[0]==arr[1]) {
			System.out.println(arr[0]+" ");
	}
		for(int i=1;i<n-1;i++) {
			if(arr[i-1]==arr[i] || arr[i+1]==arr[i]) {


				System.out.println(arr[i]+"   ");
			}
		}
		if(arr[n-1]==arr[n-2]) {
		
			System.out.println(arr[n-1]+" ");
		}
	}

}

//to read the duplicate once-change code from line 16-32


//int i=1;

//System.out.println();

//while(i<n) {

//	if(arr[i]==arr[i-1]) {

	//	if(i==1 || arr[i]!= arr[i-2]) {            

	//		System.out.println(arr[i]+" ");
//
	//	}

	//}

	//i++;

//}

