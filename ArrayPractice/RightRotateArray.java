package ArrayPractice;
import java.util.*;
public class RightRotateArray {
	public static void main(String[] args) {
	   Scanner sc=new Scanner(System.in);
	   int n=sc.nextInt();
	   int arr[]=new int[n];
	    int rotate=3;
	    for(int i=0;i<n;i++) {
	    arr[i]=sc.nextInt();
	    }

	while(rotate>0) {

	int temp= arr[n-1];

	   for(int i=n-1;i>0;i--) {

	    arr[i]=arr[i-1];

	}

	arr[0]=temp;

	rotate--;

	}

	for(int i : arr) {

	System.out.print(i+" ");

	}

	}     

	}


