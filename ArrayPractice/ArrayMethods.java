package ArrayPractice;
import java.util.Arrays;
import java.util.Scanner;
public class ArrayMethods {
	public static void main(String[] args) {
		int arr[] = new int[5];
		for(int i : arr) {
			System.out.println(i+" ");
		}
		Arrays.fill(arr, 1);
	}
}
