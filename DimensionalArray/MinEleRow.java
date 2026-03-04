package DimensionalArray;
import java.util.*;
public class MinEleRow {
		public static void main(String[] args) {
			Scanner sc=new Scanner(System.in);
			int arr[]= {5,7,15,2,9,7,5};
			int min=arr[0]; //max
			for(int i:arr) {
				if(i<min) { //i>max
					min=i; //max
				}
			}
			System.out.println("maxi ele is:"+min); //max
			}
				
			}
			