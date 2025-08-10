package String;

public class Replacing {
	public static void main(String[] args) {
		String st1="I love potato";
		System.out.println(st1.replace("love","like"));
		System.out.println(st1.replace("I","*"));
		System.out.println(st1.replaceAll("[a,e,i,o,u]","*"));
		
	}
}
