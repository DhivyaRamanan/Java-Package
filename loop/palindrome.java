package loop;
import java.util.Scanner;
public class palindrome {
	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        System.out.println("Enter the Number:");
	        int n = sc.nextInt();
	        int num=n;
	        int rev=0;
	        while(n>0) {
	            int temp=n%10;
	            rev=rev*10+temp;
	            n=n/10;
	        }        
	if(num==rev) {
	    System.out.println("The number is a palindrome");

	}
	else {
	    System.out.println("The number is not a palindrome.");
	}
	        }
	}

