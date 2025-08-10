package String;
public class Capacity {
	public static void main(String[] args) {
		String st="Jeeva is a good cricketer";
		StringBuffer sb=new StringBuffer("Jeeva");
		System.out.println(sb.capacity());
		System.out.println(sb.length());
		sb.append(st);
		System.out.println(sb.capacity());
		System.out.println(sb.length());
	}

}
