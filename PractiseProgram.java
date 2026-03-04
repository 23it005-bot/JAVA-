package StringBuffer;

public class PractiseProgram {
	public static void main(String[] args) {
		String st="Eswar is a good cricketer";
		st=st.concat("  in ngp");
		StringBuffer sb=new StringBuffer(st);
		sb.append(" in clg");
		System.out.println(sb);
		System.out.println(sb.capacity());
		System.out.println(sb.length());
	}
}
