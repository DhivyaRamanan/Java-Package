package String;
import java.util.Scanner;
public class Casing {
	public static void main(String[] args) {
		String st1="dHIVYA IS A GOOD GIRL";
		char ch;
		String res=" ";
		for(int i=0;i<st1.length();i++) {
			ch=st1.charAt(i);
			if(ch>='a'&&ch<='z') {
				ch=(char)(ch-32);
			}
			else if(ch>='A'&& ch<='Z') {
				ch=(char)(ch+32);
			}
			res+=ch;
			}
		System.out.println(res);
		for(int i=st1.length()-1;i>=0;i--) {
			System.out.print(st1.charAt(i));
		}
	}

}
