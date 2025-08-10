package ArrayPractice;
import java.util.Scanner;
public class Search{
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the size of an array:");
		int n = sc.nextInt();
		int arr[]= new int[n];
		for(int i=0;i<n;i++) {
			System.out.println("Enter the element:" +(i+1));
			arr[i]=sc.nextInt();
		}
		System.out.println("Enter the search element:");
		int search = sc.nextInt();
		boolean flag=false;
		for(int i = arr.length-1;i>=0;i--) {
			if(arr[i]==search) {
				flag=true;
				}
		}
		if(flag) {
			System.out.println("Search element found");
		}
		else {
			System.out.println("Search element not found");
		}
	}}