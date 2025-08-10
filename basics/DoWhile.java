 package basics;
import java.util.Scanner;
public class DoWhile {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number:");
		int n = sc.nextInt();
		int product=1;
		do {
			if(n%2==0) {
			System.out.println(product+" * "+n );
			product*=n;
			}
			n--;
		}while(n>0);
		
		sc.close();
	}

}
