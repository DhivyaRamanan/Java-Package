package ArrayPractice;
import java.util.Arrays;
import java.util.Scanner;
public class Sorting{
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the size of an array:");
		int n = sc.nextInt();
		int arr[]= new int[n];
		for(int i=0;i<n;i++) {
			arr[i]=sc.nextInt();
		}
		System.out.println("Before Sorting : ");
		for(int i : arr) {
			System.out.println(i+ " ");
		}
		System.out.println("\nAfter sorting : ");
		Arrays.sort(arr);
		for(int i : arr) {
		System.out.println(i+ " ");
		}
		System.out.println("Largest Element in a array: "+arr[arr.length-1]);
		System.out.println(" Second Largest Element in a array: "+arr[arr.length-2]);
	}
}