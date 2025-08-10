package loop;
import java.util.Scanner;
public class FactorsOfNum{
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number:");
		int count=0;
		int n= sc.nextInt();
		for(int i=2;i<=n/2;i++) {
			if(n%i==0) {
				count++;
			}
		}
		if(count==0) {
		System.out.println("Prime");
	}
	else {
		System.out.println("Not a prime");
	}
	}
}
