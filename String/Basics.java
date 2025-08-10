package String;
import java.util.Scanner;
public class Basics {
	public static void main(String[] args) {
		String st1="Dhivya";
		String st2=new String("Dhivya");
		char ch[]=new char[] {'D','h','i','v','y','a'};
		String st3=new String(ch);
		String st4="Dhivya";
		String st5=new String("Dhivya");
		System.out.println(st1.length());
		System.out.println(st1.equals(st2));
	}

}
