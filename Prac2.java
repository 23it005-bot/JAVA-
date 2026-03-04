package StringBuffer;
import java.util.*;
public class Prac2 {
	public static void main(String[] args) {
		String st="Welcome to java program";
		StringBuilder sb=new StringBuilder();
		sb.append(st);
		System.out.println(sb);
		sb.replace(11, 15, "bad");
		System.out.println(sb);
		System.out.println(sb.reverse());
			

			
		}

	}


