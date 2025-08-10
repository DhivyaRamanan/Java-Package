package WhileLoop;
import java.util.Scanner;
public class WhileLoop {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number: ");
		int n = sc.nextInt();
		int i=0;
		while(i%2==0){
			System.out.println("The number is even");
			n = n+i;
			System.out.println("The sum of even numbers:" +n+1);
		i++;
		}
		sc.close();
	}
}
