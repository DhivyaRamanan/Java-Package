package String;
import java.lang.StringBuilder;
public class stringMethods {
	public static void main(String[] args) {
		String st="Jeeva is a good cricketer";
		StringBuilder sb=new StringBuilder();
		sb.append(st);
		sb.insert(5,'n');
		System.out.println(sb);
		sb.replace(11, 15, "bad");
		System.out.println(sb.reverse());
	}

}
