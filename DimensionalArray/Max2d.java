package DimensionalArray;
import java.util.*;
public class Max2d {
		public static void main(String[] args) {
			Scanner sc=new Scanner(System.in);
			int arr[][]={{5,7,15,3,9,7,5},
					{2,3,4,5,6,7,8}};
			for(int k=0;k<arr.length;k++) {
			int max=arr[k][0]; //max
			for(int i=0;i<arr[k].length;i++) {
				if(arr[k][i]>max) { //i>max
					max=arr[k][i]; //max
				}
			}
			
			System.out.println("maxi ele is row "+k+"is :"+max); //max
			}
		}	
			}