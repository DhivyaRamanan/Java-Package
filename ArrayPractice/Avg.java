package ArrayPractice;
import java.util.Scanner;
public class Avg{
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the size of an array:");
		int n = sc.nextInt();
		int sum=0;
		float avg=0;
		int arr[]= new int[n];
		for(int i=0;i<n;i++) {
			System.out.println("Enter the element:" +(i+1));
			arr[i]=sc.nextInt();
			sum+=arr[i];
		}
		avg=( (float)sum)/arr.length;
		for(int i : arr) {
		System.out.println(i+" ");
	}
	    System.out.printf("Average : %.2f",avg);
	}
}