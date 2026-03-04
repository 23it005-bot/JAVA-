package JumpStatement;
import java.util.*;
public class Nest2 {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		for(int i=1;i<=3;i++){
			for(int j=1;j<=3;j++) {
				if(i==2 && j==3){
					break;
				}
				System.out.println(i+""+j+" ");
				//j++;
			}
			//i++;
			System.out.println();
			
		}
		System.out.println("hello");
	}

}