package String;

public class stringbuffer {
	public static void main(String[] args) {
		String st="Jeeva is a good cricketer";
		st=st.concat(" in NGP ");
		StringBuffer sb=new StringBuffer(st);
		sb.append(" in NGP ");
		System.out.println(sb);
	}

}
