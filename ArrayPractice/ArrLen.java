package ArrayPractice;
import java.util.Scanner;
public class ArrLen{
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the size of an array:");
		int n = sc.nextInt();
		int arr[]= new int[n];
		for(int i=0;i<n;i++) {
			System.out.println("Enter the element:" +(i+1));
			arr[i]=sc.nextInt();
		}
		for(int i : arr) {
		System.out.println(i+" ");
	}
	}
}

