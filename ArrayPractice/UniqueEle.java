package ArrayPractice;
import java.util.*;
public class UniqueEle {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the size od array:");
		int n=sc.nextInt();
		int arr[]=new int[n];
		for(int i=0;i<n;i++) {
			arr[i]=sc.nextInt();
		}
		Arrays.sort(arr);
		for(int i : arr) {
			System.out.println(i+" ");
		}
		if(arr[0]!=arr[1]) {
			System.out.println(arr[0]+" ");
		}
		for(int i=1;i<n-1;i++) {
			if(arr[i-1]!=arr[i] && arr[i+1]!=arr[i]) {


				System.out.println(arr[i]+"   ");
			}
		}
		if(arr[n-1]!=arr[n-2]) {
		
			System.out.println(arr[n-1]+" ");
		}
	}

}
