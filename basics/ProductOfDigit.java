package basics;
import java.util.Scanner;
public class ProductOfDigit {
	public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	System.out.println("Enter the number:");
	int n = sc.nextInt();
	int product=1;
	int zeroCount=0;
	while(n>0) {
		int temp=n%10;
		if(temp!=0) {
			product*=temp;
		}
		else {
			zeroCount++;
		}
		n/=10;
	}
	System.out.println(product);
	System.out.println("No occurance of Zero : "+zeroCount);
	sc.close();
	}
	}
