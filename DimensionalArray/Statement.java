package DimensionalArray;
import java.util.*;
public class Statement {
	public static void main(String[] args) {
		int arr[][]= new int[3][2];
		for(int row=0;row<arr.length;row++) {
			for(int col=0;col<arr[row].length;col++) {
				System.out.print(arr[row][col]+" ");
			}
			System.out.println();
			
		}
	}
}
