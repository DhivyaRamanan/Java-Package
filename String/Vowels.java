package String;
import java.util.Scanner;
public class Vowels {
	public static void main(String[] args) {
		String st1="Dhivya";
		st1=st1.toLowerCase();
		char ch;
		for(int i=0;i<st1.length();i++) {
			ch=st1.charAt(i);
			if( ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u'||
					ch=='A'||ch=='E'||ch=='I'||ch=='O'||ch=='U') {
				System.out.println(i+" : "+ch);
			}
		}
		
	}

}
