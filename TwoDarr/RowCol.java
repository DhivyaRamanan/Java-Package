package TwoDarr;
import java.util.Scanner;
public class RowCol {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String arr[][]= new String[3][4];
		System.out.print("Enter inputs");
		for (int row=0;row<arr.length;row++) {
			for(int col=0;col<arr[row].length;col++) {
				arr[row][col]=sc.nextLine();
			}
		}
		for(int row=0;row<arr.length;row++) {
			for(int col=0;col<arr[row].length;col++) {
				System.out.print(arr[row][col]+" ");
			}
			System.out.println();
		}
	}
}
