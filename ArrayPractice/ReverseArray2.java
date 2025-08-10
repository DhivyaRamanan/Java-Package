package ArrayPractice;
import java.util.Scanner;
public class ReverseArray2 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the size of an array:");
		int n=sc.nextInt();
		int arr[]=new int[n];
		for(int i=0;i<n;i++) {
			arr[i]=sc.nextInt();
			}
		int k=0;
		int nums[]=new int[n];
		for(int i=n-1;i>=0;i--) {
			nums[k++]=arr[i];
		}
		for(int k1 : arr) {
			System.out.println(k1+" ");
		}
		System.out.println();
		for(int k1 : nums) {
			System.out.println(k1+" ");
		}
		}

}
