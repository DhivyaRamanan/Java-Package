package Factorial;
import java.util.Scanner;
public class FactorialOfNumber {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a Number:");
		int fact=1;
		int n = sc.nextInt();
		for(int i=n;i>=1;i--) {
			System.out.println(fact+" * ");
			fact*=i;
		}
		System.out.println("Fact = "+fact);
	}

}
