package JumpStatement;
import java.util.*;
public class Statement {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int i=0;
		while(i<10){
			if(i==n) {
				break;//breaks
			}
			System.out.println(i+" ");
			i++;
		}
	}

}
