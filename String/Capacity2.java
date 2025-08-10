package String;
import java.util.Arrays;
import java.util.Scanner;
public class Capacity2 {
	public static void main(String[] args) {
		String st="Java is a good Programmming language";
		StringBuilder sb=new StringBuilder();
		System.out.println(sb.capacity());
		sb.append(st);
		System.out.println(sb.capacity());
		System.out.println(sb.length());
		sb.insert(15,"and great");
		System.out.println(sb);
		sb.delete(10, 19);
		System.out.println(sb);
		sb.replace(7, 11, "Good");
		System.out.println(sb);
	}

}
