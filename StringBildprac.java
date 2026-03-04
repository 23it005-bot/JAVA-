package StringBuffer;
import java.util.*;
public class StringBildprac {
	public static void main(String[] args) {

			String st1="This is java code";

			String st="Welcome to java program";

			st=st.concat(" in online");

			StringBuffer sb=new StringBuffer("java");

			sb.append(" in online");

			StringBuilder sb1=new StringBuilder();

			sb1.append(st1);

			sb1.insert(5, "an");

			sb1.insert(sb1.indexOf("d")+1, "Course "); //code near d course occur

			sb1.delete(7,9);

			System.out.println(sb1);

			System.out.println(sb);   //default capacity 16

			System.out.println(sb.capacity());

			System.out.println(sb.length());

		}

	}




