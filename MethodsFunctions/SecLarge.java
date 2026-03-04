package MethodsFunctions;
import java.util.*;
public class SecLarge {
			int secLargest(int arr[]) {

				int max=arr[0],smax=arr[0];

				for(int i=1;i<arr.length;i++) {

					if(max<arr[i]) {

						smax=max;

						max=arr[i];

					}

					else if(smax<arr[i]) {

						smax=arr[i];

					}

			}

				return smax;

		}

			public static void main(String[] args) {

				SecLarge ob=new SecLarge();

				int arr[]= {5,2,9,4,9,9,13,12};

				int res=ob.secLargest(arr);

				System.out.println(res);

			}


}

	


