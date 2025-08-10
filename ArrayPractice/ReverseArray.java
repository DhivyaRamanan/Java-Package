package ArrayPractice;

import java.util.Arrays;
import java.util.Scanner;
public class ReverseArray {
	public static void main(String[] args) {
		String row0[]= {"Dhivya","Appu","Ano","Madhu","Yoga","Elakkiya","Hema"};
		System.err.println(Arrays.toString(row0));
		String row1[]=new String[6];
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter person name:");
		for(int i=0;i<row1.length;i++) {
			row1[i]=sc.nextLine();
		}
		System.err.println(Arrays.toString(row1));
	}

}
