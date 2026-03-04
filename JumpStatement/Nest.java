package JumpStatement;
import java.util.*;
public class Nest {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		for(int i=1;i<=3;i++){//while(i<=3)
			for(int j=1;j<=3;j++) {//while(j<=3)
				System.out.println(i+""+j+" ");
				//j++;
			}
			//i++;
			System.out.println();
			
		}
	}

}